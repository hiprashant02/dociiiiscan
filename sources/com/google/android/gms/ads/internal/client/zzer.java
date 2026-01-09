package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.internal.ads.zzbln;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzer extends zzbln {
    final /* synthetic */ zzet zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzer(zzet zzetVar, zzes zzesVar) {
        this.zza = zzetVar;
    }

    @Override // com.google.android.gms.internal.ads.zzblo
    public final void zzb(List list) {
        Object obj;
        int i10;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        InitializationStatus zzA;
        zzet zzetVar = this.zza;
        obj = zzetVar.zzc;
        synchronized (obj) {
            zzetVar.zzf = false;
            zzetVar.zzg = true;
            arrayList2 = zzetVar.zze;
            arrayList = new ArrayList(arrayList2);
            arrayList3 = zzetVar.zze;
            arrayList3.clear();
        }
        zzA = zzet.zzA(list);
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((OnInitializationCompleteListener) arrayList.get(i10)).onInitializationComplete(zzA);
        }
    }
}
