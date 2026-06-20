package com.shirinxn.tagihin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shirinxn.tagihin.model.Debt
import com.shirinxn.tagihin.model.ReminderTemplates
import com.shirinxn.tagihin.model.ReminderTone
import com.shirinxn.tagihin.ui.AvatarCircle
import com.shirinxn.tagihin.ui.StatusChip
import com.shirinxn.tagihin.ui.TagihinColors
import com.shirinxn.tagihin.ui.formatRupiah

@Composable
fun DebtDetailScreen(
    debt: Debt,
    onBack: () -> Unit,
    onSendReminder: (ReminderTone, channel: String) -> Unit
) {
    var selectedTone by remember { mutableStateOf(ReminderTone.HALUS) }
    var showPreview by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp)
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Kembali")
            }
            Spacer(Modifier.width(4.dp))
            Text("Detail Utang", style = MaterialTheme.typography.titleLarge)
        }

        Spacer(Modifier.height(16.dp))

        // ---- Info utama ----
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(18.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AvatarCircle(initial = debt.contact.avatarInitial, size = 48.dp)
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(debt.contact.name, style = MaterialTheme.typography.titleLarge)
                    Text(debt.contact.phone, style = MaterialTheme.typography.bodyMedium)
                }
                StatusChip(debt.status)
            }
            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(Modifier.height(16.dp))
            InfoLine("Jumlah utang", formatRupiah(debt.amount))
            InfoLine("Sudah dibayar", formatRupiah(debt.paidAmount))
            InfoLine("Sisa", formatRupiah(debt.remaining), bold = true)
            InfoLine("Catatan", debt.note)
            InfoLine("Tanggal pinjam", debt.createdDate)
            InfoLine("Jatuh tempo", debt.dueDate)
            if (debt.proofImageAttached) {
                Spacer(Modifier.height(8.dp))
                Text("📎 Bukti transfer terlampir", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
            }
        }

        Spacer(Modifier.height(24.dp))
        Text("Kirim Reminder", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))

        // ---- Pilih nada pesan (mirip "Select card") ----
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ReminderTone.entries.forEach { tone ->
                ToneCard(
                    tone = tone,
                    isSelected = tone == selectedTone,
                    modifier = Modifier.weight(1f),
                    onClick = { selectedTone = tone; showPreview = true }
                )
            }
        }

        if (showPreview) {
            Spacer(Modifier.height(14.dp))
            val template = ReminderTemplates.templates.first { it.tone == selectedTone }.template
                .replace("{nama}", debt.contact.name)
                .replace("{jumlah}", formatRupiah(debt.remaining))
                .replace("{tanggal}", debt.dueDate)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(TagihinColors.BlackSoft)
                    .padding(14.dp)
            ) {
                Text(template, color = TagihinColors.Lime, style = MaterialTheme.typography.bodyLarge)
            }
        }

        Spacer(Modifier.height(20.dp))
        Text("Kirim lewat", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))

        ChannelRow(
            icon = Icons.Filled.Send,
            label = "WhatsApp",
            onClick = { onSendReminder(selectedTone, "WhatsApp") }
        )
        Spacer(Modifier.height(10.dp))
        ChannelRow(
            icon = Icons.Filled.Email,
            label = "Email",
            onClick = { onSendReminder(selectedTone, "Email") }
        )

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun InfoLine(label: String, value: String, bold: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Text(
            value,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal
            )
        )
    }
}

@Composable
private fun ToneCard(tone: ReminderTone, isSelected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (isSelected) TagihinColors.Lime else MaterialTheme.colorScheme.surface)
            .border(
                width = if (isSelected) 0.dp else 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable { onClick() }
            .padding(vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(tone.emoji, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(4.dp))
        Text(
            tone.label,
            style = MaterialTheme.typography.labelLarge,
            color = if (isSelected) TagihinColors.Black else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun ChannelRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface)
        Spacer(Modifier.width(12.dp))
        Text(label, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
