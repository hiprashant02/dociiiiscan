package com.google.mlkit.vision.text.internal;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrr;
import com.google.android.gms.internal.mlkit_vision_text_common.zzru;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzry;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrz;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsi;
import com.google.mlkit.common.MlKitException;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
final class e implements j {

    /* renamed from: a  reason: collision with root package name */
    private final Context f20303a;

    /* renamed from: b  reason: collision with root package name */
    private final zd.d f20304b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f20305c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f20306d;

    /* renamed from: e  reason: collision with root package name */
    private final zzrd f20307e;

    /* renamed from: f  reason: collision with root package name */
    private zzrw f20308f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Context context, zd.d dVar, zzrd zzrdVar) {
        this.f20303a = context;
        this.f20304b = dVar;
        this.f20307e = zzrdVar;
    }

    private static zzsi b(zd.d dVar, String str) {
        int i10;
        String c10 = dVar.c();
        String i11 = dVar.i();
        switch (dVar.h()) {
            case 1:
                i10 = 2;
                break;
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 5;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 8;
                break;
            default:
                i10 = 1;
                break;
        }
        return new zzsi(c10, i11, str, true, i10 - 1, dVar.g());
    }

    @Override // com.google.mlkit.vision.text.internal.j
    public final zd.a a(xd.a aVar) {
        if (this.f20308f == null) {
            zzb();
        }
        zzrw zzrwVar = (zzrw) Preconditions.checkNotNull(this.f20308f);
        if (!this.f20305c) {
            try {
                zzrwVar.zze();
                this.f20305c = true;
            } catch (RemoteException e10) {
                throw new MlKitException("Failed to init text recognizer ".concat(String.valueOf(this.f20304b.b())), 13, e10);
            }
        }
        try {
            return new zd.a(zzrwVar.zzd(yd.d.b().a(aVar), new zzrr(aVar.g(), aVar.l(), aVar.h(), yd.b.a(aVar.k()), SystemClock.elapsedRealtime())), aVar.f());
        } catch (RemoteException e11) {
            throw new MlKitException("Failed to run text recognizer ".concat(String.valueOf(this.f20304b.b())), 13, e11);
        }
    }

    @Override // com.google.mlkit.vision.text.internal.j
    public final void zzb() {
        String str;
        zzrw zze;
        if (this.f20308f == null) {
            try {
                zd.d dVar = this.f20304b;
                boolean z10 = dVar instanceof ae.b;
                if (z10) {
                    str = ((ae.b) dVar).zza();
                } else {
                    str = null;
                }
                if (this.f20304b.d()) {
                    zze = zzry.zza(DynamiteModule.load(this.f20303a, DynamiteModule.PREFER_LOCAL, this.f20304b.f()).instantiate("com.google.mlkit.vision.text.bundled.common.BundledTextRecognizerCreator")).zze(ObjectWrapper.wrap(this.f20303a), b(this.f20304b, str));
                } else if (z10) {
                    zze = zzru.zza(DynamiteModule.load(this.f20303a, DynamiteModule.PREFER_REMOTE, this.f20304b.f()).instantiate("com.google.android.gms.vision.text.mlkit.CommonTextRecognizerCreator")).zzd(ObjectWrapper.wrap(this.f20303a), null, b(this.f20304b, str));
                } else {
                    zzrz zza = zzry.zza(DynamiteModule.load(this.f20303a, DynamiteModule.PREFER_REMOTE, this.f20304b.f()).instantiate("com.google.android.gms.vision.text.mlkit.TextRecognizerCreator"));
                    if (this.f20304b.h() == 1) {
                        zze = zza.zzd(ObjectWrapper.wrap(this.f20303a));
                    } else {
                        zze = zza.zze(ObjectWrapper.wrap(this.f20303a), b(this.f20304b, str));
                    }
                }
                this.f20308f = zze;
                a.b(this.f20307e, this.f20304b.d(), zzmv.NO_ERROR);
            } catch (RemoteException e10) {
                a.b(this.f20307e, this.f20304b.d(), zzmv.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create text recognizer ".concat(String.valueOf(this.f20304b.b())), 13, e10);
            } catch (DynamiteModule.LoadingException e11) {
                a.b(this.f20307e, this.f20304b.d(), zzmv.OPTIONAL_MODULE_NOT_AVAILABLE);
                if (!this.f20304b.d()) {
                    if (!this.f20306d) {
                        com.google.mlkit.common.sdkinternal.l.e(this.f20303a, b.a(this.f20304b));
                        this.f20306d = true;
                    }
                    throw new MlKitException("Waiting for the text optional module to be downloaded. Please wait.", 14);
                }
                throw new MlKitException(String.format("Failed to load text module %s. %s", this.f20304b.b(), e11.getMessage()), 13, e11);
            }
        }
    }

    @Override // com.google.mlkit.vision.text.internal.j
    public final void zzc() {
        zzrw zzrwVar = this.f20308f;
        if (zzrwVar != null) {
            try {
                zzrwVar.zzf();
            } catch (RemoteException e10) {
                Log.e("DecoupledTextDelegate", "Failed to release text recognizer ".concat(String.valueOf(this.f20304b.b())), e10);
            }
            this.f20308f = null;
        }
        this.f20305c = false;
    }
}
