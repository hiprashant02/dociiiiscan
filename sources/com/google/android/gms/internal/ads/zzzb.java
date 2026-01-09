package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzzb {
    private final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public final void zza(Handler handler, zzzc zzzcVar) {
        zzc(zzzcVar);
        this.zza.add(new zzza(handler, zzzcVar));
    }

    public final void zzb(int i10, long j10, long j11) {
        boolean z10;
        Handler handler;
        Iterator it2 = this.zza.iterator();
        while (it2.hasNext()) {
            zzza zzzaVar = (zzza) it2.next();
            z10 = zzzaVar.zzc;
            if (!z10) {
                handler = zzzaVar.zza;
                handler.post(new zzyz(zzzaVar, i10, j10, j11));
            }
        }
    }

    public final void zzc(zzzc zzzcVar) {
        zzzc zzzcVar2;
        CopyOnWriteArrayList copyOnWriteArrayList = this.zza;
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            zzza zzzaVar = (zzza) it2.next();
            zzzcVar2 = zzzaVar.zzb;
            if (zzzcVar2 == zzzcVar) {
                zzzaVar.zzc();
                copyOnWriteArrayList.remove(zzzaVar);
            }
        }
    }
}
