package com.example.pikeyboardtest

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothProfile
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var texto: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        texto = TextView(this)

        texto.textSize = 18f

        texto.text = "Comprobando HID...\n\n"

        setContentView(texto)

        probarHID()
    }

    private fun probarHID() {

        val adapter = BluetoothAdapter.getDefaultAdapter()

        if (adapter == null) {

            texto.append("Bluetooth no disponible")
            return
        }

        try {

            adapter.getProfileProxy(
                this,

                object : BluetoothProfile.ServiceListener {

                    override fun onServiceConnected(
                        profile: Int,
                        proxy: BluetoothProfile
                    ) {

                        if (profile == BluetoothProfile.HID_DEVICE) {

                            texto.append(
                                "✅ HID_DEVICE SOPORTADO\n"
                            )
                        }
                    }

                    override fun onServiceDisconnected(
                        profile: Int
                    ) {
                    }
                },

                BluetoothProfile.HID_DEVICE
            )

            texto.append(
                "Solicitud HID enviada...\n"
            )

        } catch (e: Exception) {

            texto.append(
                "❌ Error:\n${e.message}"
            )
        }
    }
}