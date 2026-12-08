package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.BrandDeepBlue
import com.example.ui.theme.BrandDeepBlueDark
import com.example.ui.theme.BrandOrange
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
  isReady: Boolean,
  isLoggedIn: Boolean,
  onNavigateWelcome: () -> Unit,
  onNavigateHome: () -> Unit,
) {
  val infiniteTransition = rememberInfiniteTransition(label = "splash_pulse")
  val pulseScale by
    infiniteTransition.animateFloat(
      initialValue = 0.96f,
      targetValue = 1.05f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(900, easing = FastOutSlowInEasing),
          repeatMode = RepeatMode.Reverse,
        ),
      label = "logo_scale",
    )

  LaunchedEffect(isReady, isLoggedIn) {
    if (isReady) {
      delay(1300)
      if (isLoggedIn) onNavigateHome() else onNavigateWelcome()
    }
  }

  Box(
    modifier =
      Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(BrandDeepBlueDark, BrandDeepBlue)
          )
        )
        .safeDrawingPadding()
        .testTag("splash_screen"),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(20.dp),
      modifier = Modifier.padding(32.dp),
    ) {
      Surface(
        modifier = Modifier.size(108.dp).scale(pulseScale),
        shape = RoundedCornerShape(28.dp),
        color = Color.White.copy(alpha = 0.12f),
        border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.24f)),
      ) {
        Box(contentAlignment = Alignment.Center) {
          Image(
            painter = painterResource(id = R.drawable.ic_fast_service_mark),
            contentDescription = stringResource(R.string.app_name),
            modifier = Modifier.size(84.dp).clip(RoundedCornerShape(20.dp)),
            contentScale = ContentScale.Crop,
          )
        }
      }

      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text(
          text = "FAST SERVICE",
          style = MaterialTheme.typography.headlineLarge,
          color = Color.White,
          fontWeight = FontWeight.Bold,
        )
        Text(
          text = "Trusted Home Pros in Minutes",
          style = MaterialTheme.typography.bodyMedium,
          color = Color.White.copy(alpha = 0.78f),
        )
      }

      Spacer(modifier = Modifier.height(12.dp))

      CircularProgressIndicator(
        modifier = Modifier.size(28.dp),
        color = BrandOrange,
        trackColor = Color.White.copy(alpha = 0.2f),
        strokeWidth = 3.dp,
      )
    }
  }
}

@Composable
fun WelcomeScreen(onGetStarted: () -> Unit) {
  Column(
    modifier =
      Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .safeDrawingPadding()
        .verticalScroll(rememberScrollState())
        .padding(24.dp)
        .testTag("welcome_screen"),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier.widthIn(max = 520.dp).fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Box(
            modifier =
              Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Rounded.Bolt,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
              modifier = Modifier.size(24.dp),
            )
          }
          Text(
            text = "Fast Service",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
          )
        }

        Surface(
          shape = RoundedCornerShape(50),
          color = MaterialTheme.colorScheme.secondaryContainer,
        ) {
          Text(
            text = "24/7 Booking",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
          )
        }
      }

      Spacer(modifier = Modifier.height(24.dp))

      Image(
        painter = painterResource(id = R.drawable.img_welcome_hero),
        contentDescription = "Fast Service home technician illustration",
        modifier =
          Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clip(RoundedCornerShape(24.dp)),
        contentScale = ContentScale.Crop,
      )

      Spacer(modifier = Modifier.height(28.dp))

      Text(
        text = stringResource(R.string.welcome_headline),
        style = MaterialTheme.typography.headlineLarge,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center,
      )

      Spacer(modifier = Modifier.height(12.dp))

      Text(
        text = stringResource(R.string.welcome_subtitle),
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
      )

      Spacer(modifier = Modifier.height(24.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        WelcomeFeaturePill(
          icon = Icons.Rounded.VerifiedUser,
          label = "Verified Pros",
          modifier = Modifier.weight(1f),
        )
        WelcomeFeaturePill(
          icon = Icons.Rounded.Bolt,
          label = "60-Min Arrival",
          modifier = Modifier.weight(1f),
        )
        WelcomeFeaturePill(
          icon = Icons.Rounded.Shield,
          label = "30-Day Warranty",
          modifier = Modifier.weight(1f),
        )
      }

      Spacer(modifier = Modifier.height(32.dp))

      Button(
        onClick = onGetStarted,
        modifier = Modifier.fillMaxWidth().height(54.dp).testTag("welcome_get_started_button"),
        shape = MaterialTheme.shapes.medium,
        colors =
          ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = Color.White,
          ),
      ) {
        Text(
          text = stringResource(R.string.get_started),
          style = MaterialTheme.typography.titleMedium,
        )
        Spacer(modifier = Modifier.width(8.dp))
        Icon(
          imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
          contentDescription = null,
          modifier = Modifier.size(20.dp),
        )
      }
    }
  }
}

