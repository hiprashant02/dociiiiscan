package com.google.firebase.messaging;

import com.google.android.gms.tasks.OnSuccessListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class s implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f19622a;

    public /* synthetic */ s(FirebaseMessaging firebaseMessaging) {
        this.f19622a = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f19622a.z((a1) obj);
    }
}
