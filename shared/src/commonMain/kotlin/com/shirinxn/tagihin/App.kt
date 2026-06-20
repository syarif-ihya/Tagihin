package com.shirinxn.tagihin

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.shirinxn.tagihin.model.Contact
import com.shirinxn.tagihin.model.Debt
import com.shirinxn.tagihin.model.DummyData
import com.shirinxn.tagihin.ui.TagihinTheme
import com.shirinxn.tagihin.ui.screens.AddDebtScreen
import com.shirinxn.tagihin.ui.screens.ContactPickerScreen
import com.shirinxn.tagihin.ui.screens.DashboardScreen
import com.shirinxn.tagihin.ui.screens.DebtDetailScreen

// ---- Sealed class untuk navigasi tanpa dependency tambahan ----
private sealed class TagihinScreen {
    data object Dashboard : TagihinScreen()
    data object PilihKontak : TagihinScreen()
    data class TambahUtang(val contact: Contact) : TagihinScreen()
    data class DetailUtang(val debt: Debt) : TagihinScreen()
}

@Composable
@Preview
fun App() {
    // isDarkTheme = null artinya ikut setting sistem (default).
    // Set manual ke true/false kalau mau toggle dark/light dari dalam app
    // (misal lewat tombol di layar Profil/Settings).
    var isDarkTheme by remember { mutableStateOf<Boolean?>(null) }

    TagihinTheme(darkTheme = isDarkTheme ?: androidx.compose.foundation.isSystemInDarkTheme()) {
        var currentScreen by remember { mutableStateOf<TagihinScreen>(TagihinScreen.Dashboard) }
        var debts by remember { mutableStateOf(DummyData.debts) }

        // Surface (bukan Box+background) penting: ini otomatis mengatur
        // LocalContentColor jadi kontras dengan background (terang/gelap),
        // jadi semua Text()/Icon() tanpa warna eksplisit otomatis kebaca.
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            when (val screen = currentScreen) {
                is TagihinScreen.Dashboard -> DashboardScreen(
                    debts = debts,
                    onAddDebt = { currentScreen = TagihinScreen.PilihKontak },
                    onDebtClick = { debt -> currentScreen = TagihinScreen.DetailUtang(debt) },
                    onSeeAll = { /* TODO: layar daftar utang lengkap */ }
                )

                is TagihinScreen.PilihKontak -> ContactPickerScreen(
                    onBack = { currentScreen = TagihinScreen.Dashboard },
                    onAddNewContact = { /* TODO: form kontak baru */ },
                    onContactSelected = { contact ->
                        currentScreen = TagihinScreen.TambahUtang(contact)
                    }
                )

                is TagihinScreen.TambahUtang -> AddDebtScreen(
                    selectedContact = screen.contact,
                    onBack = { currentScreen = TagihinScreen.PilihKontak },
                    onChangeContact = { currentScreen = TagihinScreen.PilihKontak },
                    onSave = { amount, note, dueDate ->
                        val newDebt = Debt(
                            id = "d${debts.size + 1}",
                            contact = screen.contact,
                            amount = amount,
                            note = note.ifBlank { "Tanpa catatan" },
                            createdDate = "Hari ini",
                            dueDate = dueDate.ifBlank { "Belum ditentukan" }
                        )
                        debts = listOf(newDebt) + debts
                        currentScreen = TagihinScreen.Dashboard
                    }
                )

                is TagihinScreen.DetailUtang -> DebtDetailScreen(
                    debt = screen.debt,
                    onBack = { currentScreen = TagihinScreen.Dashboard },
                    onSendReminder = { _, _ ->
                        // TODO: integrasi WhatsApp Business API / Email otomatis
                        currentScreen = TagihinScreen.Dashboard
                    }
                )
            }
        }
    }
}
