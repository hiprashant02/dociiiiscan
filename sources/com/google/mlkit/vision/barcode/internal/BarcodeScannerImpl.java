package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_barcode.zznc;
import com.google.android.gms.internal.mlkit_vision_barcode.zzne;
import com.google.android.gms.internal.mlkit_vision_barcode.zznf;
import com.google.android.gms.internal.mlkit_vision_barcode.zznr;
import com.google.android.gms.internal.mlkit_vision_barcode.zznt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzro;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.l;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.util.List;
import java.util.concurrent.Executor;
import td.b;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public class BarcodeScannerImpl extends MobileVisionBase<List<ud.a>> implements td.a {

    /* renamed from: i  reason: collision with root package name */
    private static final td.b f20241i = new b.a().a();

    /* renamed from: h  reason: collision with root package name */
    private final boolean f20242h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BarcodeScannerImpl(td.b bVar, h hVar, Executor executor, zzrl zzrlVar) {
        super(hVar, executor);
        zznc zzncVar;
        boolean f10 = b.f();
        this.f20242h = f10;
        zznr zznrVar = new zznr();
        zznrVar.zzi(b.c(bVar));
        zznt zzj = zznrVar.zzj();
        zznf zznfVar = new zznf();
        if (f10) {
            zzncVar = zznc.TYPE_THICK;
        } else {
            zzncVar = zznc.TYPE_THIN;
        }
        zznfVar.zze(zzncVar);
        zznfVar.zzg(zzj);
        zzrlVar.zzd(zzro.zzg(zznfVar, 1), zzne.ON_DEVICE_BARCODE_CREATE);
    }

    @Override // td.a
    public final Task<List<ud.a>> a(xd.a aVar) {
        return super.b(aVar);
    }

    @Override // com.google.android.gms.common.api.OptionalModuleApi
    public final Feature[] getOptionalFeatures() {
        return this.f20242h ? l.f20189a : new Feature[]{l.f20190b};
    }
}
