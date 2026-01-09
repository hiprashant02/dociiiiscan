package com.google.android.gms.internal.ads;

import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzexk implements zzgaz {
    public final /* synthetic */ zzfdl zza;
    public final /* synthetic */ zzcrk zzb;

    public /* synthetic */ zzexk(zzexm zzexmVar, zzfdl zzfdlVar, zzcrk zzcrkVar) {
        this.zza = zzfdlVar;
        this.zzb = zzcrkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        zzfbg zzfbgVar = (zzfbg) obj;
        this.zza.zzb = zzfbgVar;
        Iterator it2 = zzfbgVar.zzb.zza.iterator();
        boolean z10 = false;
        loop0: while (true) {
            if (it2.hasNext()) {
                for (String str : ((zzfau) it2.next()).zza) {
                    if (!str.contains("FirstPartyRenderer")) {
                        break loop0;
                    }
                    z10 = true;
                }
            } else if (z10) {
                return this.zzb.zzh(zzgbs.zzh(zzfbgVar));
            }
        }
        return zzgbs.zzh(null);
    }
}
