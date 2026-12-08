package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.ServiceCategory
import com.example.ui.FastServiceViewModel
import com.example.ui.components.FastServiceBottomBar
import com.example.ui.components.FastServiceNavigationRail
import com.example.ui.navigation.Routes
import com.example.ui.screens.BookServiceScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MyRequestsScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.RequestDetailScreen
import com.example.ui.screens.ServiceDetailScreen
import com.example.ui.screens.ServiceListScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.FastServiceTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      FastServiceTheme {
        FastServiceApp()
      }
    }
  }
}

@Composable
fun FastServiceApp(viewModel: FastServiceViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = navBackStackEntry?.destination?.route
  val snackbarHostState = remember { SnackbarHostState() }
  val coroutineScope = rememberCoroutineScope()

  val mainTabRoutes =
    setOf(
      Routes.HOME,
      Routes.REQUESTS,
      Routes.NOTIFICATIONS,
      Routes.PROFILE,
    )
  val showPrimaryNavigation = currentRoute in mainTabRoutes

  fun navigateToMainTab(route: String) {
    navController.navigate(route) {
      popUpTo(Routes.HOME) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavigationRail = maxWidth >= 600.dp

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
      contentWindowInsets =
        if (showPrimaryNavigation) WindowInsets.statusBars else WindowInsets(0, 0, 0, 0),
      bottomBar = {
        if (showPrimaryNavigation && !useNavigationRail) {
          FastServiceBottomBar(
            currentRoute = currentRoute,
            activeRequestCount = uiState.activeRequestCount,
            unreadNotificationCount = uiState.unreadNotificationCount,
            onNavigate = ::navigateToMainTab,
          )
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (showPrimaryNavigation && useNavigationRail) {
          FastServiceNavigationRail(
            currentRoute = currentRoute,
            activeRequestCount = uiState.activeRequestCount,
            unreadNotificationCount = uiState.unreadNotificationCount,
            onNavigate = ::navigateToMainTab,
          )
        }

        NavHost(
          navController = navController,
          startDestination = Routes.SPLASH,
          modifier = Modifier.weight(1f).fillMaxSize(),
        ) {
          composable(Routes.SPLASH) {
            SplashScreen(
              isReady = uiState.isReady,
              isLoggedIn = uiState.isLoggedIn,
              onNavigateWelcome = {
                navController.navigate(Routes.WELCOME) {
                  popUpTo(Routes.SPLASH) { inclusive = true }
                }
              },
              onNavigateHome = {
                navController.navigate(Routes.HOME) {
                  popUpTo(Routes.SPLASH) { inclusive = true }
                }
              },
            )
          }

          composable(Routes.WELCOME) {
            WelcomeScreen(
              onGetStarted = { navController.navigate(Routes.LOGIN) }
            )
          }

          composable(Routes.LOGIN) {
            LoginScreen(
              defaultEmail = uiState.profile.email,
              onBack = { navController.popBackStack() },
              onLoginSuccess = { email ->
                viewModel.completeDemoLogin(email)
                navController.navigate(Routes.HOME) {
                  popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                }
              },
            )
          }

          composable(Routes.HOME) {
            HomeScreen(
              uiState = uiState,
              onSearchQueryChange = viewModel::updateSearchQuery,
              onClearSearch = { viewModel.updateSearchQuery("") },
              onUpdateAddress = { newAddress ->
                viewModel.updateProfile(
                  name = uiState.profile.name,
                  email = uiState.profile.email,
                  phone = uiState.profile.phone,
                  address = newAddress,
                )
                coroutineScope.launch {
                  snackbarHostState.showSnackbar("Service address updated")
                }
              },
              onCategoryClick = { category ->
                viewModel.selectCategory(category)
                navController.navigate(Routes.serviceList(category))
              },
              onServiceClick = { serviceId ->
                navController.navigate(Routes.serviceDetail(serviceId))
              },
              onNotificationsClick = { navigateToMainTab(Routes.NOTIFICATIONS) },
            )
          }

          composable(
            route = Routes.SERVICE_LIST_PATTERN,
            arguments =
              listOf(
                navArgument("category") {
                  type = NavType.StringType
                  defaultValue = "ALL"
                }
              ),
          ) { backStackEntry ->
            val categoryArg = backStackEntry.arguments?.getString("category")
            val initialCategory =
              ServiceCategory.entries.firstOrNull { it.name == categoryArg }
            if (categoryArg != null && categoryArg != "ALL" && uiState.selectedCategory == null) {
              initialCategory?.let { viewModel.selectCategory(it) }
            }
            ServiceListScreen(
              uiState = uiState,
              onBack = { navController.popBackStack() },
              onSelectCategory = viewModel::selectCategory,
              onSearchQueryChange = viewModel::updateSearchQuery,
              onClearFilters = viewModel::clearServiceFilters,
              onServiceClick = { serviceId ->
                navController.navigate(Routes.serviceDetail(serviceId))
              },
            )
          }

          composable(
            route = Routes.SERVICE_DETAIL_PATTERN,
            arguments = listOf(navArgument("serviceId") { type = NavType.StringType }),
          ) { backStackEntry ->
            val serviceId = backStackEntry.arguments?.getString("serviceId").orEmpty()
            val service = viewModel.getServiceById(serviceId)
            ServiceDetailScreen(
              service = service,
              onBack = { navController.popBackStack() },
              onBookNow = { id -> navController.navigate(Routes.bookService(id)) },
            )
          }

          composable(
            route = Routes.BOOK_SERVICE_PATTERN,
            arguments = listOf(navArgument("serviceId") { type = NavType.StringType }),
          ) { backStackEntry ->
            val serviceId = backStackEntry.arguments?.getString("serviceId").orEmpty()
            val service = viewModel.getServiceById(serviceId)
            BookServiceScreen(
              service = service,
              profile = uiState.profile,
              onBack = { navController.popBackStack() },
              onSubmitBooking = { srv, desc, name, phone, addr, date, time ->
                val created =
                  viewModel.submitBooking(
                    service = srv,
                    problemDescription = desc,
                    customerName = name,
                    phoneNumber = phone,
                    address = addr,
                    preferredDate = date,
                    preferredTime = time,
                  )
                navController.navigate(Routes.REQUESTS) {
                  popUpTo(Routes.HOME) { saveState = false }
                  launchSingleTop = true
                }
                coroutineScope.launch {
                  snackbarHostState.showSnackbar("Booking #${created.id} submitted!")
                }
              },
            )
          }

          composable(Routes.REQUESTS) {
            MyRequestsScreen(
              uiState = uiState,
              onSelectFilter = viewModel::selectRequestFilter,
              onRequestClick = { requestId ->
                navController.navigate(Routes.requestDetail(requestId))
              },
              onBrowseServices = {
                viewModel.clearServiceFilters()
                navController.navigate(Routes.serviceList(null))
              },
            )
          }

          composable(
            route = Routes.REQUEST_DETAIL_PATTERN,
            arguments = listOf(navArgument("requestId") { type = NavType.StringType }),
          ) { backStackEntry ->
            val requestId = backStackEntry.arguments?.getString("requestId").orEmpty()
            val request = viewModel.getRequestById(requestId)
            RequestDetailScreen(
              request = request,
              onBack = { navController.popBackStack() },
              onCancelRequest = { id ->
                viewModel.cancelRequest(id)
                coroutineScope.launch {
                  snackbarHostState.showSnackbar("Request #$id cancelled")
                }
              },
            )
          }

          composable(Routes.NOTIFICATIONS) {
            NotificationsScreen(
              uiState = uiState,
              onNotificationClick = { notif ->
                viewModel.markNotificationRead(notif.id)
                when {
                  notif.relatedRequestId != null ->
                    navController.navigate(Routes.requestDetail(notif.relatedRequestId))
                  notif.relatedServiceId != null ->
                    navController.navigate(Routes.serviceDetail(notif.relatedServiceId))
                }
              },
              onMarkAllRead = viewModel::markAllNotificationsRead,
              onClearAll = viewModel::clearAllNotifications,
              onExploreServices = {
                viewModel.clearServiceFilters()
                navController.navigate(Routes.serviceList(null))
              },
            )
          }

          composable(Routes.PROFILE) {
            ProfileScreen(
              uiState = uiState,
              onSaveProfile = { name, email, phone, address ->
                viewModel.updateProfile(name, email, phone, address)
                coroutineScope.launch {
                  snackbarHostState.showSnackbar("Profile saved")
                }
              },
              onRestoreDemoData = {
                viewModel.restoreDemoRequests()
                coroutineScope.launch {
                  snackbarHostState.showSnackbar("Sample bookings & alerts restored")
                }
              },
              onLogout = {
                viewModel.logout()
                navController.navigate(Routes.WELCOME) {
                  popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                }
              },
            )
          }
        }
      }
    }
  }
}
