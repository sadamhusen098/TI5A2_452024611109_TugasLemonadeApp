/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lemonade.ui.theme.LemonadeTheme

/** Tahapan alur aplikasi Lemonade (state machine 4 langkah berurutan). */
enum class LemonadeState {
    PICK_LEMON,    // State 1: ketuk pohon untuk memetik lemon
    SQUEEZE_LEMON, // State 2: ketuk lemon berulang kali (2-4x acak) sampai habis
    DRINK,         // State 3: ketuk gelas es lemon untuk meminumnya
    RESTART        // State 4: ketuk gelas kosong untuk memulai lagi
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                LemonadeApp()
            }
        }
    }
}

/**
 * State Hoisting: seluruh state aplikasi diangkat ke fungsi ini,
 * memisahkan logika bisnis dari UI agar mudah diuji & dibaca.
 */
@Composable
fun LemonadeApp() {
    // State tahap saat ini — dimulai dari memetik lemon.
    var lemonadeState by remember { mutableStateOf(LemonadeState.PICK_LEMON.ordinal) }

    // Jumlah ketukan yang dibutuhkan untuk memeras lemon (diacak 2..4).
    var squeezeCount by remember { mutableStateOf(0) }

    // Menghitung jumlah ketukan yang sudah dilakukan di State 2.
    var squeezeDone by remember { mutableStateOf(0) }

    val state = LemonadeState.values()[lemonadeState]

    // Gambar & teks panduan mengikuti state aktif.
    val imageResource = when (state) {
        LemonadeState.PICK_LEMON -> R.drawable.lemon_tree
        LemonadeState.SQUEEZE_LEMON -> R.drawable.lemon_squeeze
        LemonadeState.DRINK -> R.drawable.lemon_drink
        LemonadeState.RESTART -> R.drawable.lemon_restart
    }

    val contentDescription = when (state) {
        LemonadeState.PICK_LEMON -> R.string.lemon_tree_content_description
        LemonadeState.SQUEEZE_LEMON -> R.string.lemon_squeeze_content_description
        LemonadeState.DRINK -> R.string.lemon_drink_content_description
        LemonadeState.RESTART -> R.string.lemon_empty_glass_content_description
    }

    val instructionText = when (state) {
        LemonadeState.PICK_LEMON -> R.string.lemon_select
        LemonadeState.SQUEEZE_LEMON -> R.string.lemon_squeeze
        LemonadeState.DRINK -> R.string.lemon_drink
        LemonadeState.RESTART -> R.string.lemon_empty_glass
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(instructionText),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Image(
            painter = painterResource(imageResource),
            contentDescription = stringResource(contentDescription),
            modifier = Modifier
                .size(200.dp)
                .clickable {
                    when (state) {
                        LemonadeState.PICK_LEMON -> {
                            // Petik lemon -> tentukan jumlah perasan acak (2..4).
                            squeezeCount = (2..4).random()
                            squeezeDone = 0
                            lemonadeState = LemonadeState.SQUEEZE_LEMON.ordinal
                        }
                        LemonadeState.SQUEEZE_LEMON -> {
                            // Peras lemon — setelah cukup ketukan, lanjut minum.
                            squeezeDone += 1
                            if (squeezeDone >= squeezeCount) {
                                lemonadeState = LemonadeState.DRINK.ordinal
                            }
                        }
                        LemonadeState.DRINK -> {
                            // Minum lemonade -> gelas kosong.
                            lemonadeState = LemonadeState.RESTART.ordinal
                        }
                        LemonadeState.RESTART -> {
                            // Mulai lagi dari pohon lemon.
                            lemonadeState = LemonadeState.PICK_LEMON.ordinal
                        }
                    }
                }
        )
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview
@Composable
fun LemonadePreview() {
    LemonadeTheme {
        LemonadeApp()
    }
}
