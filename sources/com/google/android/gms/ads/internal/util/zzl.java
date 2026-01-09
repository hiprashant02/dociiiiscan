package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.gms.internal.ads.zzfqf;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzl implements com.google.android.gms.ads.internal.util.client.zze {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzl(Context context, String str) {
        this.zza = context;
        this.zzb = str;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zze
    public final com.google.android.gms.ads.internal.util.client.zzt zza(String str) {
        zzfqf zzfqfVar = zzs.zza;
        com.google.android.gms.ads.internal.zzv.zzq();
        zzs.zzM(this.zza, this.zzb, str);
        return com.google.android.gms.ads.internal.util.client.zzt.SUCCESS;
    }
}
