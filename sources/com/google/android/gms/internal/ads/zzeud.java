package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeud implements zzgaz {
    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        if (appSetIdInfo == null) {
            return zzgbs.zzh(new zzeug(null, -1));
        }
        return zzgbs.zzh(new zzeug(appSetIdInfo.getId(), appSetIdInfo.getScope()));
    }
}
