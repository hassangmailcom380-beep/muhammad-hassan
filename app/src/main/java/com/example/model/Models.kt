package com.example.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.Carpenter
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.ElectricBolt
import androidx.compose.material.icons.rounded.FormatPaint
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.Plumbing
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.CatAcBg
import com.example.ui.theme.CatAcFg
import com.example.ui.theme.CatApplianceBg
import com.example.ui.theme.CatApplianceFg
import com.example.ui.theme.CatCarpenterBg
import com.example.ui.theme.CatCarpenterFg
import com.example.ui.theme.CatCleaningBg
import com.example.ui.theme.CatCleaningFg
import com.example.ui.theme.CatElectricianBg
import com.example.ui.theme.CatElectricianFg
import com.example.ui.theme.CatPainterBg
import com.example.ui.theme.CatPainterFg
import com.example.ui.theme.CatPlumberBg
import com.example.ui.theme.CatPlumberFg
import com.example.ui.theme.StatusAssignedBg
import com.example.ui.theme.StatusAssignedFg
import com.example.ui.theme.StatusCancelledBg
import com.example.ui.theme.StatusCancelledFg
import com.example.ui.theme.StatusCompletedBg
import com.example.ui.theme.StatusCompletedFg
import com.example.ui.theme.StatusInProgressBg
import com.example.ui.theme.StatusInProgressFg
import com.example.ui.theme.StatusPendingBg
import com.example.ui.theme.StatusPendingFg

enum class ServiceCategory(
  val displayName: String,
  val icon: ImageVector,
  val tintBg: Color,
  val tintFg: Color,
) {
  PLUMBER("Plumber", Icons.Rounded.Plumbing, CatPlumberBg, CatPlumberFg),
  ELECTRICIAN("Electrician", Icons.Rounded.ElectricBolt, CatElectricianBg, CatElectricianFg),
  AC_REPAIR("AC Repair", Icons.Rounded.AcUnit, CatAcBg, CatAcFg),
  CARPENTER("Carpenter", Icons.Rounded.Carpenter, CatCarpenterBg, CatCarpenterFg),
  PAINTER("Painter", Icons.Rounded.FormatPaint, CatPainterBg, CatPainterFg),
  APPLIANCE_REPAIR("Appliance Repair", Icons.Rounded.Kitchen, CatApplianceBg, CatApplianceFg),
  CLEANING("Cleaning Services", Icons.Rounded.CleaningServices, CatCleaningBg, CatCleaningFg),
}

data class HomeService(
  val id: String,
  val title: String,
  val category: ServiceCategory,
  val shortDescription: String,
  val detailedDescription: String,
  val startingPrice: Int,
  val visitCharge: Int,
  val rating: Double,
  val reviewCount: Int,
  val estimatedDuration: String,
  val features: List<String>,
  val isPopular: Boolean = false,
)

data class SpecialOffer(
  val id: String,
  val badge: String,
  val title: String,
  val subtitle: String,
  val promoCode: String,
  val targetServiceId: String,
)

enum class RequestStatus(
  val label: String,
  val badgeBg: Color,
  val badgeFg: Color,
) {
  PENDING("Pending", StatusPendingBg, StatusPendingFg),
  ASSIGNED("Assigned", StatusAssignedBg, StatusAssignedFg),
  IN_PROGRESS("In Progress", StatusInProgressBg, StatusInProgressFg),
  COMPLETED("Completed", StatusCompletedBg, StatusCompletedFg),
  CANCELLED("Cancelled", StatusCancelledBg, StatusCancelledFg),
}

data class ServiceRequest(
  val id: String,
  val serviceId: String,
  val serviceName: String,
  val category: ServiceCategory,
  val problemDescription: String,
  val customerName: String,
  val phoneNumber: String,
  val address: String,
  val preferredDate: String,
  val preferredTime: String,
  val estimatedPrice: Int,
  val status: RequestStatus,
  val technicianName: String? = null,
  val technicianPhone: String? = null,
  val technicianRating: Double? = null,
  val createdAtLabel: String = "Just now",
)

enum class NotificationType {
  REQUEST_SUBMITTED,
  STATUS_UPDATED,
  TECHNICIAN_ASSIGNED,
  PROMO_OFFER,
}

data class AppNotification(
  val id: String,
  val title: String,
  val message: String,
  val timestamp: String,
  val type: NotificationType,
  val isRead: Boolean,
  val relatedRequestId: String? = null,
  val relatedServiceId: String? = null,
)

data class UserProfile(
  val name: String,
  val email: String,
  val phone: String,
  val address: String,
)
