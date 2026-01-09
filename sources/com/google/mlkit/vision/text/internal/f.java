package com.google.mlkit.vision.text.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_text_common.zzd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzh;
import com.google.android.gms.internal.mlkit_vision_text_common.zzj;
import com.google.android.gms.internal.mlkit_vision_text_common.zzp;
import com.google.mlkit.common.MlKitException;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
final class f implements j {

    /* renamed from: a  reason: collision with root package name */
    private final Context f20309a;

    /* renamed from: b  reason: collision with root package name */
    private final zzp f20310b = new zzp(null);

    /* renamed from: c  reason: collision with root package name */
    private boolean f20311c;

    /* renamed from: d  reason: collision with root package name */
    private zzh f20312d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context) {
        this.f20309a = context;
    }

    @Override // com.google.mlkit.vision.text.internal.j
    public final zd.a a(xd.a aVar) {
        Bitmap e10;
        int i10;
        if (this.f20312d == null) {
            zzb();
        }
        if (this.f20312d != null) {
            if (aVar.g() == -1) {
                e10 = aVar.d();
                i10 = yd.b.a(aVar.k());
            } else {
                e10 = yd.c.f().e(aVar);
                i10 = 0;
            }
            try {
                return i.a(((zzh) Preconditions.checkNotNull(this.f20312d)).zze(ObjectWrapper.wrap(e10), new zzd(aVar.l(), aVar.h(), 0, 0L, i10)), aVar.f());
            } catch (RemoteException e11) {
                throw new MlKitException("Failed to run legacy text recognizer.", 13, e11);
            }
        }
        throw new MlKitException("Waiting for the text recognition module to be downloaded. Please wait.", 14);
    }

    @Override // com.google.mlkit.vision.text.internal.j
    public final void zzb() {
        if (this.f20312d == null) {
            try {
                zzh zzd = zzj.zza(DynamiteModule.load(this.f20309a, DynamiteModule.PREFER_REMOTE, "com.google.android.gms.vision.dynamite").instantiate("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator")).zzd(ObjectWrapper.wrap(this.f20309a), this.f20310b);
                this.f20312d = zzd;
                if (zzd == null && !this.f20311c) {
                    Log.d("LegacyTextDelegate", "Request OCR optional module download.");
                    com.google.mlkit.common.sdkinternal.l.c(this.f20309a, "ocr");
                    this.f20311c = true;
                }
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to create legacy text recognizer.", 13, e10);
            } catch (DynamiteModule.LoadingException e11) {
                throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e11);
            }
        }
    }

    @Override // com.google.mlkit.vision.text.internal.j
    public final void zzc() {
        zzh zzhVar = this.f20312d;
        if (zzhVar != null) {
            try {
                zzhVar.zzd();
            } catch (RemoteException e10) {
                Log.e("LegacyTextDelegate", "Failed to release legacy text recognizer.", e10);
            }
            this.f20312d = null;
        }
    }
}
