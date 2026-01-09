package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzvi {
    public final int zza;
    public final zzuy zzb;
    private final CopyOnWriteArrayList zzc;

    private zzvi(CopyOnWriteArrayList copyOnWriteArrayList, int i10, zzuy zzuyVar) {
        this.zzc = copyOnWriteArrayList;
        this.zza = 0;
        this.zzb = zzuyVar;
    }

    public final zzvi zza(int i10, zzuy zzuyVar) {
        return new zzvi(this.zzc, 0, zzuyVar);
    }

    public final void zzb(Handler handler, zzvj zzvjVar) {
        this.zzc.add(new zzvh(handler, zzvjVar));
    }

    public final void zzc(zzdk zzdkVar) {
        Iterator it2 = this.zzc.iterator();
        while (it2.hasNext()) {
            zzvh zzvhVar = (zzvh) it2.next();
            zzeu.zzP(zzvhVar.zza, new zzvg(zzdkVar, zzvhVar.zzb));
        }
    }

    public final void zzd(zzuu zzuuVar) {
        zzc(new zzvb(this, zzuuVar));
    }

    public final void zze(zzup zzupVar, zzuu zzuuVar) {
        zzc(new zzvf(this, zzupVar, zzuuVar));
    }

    public final void zzf(zzup zzupVar, zzuu zzuuVar) {
        zzc(new zzvd(this, zzupVar, zzuuVar));
    }

    public final void zzg(zzup zzupVar, zzuu zzuuVar, IOException iOException, boolean z10) {
        zzc(new zzve(this, zzupVar, zzuuVar, iOException, z10));
    }

    public final void zzh(zzup zzupVar, zzuu zzuuVar, int i10) {
        zzc(new zzvc(this, zzupVar, zzuuVar, i10));
    }

    public final void zzi(zzvj zzvjVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.zzc;
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            zzvh zzvhVar = (zzvh) it2.next();
            if (zzvhVar.zzb == zzvjVar) {
                copyOnWriteArrayList.remove(zzvhVar);
            }
        }
    }

    public zzvi() {
        this(new CopyOnWriteArrayList(), 0, null);
    }
}
