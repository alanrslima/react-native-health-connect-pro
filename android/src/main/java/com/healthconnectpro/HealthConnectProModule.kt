package com.healthconnectpro

import com.facebook.react.bridge.ReactApplicationContext

class HealthConnectProModule(reactContext: ReactApplicationContext) :
  NativeHealthConnectProSpec(reactContext) {

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  companion object {
    const val NAME = NativeHealthConnectProSpec.NAME
  }
}
