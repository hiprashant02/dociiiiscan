package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import java.util.Arrays;
import java.util.List;
import zd.a;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements zzu {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Matrix f20313a;

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzu
    public final Object zza(Object obj) {
        String str;
        String str2;
        Matrix matrix = this.f20313a;
        zzl zzlVar = (zzl) obj;
        List b10 = d.b(zzlVar.zzb);
        if (zzab.zzb(zzlVar.zze)) {
            str = "";
        } else {
            str = zzlVar.zze;
        }
        String str3 = str;
        Rect a10 = d.a(b10);
        if (zzab.zzb(zzlVar.zzg)) {
            str2 = "und";
        } else {
            str2 = zzlVar.zzg;
        }
        return new a.b(str3, a10, b10, str2, matrix, zzbx.zza(Arrays.asList(zzlVar.zza), new h(matrix)), zzlVar.zzf, zzlVar.zzb.zze);
    }
}
