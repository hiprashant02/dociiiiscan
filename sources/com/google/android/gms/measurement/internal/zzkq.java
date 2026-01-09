package com.google.android.gms.measurement.internal;

import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes3.dex */
public final class zzkq implements zzeq {
    final /* synthetic */ String zza;
    final /* synthetic */ zzkz zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzkq(zzkz zzkzVar, String str) {
        this.zzb = zzkzVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.measurement.internal.zzeq
    public final void zza(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        this.zzb.zzK(i10, th2, bArr, this.zza);
    }
}
