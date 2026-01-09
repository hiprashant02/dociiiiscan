package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzai;
import java.util.concurrent.Callable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class o implements Callable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f8622a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ s2.h f8623b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ b f8624c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(b bVar, String str, s2.h hVar) {
        this.f8622a = str;
        this.f8623b = hVar;
        this.f8624c = bVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        s2.c0 I = b.I(this.f8624c, this.f8622a, 9);
        if (I.b() != null) {
            this.f8623b.a(I.a(), I.b());
            return null;
        }
        this.f8623b.a(I.a(), zzai.zzk());
        return null;
    }
}
