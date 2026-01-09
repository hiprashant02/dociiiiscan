package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.d9;
import java.util.Map;
import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzyb extends zzbr {
    public static final zzyb zzF = new zzyb(new zzya());
    public final boolean zzG;
    public final boolean zzH;
    public final boolean zzI;
    public final boolean zzJ;
    public final boolean zzK;
    public final boolean zzL;
    public final boolean zzM;
    public final boolean zzN;
    public final boolean zzO;
    public final boolean zzP;
    public final boolean zzQ;
    public final boolean zzR;
    public final boolean zzS;
    public final boolean zzT;
    public final boolean zzU;
    private final SparseArray zzV;
    private final SparseBooleanArray zzW;

    static {
        int i10 = zzeu.zza;
        Integer.toString(1000, 36);
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
        Integer.toString(1007, 36);
        Integer.toString(1008, 36);
        Integer.toString(1009, 36);
        Integer.toString(1010, 36);
        Integer.toString(1011, 36);
        Integer.toString(TTAdConstant.IMAGE_MODE_1012, 36);
        Integer.toString(d9.f23949i, 36);
        Integer.toString(d9.f23950j, 36);
        Integer.toString(1015, 36);
        Integer.toString(d9.f23952l, 36);
        Integer.toString(1017, 36);
        Integer.toString(1018, 36);
    }

    @Override // com.google.android.gms.internal.ads.zzbr
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzyb.class == obj.getClass()) {
            zzyb zzybVar = (zzyb) obj;
            if (super.equals(zzybVar) && this.zzG == zzybVar.zzG && this.zzI == zzybVar.zzI && this.zzK == zzybVar.zzK && this.zzP == zzybVar.zzP && this.zzQ == zzybVar.zzQ && this.zzR == zzybVar.zzR && this.zzT == zzybVar.zzT) {
                SparseBooleanArray sparseBooleanArray = this.zzW;
                SparseBooleanArray sparseBooleanArray2 = zzybVar.zzW;
                int size = sparseBooleanArray.size();
                if (sparseBooleanArray2.size() == size) {
                    int i10 = 0;
                    while (true) {
                        if (i10 < size) {
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                                break;
                            }
                            i10++;
                        } else {
                            SparseArray sparseArray = this.zzV;
                            SparseArray sparseArray2 = zzybVar.zzV;
                            int size2 = sparseArray.size();
                            if (sparseArray2.size() == size2) {
                                for (int i11 = 0; i11 < size2; i11++) {
                                    int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i11));
                                    if (indexOfKey >= 0) {
                                        Map map = (Map) sparseArray.valueAt(i11);
                                        Map map2 = (Map) sparseArray2.valueAt(indexOfKey);
                                        if (map2.size() == map.size()) {
                                            for (Map.Entry entry : map.entrySet()) {
                                                zzxd zzxdVar = (zzxd) entry.getKey();
                                                if (map2.containsKey(zzxdVar)) {
                                                    if (!Objects.equals(entry.getValue(), map2.get(zzxdVar))) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbr
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.zzG ? 1 : 0)) * 961) + (this.zzI ? 1 : 0)) * 961) + (this.zzK ? 1 : 0)) * 28629151) + (this.zzP ? 1 : 0)) * 31) + (this.zzQ ? 1 : 0)) * 31) + (this.zzR ? 1 : 0)) * 961) + (this.zzT ? 1 : 0)) * 31;
    }

    public final zzya zzc() {
        return new zzya(this, null);
    }

    @Deprecated
    public final zzyc zzd(int i10, zzxd zzxdVar) {
        Map map = (Map) this.zzV.get(i10);
        if (map != null) {
            return (zzyc) map.get(zzxdVar);
        }
        return null;
    }

    public final boolean zze(int i10) {
        return this.zzW.get(i10);
    }

    @Deprecated
    public final boolean zzf(int i10, zzxd zzxdVar) {
        Map map = (Map) this.zzV.get(i10);
        if (map != null && map.containsKey(zzxdVar)) {
            return true;
        }
        return false;
    }

    private zzyb(zzya zzyaVar) {
        super(zzyaVar);
        this.zzG = zzya.zzE(zzyaVar);
        this.zzH = false;
        this.zzI = zzya.zzA(zzyaVar);
        this.zzJ = false;
        this.zzK = zzya.zzC(zzyaVar);
        this.zzL = false;
        this.zzM = false;
        this.zzN = false;
        this.zzO = false;
        this.zzP = zzya.zzy(zzyaVar);
        this.zzQ = zzya.zzB(zzyaVar);
        this.zzR = zzya.zzD(zzyaVar);
        this.zzS = false;
        this.zzT = zzya.zzz(zzyaVar);
        this.zzU = false;
        this.zzV = zzya.zzu(zzyaVar);
        this.zzW = zzya.zzv(zzyaVar);
    }
}
