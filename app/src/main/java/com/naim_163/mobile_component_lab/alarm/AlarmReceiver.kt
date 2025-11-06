package com.naim_163.mobile_components_lab.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        showAlarmNotification(context, "Alarm Aktif", intent.getStringExtra("msg") ?: "Waktunya!")
    }
}