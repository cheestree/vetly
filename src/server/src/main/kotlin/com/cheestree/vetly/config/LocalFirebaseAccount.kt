package com.cheestree.vetly.config

import com.google.firebase.auth.AuthErrorCode
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.UserRecord
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Component
@Profile("dev & local & !prod")
class LocalFirebaseAccount : ApplicationRunner {
    override fun run(args: ApplicationArguments) {
        val auth = FirebaseAuth.getInstance()
        // Match the Alice account in insertTable.sql so her seeded records and roles are available.
        val uid = "12345"
        try {
            auth.getUser(uid)
        } catch (error: FirebaseAuthException) {
            if (error.authErrorCode != AuthErrorCode.USER_NOT_FOUND) throw error
            auth.createUser(
                UserRecord
                    .CreateRequest()
                    .setUid(uid)
                    .setDisplayName("Alice Smith")
                    .setEmail("alice@example.com")
                    .setPassword("vetly-local"),
            )
        }
    }
}
