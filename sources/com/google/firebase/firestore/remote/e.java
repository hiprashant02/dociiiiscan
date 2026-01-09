package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.remote.c;
import io.grpc.Status;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.C0363c f19182a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Status f19183b;

    public /* synthetic */ e(c.C0363c c0363c, Status status) {
        this.f19182a = c0363c;
        this.f19183b = status;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19182a.i(this.f19183b);
    }
}
