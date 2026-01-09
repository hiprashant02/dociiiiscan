package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcd;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsm;
import com.google.android.gms.internal.mlkit_vision_barcode.zzso;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsy;
import com.google.android.gms.internal.mlkit_vision_barcode.zztf;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.l;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public final class j implements i {

    /* renamed from: h  reason: collision with root package name */
    private static final zzcd f20267h = zzcd.zzh("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");

    /* renamed from: a  reason: collision with root package name */
    private boolean f20268a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f20269b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f20270c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f20271d;

    /* renamed from: e  reason: collision with root package name */
    private final td.b f20272e;

    /* renamed from: f  reason: collision with root package name */
    private final zzrl f20273f;

    /* renamed from: g  reason: collision with root package name */
    private zzsw f20274g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Context context, td.b bVar, zzrl zzrlVar) {
        this.f20271d = context;
        this.f20272e = bVar;
        this.f20273f = zzrlVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(Context context) {
        if (DynamiteModule.getLocalVersion(context, "com.google.mlkit.dynamite.barcode") > 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final List a(xd.a aVar) {
        if (this.f20274g == null) {
            zzc();
        }
        zzsw zzswVar = (zzsw) Preconditions.checkNotNull(this.f20274g);
        if (!this.f20268a) {
            try {
                zzswVar.zze();
                this.f20268a = true;
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to init barcode scanner.", 13, e10);
            }
        }
        int l10 = aVar.l();
        if (aVar.g() == 35) {
            l10 = ((Image.Plane[]) Preconditions.checkNotNull(aVar.j()))[0].getRowStride();
        }
        try {
            List<zzsm> zzd = zzswVar.zzd(yd.d.b().a(aVar), new zztf(aVar.g(), l10, aVar.h(), yd.b.a(aVar.k()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            for (zzsm zzsmVar : zzd) {
                arrayList.add(new ud.a(new wd.b(zzsmVar), aVar.f()));
            }
            return arrayList;
        } catch (RemoteException e11) {
            throw new MlKitException("Failed to run barcode scanner.", 13, e11);
        }
    }

    final zzsw c(DynamiteModule.VersionPolicy versionPolicy, String str, String str2) {
        return zzsy.zza(DynamiteModule.load(this.f20271d, versionPolicy, str).instantiate(str2)).zzd(ObjectWrapper.wrap(this.f20271d), new zzso(this.f20272e.a(), this.f20272e.c()));
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final void zzb() {
        zzsw zzswVar = this.f20274g;
        if (zzswVar != null) {
            try {
                zzswVar.zzf();
            } catch (RemoteException e10) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e10);
            }
            this.f20274g = null;
            this.f20268a = false;
        }
    }

    @Override // com.google.mlkit.vision.barcode.internal.i
    public final boolean zzc() {
        if (this.f20274g != null) {
            return this.f20269b;
        }
        if (b(this.f20271d)) {
            this.f20269b = true;
            try {
                this.f20274g = c(DynamiteModule.PREFER_LOCAL, "com.google.mlkit.dynamite.barcode", "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to create thick barcode scanner.", 13, e10);
            } catch (DynamiteModule.LoadingException e11) {
                throw new MlKitException("Failed to load the bundled barcode module.", 13, e11);
            }
        } else {
            this.f20269b = false;
            if (!l.a(this.f20271d, f20267h)) {
                if (!this.f20270c) {
                    l.d(this.f20271d, zzcd.zzh("barcode", "tflite_dynamite"));
                    this.f20270c = true;
                }
                b.e(this.f20273f, zznd.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.f20274g = c(DynamiteModule.PREFER_REMOTE, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.LoadingException e12) {
                b.e(this.f20273f, zznd.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create thin barcode scanner.", 13, e12);
            }
        }
        b.e(this.f20273f, zznd.NO_ERROR);
        return this.f20269b;
    }
}
