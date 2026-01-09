package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.Pair;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzakx {
    public final String zza;
    public final String zzb;
    public final boolean zzc;
    public final long zzd;
    public final long zze;
    public final zzald zzf;
    public final String zzg;
    public final String zzh;
    public final zzakx zzi;
    private final String[] zzj;
    private final HashMap zzk;
    private final HashMap zzl;
    private List zzm;

    private zzakx(String str, String str2, long j10, long j11, zzald zzaldVar, String[] strArr, String str3, String str4, zzakx zzakxVar) {
        boolean z10;
        this.zza = str;
        this.zzb = str2;
        this.zzh = str4;
        this.zzf = zzaldVar;
        this.zzj = strArr;
        if (str2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.zzc = z10;
        this.zzd = j10;
        this.zze = j11;
        str3.getClass();
        this.zzg = str3;
        this.zzi = zzakxVar;
        this.zzk = new HashMap();
        this.zzl = new HashMap();
    }

    public static zzakx zzb(String str, long j10, long j11, zzald zzaldVar, String[] strArr, String str2, String str3, zzakx zzakxVar) {
        return new zzakx(str, null, j10, j11, zzaldVar, strArr, str2, str3, zzakxVar);
    }

    public static zzakx zzc(String str) {
        return new zzakx(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", TokenAuthenticationScheme.SCHEME_DELIMITER).replaceAll("[ \t\\x0B\f\r]+", TokenAuthenticationScheme.SCHEME_DELIMITER), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static SpannableStringBuilder zzi(String str, Map map) {
        if (!map.containsKey(str)) {
            zzcs zzcsVar = new zzcs();
            zzcsVar.zzl(new SpannableStringBuilder());
            map.put(str, zzcsVar);
        }
        CharSequence zzq = ((zzcs) map.get(str)).zzq();
        zzq.getClass();
        return (SpannableStringBuilder) zzq;
    }

    private final void zzj(TreeSet treeSet, boolean z10) {
        String str = this.zza;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z10 || equals || (equals2 && this.zzh != null)) {
            long j10 = this.zzd;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.zze;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.zzm != null) {
            for (int i10 = 0; i10 < this.zzm.size(); i10++) {
                zzakx zzakxVar = (zzakx) this.zzm.get(i10);
                boolean z11 = true;
                if (!z10 && !equals) {
                    z11 = false;
                }
                zzakxVar.zzj(treeSet, z11);
            }
        }
    }

    private final void zzk(long j10, String str, List list) {
        String str2;
        String str3 = this.zzg;
        if (true != "".equals(str3)) {
            str = str3;
        }
        if (zzg(j10) && "div".equals(this.zza) && (str2 = this.zzh) != null) {
            list.add(new Pair(str, str2));
            return;
        }
        for (int i10 = 0; i10 < zza(); i10++) {
            zzd(i10).zzk(j10, str, list);
        }
    }

    private final void zzl(long j10, Map map, Map map2, String str, Map map3) {
        String str2;
        int i10;
        Iterator it2;
        zzakx zzakxVar;
        int i11;
        zzald zza;
        boolean z10;
        int i12;
        int i13;
        if (zzg(j10)) {
            String str3 = this.zzg;
            if (true != "".equals(str3)) {
                str2 = str3;
            } else {
                str2 = str;
            }
            Iterator it3 = this.zzl.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                String str4 = (String) entry.getKey();
                HashMap hashMap = this.zzk;
                if (hashMap.containsKey(str4)) {
                    i10 = ((Integer) hashMap.get(str4)).intValue();
                } else {
                    i10 = 0;
                }
                int intValue = ((Integer) entry.getValue()).intValue();
                if (i10 != intValue) {
                    zzcs zzcsVar = (zzcs) map3.get(str4);
                    zzcsVar.getClass();
                    zzalb zzalbVar = (zzalb) map2.get(str2);
                    zzalbVar.getClass();
                    int i14 = zzalbVar.zzj;
                    zzald zza2 = zzalc.zza(this.zzf, this.zzj, map);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) zzcsVar.zzq();
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        zzcsVar.zzl(spannableStringBuilder);
                    }
                    if (zza2 != null) {
                        zzakx zzakxVar2 = this.zzi;
                        if (zza2.zzh() != -1) {
                            spannableStringBuilder.setSpan(new StyleSpan(zza2.zzh()), i10, intValue, 33);
                        }
                        if (zza2.zzM()) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, intValue, 33);
                        }
                        if (zza2.zzN()) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, intValue, 33);
                        }
                        if (zza2.zzL()) {
                            zzcz.zzb(spannableStringBuilder, new ForegroundColorSpan(zza2.zzd()), i10, intValue, 33);
                        }
                        if (zza2.zzK()) {
                            zzcz.zzb(spannableStringBuilder, new BackgroundColorSpan(zza2.zzc()), i10, intValue, 33);
                        }
                        if (zza2.zzG() != null) {
                            zzcz.zzb(spannableStringBuilder, new TypefaceSpan(zza2.zzG()), i10, intValue, 33);
                        }
                        if (zza2.zzk() != null) {
                            zzakw zzk = zza2.zzk();
                            zzk.getClass();
                            int i15 = zzk.zza;
                            it2 = it3;
                            if (i15 == -1) {
                                if (i14 != 2 && i14 != 1) {
                                    i13 = 1;
                                } else {
                                    i13 = 3;
                                }
                                i15 = i13;
                                i12 = 1;
                            } else {
                                i12 = zzk.zzb;
                            }
                            int i16 = zzk.zzc;
                            if (i16 == -2) {
                                i16 = 1;
                            }
                            zzcz.zzb(spannableStringBuilder, new zzda(i15, i12, i16), i10, intValue, 33);
                        } else {
                            it2 = it3;
                        }
                        int zzg = zza2.zzg();
                        if (zzg != 2) {
                            if (zzg == 3 || zzg == 4) {
                                spannableStringBuilder.setSpan(new zzakv(), i10, intValue, 33);
                            }
                        } else {
                            while (true) {
                                if (zzakxVar2 != null) {
                                    zzald zza3 = zzalc.zza(zzakxVar2.zzf, zzakxVar2.zzj, map);
                                    if (zza3 != null && zza3.zzg() == 1) {
                                        break;
                                    }
                                    zzakxVar2 = zzakxVar2.zzi;
                                } else {
                                    zzakxVar2 = null;
                                    break;
                                }
                            }
                            if (zzakxVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(zzakxVar2);
                                while (true) {
                                    if (!arrayDeque.isEmpty()) {
                                        zzakx zzakxVar3 = (zzakx) arrayDeque.pop();
                                        zzald zza4 = zzalc.zza(zzakxVar3.zzf, zzakxVar3.zzj, map);
                                        if (zza4 != null && zza4.zzg() == 3) {
                                            zzakxVar = zzakxVar3;
                                            break;
                                        }
                                        for (int zza5 = zzakxVar3.zza() - 1; zza5 >= 0; zza5--) {
                                            arrayDeque.push(zzakxVar3.zzd(zza5));
                                        }
                                    } else {
                                        zzakxVar = null;
                                        break;
                                    }
                                }
                                if (zzakxVar != null) {
                                    if (zzakxVar.zza() == 1 && zzakxVar.zzd(0).zzb != null) {
                                        String str5 = zzakxVar.zzd(0).zzb;
                                        int i17 = zzeu.zza;
                                        zzald zza6 = zzalc.zza(zzakxVar.zzf, zzakxVar.zzj, map);
                                        if (zza6 != null) {
                                            i11 = zza6.zzf();
                                        } else {
                                            i11 = -1;
                                        }
                                        if (i11 == -1 && (zza = zzalc.zza(zzakxVar2.zzf, zzakxVar2.zzj, map)) != null) {
                                            i11 = zza.zzf();
                                        }
                                        spannableStringBuilder.setSpan(new zzcy(str5, i11), i10, intValue, 33);
                                    } else {
                                        zzdx.zze("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    }
                                }
                            }
                        }
                        if (zza2.zzJ()) {
                            zzcz.zzb(spannableStringBuilder, new zzcx(), i10, intValue, 33);
                        }
                        int zze = zza2.zze();
                        if (zze != 1) {
                            if (zze != 2) {
                                if (zze == 3) {
                                    zzcz.zza(spannableStringBuilder, zza2.zza() / 100.0f, i10, intValue, 33);
                                }
                            } else {
                                zzcz.zzb(spannableStringBuilder, new RelativeSizeSpan(zza2.zza()), i10, intValue, 33);
                            }
                            z10 = true;
                        } else {
                            z10 = true;
                            zzcz.zzb(spannableStringBuilder, new AbsoluteSizeSpan((int) zza2.zza(), true), i10, intValue, 33);
                        }
                        if ("p".equals(this.zza)) {
                            if (zza2.zzb() != Float.MAX_VALUE) {
                                zzcsVar.zzj((zza2.zzb() * (-90.0f)) / 100.0f);
                            }
                            if (zza2.zzj() != null) {
                                zzcsVar.zzm(zza2.zzj());
                            }
                            if (zza2.zzi() != null) {
                                zzcsVar.zzg(zza2.zzi());
                            }
                        }
                        it3 = it2;
                    }
                }
            }
            for (int i18 = 0; i18 < zza(); i18++) {
                zzd(i18).zzl(j10, map, map2, str2, map3);
            }
        }
    }

    private final void zzm(long j10, boolean z10, String str, Map map) {
        String str2;
        boolean z11;
        HashMap hashMap = this.zzk;
        hashMap.clear();
        HashMap hashMap2 = this.zzl;
        hashMap2.clear();
        String str3 = this.zza;
        if (!"metadata".equals(str3)) {
            String str4 = this.zzg;
            if (true != "".equals(str4)) {
                str2 = str4;
            } else {
                str2 = str;
            }
            if (this.zzc && z10) {
                SpannableStringBuilder zzi = zzi(str2, map);
                String str5 = this.zzb;
                str5.getClass();
                zzi.append((CharSequence) str5);
            } else if ("br".equals(str3) && z10) {
                zzi(str2, map).append('\n');
            } else if (zzg(j10)) {
                for (Map.Entry entry : map.entrySet()) {
                    CharSequence zzq = ((zzcs) entry.getValue()).zzq();
                    zzq.getClass();
                    hashMap.put((String) entry.getKey(), Integer.valueOf(zzq.length()));
                }
                boolean equals = "p".equals(str3);
                for (int i10 = 0; i10 < zza(); i10++) {
                    zzakx zzd = zzd(i10);
                    if (!z10 && !equals) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    zzd.zzm(j10, z11, str2, map);
                }
                if (equals) {
                    SpannableStringBuilder zzi2 = zzi(str2, map);
                    int length = zzi2.length();
                    do {
                        length--;
                        if (length < 0) {
                            break;
                        }
                    } while (zzi2.charAt(length) == ' ');
                    if (length >= 0 && zzi2.charAt(length) != '\n') {
                        zzi2.append('\n');
                    }
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    CharSequence zzq2 = ((zzcs) entry2.getValue()).zzq();
                    zzq2.getClass();
                    hashMap2.put((String) entry2.getKey(), Integer.valueOf(zzq2.length()));
                }
            }
        }
    }

    public final int zza() {
        List list = this.zzm;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final zzakx zzd(int i10) {
        List list = this.zzm;
        if (list != null) {
            return (zzakx) list.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public final List zze(long j10, Map map, Map map2, Map map3) {
        zzakv[] zzakvVarArr;
        List arrayList = new ArrayList();
        String str = this.zzg;
        zzk(j10, str, arrayList);
        TreeMap treeMap = new TreeMap();
        zzm(j10, false, str, treeMap);
        zzl(j10, map, map2, str, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Pair pair = (Pair) arrayList.get(i10);
            String str2 = (String) map3.get(pair.second);
            if (str2 != null) {
                byte[] decode = Base64.decode(str2, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                zzalb zzalbVar = (zzalb) map2.get(pair.first);
                zzalbVar.getClass();
                zzcs zzcsVar = new zzcs();
                zzcsVar.zzc(decodeByteArray);
                zzcsVar.zzh(zzalbVar.zzb);
                zzcsVar.zzi(0);
                zzcsVar.zze(zzalbVar.zzc, 0);
                zzcsVar.zzf(zzalbVar.zze);
                zzcsVar.zzk(zzalbVar.zzf);
                zzcsVar.zzd(zzalbVar.zzg);
                zzcsVar.zzo(zzalbVar.zzj);
                arrayList2.add(zzcsVar.zzp());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            zzalb zzalbVar2 = (zzalb) map2.get(entry.getKey());
            zzalbVar2.getClass();
            zzcs zzcsVar2 = (zzcs) entry.getValue();
            CharSequence zzq = zzcsVar2.zzq();
            zzq.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) zzq;
            for (zzakv zzakvVar : (zzakv[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zzakv.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(zzakvVar), spannableStringBuilder.getSpanEnd(zzakvVar), (CharSequence) "");
            }
            int i11 = 0;
            while (i11 < spannableStringBuilder.length()) {
                int i12 = i11 + 1;
                if (spannableStringBuilder.charAt(i11) == ' ') {
                    int i13 = i12;
                    while (i13 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i13) == ' ') {
                        i13++;
                    }
                    int i14 = i13 - i12;
                    if (i14 > 0) {
                        spannableStringBuilder.delete(i11, i14 + i11);
                    }
                }
                i11 = i12;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i15 = 0;
            while (i15 < spannableStringBuilder.length() - 1) {
                int i16 = i15 + 1;
                if (spannableStringBuilder.charAt(i15) == '\n' && spannableStringBuilder.charAt(i16) == ' ') {
                    spannableStringBuilder.delete(i16, i15 + 2);
                }
                i15 = i16;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int i17 = 0;
            while (i17 < spannableStringBuilder.length() - 1) {
                int i18 = i17 + 1;
                if (spannableStringBuilder.charAt(i17) == ' ' && spannableStringBuilder.charAt(i18) == '\n') {
                    spannableStringBuilder.delete(i17, i18);
                }
                i17 = i18;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            zzcsVar2.zze(zzalbVar2.zzc, zzalbVar2.zzd);
            zzcsVar2.zzf(zzalbVar2.zze);
            zzcsVar2.zzh(zzalbVar2.zzb);
            zzcsVar2.zzk(zzalbVar2.zzf);
            zzcsVar2.zzn(zzalbVar2.zzi, zzalbVar2.zzh);
            zzcsVar2.zzo(zzalbVar2.zzj);
            arrayList2.add(zzcsVar2.zzp());
        }
        return arrayList2;
    }

    public final void zzf(zzakx zzakxVar) {
        if (this.zzm == null) {
            this.zzm = new ArrayList();
        }
        this.zzm.add(zzakxVar);
    }

    public final boolean zzg(long j10) {
        long j11 = this.zzd;
        if (j11 == -9223372036854775807L) {
            if (this.zze == -9223372036854775807L) {
                return true;
            }
            j11 = -9223372036854775807L;
        }
        int i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
        if (i10 <= 0 && this.zze == -9223372036854775807L) {
            return true;
        }
        if (j11 == -9223372036854775807L && j10 < this.zze) {
            return true;
        }
        if (i10 <= 0 && j10 < this.zze) {
            return true;
        }
        return false;
    }

    public final long[] zzh() {
        TreeSet treeSet = new TreeSet();
        int i10 = 0;
        zzj(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            jArr[i10] = ((Long) it2.next()).longValue();
            i10++;
        }
        return jArr;
    }
}
