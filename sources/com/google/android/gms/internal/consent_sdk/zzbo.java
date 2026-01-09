package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.util.Log;
import com.google.android.ump.ConsentInformation;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import wb.b;
import wb.e;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final class zzbo {
    private final zzdt zza;
    private final Executor zzb;
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbo(zzdt zzdtVar, Executor executor) {
        this.zza = zzdtVar;
        this.zzb = executor;
    }

    public static /* synthetic */ void zza(zzbo zzboVar, zzbc zzbcVar) {
        AtomicReference atomicReference = zzboVar.zzd;
        Objects.requireNonNull(atomicReference);
        zzbcVar.zzf(new zzbf(atomicReference), new zzbg());
    }

    public final void zzb(e.b bVar, e.a aVar) {
        zzcs.zza();
        zzbq zzbqVar = (zzbq) this.zzc.get();
        if (zzbqVar == null) {
            aVar.onConsentFormLoadFailure(new zzg(3, "No available form can be built.").zza());
        } else {
            ((zzaw) this.zza.zza()).zza(zzbqVar).zzb().zza().zzf(bVar, aVar);
        }
    }

    public final void zzc() {
        zzbq zzbqVar = (zzbq) this.zzc.get();
        if (zzbqVar == null) {
            Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
            return;
        }
        zzbc zza = ((zzaw) this.zza.zza()).zza(zzbqVar).zzb().zza();
        zza.zza = true;
        zzcs.zza.post(new zzbe(this, zza));
    }

    public final void zzd(zzbq zzbqVar) {
        this.zzc.set(zzbqVar);
    }

    public final void zze(Activity activity, b.a aVar) {
        zzcs.zza();
        zzj zzb = zza.zza(activity).zzb();
        if (zzb == null) {
            zzcs.zza.post(new zzbh(aVar));
        } else if (!zzb.isConsentFormAvailable() && zzb.getPrivacyOptionsRequirementStatus() != ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED) {
            zzcs.zza.post(new zzbi(aVar));
            zzb.zza(activity);
        } else if (zzb.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED) {
            zzcs.zza.post(new zzbj(aVar));
        } else {
            b bVar = (b) this.zzd.get();
            if (bVar == null) {
                zzcs.zza.post(new zzbk(aVar));
                return;
            }
            bVar.show(activity, aVar);
            this.zzb.execute(new zzbl(this));
        }
    }

    public final boolean zzf() {
        if (this.zzc.get() != null) {
            return true;
        }
        return false;
    }
}
