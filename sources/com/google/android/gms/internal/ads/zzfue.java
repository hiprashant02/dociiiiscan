package com.google.android.gms.internal.ads;

import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfue implements zzfuk {
    public final /* synthetic */ zzftj zza;

    public /* synthetic */ zzfue(zzftj zzftjVar) {
        this.zza = zzftjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuk
    public final Iterator zza(zzful zzfulVar, CharSequence charSequence) {
        return new zzfug(zzfulVar, charSequence, this.zza.zza(charSequence));
    }
}
