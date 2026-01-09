package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzal;
import com.google.android.gms.internal.play_billing.zzga;
import com.google.android.gms.internal.play_billing.zzge;
import com.google.android.gms.internal.play_billing.zzgo;
import com.google.android.gms.internal.play_billing.zzhl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public interface t {

    /* renamed from: a  reason: collision with root package name */
    public static final zzal f8631a = zzal.zzc("com.android.vending.billing.PURCHASES_UPDATED", zzgo.PURCHASES_UPDATED_ACTION, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", zzgo.LOCAL_PURCHASES_UPDATED_ACTION, "com.android.vending.billing.ALTERNATIVE_BILLING", zzgo.ALTERNATIVE_BILLING_ACTION);

    void a(zzge zzgeVar, int i10);

    void b(zzge zzgeVar);

    void c(zzhl zzhlVar);

    void d(zzga zzgaVar, int i10);

    void e(zzga zzgaVar);
}
