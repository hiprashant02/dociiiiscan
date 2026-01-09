package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdw {
    private final zzdg zza;
    private final zzdq zzb;
    private final zzdu zzc;
    private final CopyOnWriteArraySet zzd;
    private final ArrayDeque zze;
    private final ArrayDeque zzf;
    private final Object zzg;
    private boolean zzh;
    private boolean zzi;

    public zzdw(Looper looper, zzdg zzdgVar, zzdu zzduVar) {
        this(new CopyOnWriteArraySet(), looper, zzdgVar, zzduVar, true);
    }

    public static /* synthetic */ boolean zzg(zzdw zzdwVar, Message message) {
        Iterator it2 = zzdwVar.zzd.iterator();
        while (it2.hasNext()) {
            ((zzdv) it2.next()).zzb(zzdwVar.zzc);
            if (zzdwVar.zzb.zzh(1)) {
                break;
            }
        }
        return true;
    }

    private final void zzh() {
        boolean z10;
        if (!this.zzi) {
            return;
        }
        if (Thread.currentThread() == this.zzb.zza().getThread()) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdc.zzf(z10);
    }

    public final zzdw zza(Looper looper, zzdu zzduVar) {
        return new zzdw(this.zzd, looper, this.zza, zzduVar, this.zzi);
    }

    public final void zzb(Object obj) {
        synchronized (this.zzg) {
            if (this.zzh) {
                return;
            }
            this.zzd.add(new zzdv(obj));
        }
    }

    public final void zzc() {
        zzh();
        ArrayDeque arrayDeque = this.zzf;
        if (!arrayDeque.isEmpty()) {
            zzdq zzdqVar = this.zzb;
            if (!zzdqVar.zzh(1)) {
                zzdqVar.zzl(zzdqVar.zzb(1));
            }
            ArrayDeque arrayDeque2 = this.zze;
            boolean isEmpty = true ^ arrayDeque2.isEmpty();
            arrayDeque2.addAll(arrayDeque);
            arrayDeque.clear();
            if (!isEmpty) {
                while (!arrayDeque2.isEmpty()) {
                    ((Runnable) arrayDeque2.peekFirst()).run();
                    arrayDeque2.removeFirst();
                }
            }
        }
    }

    public final void zzd(int i10, zzdt zzdtVar) {
        zzh();
        this.zzf.add(new zzds(new CopyOnWriteArraySet(this.zzd), i10, zzdtVar));
    }

    public final void zze() {
        zzh();
        synchronized (this.zzg) {
            this.zzh = true;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.zzd;
        Iterator it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            ((zzdv) it2.next()).zzc(this.zzc);
        }
        copyOnWriteArraySet.clear();
    }

    public final void zzf(Object obj) {
        zzh();
        CopyOnWriteArraySet copyOnWriteArraySet = this.zzd;
        Iterator it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            zzdv zzdvVar = (zzdv) it2.next();
            if (zzdvVar.zza.equals(obj)) {
                zzdvVar.zzc(this.zzc);
                copyOnWriteArraySet.remove(zzdvVar);
            }
        }
    }

    private zzdw(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, zzdg zzdgVar, zzdu zzduVar, boolean z10) {
        this.zza = zzdgVar;
        this.zzd = copyOnWriteArraySet;
        this.zzc = zzduVar;
        this.zzg = new Object();
        this.zze = new ArrayDeque();
        this.zzf = new ArrayDeque();
        this.zzb = zzdgVar.zzd(looper, new zzdr(this));
        this.zzi = z10;
    }
}
