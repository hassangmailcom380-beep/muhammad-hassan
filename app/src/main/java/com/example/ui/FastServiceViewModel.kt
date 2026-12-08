package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FastServiceRepository
import com.example.data.SampleData
import com.example.model.AppNotification
import com.example.model.HomeService
import com.example.model.NotificationType
import com.example.model.RequestStatus
import com.example.model.ServiceCategory
import com.example.model.ServiceRequest
import com.example.model.SpecialOffer
import com.example.model.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class FastServiceUiState(
  val isReady: Boolean = false,
  val isLoggedIn: Boolean = false,
  val profile: UserProfile = SampleData.defaultProfile,
  val services: List<HomeService> = SampleData.services,
  val specialOffers: List<SpecialOffer> = SampleData.specialOffers,
  val requests: List<ServiceRequest> = SampleData.initialRequests,
  val notifications: List<AppNotification> = SampleData.initialNotifications,
  val searchQuery: String = "",
  val selectedCategory: ServiceCategory? = null,
  val selectedRequestFilter: RequestStatus? = null,
) {
  val unreadNotificationCount: Int
    get() = notifications.count { !it.isRead }

  val activeRequestCount: Int
    get() =
      requests.count {
        it.status == RequestStatus.PENDING ||
          it.status == RequestStatus.ASSIGNED ||
          it.status == RequestStatus.IN_PROGRESS
      }

  val filteredServices: List<HomeService>
    get() =
      services.filter { service ->
        val matchesCategory = selectedCategory == null || service.category == selectedCategory
        val query = searchQuery.trim()
        val matchesQuery =
          query.isEmpty() ||
            service.title.contains(query, ignoreCase = true) ||
            service.shortDescription.contains(query, ignoreCase = true) ||
            service.category.displayName.contains(query, ignoreCase = true)
        matchesCategory && matchesQuery
      }

  val filteredRequests: List<ServiceRequest>
    get() =
      if (selectedRequestFilter == null) requests
      else requests.filter { it.status == selectedRequestFilter }
}

class FastServiceViewModel(application: Application) : AndroidViewModel(application) {
  private val repository = FastServiceRepository(application.applicationContext)

  private val searchQuery = MutableStateFlow("")
  private val selectedCategory = MutableStateFlow<ServiceCategory?>(null)
  private val selectedRequestFilter = MutableStateFlow<RequestStatus?>(null)

  val uiState: StateFlow<FastServiceUiState> =
    combine(
        repository.persistedState,
        searchQuery,
        selectedCategory,
        selectedRequestFilter,
      ) { persisted, query, category, reqFilter ->
        FastServiceUiState(
          isReady = true,
          isLoggedIn = persisted.isLoggedIn,
          profile = persisted.profile,
          services = SampleData.services,
          specialOffers = SampleData.specialOffers,
          requests = persisted.requests,
          notifications = persisted.notifications,
          searchQuery = query,
          selectedCategory = category,
          selectedRequestFilter = reqFilter,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = FastServiceUiState(),
      )

  fun completeDemoLogin(email: String) {
    viewModelScope.launch { repository.setLoggedIn(email.trim()) }
  }

  fun logout() {
    viewModelScope.launch {
      searchQuery.value = ""
      selectedCategory.value = null
      selectedRequestFilter.value = null
      repository.logout()
    }
  }

  fun updateSearchQuery(query: String) {
    searchQuery.value = query
  }

  fun selectCategory(category: ServiceCategory?) {
    selectedCategory.value = category
  }

  fun clearServiceFilters() {
    searchQuery.value = ""
    selectedCategory.value = null
  }

  fun selectRequestFilter(status: RequestStatus?) {
    selectedRequestFilter.value = status
  }

  fun updateProfile(name: String, email: String, phone: String, address: String) {
    val updated =
      UserProfile(
        name = name.trim(),
        email = email.trim(),
        phone = phone.trim(),
        address = address.trim(),
      )
    viewModelScope.launch { repository.saveProfile(updated) }
  }

  fun submitBooking(
    service: HomeService,
    problemDescription: String,
    customerName: String,
    phoneNumber: String,
    address: String,
    preferredDate: String,
    preferredTime: String,
  ): ServiceRequest {
    val randomNum = (1000..9999).random()
    val bookingId = "FS-$randomNum"
    val newRequest =
      ServiceRequest(
        id = bookingId,
        serviceId = service.id,
        serviceName = service.title,
        category = service.category,
        problemDescription = problemDescription.trim(),
        customerName = customerName.trim(),
        phoneNumber = phoneNumber.trim(),
        address = address.trim(),
        preferredDate = preferredDate,
        preferredTime = preferredTime,
        estimatedPrice = service.startingPrice,
        status = RequestStatus.PENDING,
        technicianName = null,
        technicianPhone = null,
        technicianRating = null,
        createdAtLabel = "Just now",
      )
    val newNotification =
      AppNotification(
        id = "notif_${System.currentTimeMillis()}",
        title = "Request Submitted",
        message =
          "Your ${service.title} booking ($bookingId) is confirmed for $preferredDate at $preferredTime.",
        timestamp = "Just now",
        type = NotificationType.REQUEST_SUBMITTED,
        isRead = false,
        relatedRequestId = bookingId,
      )

    val updatedRequests = listOf(newRequest) + uiState.value.requests
    val updatedNotifications = listOf(newNotification) + uiState.value.notifications

    viewModelScope.launch {
      repository.saveRequests(updatedRequests)
      repository.saveNotifications(updatedNotifications)
    }
    return newRequest
  }

  fun cancelRequest(requestId: String) {
    val currentRequests = uiState.value.requests
    val target = currentRequests.firstOrNull { it.id == requestId } ?: return
    if (target.status == RequestStatus.COMPLETED || target.status == RequestStatus.CANCELLED) return

    val updatedRequests =
      currentRequests.map { req ->
        if (req.id == requestId) req.copy(status = RequestStatus.CANCELLED) else req
      }
    val cancelNotification =
      AppNotification(
        id = "notif_${System.currentTimeMillis()}",
        title = "Booking Status Updated",
        message = "${target.serviceName} ($requestId) was marked as Cancelled.",
        timestamp = "Just now",
        type = NotificationType.STATUS_UPDATED,
        isRead = false,
        relatedRequestId = requestId,
      )
    val updatedNotifications = listOf(cancelNotification) + uiState.value.notifications

    viewModelScope.launch {
      repository.saveRequests(updatedRequests)
      repository.saveNotifications(updatedNotifications)
    }
  }

  fun clearAllRequestsForDemo() {
    viewModelScope.launch { repository.saveRequests(emptyList()) }
  }

  fun restoreDemoRequests() {
    viewModelScope.launch {
      repository.saveRequests(SampleData.initialRequests)
      repository.saveNotifications(SampleData.initialNotifications)
    }
  }

  fun markNotificationRead(notificationId: String) {
    val updated =
      uiState.value.notifications.map { notif ->
        if (notif.id == notificationId) notif.copy(isRead = true) else notif
      }
    viewModelScope.launch { repository.saveNotifications(updated) }
  }

  fun markAllNotificationsRead() {
    val updated = uiState.value.notifications.map { it.copy(isRead = true) }
    viewModelScope.launch { repository.saveNotifications(updated) }
  }

  fun clearAllNotifications() {
    viewModelScope.launch { repository.saveNotifications(emptyList()) }
  }

  fun getServiceById(serviceId: String): HomeService? =
    uiState.value.services.firstOrNull { it.id == serviceId }

  fun getRequestById(requestId: String): ServiceRequest? =
    uiState.value.requests.firstOrNull { it.id == requestId }
}
