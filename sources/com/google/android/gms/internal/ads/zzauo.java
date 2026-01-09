package com.google.android.gms.internal.ads;

import java.io.File;
import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzauo implements zzfok {
    final /* synthetic */ zzfmm zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzauo(zzauq zzauqVar, zzfmm zzfmmVar) {
        this.zza = zzfmmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfok
    public final boolean zza(File file) {
        try {
            return this.zza.zza(file);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
