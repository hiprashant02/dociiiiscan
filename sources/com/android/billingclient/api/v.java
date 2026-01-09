package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzga;
import com.google.android.gms.internal.play_billing.zzge;
import com.google.android.gms.internal.play_billing.zzgt;
import com.google.android.gms.internal.play_billing.zzgu;
import com.google.android.gms.internal.play_billing.zzhd;
import com.google.android.gms.internal.play_billing.zzhe;
import com.google.android.gms.internal.play_billing.zzhl;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
final class v implements t {

    /* renamed from: b  reason: collision with root package name */
    private zzgu f8658b;

    /* renamed from: c  reason: collision with root package name */
    private final w f8659c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(Context context, zzgu zzguVar) {
        this.f8659c = new w(context);
        this.f8658b = zzguVar;
    }

    @Override // com.android.billingclient.api.t
    public final void a(zzge zzgeVar, int i10) {
        try {
            zzgt zzgtVar = (zzgt) this.f8658b.zzi();
            zzgtVar.zzl(i10);
            this.f8658b = (zzgu) zzgtVar.zzf();
            b(zzgeVar);
        } catch (Throwable th2) {
            zzb.zzl("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // com.android.billingclient.api.t
    public final void b(zzge zzgeVar) {
        if (zzgeVar == null) {
            return;
        }
        try {
            zzhd zzy = zzhe.zzy();
            zzy.zzn(this.f8658b);
            zzy.zzm(zzgeVar);
            this.f8659c.a((zzhe) zzy.zzf());
        } catch (Throwable th2) {
            zzb.zzl("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // com.android.billingclient.api.t
    public final void c(zzhl zzhlVar) {
        if (zzhlVar == null) {
            return;
        }
        try {
            zzhd zzy = zzhe.zzy();
            zzy.zzn(this.f8658b);
            zzy.zzo(zzhlVar);
            this.f8659c.a((zzhe) zzy.zzf());
        } catch (Throwable th2) {
            zzb.zzl("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // com.android.billingclient.api.t
    public final void d(zzga zzgaVar, int i10) {
        try {
            zzgt zzgtVar = (zzgt) this.f8658b.zzi();
            zzgtVar.zzl(i10);
            this.f8658b = (zzgu) zzgtVar.zzf();
            e(zzgaVar);
        } catch (Throwable th2) {
            zzb.zzl("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // com.android.billingclient.api.t
    public final void e(zzga zzgaVar) {
        if (zzgaVar == null) {
            return;
        }
        try {
            zzhd zzy = zzhe.zzy();
            zzy.zzn(this.f8658b);
            zzy.zzl(zzgaVar);
            this.f8659c.a((zzhe) zzy.zzf());
        } catch (Throwable th2) {
            zzb.zzl("BillingLogger", "Unable to log.", th2);
        }
    }
}
