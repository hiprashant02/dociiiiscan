package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: GetIdListener.java */
/* loaded from: classes2.dex */
class e implements g {

    /* renamed from: a  reason: collision with root package name */
    final TaskCompletionSource<String> f19362a;

    public e(TaskCompletionSource<String> taskCompletionSource) {
        this.f19362a = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(com.google.firebase.installations.local.b bVar) {
        if (!bVar.l() && !bVar.k() && !bVar.i()) {
            return false;
        }
        this.f19362a.trySetResult(bVar.d());
        return true;
    }

    @Override // com.google.firebase.installations.g
    public boolean onException(Exception exc) {
        return false;
    }
}
