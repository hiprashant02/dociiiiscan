package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f19639a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f19640b;

    public /* synthetic */ v(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        this.f19639a = firebaseMessaging;
        this.f19640b = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19639a.x(this.f19640b);
    }
}
