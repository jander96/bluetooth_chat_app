package com.devj.softpos.data.chat

import com.devj.softpos.domain.chat.BluetoothMessage

fun BluetoothMessage.toByteArray(): ByteArray {
    return "$senderName#$message".encodeToByteArray()
}

fun String.toBluetoothMessage(isFromLocalUser: Boolean): BluetoothMessage {
    val (senderName, message) = split("#")
    return BluetoothMessage(
        message = message,
        senderName = senderName,
        isFromLocalUser = isFromLocalUser
    )
}