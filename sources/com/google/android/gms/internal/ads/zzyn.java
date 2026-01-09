package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzyn extends zzys implements zzlw {
    public static final /* synthetic */ int zzb = 0;
    private static final zzfyh zzc = zzfyh.zzb(new zzxn());
    public final Context zza;
    private final Object zzd;
    private zzyb zze;
    private zzyf zzf;
    private zze zzg;
    private final zzxj zzh;

    public zzyn(Context context) {
        Context context2;
        zzxj zzxjVar = new zzxj();
        zzyb zzybVar = zzyb.zzF;
        this.zzd = new Object();
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.zza = context2;
        this.zzh = zzxjVar;
        if (zzybVar instanceof zzyb) {
            this.zze = zzybVar;
        } else {
            zzya zzyaVar = new zzya(zzybVar, null);
            zzyaVar.zzw(zzybVar);
            this.zze = new zzyb(zzyaVar);
        }
        this.zzg = zze.zza;
        if (this.zze.zzQ && context == null) {
            zzdx.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ int zzb(int i10, int i11) {
        if (i10 != 0 && i10 == i11) {
            return Integer.MAX_VALUE;
        }
        return Integer.bitCount(i10 & i11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int zzc(zzz zzzVar, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(zzzVar.zzd)) {
            return 4;
        }
        String zzh = zzh(str);
        String zzh2 = zzh(zzzVar.zzd);
        if (zzh2 != null && zzh != null) {
            if (!zzh2.startsWith(zzh) && !zzh.startsWith(zzh2)) {
                int i10 = zzeu.zza;
                if (!zzh2.split(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, 2)[0].equals(zzh.split(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, 2)[0])) {
                    return 0;
                }
                return 2;
            }
            return 3;
        } else if (!z10 || zzh2 != null) {
            return 0;
        } else {
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String zzh(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "und")) {
            return str;
        }
        return null;
    }

    public static /* synthetic */ boolean zzm(zzyn zzynVar, zzyb zzybVar, zzz zzzVar) {
        zzyf zzyfVar;
        zzyf zzyfVar2;
        if (!zzybVar.zzQ) {
            return true;
        }
        int i10 = zzzVar.zzE;
        char c10 = 65535;
        if (i10 == -1 || i10 <= 2) {
            return true;
        }
        String str = zzzVar.zzo;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 187078296:
                    if (str.equals("audio/ac3")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1504578661:
                    if (str.equals("audio/eac3")) {
                        c10 = 1;
                        break;
                    }
                    break;
            }
            if ((c10 == 0 || c10 == 1 || c10 == 2 || c10 == 3) && (zzeu.zza < 32 || (zzyfVar2 = zzynVar.zzf) == null || !zzyfVar2.zze())) {
                return true;
            }
        }
        if (zzeu.zza < 32 || (zzyfVar = zzynVar.zzf) == null || !zzyfVar.zze() || !zzyfVar.zzc() || !zzynVar.zzf.zzd()) {
            return false;
        }
        if (zzynVar.zzf.zzb(zzynVar.zzg, zzzVar)) {
            return true;
        }
        return false;
    }

    private static void zzt(zzxd zzxdVar, zzbr zzbrVar, Map map) {
        for (int i10 = 0; i10 < zzxdVar.zzb; i10++) {
            if (((zzbn) zzbrVar.zzD.get(zzxdVar.zzb(i10))) != null) {
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzu() {
        boolean z10;
        zzyf zzyfVar;
        synchronized (this.zzd) {
            z10 = false;
            if (this.zze.zzQ && zzeu.zza >= 32 && (zzyfVar = this.zzf) != null && zzyfVar.zze()) {
                z10 = true;
            }
        }
        if (z10) {
            zzs();
        }
    }

    private static final Pair zzv(int i10, zzyr zzyrVar, int[][][] iArr, zzyh zzyhVar, Comparator comparator) {
        RandomAccess randomAccess;
        boolean z10;
        zzyr zzyrVar2 = zzyrVar;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < 2) {
            if (i10 == zzyrVar2.zzc(i11)) {
                zzxd zzd = zzyrVar2.zzd(i11);
                for (int i12 = 0; i12 < zzd.zzb; i12++) {
                    zzbm zzb2 = zzd.zzb(i12);
                    List zza = zzyhVar.zza(i11, zzb2, iArr[i11][i12]);
                    int i13 = zzb2.zza;
                    boolean[] zArr = new boolean[i13];
                    int i14 = 0;
                    while (i14 < i13) {
                        int i15 = i14 + 1;
                        zzyi zzyiVar = (zzyi) zza.get(i14);
                        int zzb3 = zzyiVar.zzb();
                        if (!zArr[i14] && zzb3 != 0) {
                            if (zzb3 == 1) {
                                randomAccess = zzfww.zzo(zzyiVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzyiVar);
                                for (int i16 = i15; i16 < i13; i16++) {
                                    zzyi zzyiVar2 = (zzyi) zza.get(i16);
                                    if (zzyiVar2.zzb() == 2 && zzyiVar.zzc(zzyiVar2)) {
                                        arrayList2.add(zzyiVar2);
                                        z10 = true;
                                        zArr[i16] = true;
                                    } else {
                                        z10 = true;
                                    }
                                }
                                randomAccess = arrayList2;
                            }
                            arrayList.add(randomAccess);
                        }
                        i14 = i15;
                    }
                }
            }
            i11++;
            zzyrVar2 = zzyrVar;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((zzyi) list.get(i17)).zzc;
        }
        zzyi zzyiVar3 = (zzyi) list.get(0);
        return Pair.create(new zzyo(zzyiVar3.zzb, iArr2, 0), Integer.valueOf(zzyiVar3.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzlw
    public final void zza(zzlu zzluVar) {
        synchronized (this.zzd) {
            boolean z10 = this.zze.zzU;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzys
    protected final Pair zzd(zzyr zzyrVar, int[][][] iArr, int[] iArr2, zzuy zzuyVar, zzbl zzblVar) {
        zzyb zzybVar;
        int i10;
        boolean z10;
        String str;
        Point point;
        Pair pair;
        String str2;
        zzly zzlyVar;
        int[] iArr3;
        int length;
        zzyp zza;
        zzyo zzyoVar;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        Context context2;
        synchronized (this.zzd) {
            zzybVar = this.zze;
        }
        if (zzybVar.zzQ && zzeu.zza >= 32 && this.zzf == null) {
            this.zzf = new zzyf(this.zza, this);
        }
        int i11 = 2;
        zzyo[] zzyoVarArr = new zzyo[2];
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i10 = 1;
            if (i13 < 2) {
                if (zzyrVar.zzc(i13) == 2 && zzyrVar.zzd(i13).zzb > 0) {
                    z10 = true;
                    break;
                }
                i13++;
            } else {
                z10 = false;
                break;
            }
        }
        Pair zzv = zzv(1, zzyrVar, iArr, new zzxs(this, zzybVar, z10, iArr2), new zzxt());
        if (zzv != null) {
            zzyoVarArr[((Integer) zzv.second).intValue()] = (zzyo) zzv.first;
        }
        if (zzv == null) {
            str = null;
        } else {
            Object obj = zzv.first;
            str = ((zzyo) obj).zza.zzb(((zzyo) obj).zzb[0]).zzd;
        }
        int i14 = zzybVar.zzu.zzb;
        if (zzybVar.zzk && (context2 = this.zza) != null) {
            point = zzeu.zzw(context2);
        } else {
            point = null;
        }
        Pair zzv2 = zzv(2, zzyrVar, iArr, new zzxq(zzybVar, str, iArr2, point), new zzxr());
        int i15 = 4;
        if (zzv2 == null) {
            pair = zzv(4, zzyrVar, iArr, new zzxo(zzybVar), new zzxp());
        } else {
            pair = null;
        }
        if (pair != null) {
            zzyoVarArr[((Integer) pair.second).intValue()] = (zzyo) pair.first;
        } else if (zzv2 != null) {
            zzyoVarArr[((Integer) zzv2.second).intValue()] = (zzyo) zzv2.first;
        }
        if (zzybVar.zzx && (context = this.zza) != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
            int i16 = zzeu.zza;
            str2 = locale.toLanguageTag();
        } else {
            str2 = null;
        }
        int i17 = 3;
        Pair zzv3 = zzv(3, zzyrVar, iArr, new zzxv(zzybVar, str, str2), new zzxw());
        if (zzv3 != null) {
            zzyoVarArr[((Integer) zzv3.second).intValue()] = (zzyo) zzv3.first;
        }
        int i18 = 0;
        while (i18 < i11) {
            int zzc2 = zzyrVar.zzc(i18);
            if (zzc2 != i11 && zzc2 != i10 && zzc2 != i17 && zzc2 != i15) {
                zzxd zzd = zzyrVar.zzd(i18);
                int[][] iArr4 = iArr[i18];
                int i19 = i12;
                int i20 = i19;
                zzbm zzbmVar = null;
                zzxz zzxzVar = null;
                while (i19 < zzd.zzb) {
                    zzbm zzb2 = zzd.zzb(i19);
                    int[] iArr5 = iArr4[i19];
                    zzxz zzxzVar2 = zzxzVar;
                    for (int i21 = i12; i21 < zzb2.zza; i21++) {
                        if (zzlv.zza(iArr5[i21], zzybVar.zzR)) {
                            zzxz zzxzVar3 = new zzxz(zzb2.zzb(i21), iArr5[i21]);
                            if (zzxzVar2 == null || zzxzVar3.compareTo(zzxzVar2) > 0) {
                                zzxzVar2 = zzxzVar3;
                                zzbmVar = zzb2;
                                i20 = i21;
                            }
                        }
                    }
                    i19++;
                    zzxzVar = zzxzVar2;
                    i12 = 0;
                }
                if (zzbmVar == null) {
                    zzyoVar = null;
                } else {
                    zzyoVar = new zzyo(zzbmVar, new int[]{i20}, 0);
                }
                zzyoVarArr[i18] = zzyoVar;
            }
            i18++;
            i11 = 2;
            i12 = 0;
            i17 = 3;
            i10 = 1;
            i15 = 4;
        }
        HashMap hashMap = new HashMap();
        int i22 = 2;
        for (int i23 = 0; i23 < 2; i23++) {
            zzt(zzyrVar.zzd(i23), zzybVar, hashMap);
        }
        zzt(zzyrVar.zze(), zzybVar, hashMap);
        for (int i24 = 0; i24 < 2; i24++) {
            if (((zzbn) hashMap.get(Integer.valueOf(zzyrVar.zzc(i24)))) != null) {
                throw null;
            }
        }
        int i25 = 0;
        while (i25 < i22) {
            zzxd zzd2 = zzyrVar.zzd(i25);
            if (zzybVar.zzf(i25, zzd2)) {
                if (zzybVar.zzd(i25, zzd2) == null) {
                    zzyoVarArr[i25] = null;
                } else {
                    throw null;
                }
            }
            i25++;
            i22 = 2;
        }
        int i26 = 0;
        for (int i27 = i22; i26 < i27; i27 = 2) {
            int zzc3 = zzyrVar.zzc(i26);
            if (zzybVar.zze(i26) || zzybVar.zzE.contains(Integer.valueOf(zzc3))) {
                zzyoVarArr[i26] = null;
            }
            i26++;
        }
        zzxj zzxjVar = this.zzh;
        zzzd zzq = zzq();
        zzfww zzh = zzxk.zzh(zzyoVarArr);
        int i28 = 2;
        zzyp[] zzypVarArr = new zzyp[2];
        int i29 = 0;
        while (i29 < i28) {
            zzyo zzyoVar2 = zzyoVarArr[i29];
            if (zzyoVar2 != null && (length = (iArr3 = zzyoVar2.zzb).length) != 0) {
                if (length == 1) {
                    zza = new zzyq(zzyoVar2.zza, iArr3[0], 0, 0, null);
                } else {
                    zza = zzxjVar.zza(zzyoVar2.zza, iArr3, 0, zzq, (zzfww) zzh.get(i29));
                }
                zzypVarArr[i29] = zza;
            }
            i29++;
            i28 = 2;
        }
        zzly[] zzlyVarArr = new zzly[i28];
        for (int i30 = 0; i30 < i28; i30++) {
            int zzc4 = zzyrVar.zzc(i30);
            if (!zzybVar.zze(i30) && !zzybVar.zzE.contains(Integer.valueOf(zzc4)) && (zzyrVar.zzc(i30) == -2 || zzypVarArr[i30] != null)) {
                zzlyVar = zzly.zza;
            } else {
                zzlyVar = null;
            }
            zzlyVarArr[i30] = zzlyVar;
        }
        return Pair.create(zzlyVarArr, zzypVarArr);
    }

    public final zzyb zzf() {
        zzyb zzybVar;
        synchronized (this.zzd) {
            zzybVar = this.zze;
        }
        return zzybVar;
    }

    @Override // com.google.android.gms.internal.ads.zzyv
    public final void zzj() {
        zzyf zzyfVar;
        if (zzeu.zza >= 32 && (zzyfVar = this.zzf) != null) {
            zzyfVar.zza();
        }
        super.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzyv
    public final void zzk(zze zzeVar) {
        if (this.zzg.equals(zzeVar)) {
            return;
        }
        this.zzg = zzeVar;
        zzu();
    }

    public final void zzl(zzya zzyaVar) {
        boolean z10;
        zzyb zzybVar = new zzyb(zzyaVar);
        synchronized (this.zzd) {
            z10 = !this.zze.equals(zzybVar);
            this.zze = zzybVar;
        }
        if (z10) {
            if (zzybVar.zzQ && this.zza == null) {
                zzdx.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            zzs();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzyv
    public final boolean zzn() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzyv
    public final zzlw zze() {
        return this;
    }
}
