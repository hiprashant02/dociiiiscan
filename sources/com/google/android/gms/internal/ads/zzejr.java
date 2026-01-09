package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.gms.ads.admanager.AppEventListener;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzejr implements AppEventListener, zzcya, zzcwq, zzcvf, zzcvw, com.google.android.gms.ads.internal.client.zza, zzcvc, zzcxo, zzcvs, zzddc {
    final zzdre zza;
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();
    private final AtomicBoolean zzh = new AtomicBoolean(true);
    private final AtomicBoolean zzi = new AtomicBoolean(false);
    private final AtomicBoolean zzj = new AtomicBoolean(false);
    final BlockingQueue zzb = new ArrayBlockingQueue(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zziV)).intValue());

    public zzejr(zzdre zzdreVar) {
        this.zza = zzdreVar;
    }

    private final void zzo() {
        if (this.zzi.get() && this.zzj.get()) {
            BlockingQueue<Pair> blockingQueue = this.zzb;
            for (Pair pair : blockingQueue) {
                zzexz.zza(this.zzd, new zzejc(pair));
            }
            blockingQueue.clear();
            this.zzh.set(false);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkQ)).booleanValue()) {
            zzexz.zza(this.zzc, new zzejp());
        }
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final synchronized void onAppEvent(String str, String str2) {
        if (this.zzh.get()) {
            if (!this.zzb.offer(new Pair(str, str2))) {
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zze("The queue for app events is full, dropping the new event.");
                zzdre zzdreVar = this.zza;
                if (zzdreVar != null) {
                    zzdrd zza = zzdreVar.zza();
                    zza.zzb("action", "dae_action");
                    zza.zzb("dae_name", str);
                    zza.zzb("dae_data", str2);
                    zza.zzj();
                    return;
                }
            }
            return;
        }
        zzexz.zza(this.zzd, new zzejj(str, str2));
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zza() {
        zzexz.zza(this.zzc, new zzeiz());
        zzexz.zza(this.zzg, new zzeja());
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzb() {
        zzexz.zza(this.zzc, new zzejk());
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzc() {
        zzexz.zza(this.zzc, new zzejm());
        zzejn zzejnVar = new zzejn();
        AtomicReference atomicReference = this.zzg;
        zzexz.zza(atomicReference, zzejnVar);
        zzexz.zza(atomicReference, new zzejo());
    }

    @Override // com.google.android.gms.internal.ads.zzddc
    public final void zzdd() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkQ)).booleanValue()) {
            zzexz.zza(this.zzc, new zzejp());
        }
        zzexz.zza(this.zzg, new zzejb());
    }

    @Override // com.google.android.gms.internal.ads.zzcya
    public final void zzdm(zzfbg zzfbgVar) {
        this.zzh.set(true);
        this.zzj.set(false);
    }

    @Override // com.google.android.gms.internal.ads.zzcvf
    public final void zzdz(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzejd zzejdVar = new zzejd(zzeVar);
        AtomicReference atomicReference = this.zzc;
        zzexz.zza(atomicReference, zzejdVar);
        zzexz.zza(atomicReference, new zzeje(zzeVar));
        zzexz.zza(this.zzf, new zzejf(zzeVar));
        this.zzh.set(false);
        this.zzb.clear();
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzbk zzg() {
        return (com.google.android.gms.ads.internal.client.zzbk) this.zzc.get();
    }

    @Override // com.google.android.gms.internal.ads.zzcxo
    public final void zzh(com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzexz.zza(this.zze, new zzejq(zztVar));
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzcl zzi() {
        return (com.google.android.gms.ads.internal.client.zzcl) this.zzd.get();
    }

    public final void zzj(com.google.android.gms.ads.internal.client.zzbk zzbkVar) {
        this.zzc.set(zzbkVar);
    }

    public final void zzk(com.google.android.gms.ads.internal.client.zzbn zzbnVar) {
        this.zzf.set(zzbnVar);
    }

    public final void zzl(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        this.zze.set(zzdqVar);
    }

    public final void zzm(com.google.android.gms.ads.internal.client.zzcl zzclVar) {
        this.zzd.set(zzclVar);
        this.zzi.set(true);
        zzo();
    }

    public final void zzn(com.google.android.gms.ads.internal.client.zzcs zzcsVar) {
        this.zzg.set(zzcsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcvs
    public final void zzr(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzexz.zza(this.zzg, new zzeji(zzeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcvw
    public final void zzs() {
        zzexz.zza(this.zzc, new zzeiy());
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final synchronized void zzt() {
        zzexz.zza(this.zzc, new zzejg());
        zzexz.zza(this.zzf, new zzejh());
        this.zzj.set(true);
        zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzddc
    public final void zzu() {
        zzexz.zza(this.zzc, new zzejl());
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzcya
    public final void zzdl(zzbuy zzbuyVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzdq(zzbvk zzbvkVar, String str, String str2) {
    }
}
