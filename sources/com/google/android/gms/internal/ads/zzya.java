package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzya extends zzbq {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private final SparseArray zzh;
    private final SparseBooleanArray zzi;

    public zzya() {
        this.zzh = new SparseArray();
        this.zzi = new SparseBooleanArray();
        this.zza = true;
        this.zzb = true;
        this.zzc = true;
        this.zzd = true;
        this.zze = true;
        this.zzf = true;
        this.zzg = true;
    }

    public static /* bridge */ /* synthetic */ boolean zzA(zzya zzyaVar) {
        return zzyaVar.zzb;
    }

    public static /* bridge */ /* synthetic */ boolean zzB(zzya zzyaVar) {
        return zzyaVar.zze;
    }

    public static /* bridge */ /* synthetic */ boolean zzC(zzya zzyaVar) {
        return zzyaVar.zzc;
    }

    public static /* bridge */ /* synthetic */ boolean zzD(zzya zzyaVar) {
        return zzyaVar.zzf;
    }

    public static /* bridge */ /* synthetic */ boolean zzE(zzya zzyaVar) {
        return zzyaVar.zza;
    }

    public static /* bridge */ /* synthetic */ SparseArray zzu(zzya zzyaVar) {
        return zzyaVar.zzh;
    }

    public static /* bridge */ /* synthetic */ SparseBooleanArray zzv(zzya zzyaVar) {
        return zzyaVar.zzi;
    }

    public static /* bridge */ /* synthetic */ boolean zzy(zzya zzyaVar) {
        return zzyaVar.zzd;
    }

    public static /* bridge */ /* synthetic */ boolean zzz(zzya zzyaVar) {
        return zzyaVar.zzg;
    }

    public final zzya zzw(zzbr zzbrVar) {
        super.zzj(zzbrVar);
        return this;
    }

    public final zzya zzx(int i10, boolean z10) {
        SparseBooleanArray sparseBooleanArray = this.zzi;
        if (sparseBooleanArray.get(i10) != z10) {
            if (z10) {
                sparseBooleanArray.put(i10, true);
            } else {
                sparseBooleanArray.delete(i10);
            }
        }
        return this;
    }

    public /* synthetic */ zzya(zzyb zzybVar, zzym zzymVar) {
        super(zzybVar);
        SparseArray sparseArray;
        SparseBooleanArray sparseBooleanArray;
        this.zza = zzybVar.zzG;
        this.zzb = zzybVar.zzI;
        this.zzc = zzybVar.zzK;
        this.zzd = zzybVar.zzP;
        this.zze = zzybVar.zzQ;
        this.zzf = zzybVar.zzR;
        this.zzg = zzybVar.zzT;
        sparseArray = zzybVar.zzV;
        SparseArray sparseArray2 = new SparseArray();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            sparseArray2.put(sparseArray.keyAt(i10), new HashMap((Map) sparseArray.valueAt(i10)));
        }
        this.zzh = sparseArray2;
        sparseBooleanArray = zzybVar.zzW;
        this.zzi = sparseBooleanArray.clone();
    }
}