@Composable
private fun WelcomeFeaturePill(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  label: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = MaterialTheme.shapes.medium,
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
  ) {
    Column(
      modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(22.dp),
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.Center,
        maxLines = 1,
      )
    }
  }
}

@Composable
fun LoginScreen(
  defaultEmail: String,
  onBack: () -> Unit,
  onLoginSuccess: (String) -> Unit,
) {
  var email by rememberSaveable { mutableStateOf(defaultEmail) }
  var emailError by rememberSaveable { mutableStateOf<String?>(null) }
  var isOtpStep by rememberSaveable { mutableStateOf(false) }
  var otpCode by rememberSaveable { mutableStateOf("") }
  var otpError by rememberSaveable { mutableStateOf<String?>(null) }
  var resendTimer by remember { mutableIntStateOf(30) }

  LaunchedEffect(isOtpStep, resendTimer) {
    if (isOtpStep && resendTimer > 0) {
      delay(1000)
      resendTimer -= 1
    }
  }

  fun submitEmail() {
    val trimmed = email.trim()
    if (trimmed.isEmpty() || !trimmed.contains("@") || !trimmed.contains(".")) {
      emailError = "Please enter a valid email address."
    } else {
      emailError = null
      otpCode = ""
      otpError = null
      resendTimer = 30
      isOtpStep = true
    }
  }

  fun verifyOtp() {
    val cleaned = otpCode.trim()
    if (cleaned.length < 4) {
      otpError = "Enter the 4-digit demo verification code (e.g., 1234)."
    } else {
      otpError = null
      onLoginSuccess(email.trim())
    }
  }

  Box(
    modifier =
      Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .safeDrawingPadding()
        .verticalScroll(rememberScrollState())
        .padding(24.dp)
        .testTag("login_screen"),
    contentAlignment = Alignment.TopCenter,
  ) {
    Column(modifier = Modifier.widthIn(max = 480.dp).fillMaxWidth()) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(
          onClick = {
            if (isOtpStep) isOtpStep = false else onBack()
          },
          modifier = Modifier.testTag("login_back_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            contentDescription = "Back",
          )
        }
        Text(
          text = "Fast Service",
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.primary,
          fontWeight = FontWeight.Bold,
        )
      }

      Spacer(modifier = Modifier.height(20.dp))

      AnimatedContent(targetState = isOtpStep, label = "auth_step") { otpStep ->
        if (!otpStep) {
          Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Text(
                text = "Welcome back",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
              )
              Text(
                text = "Sign in or create an account with your email to book trusted home services.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }

            Card(
              shape = MaterialTheme.shapes.large,
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
            ) {
              Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
              ) {
                OutlinedTextField(
                  value = email,
                  onValueChange = {
                    email = it
                    emailError = null
                  },
                  label = { Text("Email Address") },
                  placeholder = { Text("name@example.com") },
                  leadingIcon = {
                    Icon(imageVector = Icons.Rounded.Email, contentDescription = null)
                  },
                  isError = emailError != null,
                  supportingText = emailError?.let { { Text(it) } },
                  singleLine = true,
                  keyboardOptions =
                    KeyboardOptions(
                      keyboardType = KeyboardType.Email,
                      imeAction = ImeAction.Done,
                    ),
                  keyboardActions = KeyboardActions(onDone = { submitEmail() }),
                  modifier = Modifier.fillMaxWidth().testTag("login_email_input"),
                )

                Button(
                  onClick = { submitEmail() },
                  modifier =
                    Modifier.fillMaxWidth().height(52.dp).testTag("send_otp_button"),
                  shape = MaterialTheme.shapes.medium,
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = MaterialTheme.colorScheme.primary,
                      contentColor = Color.White,
                    ),
                ) {
                  Text("Send OTP", style = MaterialTheme.typography.titleMedium)
                }

                Surface(
                  shape = MaterialTheme.shapes.small,
                  color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                  ) {
                    Icon(
                      imageVector = Icons.Rounded.CheckCircle,
                      contentDescription = null,
                      tint = MaterialTheme.colorScheme.primary,
                      modifier = Modifier.size(18.dp),
                    )
                    Text(
                      text = "Demo mode: Any valid email works, no password required.",
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                  }
                }
              }
            }
          }
        } else {
          Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
              Text(
                text = "Verify your email",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
              )
              Text(
                text = "We sent a 4-digit demo code to $email",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }

            Card(
              shape = MaterialTheme.shapes.large,
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
            ) {
              Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
              ) {
                Surface(
                  shape = MaterialTheme.shapes.small,
                  color = MaterialTheme.colorScheme.secondaryContainer,
                ) {
                  Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                  ) {
                    Text(
                      text = "Demo OTP Code: 1234",
                      style = MaterialTheme.typography.labelLarge,
                      color = MaterialTheme.colorScheme.onSecondaryContainer,
                    )
                    TextButton(
                      onClick = {
                        otpCode = "1234"
                        otpError = null
                      },
                      modifier = Modifier.testTag("autofill_otp_button"),
                    ) {
                      Text("Auto-fill")
                    }
                  }
                }

                OutlinedTextField(
                  value = otpCode,
                  onValueChange = { input ->
                    if (input.length <= 4 && input.all { it.isDigit() }) {
                      otpCode = input
                      otpError = null
                    }
                  },
                  label = { Text("4-Digit OTP Code") },
                  placeholder = { Text("1234") },
                  leadingIcon = {
                    Icon(imageVector = Icons.Rounded.Lock, contentDescription = null)
                  },
                  isError = otpError != null,
                  supportingText = otpError?.let { { Text(it) } },
                  singleLine = true,
                  keyboardOptions =
                    KeyboardOptions(
                      keyboardType = KeyboardType.Number,
                      imeAction = ImeAction.Done,
                    ),
                  keyboardActions = KeyboardActions(onDone = { verifyOtp() }),
                  modifier = Modifier.fillMaxWidth().testTag("otp_code_input"),
                )

                Button(
                  onClick = { verifyOtp() },
                  modifier =
                    Modifier.fillMaxWidth().height(52.dp).testTag("verify_otp_button"),
                  shape = MaterialTheme.shapes.medium,
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = MaterialTheme.colorScheme.secondary,
                      contentColor = Color.White,
                    ),
                ) {
                  Text("Verify & Continue", style = MaterialTheme.typography.titleMedium)
                }

                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  TextButton(
                    onClick = { isOtpStep = false },
                    modifier = Modifier.testTag("change_email_button"),
                  ) {
                    Text("Change Email")
                  }
                  OutlinedButton(
                    onClick = { resendTimer = 30 },
                    enabled = resendTimer == 0,
                    modifier = Modifier.testTag("resend_otp_button"),
                  ) {
                    Text(
                      if (resendTimer > 0) "Resend in ${resendTimer}s" else "Resend OTP"
                    )
                  }
                }
              }
            }
          }
        }
      }
    }
  }
}
