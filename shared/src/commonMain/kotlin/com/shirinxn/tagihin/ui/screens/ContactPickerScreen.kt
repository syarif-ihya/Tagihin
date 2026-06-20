package com.shirinxn.tagihin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.shirinxn.tagihin.model.Contact
import com.shirinxn.tagihin.model.DummyData
import com.shirinxn.tagihin.ui.AvatarCircle
import com.shirinxn.tagihin.ui.TagihinColors

@Composable
fun ContactPickerScreen(
    contacts: List<Contact> = DummyData.contacts,
    onBack: () -> Unit,
    onAddNewContact: () -> Unit,
    onContactSelected: (Contact) -> Unit
) {
    var selected by remember { mutableStateOf<Contact?>(null) }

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
            Text("Pilih Peminjam", style = MaterialTheme.typography.titleLarge)
        }

        Spacer(Modifier.height(16.dp))
        Text("Kontak Tersimpan", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(contacts) { contact ->
                ContactRow(
                    contact = contact,
                    isSelected = selected?.id == contact.id,
                    onClick = { selected = contact }
                )
                Spacer(Modifier.height(10.dp))
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
                        .clickable { onAddNewContact() }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(TagihinColors.Lime),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null, tint = TagihinColors.Black)
                    }
                    Spacer(Modifier.width(12.dp))
                    Text("Tambah kontak baru", style = MaterialTheme.typography.titleMedium)
                }
                Spacer(Modifier.height(80.dp))
            }
        }

        Button(
            onClick = { selected?.let(onContactSelected) },
            enabled = selected != null,
            colors = ButtonDefaults.buttonColors(
                containerColor = TagihinColors.Black,
                contentColor = TagihinColors.Lime
            ),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().height(50.dp).padding(bottom = 20.dp)
        ) {
            Text("Lanjutkan")
        }
    }
}

@Composable
private fun ContactRow(contact: Contact, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(
                width = if (isSelected) 2.dp else 0.dp,
                color = if (isSelected) TagihinColors.Lime else MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AvatarCircle(initial = contact.avatarInitial)
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(contact.name, style = MaterialTheme.typography.titleMedium)
            Text(contact.phone, style = MaterialTheme.typography.bodyMedium)
            if (contact.lateCount > 0) {
                Text(
                    "Pernah telat ${contact.lateCount}x",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TagihinColors.Warning
                )
            }
        }
        if (isSelected) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(TagihinColors.Lime),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Check, contentDescription = null, tint = TagihinColors.Black, modifier = Modifier.size(16.dp))
            }
        }
    }
}
