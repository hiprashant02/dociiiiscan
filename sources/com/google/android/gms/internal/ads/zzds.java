package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzds implements Runnable {
    public final /* synthetic */ CopyOnWriteArraySet zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ zzdt zzc;

    public /* synthetic */ zzds(CopyOnWriteArraySet copyOnWriteArraySet, int i10, zzdt zzdtVar) {
        this.zza = copyOnWriteArraySet;
        this.zzb = i10;
        this.zzc = zzdtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it2 = this.zza.iterator();
        while (it2.hasNext()) {
            zzdt zzdtVar = this.zzc;
            ((zzdv) it2.next()).zza(this.zzb, zzdtVar);
        }
    }
}
