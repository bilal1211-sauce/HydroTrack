package com.hydrotrack.app.auth

import android.content.Context
import com.google.android.gms.auth.api.signin.*
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

class GoogleAuthClient(context: Context) {

    private val auth = FirebaseAuth.getInstance()

    val client: GoogleSignInClient = GoogleSignIn.getClient(
        context,
        GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken("YOUR_WEB_CLIENT_ID") // Replace after Firebase setup
            .requestEmail()
            .build()
    )

    suspend fun signInWithGoogle(idToken: String): Result<String> = try {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val user = auth.signInWithCredential(credential).await().user
            ?: return Result.failure(Exception("Sign in failed"))
        Result.success(user.uid)
    } catch (e: Exception) {
        Result.failure(e)
    }

    fun isSignedIn() = auth.currentUser != null
    fun signOut() { auth.signOut(); client.signOut() }
}
