package com.shirinxn.tagihin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shirinxn.tagihin.model.Debt
import com.shirinxn.tagihin.model.DummyData
import com.shirinxn.tagihin.ui.*

@Composable
fun DashboardScreen(
    debts: List<Debt> = DummyData.debts,
    userName: String = "Terry",
    onAddDebt: () -> Unit,
    onDebtClick: (Debt) -> Unit,
    onSeeAll: () -> Unit
) {
    val totalPiutang = debts.filter { it.status.name != "LUNAS" }.sumOf { it.remaining }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp)
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        Spacer(Modifier.height(12.dp))

        // ---- Header: "Good morning, Terry" style ----
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Halo, $userName", style = MaterialTheme.typography.headlineSmall)
                Text("Selamat datang di Tagihin", style = MaterialTheme.typography.bodyMedium)
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(50))
                    .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Notifications, contentDescription = "Notifikasi", tint = MaterialTheme.colorScheme.onSurface)
            }
        }

        Spacer(Modifier.height(20.dp))

        // ---- Kartu Total Piutang (mirip "Your balance" card) ----
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(20.dp)
        ) {
            Text("Total piutang aktif", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(6.dp))
            Text(
                formatRupiah(totalPiutang),
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
            )
            Spacer(Modifier.height(14.dp))
            Button(
                onClick = onAddDebt,
                colors = ButtonDefaults.buttonColors(
                    containerColor = TagihinColors.Black,
                    contentColor = TagihinColors.Lime
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Tambah Utang Baru")
            }
        }

        Spacer(Modifier.height(20.dp))

        // ---- Kartu lime gradasi (mirip "Your cards" debit card) ----
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Piutang Jatuh Tempo", style = MaterialTheme.typography.titleMedium)
            Text(
                "Lihat semua",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.clickable { onSeeAll() }
            )
        }
        Spacer(Modifier.height(10.dp))

        val dueSoon = debts.firstOrNull { it.status.name == "BELUM_BAYAR" }
        if (dueSoon != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(TagihinColors.Lime, TagihinColors.LimeDark)
                        )
                    )
                    .padding(16.dp)
            ) {
                Column(Modifier.fillMaxSize()) {
                    Text(
                        "TAGIHIN",
                        style = MaterialTheme.typography.labelLarge,
                        color = TagihinColors.Black
                    )
                    Spacer(Modifier.weight(1f))
                    Text(dueSoon.contact.name, color = TagihinColors.Black, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyLarge)
                    Text(
                        "Jatuh tempo ${dueSoon.dueDate} · ${formatRupiah(dueSoon.remaining)}",
                        color = TagihinColors.Black.copy(alpha = 0.7f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Riwayat Utang", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            items(debts) { debt ->
                DebtRow(debt = debt, onClick = { onDebtClick(debt) })
                Spacer(Modifier.height(10.dp))
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun DebtRow(debt: Debt, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AvatarCircle(initial = debt.contact.avatarInitial)
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(debt.contact.name, style = MaterialTheme.typography.titleMedium)
            Text(debt.note, style = MaterialTheme.typography.bodyMedium)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(formatRupiah(debt.remaining), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            StatusChip(debt.status)
        }
        Spacer(Modifier.width(4.dp))
        Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
