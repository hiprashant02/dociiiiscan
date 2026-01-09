package com.cv.docscanner.fcm;

import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
/* loaded from: classes2.dex */
public class MyFirebaseInstanceIDService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void s(String str) {
        Log.d("NEW_TOKEN", str);
        v(str);
    }

    private void v(String str) {
    }
}
