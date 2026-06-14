package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.model //room perlu entity untuk map kotlin object kpd database table

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "donations") //create table nama donations

data class DonationEntity(

    @PrimaryKey(autoGenerate = true) //auto increment utk primary key
    val id: Int = 0,

    val campaign: String,

    val amount: Double,

    val paymentMethod: String //semua val ini untuk simpan maklumat donations
)