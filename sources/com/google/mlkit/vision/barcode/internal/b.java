package com.google.mlkit.vision.barcode.internal;

import android.util.SparseArray;
import com.google.android.gms.internal.mlkit_vision_barcode.zzca;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzne;
import com.google.android.gms.internal.mlkit_vision_barcode.zznp;
import com.google.android.gms.internal.mlkit_vision_barcode.zznq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqv;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final SparseArray f20244a;

    /* renamed from: b  reason: collision with root package name */
    private static final SparseArray f20245b;

    /* renamed from: c  reason: collision with root package name */
    static final AtomicReference f20246c;

    /* renamed from: d  reason: collision with root package name */
    private static final Map f20247d;

    static {
        SparseArray sparseArray = new SparseArray();
        f20244a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        f20245b = sparseArray2;
        f20246c = new AtomicReference();
        sparseArray.put(-1, zznp.FORMAT_UNKNOWN);
        sparseArray.put(1, zznp.FORMAT_CODE_128);
        sparseArray.put(2, zznp.FORMAT_CODE_39);
        sparseArray.put(4, zznp.FORMAT_CODE_93);
        sparseArray.put(8, zznp.FORMAT_CODABAR);
        sparseArray.put(16, zznp.FORMAT_DATA_MATRIX);
        sparseArray.put(32, zznp.FORMAT_EAN_13);
        sparseArray.put(64, zznp.FORMAT_EAN_8);
        sparseArray.put(128, zznp.FORMAT_ITF);
        sparseArray.put(256, zznp.FORMAT_QR_CODE);
        sparseArray.put(512, zznp.FORMAT_UPC_A);
        sparseArray.put(1024, zznp.FORMAT_UPC_E);
        sparseArray.put(2048, zznp.FORMAT_PDF417);
        sparseArray.put(4096, zznp.FORMAT_AZTEC);
        sparseArray2.put(0, zznq.TYPE_UNKNOWN);
        sparseArray2.put(1, zznq.TYPE_CONTACT_INFO);
        sparseArray2.put(2, zznq.TYPE_EMAIL);
        sparseArray2.put(3, zznq.TYPE_ISBN);
        sparseArray2.put(4, zznq.TYPE_PHONE);
        sparseArray2.put(5, zznq.TYPE_PRODUCT);
        sparseArray2.put(6, zznq.TYPE_SMS);
        sparseArray2.put(7, zznq.TYPE_TEXT);
        sparseArray2.put(8, zznq.TYPE_URL);
        sparseArray2.put(9, zznq.TYPE_WIFI);
        sparseArray2.put(10, zznq.TYPE_GEO);
        sparseArray2.put(11, zznq.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, zznq.TYPE_DRIVER_LICENSE);
        HashMap hashMap = new HashMap();
        f20247d = hashMap;
        hashMap.put(1, zzqs.CODE_128);
        hashMap.put(2, zzqs.CODE_39);
        hashMap.put(4, zzqs.CODE_93);
        hashMap.put(8, zzqs.CODABAR);
        hashMap.put(16, zzqs.DATA_MATRIX);
        hashMap.put(32, zzqs.EAN_13);
        hashMap.put(64, zzqs.EAN_8);
        hashMap.put(128, zzqs.ITF);
        hashMap.put(256, zzqs.QR_CODE);
        hashMap.put(512, zzqs.UPC_A);
        hashMap.put(1024, zzqs.UPC_E);
        hashMap.put(2048, zzqs.PDF417);
        hashMap.put(4096, zzqs.AZTEC);
    }

    public static zznp a(int i10) {
        zznp zznpVar = (zznp) f20244a.get(i10);
        if (zznpVar == null) {
            return zznp.FORMAT_UNKNOWN;
        }
        return zznpVar;
    }

    public static zznq b(int i10) {
        zznq zznqVar = (zznq) f20245b.get(i10);
        if (zznqVar == null) {
            return zznq.TYPE_UNKNOWN;
        }
        return zznqVar;
    }

    public static zzqv c(td.b bVar) {
        int a10 = bVar.a();
        zzca zzcaVar = new zzca();
        if (a10 == 0) {
            zzcaVar.zze(f20247d.values());
        } else {
            for (Map.Entry entry : f20247d.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & a10) != 0) {
                    zzcaVar.zzd((zzqs) entry.getValue());
                }
            }
        }
        zzqt zzqtVar = new zzqt();
        zzqtVar.zzb(zzcaVar.zzf());
        return zzqtVar.zzc();
    }

    public static String d() {
        if (true != f()) {
            return "play-services-mlkit-barcode-scanning";
        }
        return "barcode-scanning";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(zzrl zzrlVar, zznd zzndVar) {
        zzrlVar.zzf(new a(zzndVar), zzne.ON_DEVICE_BARCODE_LOAD);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f() {
        AtomicReference atomicReference = f20246c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean b10 = j.b(com.google.mlkit.common.sdkinternal.i.c().b());
        atomicReference.set(Boolean.valueOf(b10));
        return b10;
    }
}
