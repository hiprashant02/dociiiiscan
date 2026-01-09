package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzol implements zzmg {
    private final zzdg zza;
    private final zzbj zzb;
    private final zzbk zzc;
    private final zzok zzd;
    private final SparseArray zze;
    private zzdw zzf;
    private zzbh zzg;
    private zzdq zzh;
    private boolean zzi;

    public zzol(zzdg zzdgVar) {
        zzdgVar.getClass();
        this.zza = zzdgVar;
        this.zzf = new zzdw(zzeu.zzz(), zzdgVar, new zznk());
        zzbj zzbjVar = new zzbj();
        this.zzb = zzbjVar;
        this.zzc = new zzbk();
        this.zzd = new zzok(zzbjVar);
        this.zze = new SparseArray();
    }

    public static /* synthetic */ void zzX(zzol zzolVar) {
        zzmh zzV = zzolVar.zzV();
        zzolVar.zzaa(zzV, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new zzml(zzV));
        zzolVar.zzf.zze();
    }

    private final zzmh zzab(zzuy zzuyVar) {
        zzbl zza;
        this.zzg.getClass();
        if (zzuyVar == null) {
            zza = null;
        } else {
            zza = this.zzd.zza(zzuyVar);
        }
        if (zzuyVar != null && zza != null) {
            return zzW(zza, zza.zzn(zzuyVar.zza, this.zzb).zzc, zzuyVar);
        }
        int zze = this.zzg.zze();
        zzbl zzo = this.zzg.zzo();
        if (zze >= zzo.zzc()) {
            zzo = zzbl.zza;
        }
        return zzW(zzo, zze, null);
    }

    private final zzmh zzac(int i10, zzuy zzuyVar) {
        zzbh zzbhVar = this.zzg;
        zzbhVar.getClass();
        if (zzuyVar != null) {
            if (this.zzd.zza(zzuyVar) != null) {
                return zzab(zzuyVar);
            }
            return zzW(zzbl.zza, i10, zzuyVar);
        }
        zzbl zzo = zzbhVar.zzo();
        if (i10 >= zzo.zzc()) {
            zzo = zzbl.zza;
        }
        return zzW(zzo, i10, null);
    }

    private final zzmh zzad() {
        return zzab(this.zzd.zzd());
    }

    private final zzmh zzae() {
        return zzab(this.zzd.zze());
    }

    private final zzmh zzaf(zzba zzbaVar) {
        zzuy zzuyVar;
        if ((zzbaVar instanceof zzii) && (zzuyVar = ((zzii) zzbaVar).zzh) != null) {
            return zzab(zzuyVar);
        }
        return zzV();
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzA(zzhy zzhyVar) {
        zzmh zzae = zzae();
        zzaa(zzae, 1007, new zzmm(zzae, zzhyVar));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzB(zzz zzzVar, zzhz zzhzVar) {
        zzmh zzae = zzae();
        zzaa(zzae, 1009, new zzny(zzae, zzzVar, zzhzVar));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzC(long j10) {
        zzmh zzae = zzae();
        zzaa(zzae, 1010, new zzna(zzae, j10));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzD(Exception exc) {
        zzmh zzae = zzae();
        zzaa(zzae, d9.f23950j, new zzog(zzae, exc));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzE(zzpz zzpzVar) {
        zzmh zzae = zzae();
        zzaa(zzae, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new zznu(zzae, zzpzVar));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzF(zzpz zzpzVar) {
        zzmh zzae = zzae();
        zzaa(zzae, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new zzof(zzae, zzpzVar));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzG(int i10, long j10, long j11) {
        zzmh zzae = zzae();
        zzaa(zzae, 1011, new zzmw(zzae, i10, j10, j11));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzH(int i10, long j10) {
        zzmh zzad = zzad();
        zzaa(zzad, 1018, new zzng(zzad, i10, j10));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzI(Object obj, long j10) {
        zzmh zzae = zzae();
        zzaa(zzae, 26, new zzoc(zzae, obj, j10));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzJ(int i10, int i11, boolean z10) {
        zzmh zzae = zzae();
        zzaa(zzae, IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, new zznj(zzae, i10, i11, z10));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzK(Exception exc) {
        zzmh zzae = zzae();
        zzaa(zzae, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new zzmv(zzae, exc));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzL(String str, long j10, long j11) {
        zzmh zzae = zzae();
        zzaa(zzae, d9.f23952l, new zzoe(zzae, str, j11, j10));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzM(String str) {
        zzmh zzae = zzae();
        zzaa(zzae, 1019, new zznf(zzae, str));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzN(zzhy zzhyVar) {
        zzmh zzad = zzad();
        zzaa(zzad, 1020, new zzns(zzad, zzhyVar));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzO(zzhy zzhyVar) {
        zzmh zzae = zzae();
        zzaa(zzae, 1015, new zzoa(zzae, zzhyVar));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzP(long j10, int i10) {
        zzmh zzad = zzad();
        zzaa(zzad, 1021, new zznm(zzad, j10, i10));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzQ(zzz zzzVar, zzhz zzhzVar) {
        zzmh zzae = zzae();
        zzaa(zzae, 1017, new zznt(zzae, zzzVar, zzhzVar));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzR() {
        zzdq zzdqVar = this.zzh;
        zzdc.zzb(zzdqVar);
        zzdqVar.zzi(new zzob(this));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzS(zzmj zzmjVar) {
        this.zzf.zzf(zzmjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzT(zzbh zzbhVar, Looper looper) {
        zzfww zzfwwVar;
        boolean z10 = true;
        if (this.zzg != null) {
            zzfwwVar = this.zzd.zzb;
            if (!zzfwwVar.isEmpty()) {
                z10 = false;
            }
        }
        zzdc.zzf(z10);
        zzbhVar.getClass();
        this.zzg = zzbhVar;
        this.zzh = this.zza.zzd(looper, null);
        this.zzf = this.zzf.zza(looper, new zzmy(this, zzbhVar));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzU(List list, zzuy zzuyVar) {
        zzbh zzbhVar = this.zzg;
        zzbhVar.getClass();
        this.zzd.zzh(list, zzuyVar, zzbhVar);
    }

    protected final zzmh zzV() {
        return zzab(this.zzd.zzb());
    }

    protected final zzmh zzW(zzbl zzblVar, int i10, zzuy zzuyVar) {
        zzuy zzuyVar2;
        boolean z10 = true;
        if (true == zzblVar.zzo()) {
            zzuyVar2 = null;
        } else {
            zzuyVar2 = zzuyVar;
        }
        long zzb = this.zza.zzb();
        if (!zzblVar.equals(this.zzg.zzo()) || i10 != this.zzg.zze()) {
            z10 = false;
        }
        long j10 = 0;
        if (zzuyVar2 != null && zzuyVar2.zzb()) {
            if (z10 && this.zzg.zzc() == zzuyVar2.zzb && this.zzg.zzd() == zzuyVar2.zzc) {
                j10 = this.zzg.zzl();
            }
        } else if (z10) {
            j10 = this.zzg.zzk();
        } else if (!zzblVar.zzo()) {
            long j11 = zzblVar.zze(i10, this.zzc, 0L).zzl;
            j10 = zzeu.zzv(0L);
        }
        return new zzmh(zzb, zzblVar, i10, zzuyVar2, j10, this.zzg.zzo(), this.zzg.zze(), this.zzd.zzb(), this.zzg.zzl(), this.zzg.zzn());
    }

    @Override // com.google.android.gms.internal.ads.zzzc
    public final void zzZ(int i10, long j10, long j11) {
        zzmh zzab = zzab(this.zzd.zzc());
        zzaa(zzab, 1006, new zzmt(zzab, i10, j10, j11));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zza(int i10) {
        zzmh zzae = zzae();
        zzaa(zzae, 21, new zznv(zzae, i10));
    }

    protected final void zzaa(zzmh zzmhVar, int i10, zzdt zzdtVar) {
        this.zze.put(i10, zzmhVar);
        zzdw zzdwVar = this.zzf;
        zzdwVar.zzd(i10, zzdtVar);
        zzdwVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzag(int i10, zzuy zzuyVar, zzuu zzuuVar) {
        zzmh zzac = zzac(i10, zzuyVar);
        zzaa(zzac, 1004, new zznl(zzac, zzuuVar));
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzah(int i10, zzuy zzuyVar, zzup zzupVar, zzuu zzuuVar) {
        zzmh zzac = zzac(i10, zzuyVar);
        zzaa(zzac, 1002, new zznn(zzac, zzupVar, zzuuVar));
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzai(int i10, zzuy zzuyVar, zzup zzupVar, zzuu zzuuVar) {
        zzmh zzac = zzac(i10, zzuyVar);
        zzaa(zzac, 1001, new zznr(zzac, zzupVar, zzuuVar));
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzaj(int i10, zzuy zzuyVar, zzup zzupVar, zzuu zzuuVar, IOException iOException, boolean z10) {
        zzmh zzac = zzac(i10, zzuyVar);
        zzaa(zzac, 1003, new zzmx(zzac, zzupVar, zzuuVar, iOException, z10));
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    public final void zzak(int i10, zzuy zzuyVar, zzup zzupVar, zzuu zzuuVar, int i11) {
        zzmh zzac = zzac(i10, zzuyVar);
        zzaa(zzac, 1000, new zzoj(zzac, zzupVar, zzuuVar, i11));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzb(zzbd zzbdVar) {
        zzmh zzV = zzV();
        zzaa(zzV, 13, new zzmp(zzV, zzbdVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzc(boolean z10) {
        zzmh zzV = zzV();
        zzaa(zzV, 3, new zzmn(zzV, z10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzd(boolean z10) {
        zzmh zzV = zzV();
        zzaa(zzV, 7, new zznb(zzV, z10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zze(zzap zzapVar, int i10) {
        zzmh zzV = zzV();
        zzaa(zzV, 1, new zzmr(zzV, zzapVar, i10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzf(zzat zzatVar) {
        zzmh zzV = zzV();
        zzaa(zzV, 14, new zzoh(zzV, zzatVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzg(boolean z10, int i10) {
        zzmh zzV = zzV();
        zzaa(zzV, 5, new zzni(zzV, z10, i10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzh(zzbb zzbbVar) {
        zzmh zzV = zzV();
        zzaa(zzV, 12, new zzmk(zzV, zzbbVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzi(int i10) {
        zzmh zzV = zzV();
        zzaa(zzV, 4, new zznq(zzV, i10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzj(int i10) {
        zzmh zzV = zzV();
        zzaa(zzV, 6, new zzne(zzV, i10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzk(zzba zzbaVar) {
        zzmh zzaf = zzaf(zzbaVar);
        zzaa(zzaf, 10, new zzno(zzaf, zzbaVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzl(zzba zzbaVar) {
        zzmh zzaf = zzaf(zzbaVar);
        zzaa(zzaf, 10, new zznh(zzaf, zzbaVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzm(boolean z10, int i10) {
        zzmh zzV = zzV();
        zzaa(zzV, -1, new zzmz(zzV, z10, i10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzn(zzbf zzbfVar, zzbf zzbfVar2, int i10) {
        if (i10 == 1) {
            this.zzi = false;
            i10 = 1;
        }
        zzok zzokVar = this.zzd;
        zzbh zzbhVar = this.zzg;
        zzbhVar.getClass();
        zzokVar.zzg(zzbhVar);
        zzmh zzV = zzV();
        zzaa(zzV, 11, new zznz(zzV, i10, zzbfVar, zzbfVar2));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzo(boolean z10) {
        zzmh zzae = zzae();
        zzaa(zzae, 23, new zzms(zzae, z10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzp(int i10, int i11) {
        zzmh zzae = zzae();
        zzaa(zzae, 24, new zzoi(zzae, i10, i11));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzq(zzbl zzblVar, int i10) {
        zzbh zzbhVar = this.zzg;
        zzbhVar.getClass();
        this.zzd.zzi(zzbhVar);
        zzmh zzV = zzV();
        zzaa(zzV, 0, new zzmq(zzV, i10));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzr(zzbt zzbtVar) {
        zzmh zzV = zzV();
        zzaa(zzV, 2, new zznc(zzV, zzbtVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzs(zzcd zzcdVar) {
        zzmh zzae = zzae();
        zzaa(zzae, 25, new zznw(zzae, zzcdVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbe
    public final void zzt(float f10) {
        zzmh zzae = zzae();
        zzaa(zzae, 22, new zzmu(zzae, f10));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzu(zzmj zzmjVar) {
        this.zzf.zzb(zzmjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzv() {
        if (!this.zzi) {
            zzmh zzV = zzV();
            this.zzi = true;
            zzaa(zzV, -1, new zznx(zzV));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzw(Exception exc) {
        zzmh zzae = zzae();
        zzaa(zzae, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new zzod(zzae, exc));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzx(String str, long j10, long j11) {
        zzmh zzae = zzae();
        zzaa(zzae, 1008, new zznd(zzae, str, j11, j10));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzy(String str) {
        zzmh zzae = zzae();
        zzaa(zzae, TTAdConstant.IMAGE_MODE_1012, new zzmo(zzae, str));
    }

    @Override // com.google.android.gms.internal.ads.zzmg
    public final void zzz(zzhy zzhyVar) {
        zzmh zzad = zzad();
        zzaa(zzad, d9.f23949i, new zznp(zzad, zzhyVar));
    }
}
