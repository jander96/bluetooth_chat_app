package com.devj.softpos.data.chat
import android.bluetooth.BluetoothDevice
import com.devj.softpos.domain.chat.BluetoothDeviceDomain

fun BluetoothDevice.toBluetoothDeviceDomain() : BluetoothDeviceDomain {
    return BluetoothDeviceDomain(
        name = name,
        address = address
    )
}