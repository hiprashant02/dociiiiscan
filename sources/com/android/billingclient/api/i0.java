package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f8590a;

    /* renamed from: b  reason: collision with root package name */
    private final s2.i f8591b;

    /* renamed from: c  reason: collision with root package name */
    private final t f8592c;

    /* renamed from: d  reason: collision with root package name */
    private final h0 f8593d = new h0(this, true);

    /* renamed from: e  reason: collision with root package name */
    private final h0 f8594e = new h0(this, false);

    /* renamed from: f  reason: collision with root package name */
    private boolean f8595f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(Context context, s2.i iVar, s2.z zVar, s2.t tVar, s2.k kVar, t tVar2) {
        this.f8590a = context;
        this.f8591b = iVar;
        this.f8592c = tVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ s2.t a(i0 i0Var) {
        i0Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ s2.k e(i0 i0Var) {
        i0Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final s2.i d() {
        return this.f8591b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f() {
        this.f8593d.c(this.f8590a);
        this.f8594e.c(this.f8590a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(boolean z10) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f8595f = z10;
        this.f8594e.a(this.f8590a, intentFilter2);
        if (this.f8595f) {
            this.f8593d.b(this.f8590a, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f8593d.a(this.f8590a, intentFilter);
        }
    }
}
