package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzug extends zztx {
    private final HashMap zza = new HashMap();
    private Handler zzb;
    private zzhe zzc;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void zzA(Object obj, zzva zzvaVar, zzbl zzblVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzB(Object obj, zzva zzvaVar) {
        HashMap hashMap = this.zza;
        zzdc.zzd(!hashMap.containsKey(obj));
        zzuz zzudVar = new zzud(this, obj);
        zzue zzueVar = new zzue(this, obj);
        hashMap.put(obj, new zzuf(zzvaVar, zzudVar, zzueVar));
        Handler handler = this.zzb;
        handler.getClass();
        zzvaVar.zzh(handler, zzueVar);
        Handler handler2 = this.zzb;
        handler2.getClass();
        zzvaVar.zzg(handler2, zzueVar);
        zzvaVar.zzm(zzudVar, this.zzc, zzb());
        if (!zzu()) {
            zzvaVar.zzi(zzudVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztx
    protected final void zzj() {
        for (zzuf zzufVar : this.zza.values()) {
            zzufVar.zza.zzi(zzufVar.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zztx
    protected final void zzl() {
        for (zzuf zzufVar : this.zza.values()) {
            zzufVar.zza.zzk(zzufVar.zzb);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zztx
    public void zzn(zzhe zzheVar) {
        this.zzc = zzheVar;
        this.zzb = zzeu.zzy(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zztx
    public void zzq() {
        HashMap hashMap = this.zza;
        for (zzuf zzufVar : hashMap.values()) {
            zzva zzvaVar = zzufVar.zza;
            zzvaVar.zzp(zzufVar.zzb);
            zzue zzueVar = zzufVar.zzc;
            zzvaVar.zzs(zzueVar);
            zzvaVar.zzr(zzueVar);
        }
        hashMap.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int zzw(Object obj, int i10) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzuy zzy(Object obj, zzuy zzuyVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzva
    public void zzz() {
        for (zzuf zzufVar : this.zza.values()) {
            zzufVar.zza.zzz();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long zzx(Object obj, long j10, zzuy zzuyVar) {
        return j10;
    }
}
