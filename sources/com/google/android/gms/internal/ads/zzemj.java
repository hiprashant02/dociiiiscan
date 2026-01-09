package com.google.android.gms.internal.ads;

import com.google.android.gms.appset.AppSetIdInfo;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzemj implements zzftl {
    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        return new zzemn(appSetIdInfo.getId(), appSetIdInfo.getScope());
    }
}
