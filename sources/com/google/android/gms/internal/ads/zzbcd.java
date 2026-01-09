package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbcd implements zzfuo {
    public final /* synthetic */ SharedPreferences zza;

    @Override // com.google.android.gms.internal.ads.zzfuo
    public final Object zza() {
        return this.zza.getString("flag_configuration", "{}");
    }
}
