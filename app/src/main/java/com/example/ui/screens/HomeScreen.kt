package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditLocationAlt
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.HomeService
import com.example.model.ServiceCategory
import com.example.model.SpecialOffer
import com.example.ui.FastServiceUiState
import com.example.ui.components.CategoryIconBadge
import com.example.ui.components.EmptyStateView
import com.example.ui.components.ServiceCard
import com.example.ui.theme.BrandDeepBlue
import com.example.ui.theme.BrandDeepBlueDark

@Composable
fun HomeScreen(
  uiState: FastServiceUiState,
  onSearchQueryChange: (String) -> Unit,
  onClearSearch: () -> Unit,
  onUpdateAddress: (String) -> Unit,
  onCategoryClick: (ServiceCategory?) -> Unit,
  onServiceClick: (String) -> Unit,
  onNotificationsClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var showAddressDialog by remember { mutableStateOf(false) }

  val firstName = uiState.profile.name.substringBefore(" ").ifBlank { "there" }
  val popularServices = uiState.services.filter { it.isPopular }
  val primaryCategories =
    listOf(
      ServiceCategory.PLUMBER,
      ServiceCategory.ELECTRICIAN,
      ServiceCategory.AC_REPAIR,
      ServiceCategory.CARPENTER,
      ServiceCategory.PAINTER,
      ServiceCategory.APPLIANCE_REPAIR,
      ServiceCategory.CLEANING,
    )

  if (showAddressDialog) {
    var draftAddress by remember(uiState.profile.address) { mutableStateOf(uiState.profile.address) }
    AlertDialog(
      onDismissRequest = { showAddressDialog = false },
      title = { Text("Service Location") },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text(
            text = "Update your default doorstep address for faster bookings.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          OutlinedTextField(
            value = draftAddress,
            onValueChange = { draftAddress = it },
            label = { Text("Address") },
            maxLines = 3,
            modifier = Modifier.fillMaxWidth().testTag("home_address_dialog_input"),
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            if (draftAddress.isNotBlank()) {
              onUpdateAddress(draftAddress.trim())
            }
            showAddressDialog = false
          },
          modifier = Modifier.testTag("home_address_save_button"),
        ) {
          Text("Save")
        }
      },
      dismissButton = {
        TextButton(onClick = { showAddressDialog = false }) { Text("Cancel") }
      },
    )
  }

  BoxWithConstraints(
    modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
  ) {
    val isWide = maxWidth >= 680.dp

    LazyColumn(
      modifier = Modifier.fillMaxSize().testTag("home_screen"),
      contentPadding = PaddingValues(bottom = 28.dp),
      verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
      // Top Deep Blue Greeting & Search Header
      item {
        Box(
          modifier =
            Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
              .background(
                Brush.verticalGradient(colors = listOf(BrandDeepBlueDark, BrandDeepBlue))
              )
              .padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
          Column(
            modifier = Modifier.widthIn(max = 920.dp).fillMaxWidth().align(Alignment.Center),
            verticalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = "Hello, $firstName",
                  style = MaterialTheme.typography.headlineMedium,
                  color = Color.White,
                )
                Text(
                  text = "What needs fixing today?",
                  style = MaterialTheme.typography.bodyMedium,
                  color = Color.White.copy(alpha = 0.8f),
                )
              }

              Surface(
                onClick = onNotificationsClick,
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.14f),
                modifier = Modifier.size(48.dp).testTag("home_notifications_button"),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  BadgedBox(
                    badge = {
                      if (uiState.unreadNotificationCount > 0) {
                        Badge(
                          containerColor = MaterialTheme.colorScheme.secondary,
                          contentColor = Color.White,
                        ) {
                          Text(uiState.unreadNotificationCount.toString())
                        }
                      }
                    }
                  ) {
                    Icon(
                      imageVector = Icons.Rounded.Notifications,
                      contentDescription = "Notifications",
                      tint = Color.White,
                    )
                  }
                }
              }
            }

            // Location / Address Display Pill
            Surface(
              onClick = { showAddressDialog = true },
              shape = MaterialTheme.shapes.small,
              color = Color.White.copy(alpha = 0.12f),
              modifier = Modifier.fillMaxWidth().testTag("home_location_chip"),
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.LocationOn,
                  contentDescription = "Location",
                  tint = MaterialTheme.colorScheme.secondary,
                  modifier = Modifier.size(18.dp),
                )
                Text(
                  text = uiState.profile.address,
                  style = MaterialTheme.typography.bodySmall,
                  color = Color.White,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                  modifier = Modifier.weight(1f),
                )
                Icon(
                  imageVector = Icons.Rounded.EditLocationAlt,
                  contentDescription = "Change address",
                  tint = Color.White.copy(alpha = 0.8f),
                  modifier = Modifier.size(16.dp),
                )
              }
            }

            // Search Bar
            OutlinedTextField(
              value = uiState.searchQuery,
              onValueChange = onSearchQueryChange,
              placeholder = {
                Text(
                  "Search plumber, AC repair, wiring...",
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Rounded.Search,
                  contentDescription = "Search services",
                  tint = MaterialTheme.colorScheme.primary,
                )
              },
              trailingIcon = {
                if (uiState.searchQuery.isNotEmpty()) {
                  IconButton(
                    onClick = onClearSearch,
                    modifier = Modifier.testTag("home_clear_search_button"),
                  ) {
                    Icon(
                      imageVector = Icons.Rounded.Close,
                      contentDescription = "Clear search",
                    )
                  }
                }
              },
              singleLine = true,
              shape = MaterialTheme.shapes.medium,
              colors =
                OutlinedTextFieldDefaults.colors(
                  focusedContainerColor = MaterialTheme.colorScheme.surface,
                  unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                  focusedBorderColor = MaterialTheme.colorScheme.secondary,
                  unfocusedBorderColor = Color.Transparent,
                ),
              modifier = Modifier.fillMaxWidth().testTag("home_search_input"),
            )
          }
        }
      }

      // If user typed a search query on Home, show live filtered results or Empty State
      if (uiState.searchQuery.isNotBlank()) {
        val matches =
          uiState.services.filter { service ->
            val q = uiState.searchQuery.trim()
            service.title.contains(q, ignoreCase = true) ||
              service.shortDescription.contains(q, ignoreCase = true) ||
              service.category.displayName.contains(q, ignoreCase = true)
          }

        item {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Search Results (${matches.size})",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onBackground,
            )
            TextButton(onClick = { onCategoryClick(null) }) { Text("Browse All") }
          }
        }

        if (matches.isEmpty()) {
          item {
            EmptyStateView(
              title = "No matching services",
              message =
                "We couldn't find any services matching \"${uiState.searchQuery.trim()}\". Try another keyword or browse all categories.",
              actionLabel = "Clear Search",
              onAction = onClearSearch,
              icon = Icons.Rounded.SearchOff,
              showIllustration = false,
              testTag = "home_no_search_results",
            )
          }
        } else {
          items(matches, key = { it.id }) { service ->
            ServiceCard(
              service = service,
              onClick = { onServiceClick(service.id) },
              modifier = Modifier.padding(horizontal = 20.dp),
            )
          }
        }
      } else {
        // Service Categories Section
        item {
          Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = "Service Categories",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
              )
              TextButton(
                onClick = { onCategoryClick(null) },
                modifier = Modifier.testTag("home_see_all_services"),
              ) {
                Text("See All")
              }
            }

            LazyRow(
              contentPadding = PaddingValues(horizontal = 20.dp),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              items(primaryCategories, key = { it.name }) { category ->
                CategoryTileCard(
                  category = category,
                  onClick = { onCategoryClick(category) },
                )
              }
            }
          }
        }

        // Special Offers Section
        item {
          Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
              text = "Special Offers",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onBackground,
              modifier = Modifier.padding(horizontal = 20.dp),
            )

            LazyRow(
              contentPadding = PaddingValues(horizontal = 20.dp),
              horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              items(uiState.specialOffers, key = { it.id }) { offer ->
                SpecialOfferBannerCard(
                  offer = offer,
                  onBookOffer = { onServiceClick(offer.targetServiceId) },
                )
              }
            }
          }
        }

        // Popular Services Section
        item {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "Popular Services",
              style = MaterialTheme.typography.titleLarge,
              color = MaterialTheme.colorScheme.onBackground,
            )
            TextButton(onClick = { onCategoryClick(null) }) { Text("View List") }
          }
        }

        if (isWide) {
          val chunked = popularServices.chunked(2)
          items(chunked) { rowPair ->
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
              horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              rowPair.forEach { service ->
                ServiceCard(
                  service = service,
                  onClick = { onServiceClick(service.id) },
                  modifier = Modifier.weight(1f),
                )
              }
              if (rowPair.size == 1) {
                Spacer(modifier = Modifier.weight(1f))
              }
            }
          }
        } else {
          items(popularServices, key = { it.id }) { service ->
            ServiceCard(
              service = service,
              onClick = { onServiceClick(service.id) },
              modifier = Modifier.padding(horizontal = 20.dp),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CategoryTileCard(
  category: ServiceCategory,
  onClick: () -> Unit,
) {
  Card(
    onClick = onClick,
    modifier = Modifier.width(104.dp).testTag("category_card_${category.name.lowercase()}"),
    shape = MaterialTheme.shapes.medium,
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp, horizontal = 8.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      CategoryIconBadge(category = category, size = 48.dp, iconSize = 24.dp)
      Text(
        text = category.displayName,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurface,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
private fun SpecialOfferBannerCard(
  offer: SpecialOffer,
  onBookOffer: () -> Unit,
) {
  Card(
    onClick = onBookOffer,
    modifier = Modifier.width(304.dp).height(158.dp).testTag("offer_card_${offer.id}"),
    shape = MaterialTheme.shapes.large,
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
  ) {
    Box(modifier = Modifier.fillMaxSize()) {
      Image(
        painter = painterResource(id = R.drawable.img_promo_banner),
        contentDescription = offer.title,
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop,
      )
      Box(
        modifier =
          Modifier
            .fillMaxSize()
            .background(
              Brush.horizontalGradient(
                colors =
                  listOf(
                    BrandDeepBlueDark.copy(alpha = 0.94f),
                    BrandDeepBlue.copy(alpha = 0.72f),
                  )
              )
            )
      )

      Column(
        modifier = Modifier.fillMaxSize().padding(18.dp),
        verticalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.secondary,
          ) {
            Text(
              text = offer.badge,
              style = MaterialTheme.typography.labelMedium,
              color = Color.White,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
          Text(
            text = "Code: ${offer.promoCode}",
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.86f),
          )
        }

        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
          Text(
            text = offer.title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = offer.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.82f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text = "Claim Offer",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.secondary,
          )
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(16.dp),
          )
        }
      }
    }
  }
}
