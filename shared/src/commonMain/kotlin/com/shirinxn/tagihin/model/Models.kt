package com.shirinxn.tagihin.model

enum class DebtStatus(val label: String) {
    BELUM_BAYAR("Belum dibayar"),
    SEBAGIAN("Sebagian"),
    TERKONFIRMASI("Menunggu konfirmasi"),
    LUNAS("Lunas")
}

enum class ReminderTone(val label: String, val emoji: String) {
    HALUS("Halus", "😊"),
    NETRAL("Netral", "🙂"),
    TEGAS("Tegas", "📌")
}

data class Contact(
    val id: String,
    val name: String,
    val phone: String,
    val avatarInitial: String = name.firstOrNull()?.uppercase() ?: "?",
    val lateCount: Int = 0 // berapa kali pernah telat bayar -> insight "siapa yang sering telat"
)

data class Debt(
    val id: String,
    val contact: Contact,
    val amount: Long,
    val paidAmount: Long = 0,
    val note: String,
    val createdDate: String,   // contoh: "12 Jun 2026"
    val dueDate: String,       // contoh: "20 Jun 2026"
    val status: DebtStatus = DebtStatus.BELUM_BAYAR,
    val proofImageAttached: Boolean = false
) {
    val remaining: Long get() = amount - paidAmount
}

data class ReminderMessage(
    val tone: ReminderTone,
    val template: String
)

object ReminderTemplates {
    val templates = listOf(
        ReminderMessage(
            ReminderTone.HALUS,
            "Hai {nama}, cuma mau ingetin ya~ 😊 ada utang {jumlah} yang jatuh tempo {tanggal}. Santai aja kalau belum sempat, kabarin aku ya kalau udah transfer!"
        ),
        ReminderMessage(
            ReminderTone.NETRAL,
            "Halo {nama}, mengingatkan kembali utang sebesar {jumlah} sudah jatuh tempo hari ini ({tanggal}). Ditunggu konfirmasinya ya, terima kasih 🙏"
        ),
        ReminderMessage(
            ReminderTone.TEGAS,
            "Halo {nama}, utang sebesar {jumlah} sudah melewati jatuh tempo sejak {tanggal}. Mohon segera diselesaikan dalam waktu dekat. Terima kasih atas perhatiannya."
        )
    )
}

// ---- Dummy data untuk preview/demo ----
object DummyData {
    val contacts = listOf(
        Contact("c1", "Dimas Pratama", "0812-3456-7890", lateCount = 2),
        Contact("c2", "Sarah Amelia", "0813-1122-3344", lateCount = 0),
        Contact("c3", "Budi Santoso", "0857-9988-1122", lateCount = 1),
        Contact("c4", "Rina Wulandari", "0822-4455-6677", lateCount = 0),
    )

    val debts = listOf(
        Debt(
            id = "d1",
            contact = contacts[0],
            amount = 150_000,
            note = "Pinjam buat bensin",
            createdDate = "10 Jun 2026",
            dueDate = "20 Jun 2026",
            status = DebtStatus.BELUM_BAYAR
        ),
        Debt(
            id = "d2",
            contact = contacts[1],
            amount = 500_000,
            paidAmount = 250_000,
            note = "Titip beli tiket konser",
            createdDate = "5 Jun 2026",
            dueDate = "18 Jun 2026",
            status = DebtStatus.SEBAGIAN
        ),
        Debt(
            id = "d3",
            contact = contacts[2],
            amount = 1_200_000,
            note = "Pinjaman darurat",
            createdDate = "1 Jun 2026",
            dueDate = "15 Jun 2026",
            status = DebtStatus.TERKONFIRMASI,
            proofImageAttached = true
        ),
        Debt(
            id = "d4",
            contact = contacts[3],
            amount = 75_000,
            paidAmount = 75_000,
            note = "Patungan kado",
            createdDate = "28 Mei 2026",
            dueDate = "5 Jun 2026",
            status = DebtStatus.LUNAS
        ),
    )
}
