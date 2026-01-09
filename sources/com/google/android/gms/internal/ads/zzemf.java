package com.google.android.gms.internal.ads;

import java.util.ArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzemf implements zzftl {
    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        if (true == arrayList.isEmpty()) {
            arrayList = null;
        }
        return new zzemh(arrayList);
    }
}
