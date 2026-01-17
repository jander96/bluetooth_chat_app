package com.devj.softpos.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devj.softpos.domain.chat.BluetoothDevice

@Composable
fun DeviceScreen(
    state: BluetoothUiState,
    onStartScan: () -> Unit,
    onStopScan: () -> Unit,
    onStartServer: () -> Unit,
    onDeviceClick: (BluetoothDevice) -> Unit,
) {

    Column(modifier = Modifier.fillMaxSize()) {
        BluetoothDeviceList(
            scannedDevices = state.scannedDevices,
            pairedDevices = state.pairedDevices,
            modifier = Modifier.fillMaxWidth().weight(1f)
            ){ device ->
            onDeviceClick(device)

        }


        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {

            Button(onClick = onStartScan) {
                Text("Start scan")
            }
            Button(onClick = onStopScan) {
                Text("Stop scan")
            }
            Button(onClick = onStartServer) {
                Text("Start server")
            }

        }

    }

}

@Composable
fun BluetoothDeviceList(
    scannedDevices: List<BluetoothDevice>,
    pairedDevices: List<BluetoothDevice>,
    modifier: Modifier = Modifier,
    onClick: (BluetoothDevice) -> Unit
) {

    LazyColumn(modifier = modifier) {
        item {
            Text(
                text = "Scanned Devices",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                modifier = Modifier.padding(16.dp)
            )
        }

        items(scannedDevices) {
            Text(
                text = it.name ?: "(No name)", modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onClick(it)
                    }
                    .padding(16.dp))
        }

        item {
            Text(
                text = "Paired Devices",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                modifier = Modifier.padding(16.dp)
            )
        }

        items(pairedDevices) {
            Text(
                text = it.name ?: "(No name)", modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onClick(it)
                    }
                    .padding(16.dp))
        }


    }

}

