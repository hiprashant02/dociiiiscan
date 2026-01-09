package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: GetAuthTokenListener.java */
/* loaded from: classes2.dex */
class d implements g {

    /* renamed from: a  reason: collision with root package name */
    private final h f19360a;

    /* renamed from: b  reason: collision with root package name */
    private final TaskCompletionSource<f> f19361b;

    public d(h hVar, TaskCompletionSource<f> taskCompletionSource) {
        this.f19360a = hVar;
        this.f19361b = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(com.google.firebase.installations.local.b bVar) {
        if (bVar.k() && !this.f19360a.f(bVar)) {
            this.f19361b.setResult(f.a().b(bVar.b()).d(bVar.c()).c(bVar.h()).a());
            return true;
        }
        return false;
    }

    @Override // com.google.firebase.installations.g
    public boolean onException(Exception exc) {
        this.f19361b.trySetException(exc);
        return true;
    }
}
