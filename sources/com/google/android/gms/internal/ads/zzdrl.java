package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdrl implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ zzdrn zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzdrl(zzdrn zzdrnVar, String str) {
        this.zza = zzdrnVar;
        this.zzb = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        zzdrn.zzd(this.zza, this.zzb, sharedPreferences, str);
    }
}
