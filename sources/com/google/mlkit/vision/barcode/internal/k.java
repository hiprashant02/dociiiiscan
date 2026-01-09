package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzad;
import com.google.android.gms.internal.mlkit_vision_barcode.zzaf;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;
import com.google.android.gms.internal.mlkit_vision_barcode.zzaj;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.l;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
final class k implements i {

    /* renamed from: a  reason: collision with root package name */
    private boolean f20275a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f20276b;

    /* renamed from: c  reason: collision with root package name */
    private final zzad f20277c;

    /* renamed from: d  reason: collision with root package name */
    private final zzrl f20278d;

    /* renamed from: e  reason: collision with root package name */
    private zzaf f20279e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Context context, td.b bVar, zzrl zzrlVar) {
        zzad zzadVar = new zzad();
        this.f20277c = zzadVar;
        this.f20276b = context;
        zzadVar.zza = bVar.a();
        this.f20278d = zzrlVar;
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final List a(xd.a aVar) {
        zzq[] zzf;
        if (this.f20279e == null) {
            zzc();
        }
        zzaf zzafVar = this.f20279e;
        if (zzafVar != null) {
            zzaf zzafVar2 = (zzaf) Preconditions.checkNotNull(zzafVar);
            zzaj zzajVar = new zzaj(aVar.l(), aVar.h(), 0, 0L, yd.b.a(aVar.k()));
            try {
                int g10 = aVar.g();
                if (g10 != -1) {
                    if (g10 != 17) {
                        if (g10 != 35) {
                            if (g10 == 842094169) {
                                zzf = zzafVar2.zze(ObjectWrapper.wrap(yd.c.f().d(aVar, false)), zzajVar);
                            } else {
                                throw new MlKitException("Unsupported image format: " + aVar.g(), 3);
                            }
                        } else {
                            Image.Plane[] planeArr = (Image.Plane[]) Preconditions.checkNotNull(aVar.j());
                            zzajVar.zza = planeArr[0].getRowStride();
                            zzf = zzafVar2.zze(ObjectWrapper.wrap(planeArr[0].getBuffer()), zzajVar);
                        }
                    } else {
                        zzf = zzafVar2.zze(ObjectWrapper.wrap(aVar.e()), zzajVar);
                    }
                } else {
                    zzf = zzafVar2.zzf(ObjectWrapper.wrap(aVar.d()), zzajVar);
                }
                ArrayList arrayList = new ArrayList();
                for (zzq zzqVar : zzf) {
                    arrayList.add(new ud.a(new wd.c(zzqVar), aVar.f()));
                }
                return arrayList;
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to detect with legacy barcode detector", 13, e10);
            }
        }
        throw new MlKitException("Error initializing the legacy barcode scanner.", 14);
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final void zzb() {
        zzaf zzafVar = this.f20279e;
        if (zzafVar != null) {
            try {
                zzafVar.zzd();
            } catch (RemoteException e10) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e10);
            }
            this.f20279e = null;
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final boolean zzc() {
        if (this.f20279e != null) {
            return false;
        }
        try {
            zzaf zzd = zzah.zza(DynamiteModule.load(this.f20276b, DynamiteModule.PREFER_REMOTE, "com.google.android.gms.vision.dynamite").instantiate("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).zzd(ObjectWrapper.wrap(this.f20276b), this.f20277c);
            this.f20279e = zzd;
            if (zzd == null && !this.f20275a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                l.c(this.f20276b, "barcode");
                this.f20275a = true;
                b.e(this.f20278d, zznd.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            b.e(this.f20278d, zznd.NO_ERROR);
            return false;
        } catch (RemoteException e10) {
            throw new MlKitException("Failed to create legacy barcode detector.", 13, e10);
        } catch (DynamiteModule.LoadingException e11) {
            throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e11);
        }
    }
}
