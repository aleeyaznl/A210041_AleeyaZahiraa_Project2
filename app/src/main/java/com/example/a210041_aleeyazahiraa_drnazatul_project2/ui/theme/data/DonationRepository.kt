package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.data //untuk asingkan logic database drpd UI/ViewModel

import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.model.DonationEntity
import kotlinx.coroutines.flow.Flow

class DonationRepository(
    private val donationDao: DonationDao
) {

    val allDonations: Flow<List<DonationEntity>> = //ni dia amik semua donation dari DAO
        donationDao.getAllDonations()

    suspend fun insertDonation( //ni dia called DAO insert function
        donation: DonationEntity
    ) {

        donationDao.insertDonation(donation)
    }
}