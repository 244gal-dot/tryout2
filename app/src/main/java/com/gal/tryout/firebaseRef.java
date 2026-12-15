package com.gal.tryout;

import com.google.firebase.auth.FirebaseAuth;

public class firebaseRef {
    public static FirebaseAuth getAuth() {
        return FirebaseAuth.getInstance();
    }
}
