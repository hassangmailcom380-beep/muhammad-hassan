package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Engineering
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.NotificationsOff
import androidx.compose.material.icons.rounded.Update
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AppNotification
import com.example.model.NotificationType
import com.example.ui.FastServiceUiState
import com.example.ui.components.EmptyStateView

@Composable
fun NotificationsScreen(
  uiState: FastServiceUiState,
  onNotificationClick: (AppNotification) -> Unit,
  onMarkAllRead: () -> Unit,
  onClearAll: () -> Unit,
  onExploreServices: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier =
      modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .testTag("notifications_screen")
  ) {
    Surface(color = MaterialTheme.colorScheme.surface, tonalElevation = 1.dp) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column {
          Text(
            text = "Notifications",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text =
              if (uiState.unreadNotificationCount > 0)
                "${uiState.unreadNotificationCount} unread alerts"
              else "All caught up",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }

        if (uiState.notifications.isNotEmpty()) {
          Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            if (uiState.unreadNotificationCount > 0) {
              TextButton(
                onClick = onMarkAllRead,
                modifier = Modifier.testTag("mark_all_read_button"),
              ) {
                Text("Mark all read")
              }
            }
            TextButton(
              onClick = onClearAll,
              modifier = Modifier.testTag("clear_notifications_button"),
            ) {
              Text("Clear")
            }
          }
        }
      }
    }

    if (uiState.notifications.isEmpty()) {
      Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        EmptyStateView(
          title = "No notifications yet",
          message = "Booking confirmations, technician assignments, and service updates will appear here.",
          actionLabel = "Explore Services",
          onAction = onExploreServices,
          icon = Icons.Rounded.NotificationsOff,
          showIllustration = false,
          testTag = "notifications_empty_state",
        )
      }
    } else {
      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        items(uiState.notifications, key = { it.id }) { notification ->
          NotificationItemCard(
            notification = notification,
            onClick = { onNotificationClick(notification) },
            modifier = Modifier.widthIn(max = 720.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun NotificationItemCard(
  notification: AppNotification,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val icon =
    when (notification.type) {
      NotificationType.REQUEST_SUBMITTED -> Icons.Rounded.CheckCircle
      NotificationType.STATUS_UPDATED -> Icons.Rounded.Update
      NotificationType.TECHNICIAN_ASSIGNED -> Icons.Rounded.Engineering
      NotificationType.PROMO_OFFER -> Icons.Rounded.LocalOffer
    }

  val iconBg =
    if (notification.isRead) MaterialTheme.colorScheme.surfaceVariant
    else MaterialTheme.colorScheme.primaryContainer

  val iconTint =
    if (notification.isRead) MaterialTheme.colorScheme.onSurfaceVariant
    else MaterialTheme.colorScheme.primary

  val cardBg =
    if (notification.isRead) MaterialTheme.colorScheme.surface
    else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.28f)

  Card(
    onClick = onClick,
    modifier = modifier.fillMaxWidth().testTag("notification_card_${notification.id}"),
    shape = MaterialTheme.shapes.medium,
    colors = CardDefaults.cardColors(containerColor = cardBg),
    border =
      BorderStroke(
        width = 1.dp,
        color =
          if (notification.isRead) MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
          else MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
      ),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(16.dp),
      verticalAlignment = Alignment.Top,
      horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Box(
        modifier =
          Modifier
            .size(44.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(iconBg),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = notification.title,
          tint = iconTint,
          modifier = Modifier.size(22.dp),
        )
      }

      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = notification.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = if (notification.isRead) FontWeight.Medium else FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
          )
          if (!notification.isRead) {
            Box(
              modifier =
                Modifier
                  .size(9.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.secondary)
            )
          }
        }

        Text(
          text = notification.message,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        Text(
          text = notification.timestamp,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.primary,
        )
      }
    }
  }
}
