package com.google.android.gms.internal.ads;

import android.text.TextUtils;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeft {
    final String zza;
    final String zzb;
    int zzc;
    long zzd;
    final Integer zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeft(String str, String str2, int i10, long j10, Integer num) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i10;
        this.zzd = j10;
        this.zze = num;
    }

    public final String toString() {
        Integer num;
        String str = this.zza + "." + this.zzc + "." + this.zzd;
        String str2 = this.zzb;
        if (!TextUtils.isEmpty(str2)) {
            str = str + "." + str2;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzbO)).booleanValue() && (num = this.zze) != null && !TextUtils.isEmpty(str2)) {
            return str + "." + num;
        }
        return str;
    }
}
