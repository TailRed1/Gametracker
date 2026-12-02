package com.example.tymkov.gametracker.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.tymkov.gametracker.background.scheduleDemoWork
import com.example.tymkov.gametracker.background.cancelDemoWork

@Composable
fun BackgroundWorkDemo(
    modifier: Modifier = Modifier
) {

    val context = LocalContext.current

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { _ -> }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        if (Build.VERSION.SDK_INT >= 33) {

            Button(
                onClick = {
                    val granted = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED

                    if (!granted) {
                        permissionLauncher.launch(
                            Manifest.permission.POST_NOTIFICATIONS
                        )
                    }
                }
            ) {
                Text("Дозволити сповіщення")
            }
        }

        Button(
            onClick = {
                scheduleDemoWork(context)
            }
        ) {
            Text("Запланувати завдання")
        }

        Button(
            onClick = {
                cancelDemoWork(context)
            }
        ) {
            Text("Скасувати завдання")
        }
    }
}