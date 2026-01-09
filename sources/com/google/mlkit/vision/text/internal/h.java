package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.android.gms.internal.mlkit_vision_text_common.zzr;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import java.util.List;
import zd.a;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements zzu {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Matrix f20314a;

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzu
    public final Object zza(Object obj) {
        String str;
        String str2;
        Matrix matrix = this.f20314a;
        zzr zzrVar = (zzr) obj;
        List b10 = d.b(zzrVar.zzb);
        if (zzab.zzb(zzrVar.zzd)) {
            str = "";
        } else {
            str = zzrVar.zzd;
        }
        String str3 = str;
        Rect a10 = d.a(b10);
        if (zzab.zzb(zzrVar.zzf)) {
            str2 = "und";
        } else {
            str2 = zzrVar.zzf;
        }
        return new a.C0766a(str3, a10, b10, str2, matrix, zzrVar.zze, zzrVar.zzb.zze, zzbn.zzh());
    }
}
