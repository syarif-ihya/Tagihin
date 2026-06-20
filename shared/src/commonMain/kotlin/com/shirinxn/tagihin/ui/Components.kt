package com.shirinxn.tagihin.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.shirinxn.tagihin.model.DebtStatus

// ----- Format Rupiah sederhana tanpa dependency locale -----
fun formatRupiah(amount: Long): String {
    val s = amount.toString().reversed().chunked(3).joinToString(".").reversed()
    return "Rp$s"
}

@Composable
fun StatusChip(status: DebtStatus, modifier: Modifier = Modifier) {
    val (bg, fg) = when (status) {
        DebtStatus.LUNAS -> TagihinColors.Success.copy(alpha = 0.15f) to TagihinColors.Success
        DebtStatus.SEBAGIAN -> TagihinColors.Warning.copy(alpha = 0.15f) to TagihinColors.Warning
        DebtStatus.TERKONFIRMASI -> TagihinColors.Lime.copy(alpha = 0.25f) to MaterialTheme.colorScheme.onSurface
        DebtStatus.BELUM_BAYAR -> TagihinColors.Danger.copy(alpha = 0.15f) to TagihinColors.Danger
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bg)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(status.label, color = fg, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun AvatarCircle(initial: String, size: androidx.compose.ui.unit.Dp = 40.dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(TagihinColors.Black),
        contentAlignment = Alignment.Center
    ) {
        Text(initial, color = TagihinColors.Lime, style = MaterialTheme.typography.titleMedium)
    }
}

enum class BottomNavItem(val label: String) {
    HOME("Beranda"), DAFTAR("Daftar"), TAMBAH("Tambah"), KONTAK("Kontak"), PROFIL("Profil")
}

@Composable
fun TagihinBottomNav(
    selected: BottomNavItem,
    onSelect: (BottomNavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            // padding ikut area aman navigation bar/gesture bar bawaan device
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp, bottom = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem.entries.forEach { item ->
                val isSelected = item == selected
                val tint = if (isSelected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { onSelect(item) }
                ) {
                    val icon = when (item) {
                        BottomNavItem.HOME -> Icons.Filled.Home
                        BottomNavItem.DAFTAR -> Icons.Filled.List
                        BottomNavItem.TAMBAH -> Icons.Filled.SwapHoriz
                        BottomNavItem.KONTAK -> Icons.Filled.AccountCircle
                        BottomNavItem.PROFIL -> Icons.Filled.Settings
                    }
                    Icon(icon, contentDescription = item.label, tint = tint)
                    Text(item.label, color = tint, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
