package com.google.firebase.messaging;

import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.r0;
import com.google.firebase.messaging.v0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class u implements r0.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f19630a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f19631b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v0.a f19632c;

    public /* synthetic */ u(FirebaseMessaging firebaseMessaging, String str, v0.a aVar) {
        this.f19630a = firebaseMessaging;
        this.f19631b = str;
        this.f19632c = aVar;
    }

    @Override // com.google.firebase.messaging.r0.a
    public final Task start() {
        Task v10;
        v10 = this.f19630a.v(this.f19631b, this.f19632c);
        return v10;
    }
}
