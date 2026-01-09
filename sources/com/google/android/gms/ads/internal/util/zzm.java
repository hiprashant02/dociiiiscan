package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzm implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ zzs zza;
    public final /* synthetic */ Context zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzm(zzs zzsVar, Context context, String str) {
        this.zza = zzsVar;
        this.zzb = context;
        this.zzc = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        zzs.zze(this.zza, this.zzb, this.zzc, sharedPreferences, str);
    }
}
