package com.healthconnectpro

import androidx.health.connect.client.HealthConnectClient
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext

class HealthConnectProModule(reactContext: ReactApplicationContext) :
  NativeHealthConnectProSpec(reactContext) {

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  override fun getAvailability(promise: Promise?) {
    try {
      val result = getSdkStatus()
      promise?.resolve(result)
    } catch (e: Exception) {
      promise?.reject("HEALTH_CONNECT_ERROR", e)
    }
  }


  companion object {
    const val NAME = NativeHealthConnectProSpec.NAME
  }



  private fun getSdkStatus(): String {
    val status = HealthConnectClient.getSdkStatus(reactApplicationContext)
    return when(status) {
      HealthConnectClient.SDK_AVAILABLE -> "available"
      HealthConnectClient.SDK_UNAVAILABLE -> "unavailable"
      HealthConnectClient.SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED -> "update_required"
      else -> "unavailable"
    }
  }
}
