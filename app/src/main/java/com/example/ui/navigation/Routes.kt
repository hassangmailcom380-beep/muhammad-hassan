package com.example.ui.navigation

import android.net.Uri
import com.example.model.ServiceCategory

object Routes {
  const val SPLASH = "splash"
  const val WELCOME = "welcome"
  const val LOGIN = "login"
  const val HOME = "home"
  const val SERVICE_LIST_PATTERN = "service_list?category={category}"
  const val SERVICE_DETAIL_PATTERN = "service_detail/{serviceId}"
  const val BOOK_SERVICE_PATTERN = "book_service/{serviceId}"
  const val REQUESTS = "requests"
  const val REQUEST_DETAIL_PATTERN = "request_detail/{requestId}"
  const val NOTIFICATIONS = "notifications"
  const val PROFILE = "profile"

  fun serviceList(category: ServiceCategory? = null): String {
    val cat = category?.name ?: "ALL"
    return "service_list?category=${Uri.encode(cat)}"
  }

  fun serviceDetail(serviceId: String): String = "service_detail/${Uri.encode(serviceId)}"

  fun bookService(serviceId: String): String = "book_service/${Uri.encode(serviceId)}"

  fun requestDetail(requestId: String): String = "request_detail/${Uri.encode(requestId)}"
}
