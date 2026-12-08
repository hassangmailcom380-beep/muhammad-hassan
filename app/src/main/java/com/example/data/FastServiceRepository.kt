package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppNotification
import com.example.model.NotificationType
import com.example.model.RequestStatus
import com.example.model.ServiceCategory
import com.example.model.ServiceRequest
import com.example.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.fastServiceDataStore: DataStore<Preferences> by
  preferencesDataStore(name = "fast_service_demo_prefs")

data class PersistedAppState(
  val isLoggedIn: Boolean,
  val profile: UserProfile,
  val requests: List<ServiceRequest>,
  val notifications: List<AppNotification>,
)

class FastServiceRepository(private val context: Context) {
  private object Keys {
    val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
    val PROFILE_JSON = stringPreferencesKey("profile_json")
    val REQUESTS_JSON = stringPreferencesKey("requests_json")
    val NOTIFICATIONS_JSON = stringPreferencesKey("notifications_json")
  }

  val persistedState: Flow<PersistedAppState> =
    context.fastServiceDataStore.data.map { prefs ->
      val isLoggedIn = prefs[Keys.IS_LOGGED_IN] ?: false
      val profile =
        prefs[Keys.PROFILE_JSON]?.let(::decodeProfile) ?: SampleData.defaultProfile
      val requests =
        prefs[Keys.REQUESTS_JSON]?.let(::decodeRequests) ?: SampleData.initialRequests
      val notifications =
        prefs[Keys.NOTIFICATIONS_JSON]?.let(::decodeNotifications)
          ?: SampleData.initialNotifications
      PersistedAppState(
        isLoggedIn = isLoggedIn,
        profile = profile,
        requests = requests,
        notifications = notifications,
      )
    }

  suspend fun setLoggedIn(email: String) {
    context.fastServiceDataStore.edit { prefs ->
      prefs[Keys.IS_LOGGED_IN] = true
      val currentProfile =
        prefs[Keys.PROFILE_JSON]?.let(::decodeProfile) ?: SampleData.defaultProfile
      val updatedProfile =
        if (email.isNotBlank() && email != currentProfile.email) {
          val derivedName =
            email.substringBefore("@")
              .replace('.', ' ')
              .replace('_', ' ')
              .split(" ")
              .filter { it.isNotBlank() }
              .joinToString(" ") { part ->
                part.replaceFirstChar { ch -> ch.uppercaseChar() }
              }
              .ifBlank { currentProfile.name }
          currentProfile.copy(email = email, name = derivedName)
        } else {
          currentProfile
        }
      prefs[Keys.PROFILE_JSON] = encodeProfile(updatedProfile)
    }
  }

  suspend fun logout() {
    context.fastServiceDataStore.edit { prefs -> prefs[Keys.IS_LOGGED_IN] = false }
  }

  suspend fun saveProfile(profile: UserProfile) {
    context.fastServiceDataStore.edit { prefs ->
      prefs[Keys.PROFILE_JSON] = encodeProfile(profile)
    }
  }

  suspend fun saveRequests(requests: List<ServiceRequest>) {
    context.fastServiceDataStore.edit { prefs ->
      prefs[Keys.REQUESTS_JSON] = encodeRequests(requests)
    }
  }

  suspend fun saveNotifications(notifications: List<AppNotification>) {
    context.fastServiceDataStore.edit { prefs ->
      prefs[Keys.NOTIFICATIONS_JSON] = encodeNotifications(notifications)
    }
  }

  private fun encodeProfile(profile: UserProfile): String =
    JSONObject()
      .put("name", profile.name)
      .put("email", profile.email)
      .put("phone", profile.phone)
      .put("address", profile.address)
      .toString()

  private fun decodeProfile(raw: String): UserProfile? =
    runCatching {
        val obj = JSONObject(raw)
        UserProfile(
          name = obj.optString("name", SampleData.defaultProfile.name),
          email = obj.optString("email", SampleData.defaultProfile.email),
          phone = obj.optString("phone", SampleData.defaultProfile.phone),
          address = obj.optString("address", SampleData.defaultProfile.address),
        )
      }
      .getOrNull()

