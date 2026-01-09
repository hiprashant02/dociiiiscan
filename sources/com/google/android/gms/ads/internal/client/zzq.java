package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzq {
    public static final zzq zza = new zzq();

    protected zzq() {
    }

    public final zzm zza(Context context, zzeh zzehVar) {
        Context context2;
        List list;
        String str;
        String zzi = zzehVar.zzi();
        Set zzn = zzehVar.zzn();
        if (!zzn.isEmpty()) {
            list = Collections.unmodifiableList(new ArrayList(zzn));
            context2 = context;
        } else {
            context2 = context;
            list = null;
        }
        boolean zzq = zzehVar.zzq(context2);
        Bundle zzf = zzehVar.zzf(AdMobAdapter.class);
        String zzj = zzehVar.zzj();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            zzbb.zzb();
            str = com.google.android.gms.ads.internal.util.client.zzf.zzr(Thread.currentThread().getStackTrace(), packageName);
        } else {
            str = null;
        }
        boolean zzp = zzehVar.zzp();
        RequestConfiguration zzc = zzet.zzf().zzc();
        return new zzm(8, -1L, zzf, -1, list, zzq, Math.max(zzehVar.zzb(), zzc.getTagForChildDirectedTreatment()), false, zzj, null, null, zzi, zzehVar.zzg(), zzehVar.zze(), Collections.unmodifiableList(new ArrayList(zzehVar.zzm())), zzehVar.zzk(), str, zzp, null, zzc.getTagForUnderAgeOfConsent(), (String) Collections.max(Arrays.asList(null, zzc.getMaxAdContentRating()), new zzp()), zzehVar.zzl(), zzehVar.zza(), zzehVar.zzh(), zzc.getPublisherPrivacyPersonalizationState().getValue(), zzehVar.zzc());
    }
}
