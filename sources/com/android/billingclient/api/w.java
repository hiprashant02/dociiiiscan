package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzhe;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8660a;

    /* renamed from: b  reason: collision with root package name */
    private ga.e f8661b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(Context context) {
        try {
            ia.t.f(context);
            this.f8661b = ia.t.c().g(com.google.android.datatransport.cct.a.f16460g).a("PLAY_BILLING_LIBRARY", zzhe.class, ga.b.b("proto"), new s2.y());
        } catch (Throwable unused) {
            this.f8660a = true;
        }
    }

    public final void a(zzhe zzheVar) {
        if (this.f8660a) {
            zzb.zzk("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f8661b.b(ga.c.d(zzheVar));
        } catch (Throwable unused) {
            zzb.zzk("BillingLogger", "logging failed.");
        }
    }
}
