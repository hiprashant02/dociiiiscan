package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final class zzrw extends zza {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzrw(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.text.aidls.ITextRecognizer");
    }

    public final zzsg zzd(IObjectWrapper iObjectWrapper, zzrr zzrrVar) {
        zzsg createFromParcel;
        Parcel zza = zza();
        zzc.zzb(zza, iObjectWrapper);
        zzc.zza(zza, zzrrVar);
        Parcel zzb = zzb(3, zza);
        Parcelable.Creator<zzsg> creator = zzsg.CREATOR;
        if (zzb.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(zzb);
        }
        zzsg zzsgVar = createFromParcel;
        zzb.recycle();
        return zzsgVar;
    }

    public final void zze() {
        zzc(1, zza());
    }

    public final void zzf() {
        zzc(2, zza());
    }
}
