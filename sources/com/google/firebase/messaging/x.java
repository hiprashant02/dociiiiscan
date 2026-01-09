package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.v0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class x implements SuccessContinuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f19652a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f19653b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v0.a f19654c;

    public /* synthetic */ x(FirebaseMessaging firebaseMessaging, String str, v0.a aVar) {
        this.f19652a = firebaseMessaging;
        this.f19653b = str;
        this.f19654c = aVar;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        Task w10;
        w10 = this.f19652a.w(this.f19653b, this.f19654c, (String) obj);
        return w10;
    }
}
