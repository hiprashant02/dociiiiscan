package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.internal.ads.zzbee;
import com.google.android.gms.internal.ads.zzbzn;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzd {
    public static void zza(Context context) {
        int i10 = com.google.android.gms.ads.internal.util.client.zzl.zza;
        if (((Boolean) zzbee.zza.zze()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0 && !com.google.android.gms.ads.internal.util.client.zzl.zzl()) {
                    com.google.common.util.concurrent.f zzb = new zzc(context).zzb();
                    int i11 = zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Updating ad debug logging enablement.");
                    zzbzn.zza(zzb, "AdDebugLogUpdater.updateEnablement");
                }
            } catch (Exception e10) {
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Fail to determine debug setting.", e10);
            }
        }
    }
}
