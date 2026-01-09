package com.google.android.gms.internal.ads;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzaxq implements PackageManager.OnChecksumsReadyListener {
    public final /* synthetic */ zzgcm zza;

    @Override // android.content.pm.PackageManager.OnChecksumsReadyListener
    public final void onChecksumsReady(List list) {
        int type;
        byte[] value;
        zzgcm zzgcmVar = this.zza;
        if (list == null) {
            zzgcmVar.zzc(null);
            return;
        }
        try {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ApkChecksum a10 = c.a(list.get(i10));
                type = a10.getType();
                if (type == 8) {
                    value = a10.getValue();
                    zzgcmVar.zzc(zzawe.zzb(value));
                    return;
                }
            }
            zzgcmVar.zzc(null);
        } catch (Throwable unused) {
            zzgcmVar.zzc(null);
        }
    }
}
