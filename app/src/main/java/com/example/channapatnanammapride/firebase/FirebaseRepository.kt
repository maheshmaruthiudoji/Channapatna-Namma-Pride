package com.example.channapatnanammapride.firebase

import com.example.channapatnanammapride.models.Artisan
import com.example.channapatnanammapride.models.Toy
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirebaseRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    fun currentUserId(): String? = auth.currentUser?.uid

    suspend fun login(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password).await()
    }

    suspend fun register(name: String, email: String, password: String) {
        val result = auth.createUserWithEmailAndPassword(email, password).await()
        val uid = result.user?.uid ?: return
        db.collection("users").document(uid).set(mapOf("name" to name, "email" to email)).await()
    }

    fun logout() {
        auth.signOut()
    }

    suspend fun verifyToy(toyId: String): Toy? {
        return try {
            val document = db.collection("toys").document(toyId).get().await()
            if (document.exists()) document.toObject(Toy::class.java)?.copy(toyId = toyId) else null
        } catch (_: Exception) {
            DemoData.toys.firstOrNull { it.toyId == toyId }
        }
    }

    suspend fun getArtisans(): List<Artisan> {
        return try {
            val snapshot = db.collection("artisans").get().await()
            snapshot.documents.mapNotNull { it.toObject(Artisan::class.java)?.copy(id = it.id) }
                .ifEmpty { DemoData.artisans }
        } catch (_: Exception) {
            DemoData.artisans
        }
    }

    suspend fun seedDemoData() {
        DemoData.toys.forEach { toy ->
            db.collection("toys").document(toy.toyId).set(toy).await()
        }
        DemoData.artisans.forEach { artisan ->
            db.collection("artisans").document(artisan.id).set(artisan).await()
        }
    }
}
