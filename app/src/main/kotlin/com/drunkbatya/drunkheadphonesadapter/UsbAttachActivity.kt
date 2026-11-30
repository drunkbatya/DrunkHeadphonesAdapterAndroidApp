package com.drunkbatya.drunkheadphonesadapter

import android.app.Activity
import android.os.Bundle

class UsbAttachActivity : Activity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    finishAndRemoveTask()
  }
}
