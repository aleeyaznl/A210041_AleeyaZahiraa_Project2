package com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.data

import com.example.a210041_aleeyazahiraa_drnazatul_project2.ui.theme.model.CommunityDonation
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreRepository {

    private val firestore =
        FirebaseFirestore.getInstance()

    suspend fun addDonation(
        donation: CommunityDonation
    ) {

        firestore
            .collection("community_donations")
            .add(donation)
            .await()
    }

    suspend fun getDonations():
            List<CommunityDonation> {

        val snapshot =
            firestore
                .collection("community_donations")
                .get()
                .await()

        return snapshot.documents.mapNotNull {

            it.toObject(
                CommunityDonation::class.java
            )
        }
    }
}