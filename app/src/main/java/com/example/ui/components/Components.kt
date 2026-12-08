package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.HomeService
import com.example.model.RequestStatus
import com.example.model.ServiceCategory
import com.example.ui.navigation.Routes

data class BottomNavDestination(
  val route: String,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

val mainBottomDestinations =
  listOf(
    BottomNavDestination(
      route = Routes.HOME,
      labelRes = R.string.nav_home,
      selectedIcon = Icons.Filled.Home,
      unselectedIcon = Icons.Outlined.Home,
      testTag = "nav_home_tab",
    ),
    BottomNavDestination(
      route = Routes.REQUESTS,
      labelRes = R.string.nav_requests,
      selectedIcon = Icons.Filled.ReceiptLong,
      unselectedIcon = Icons.Outlined.ReceiptLong,
      testTag = "nav_requests_tab",
    ),
    BottomNavDestination(
      route = Routes.NOTIFICATIONS,
      labelRes = R.string.nav_notifications,
      selectedIcon = Icons.Filled.Notifications,
      unselectedIcon = Icons.Outlined.Notifications,
      testTag = "nav_notifications_tab",
    ),
    BottomNavDestination(
      route = Routes.PROFILE,
      labelRes = R.string.nav_profile,
      selectedIcon = Icons.Filled.Person,
      unselectedIcon = Icons.Outlined.Person,
      testTag = "nav_profile_tab",
    ),
  )

@Composable
fun FastServiceBottomBar(
  currentRoute: String?,
  activeRequestCount: Int,
  unreadNotificationCount: Int,
  onNavigate: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  NavigationBar(
    modifier = modifier,
    containerColor = MaterialTheme.colorScheme.surface,
    tonalElevation = 4.dp,
    windowInsets = WindowInsets.navigationBars,
  ) {
    mainBottomDestinations.forEach { dest ->
      val selected = currentRoute == dest.route
      val badgeCount =
        when (dest.route) {
          Routes.REQUESTS -> activeRequestCount
          Routes.NOTIFICATIONS -> unreadNotificationCount
          else -> 0
        }
      NavigationBarItem(
        selected = selected,
        onClick = { onNavigate(dest.route) },
        modifier = Modifier.testTag(dest.testTag),
        icon = {
          BadgedBox(
            badge = {
              if (badgeCount > 0) {
                Badge(
                  containerColor = MaterialTheme.colorScheme.secondary,
                  contentColor = MaterialTheme.colorScheme.onSecondary,
                ) {
                  Text(if (badgeCount > 9) "9+" else badgeCount.toString())
                }
              }
            }
          ) {
            Icon(
              imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
              contentDescription = stringResource(dest.labelRes),
            )
          }
        },
        label = {
          Text(
            text = stringResource(dest.labelRes),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            maxLines = 1,
          )
        },
        colors =
          NavigationBarItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.primary,
            selectedTextColor = MaterialTheme.colorScheme.primary,
            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
          ),
      )
    }
  }
}

@Composable
fun FastServiceNavigationRail(
  currentRoute: String?,
  activeRequestCount: Int,
  unreadNotificationCount: Int,
  onNavigate: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  NavigationRail(
    modifier = modifier,
    containerColor = MaterialTheme.colorScheme.surface,
    header = {
      Box(
        modifier =
          Modifier
            .padding(vertical = 16.dp)
            .size(44.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.primary),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Rounded.Bolt,
          contentDescription = "Fast Service logo",
          tint = MaterialTheme.colorScheme.secondary,
          modifier = Modifier.size(26.dp),
        )
      }
    },
  ) {
    mainBottomDestinations.forEach { dest ->
      val selected = currentRoute == dest.route
      val badgeCount =
        when (dest.route) {
          Routes.REQUESTS -> activeRequestCount
          Routes.NOTIFICATIONS -> unreadNotificationCount
          else -> 0
        }
      NavigationRailItem(
        selected = selected,
        onClick = { onNavigate(dest.route) },
        modifier = Modifier.testTag(dest.testTag),
        icon = {
          BadgedBox(
            badge = {
              if (badgeCount > 0) {
                Badge(
                  containerColor = MaterialTheme.colorScheme.secondary,
                  contentColor = MaterialTheme.colorScheme.onSecondary,
                ) {
                  Text(if (badgeCount > 9) "9+" else badgeCount.toString())
                }
              }
            }
          ) {
            Icon(
              imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
              contentDescription = stringResource(dest.labelRes),
            )
          }
        },
        label = {
          Text(
            text = stringResource(dest.labelRes),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
          )
        },
        colors =
          NavigationRailItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.primary,
            selectedTextColor = MaterialTheme.colorScheme.primary,
            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
          ),
      )
    }
  }
}

