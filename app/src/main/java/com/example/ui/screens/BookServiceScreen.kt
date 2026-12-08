package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.model.HomeService
import com.example.model.UserProfile
import com.example.ui.components.CategoryIconBadge
import com.example.ui.components.EmptyStateView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BookServiceScreen(
  service: HomeService?,
  profile: UserProfile,
  onBack: () -> Unit,
  onSubmitBooking:
    (
      service: HomeService,
      problemDescription: String,
      customerName: String,
      phoneNumber: String,
      address: String,
      preferredDate: String,
      preferredTime: String,
    ) -> Unit,
) {
  if (service == null) {
    Scaffold(
      topBar = {
        TopAppBar(
          title = { Text("Book Service") },
          navigationIcon = {
            IconButton(onClick = onBack) {
              Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
          },
        )
      }
    ) { padding ->
      Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
        EmptyStateView(
          title = "No service selected",
          message = "Choose a home service first to continue booking.",
          actionLabel = "Go Back",
          onAction = onBack,
          testTag = "book_service_missing",
        )
      }
    }
    return
  }

  val defaultDate = remember {
    SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(System.currentTimeMillis() + 86_400_000L))
  }
  val timeSlots = listOf("09:00 AM", "11:30 AM", "02:00 PM", "04:30 PM", "06:30 PM")

  var problemDescription by rememberSaveable { mutableStateOf("") }
  var customerName by rememberSaveable { mutableStateOf(profile.name) }
  var phoneNumber by rememberSaveable { mutableStateOf(profile.phone) }
  var address by rememberSaveable { mutableStateOf(profile.address) }
  var preferredDate by rememberSaveable { mutableStateOf(defaultDate) }
  var preferredTime by rememberSaveable { mutableStateOf("11:30 AM") }

  var descriptionError by rememberSaveable { mutableStateOf<String?>(null) }
  var nameError by rememberSaveable { mutableStateOf<String?>(null) }
  var phoneError by rememberSaveable { mutableStateOf<String?>(null) }
  var addressError by rememberSaveable { mutableStateOf<String?>(null) }

  var showDatePicker by remember { mutableStateOf(false) }
  var showTimePicker by remember { mutableStateOf(false) }

  if (showDatePicker) {
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = System.currentTimeMillis() + 86_400_000L)
    DatePickerDialog(
      onDismissRequest = { showDatePicker = false },
      confirmButton = {
        TextButton(
          onClick = {
            datePickerState.selectedDateMillis?.let { millis ->
              preferredDate =
                SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(millis))
            }
            showDatePicker = false
          }
        ) {
          Text("Confirm")
        }
      },
      dismissButton = {
        TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
      },
    ) {
      DatePicker(state = datePickerState)
    }
  }

  if (showTimePicker) {
    val timeState = rememberTimePickerState(initialHour = 11, initialMinute = 30, is24Hour = false)
    AlertDialog(
      onDismissRequest = { showTimePicker = false },
      title = { Text("Select Preferred Time") },
      text = { TimePicker(state = timeState) },
      confirmButton = {
        TextButton(
          onClick = {
            val hour12 =
              when {
                timeState.hour == 0 -> 12
                timeState.hour > 12 -> timeState.hour - 12
                else -> timeState.hour
              }
            val amPm = if (timeState.hour < 12) "AM" else "PM"
            preferredTime = String.format(Locale.getDefault(), "%02d:%02d %s", hour12, timeState.minute, amPm)
            showTimePicker = false
          }
        ) {
          Text("Set Time")
        }
      },
      dismissButton = {
        TextButton(onClick = { showTimePicker = false }) { Text("Cancel") }
      },
    )
  }

  fun validateAndSubmit() {
    var valid = true
    if (problemDescription.trim().length < 6) {
      descriptionError = "Please describe the issue (at least 6 characters)."
      valid = false
    } else {
      descriptionError = null
    }
    if (customerName.trim().length < 2) {
      nameError = "Please enter your full name."
      valid = false
    } else {
      nameError = null
    }
    if (phoneNumber.trim().filter { it.isDigit() }.length < 7) {
      phoneError = "Please enter a valid contact phone number."
      valid = false
    } else {
      phoneError = null
    }
    if (address.trim().length < 6) {
      addressError = "Please enter your complete street/apartment address."
      valid = false
    } else {
      addressError = null
    }

    if (valid) {
      onSubmitBooking(
        service,
        problemDescription.trim(),
        customerName.trim(),
        phoneNumber.trim(),
        address.trim(),
        preferredDate,
        preferredTime,
      )
    }
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = { Text("Book Service") },
        navigationIcon = {
          IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("book_service_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = "Back",
            )
          }
        },
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
          ),
      )
    },
    containerColor = MaterialTheme.colorScheme.background,
  ) { innerPadding ->
    Column(
      modifier =
        Modifier
          .fillMaxSize()
          .padding(innerPadding)
          .verticalScroll(rememberScrollState())
          .padding(20.dp)
          .testTag("book_service_screen"),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Column(
        modifier = Modifier.widthIn(max = 640.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        // Selected Service Summary Card
        Card(
          shape = MaterialTheme.shapes.medium,
          colors =
            CardDefaults.cardColors(
              containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
            ),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            CategoryIconBadge(category = service.category, size = 48.dp, iconSize = 24.dp)
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = service.category.displayName,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
              )
              Text(
                text = service.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
            Text(
              text = "From $${service.startingPrice}",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.primary,
              fontWeight = FontWeight.Bold,
            )
          }
        }

        // Form Fields Card
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Text(
              text = "Issue & Contact Details",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )

            OutlinedTextField(
              value = problemDescription,
              onValueChange = {
                problemDescription = it
                descriptionError = null
              },
              label = { Text("Problem Description") },
              placeholder = { Text("Describe the issue (e.g., kitchen sink pipe dripping)...") },
              minLines = 3,
              maxLines = 5,
              isError = descriptionError != null,
              supportingText = descriptionError?.let { { Text(it) } },
              modifier = Modifier.fillMaxWidth().testTag("booking_problem_input"),
            )

            OutlinedTextField(
              value = customerName,
              onValueChange = {
                customerName = it
                nameError = null
              },
              label = { Text("Customer Name") },
              leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null) },
              singleLine = true,
              isError = nameError != null,
              supportingText = nameError?.let { { Text(it) } },
              modifier = Modifier.fillMaxWidth().testTag("booking_name_input"),
            )

            OutlinedTextField(
              value = phoneNumber,
              onValueChange = {
                phoneNumber = it
                phoneError = null
              },
              label = { Text("Phone Number") },
              leadingIcon = { Icon(Icons.Rounded.Phone, contentDescription = null) },
              singleLine = true,
              keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
              isError = phoneError != null,
              supportingText = phoneError?.let { { Text(it) } },
              modifier = Modifier.fillMaxWidth().testTag("booking_phone_input"),
            )

            OutlinedTextField(
              value = address,
              onValueChange = {
                address = it
                addressError = null
              },
              label = { Text("Service Address") },
              leadingIcon = { Icon(Icons.Rounded.LocationOn, contentDescription = null) },
              minLines = 2,
              maxLines = 3,
              isError = addressError != null,
              supportingText = addressError?.let { { Text(it) } },
              modifier = Modifier.fillMaxWidth().testTag("booking_address_input"),
            )
          }
        }

        // Date & Time Picker Card
        Card(
          shape = MaterialTheme.shapes.large,
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
        ) {
          Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Text(
              text = "Schedule Visit",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )

            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              OutlinedButton(
                onClick = { showDatePicker = true },
                modifier = Modifier.weight(1f).height(50.dp).testTag("booking_date_picker_button"),
                shape = MaterialTheme.shapes.small,
              ) {
                Icon(
                  imageVector = Icons.Rounded.CalendarToday,
                  contentDescription = "Select date",
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = preferredDate, maxLines = 1)
              }

              OutlinedButton(
                onClick = { showTimePicker = true },
                modifier = Modifier.weight(1f).height(50.dp).testTag("booking_time_picker_button"),
                shape = MaterialTheme.shapes.small,
              ) {
                Icon(
                  imageVector = Icons.Rounded.AccessTime,
                  contentDescription = "Select time",
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = preferredTime, maxLines = 1)
              }
            }

            Text(
              text = "Quick Time Slots",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            FlowRow(
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              timeSlots.forEach { slot ->
                FilterChip(
                  selected = preferredTime == slot,
                  onClick = { preferredTime = slot },
                  label = { Text(slot) },
                  colors =
                    FilterChipDefaults.filterChipColors(
                      selectedContainerColor = MaterialTheme.colorScheme.primary,
                      selectedLabelColor = Color.White,
                    ),
                )
              }
            }
          }
        }

        Button(
          onClick = { validateAndSubmit() },
          modifier = Modifier.fillMaxWidth().height(54.dp).testTag("submit_request_button"),
          shape = MaterialTheme.shapes.medium,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.secondary,
              contentColor = Color.White,
            ),
        ) {
          Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text("Submit Request", style = MaterialTheme.typography.titleMedium)
        }
      }
    }
  }
}
