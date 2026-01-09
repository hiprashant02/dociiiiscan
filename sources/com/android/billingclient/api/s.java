package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzal;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfz;
import com.google.android.gms.internal.play_billing.zzga;
import com.google.android.gms.internal.play_billing.zzgd;
import com.google.android.gms.internal.play_billing.zzge;
import com.google.android.gms.internal.play_billing.zzgg;
import com.google.android.gms.internal.play_billing.zzgk;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class s {
    static {
        zzal zzalVar = t.f8631a;
    }

    public static zzga a(int i10, int i11, d dVar) {
        try {
            zzfz zzy = zzga.zzy();
            zzgg zzy2 = zzgk.zzy();
            zzy2.zzn(dVar.b());
            zzy2.zzm(dVar.a());
            zzy2.zzo(i10);
            zzy.zzl(zzy2);
            zzy.zzn(i11);
            return (zzga) zzy.zzf();
        } catch (Exception e10) {
            zzb.zzl("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }

    public static zzga b(int i10, int i11, d dVar, String str) {
        try {
            zzgg zzy = zzgk.zzy();
            zzy.zzn(dVar.b());
            zzy.zzm(dVar.a());
            zzy.zzo(i10);
            if (str != null) {
                zzy.zzl(str);
            }
            zzfz zzy2 = zzga.zzy();
            zzy2.zzl(zzy);
            zzy2.zzn(i11);
            return (zzga) zzy2.zzf();
        } catch (Exception e10) {
            zzb.zzl("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }

    public static zzge c(int i10) {
        try {
            zzgd zzy = zzge.zzy();
            zzy.zzm(i10);
            return (zzge) zzy.zzf();
        } catch (Exception e10) {
            zzb.zzl("BillingLogger", "Unable to create logging payload", e10);
            return null;
        }
    }
}
