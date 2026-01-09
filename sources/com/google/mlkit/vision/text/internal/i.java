package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import android.graphics.Point;
import android.util.SparseArray;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzcs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzv;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import zd.a;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
final class i {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    static final zzv f20315a = zzv.zza("\n");

    /* renamed from: b  reason: collision with root package name */
    private static final Comparator f20316b = new Comparator() { // from class: ae.e
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zd.a a(zzl[] zzlVarArr, Matrix matrix) {
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (zzl zzlVar : zzlVarArr) {
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(zzlVar.zzj);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.append(zzlVar.zzj, sparseArray2);
            }
            sparseArray2.append(zzlVar.zzk, zzlVar);
        }
        zzbk zzbkVar = new zzbk();
        int i11 = 0;
        while (i11 < sparseArray.size()) {
            SparseArray sparseArray3 = (SparseArray) sparseArray.valueAt(i11);
            zzbk zzbkVar2 = new zzbk();
            for (int i12 = i10; i12 < sparseArray3.size(); i12++) {
                zzbkVar2.zza((zzl) sparseArray3.valueAt(i12));
            }
            zzbn zzb = zzbkVar2.zzb();
            List zza = zzbx.zza(zzb, new g(matrix));
            zzf zzfVar = ((zzl) zzb.get(i10)).zzb;
            zzcs listIterator = zzb.listIterator(i10);
            int i13 = Integer.MIN_VALUE;
            int i14 = Integer.MAX_VALUE;
            int i15 = Integer.MAX_VALUE;
            int i16 = Integer.MIN_VALUE;
            while (listIterator.hasNext()) {
                zzf zzfVar2 = ((zzl) listIterator.next()).zzb;
                zzcs zzcsVar = listIterator;
                double sin = Math.sin(Math.toRadians(zzfVar.zze));
                SparseArray sparseArray4 = sparseArray;
                int i17 = i11;
                double cos = Math.cos(Math.toRadians(zzfVar.zze));
                zzbk zzbkVar3 = zzbkVar;
                List list = zza;
                Point point = new Point(zzfVar2.zza, zzfVar2.zzb);
                point.offset(-zzfVar.zza, -zzfVar.zzb);
                Point point2 = r13[0];
                int i18 = point2.x;
                int i19 = point2.y;
                int i20 = (int) ((i18 * cos) + (i19 * sin));
                point2.x = i20;
                int i21 = (int) (((-i18) * sin) + (i19 * cos));
                point2.y = i21;
                Point[] pointArr = {point, new Point(zzfVar2.zzc + i20, i21), new Point(zzfVar2.zzc + i20, zzfVar2.zzd + i21), new Point(i20, i21 + zzfVar2.zzd)};
                i13 = i13;
                i16 = i16;
                i14 = i14;
                i15 = i15;
                for (int i22 = 0; i22 < 4; i22++) {
                    Point point3 = pointArr[i22];
                    i14 = Math.min(i14, point3.x);
                    i13 = Math.max(i13, point3.x);
                    i15 = Math.min(i15, point3.y);
                    i16 = Math.max(i16, point3.y);
                }
                listIterator = zzcsVar;
                sparseArray = sparseArray4;
                i11 = i17;
                zzbkVar = zzbkVar3;
                zza = list;
            }
            zzbk zzbkVar4 = zzbkVar;
            SparseArray sparseArray5 = sparseArray;
            int i23 = i11;
            int i24 = i13;
            int i25 = i16;
            List list2 = zza;
            int i26 = zzfVar.zza;
            int i27 = zzfVar.zzb;
            double sin2 = Math.sin(Math.toRadians(zzfVar.zze));
            double cos2 = Math.cos(Math.toRadians(zzfVar.zze));
            Point[] pointArr2 = {new Point(i14, i15), new Point(i24, i15), new Point(i24, i25), new Point(i14, i25)};
            int i28 = 0;
            for (int i29 = 4; i28 < i29; i29 = 4) {
                Point point4 = pointArr2[i28];
                int i30 = point4.x;
                int i31 = point4.y;
                point4.x = (int) ((i30 * cos2) - (i31 * sin2));
                point4.y = (int) ((i30 * sin2) + (i31 * cos2));
                point4.offset(i26, i27);
                i28++;
                pointArr2 = pointArr2;
            }
            List asList = Arrays.asList(pointArr2);
            zzbkVar4.zza(new a.e(f20315a.zzb(zzbx.zza(list2, new zzu() { // from class: ae.c
                @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzu
                public final Object zza(Object obj) {
                    return ((a.b) obj).e();
                }
            })), d.a(asList), asList, b(list2), matrix, list2));
            i11 = i23 + 1;
            zzbkVar = zzbkVar4;
            sparseArray = sparseArray5;
            i10 = 0;
        }
        zzbn zzb2 = zzbkVar.zzb();
        return new zd.a(f20315a.zzb(zzbx.zza(zzb2, new zzu() { // from class: ae.d
            @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzu
            public final Object zza(Object obj) {
                return ((a.e) obj).e();
            }
        })), zzb2);
    }

    private static String b(List list) {
        int i10;
        HashMap hashMap = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String b10 = ((a.b) it2.next()).b();
            if (hashMap.containsKey(b10)) {
                i10 = ((Integer) hashMap.get(b10)).intValue();
            } else {
                i10 = 0;
            }
            hashMap.put(b10, Integer.valueOf(i10 + 1));
        }
        Set entrySet = hashMap.entrySet();
        if (entrySet.isEmpty()) {
            return "und";
        }
        String str = (String) ((Map.Entry) Collections.max(entrySet, f20316b)).getKey();
        if (zzab.zzb(str)) {
            return "und";
        }
        return str;
    }
}