  private fun encodeRequests(list: List<ServiceRequest>): String {
    val array = JSONArray()
    list.forEach { item ->
      array.put(
        JSONObject()
          .put("id", item.id)
          .put("serviceId", item.serviceId)
          .put("serviceName", item.serviceName)
          .put("category", item.category.name)
          .put("problemDescription", item.problemDescription)
          .put("customerName", item.customerName)
          .put("phoneNumber", item.phoneNumber)
          .put("address", item.address)
          .put("preferredDate", item.preferredDate)
          .put("preferredTime", item.preferredTime)
          .put("estimatedPrice", item.estimatedPrice)
          .put("status", item.status.name)
          .put("technicianName", item.technicianName ?: JSONObject.NULL)
          .put("technicianPhone", item.technicianPhone ?: JSONObject.NULL)
          .put("technicianRating", item.technicianRating ?: JSONObject.NULL)
          .put("createdAtLabel", item.createdAtLabel)
      )
    }
    return array.toString()
  }

  private fun decodeRequests(raw: String): List<ServiceRequest>? =
    runCatching {
        val array = JSONArray(raw)
        buildList {
          for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            val category =
              ServiceCategory.entries.firstOrNull { it.name == obj.optString("category") }
                ?: ServiceCategory.PLUMBER
            val status =
              RequestStatus.entries.firstOrNull { it.name == obj.optString("status") }
                ?: RequestStatus.PENDING
            add(
              ServiceRequest(
                id = obj.getString("id"),
                serviceId = obj.getString("serviceId"),
                serviceName = obj.getString("serviceName"),
                category = category,
                problemDescription = obj.getString("problemDescription"),
                customerName = obj.getString("customerName"),
                phoneNumber = obj.getString("phoneNumber"),
                address = obj.getString("address"),
                preferredDate = obj.getString("preferredDate"),
                preferredTime = obj.getString("preferredTime"),
                estimatedPrice = obj.getInt("estimatedPrice"),
                status = status,
                technicianName =
                  if (obj.isNull("technicianName")) null else obj.optString("technicianName"),
                technicianPhone =
                  if (obj.isNull("technicianPhone")) null else obj.optString("technicianPhone"),
                technicianRating =
                  if (obj.isNull("technicianRating")) null else obj.optDouble("technicianRating"),
                createdAtLabel = obj.optString("createdAtLabel", "Just now"),
              )
            )
          }
        }
      }
      .getOrNull()

  private fun encodeNotifications(list: List<AppNotification>): String {
    val array = JSONArray()
    list.forEach { item ->
      array.put(
        JSONObject()
          .put("id", item.id)
          .put("title", item.title)
          .put("message", item.message)
          .put("timestamp", item.timestamp)
          .put("type", item.type.name)
          .put("isRead", item.isRead)
          .put("relatedRequestId", item.relatedRequestId ?: JSONObject.NULL)
          .put("relatedServiceId", item.relatedServiceId ?: JSONObject.NULL)
      )
    }
    return array.toString()
  }

  private fun decodeNotifications(raw: String): List<AppNotification>? =
    runCatching {
        val array = JSONArray(raw)
        buildList {
          for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            val type =
              NotificationType.entries.firstOrNull { it.name == obj.optString("type") }
                ?: NotificationType.REQUEST_SUBMITTED
            add(
              AppNotification(
                id = obj.getString("id"),
                title = obj.getString("title"),
                message = obj.getString("message"),
                timestamp = obj.getString("timestamp"),
                type = type,
                isRead = obj.optBoolean("isRead", false),
                relatedRequestId =
                  if (obj.isNull("relatedRequestId")) null else obj.optString("relatedRequestId"),
                relatedServiceId =
                  if (obj.isNull("relatedServiceId")) null else obj.optString("relatedServiceId"),
              )
            )
          }
        }
      }
      .getOrNull()
}