@Composable
fun CategoryIconBadge(
  category: ServiceCategory,
  size: Dp = 48.dp,
  iconSize: Dp = 24.dp,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier =
      modifier
        .size(size)
        .clip(RoundedCornerShape(14.dp))
        .background(category.tintBg),
    contentAlignment = Alignment.Center,
  ) {
    Icon(
      imageVector = category.icon,
      contentDescription = category.displayName,
      tint = category.tintFg,
      modifier = Modifier.size(iconSize),
    )
  }
}

@Composable
fun StatusBadge(
  status: RequestStatus,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(50),
    color = status.badgeBg,
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
      Box(
        modifier =
          Modifier
            .size(7.dp)
            .clip(CircleShape)
            .background(status.badgeFg)
      )
      Text(
        text = status.label,
        style = MaterialTheme.typography.labelMedium,
        color = status.badgeFg,
        maxLines = 1,
      )
    }
  }
}

@Composable
fun ServiceCard(
  service: HomeService,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Card(
    onClick = onClick,
    modifier = modifier.fillMaxWidth().testTag("service_card_${service.id}"),
    shape = MaterialTheme.shapes.medium,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        CategoryIconBadge(category = service.category, size = 52.dp, iconSize = 26.dp)
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
            ) {
              Text(
                text = service.category.displayName,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
              )
            }
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(3.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = "Rating",
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(16.dp),
              )
              Text(
                text = "${service.rating} (${service.reviewCount})",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
          Text(
            text = service.title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = service.shortDescription,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Column {
            Text(
              text = "Starts from",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
              text = "$${service.startingPrice}",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.Bold,
            )
          }
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.Rounded.Schedule,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(15.dp),
            )
            Text(
              text = service.estimatedDuration,
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }

        Button(
          onClick = onClick,
          modifier = Modifier.height(40.dp).testTag("view_details_${service.id}"),
          shape = MaterialTheme.shapes.small,
          contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = Color.White,
            ),
        ) {
          Text(text = "View Details", style = MaterialTheme.typography.labelMedium)
        }
      }
    }
  }
}

@Composable
fun EmptyStateView(
  title: String,
  message: String,
  actionLabel: String,
  onAction: () -> Unit,
  icon: ImageVector? = null,
  showIllustration: Boolean = true,
  testTag: String = "empty_state_view",
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier.fillMaxWidth().padding(28.dp).testTag(testTag),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
  ) {
    if (showIllustration) {
      Image(
        painter = painterResource(id = R.drawable.img_empty_state),
        contentDescription = title,
        modifier = Modifier.size(164.dp).clip(RoundedCornerShape(24.dp)),
        contentScale = ContentScale.Crop,
      )
    } else if (icon != null) {
      Box(
        modifier =
          Modifier
            .size(84.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = title,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(40.dp),
        )
      }
    }

    Spacer(modifier = Modifier.height(20.dp))

    Text(
      text = title,
      style = MaterialTheme.typography.headlineSmall,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
    )

    Spacer(modifier = Modifier.height(8.dp))

    Text(
      text = message,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      textAlign = TextAlign.Center,
      modifier = Modifier.widthIn(max = 320.dp),
    )

    Spacer(modifier = Modifier.height(22.dp))

    Button(
      onClick = onAction,
      modifier = Modifier.height(48.dp).testTag("${testTag}_button"),
      shape = MaterialTheme.shapes.small,
      colors =
        ButtonDefaults.buttonColors(
          containerColor = MaterialTheme.colorScheme.secondary,
          contentColor = Color.White,
        ),
      contentPadding = PaddingValues(horizontal = 24.dp),
    ) {
      Text(text = actionLabel, style = MaterialTheme.typography.labelLarge)
    }
  }
}
