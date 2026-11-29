package com.insistor.wallet.android.notification

import android.content.Context
import androidx.core.app.NotificationCompat

class InsistorNotification(
    context: Context,
    val insistorChannel: InsistorNotificationChannel
) : NotificationCompat.Builder(context, insistorChannel.channelId)
