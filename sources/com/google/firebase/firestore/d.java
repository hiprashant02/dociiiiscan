package com.google.firebase.firestore;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f18818a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f18819b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Source f18820c;

    public /* synthetic */ d(TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, Source source) {
        this.f18818a = taskCompletionSource;
        this.f18819b = taskCompletionSource2;
        this.f18820c = source;
    }

    @Override // com.google.firebase.firestore.g
    public final void a(Object obj, FirebaseFirestoreException firebaseFirestoreException) {
        f.k(this.f18818a, this.f18819b, this.f18820c, (DocumentSnapshot) obj, firebaseFirestoreException);
    }
}
