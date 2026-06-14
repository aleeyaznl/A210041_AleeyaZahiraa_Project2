package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.data //untuk connect app dengan database room. semua query database tulis kat sini

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.model.DonationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DonationDao { //handle operation database macam insert and get data

    @Insert(onConflict = OnConflictStrategy.REPLACE) //insert data donation masuk dalam database
    suspend fun insertDonation( //database operation jalan dalam coroutine so that UI tak lag
        donation: DonationEntity
    )

    @Query("SELECT * FROM donations") //ini query untuk ambik semua donation darpd table donations
    fun getAllDonations(): Flow<List<DonationEntity>> //ni untuk data update secara real-time
}