package com.google.android.gms.ads.nonagon.signalgeneration;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxError;
import com.google.android.gms.internal.ads.zzddo;
import com.google.android.gms.internal.ads.zzdqy;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzw implements zzddo {
    private final zzdqy zza;
    private final zzv zzb;
    private final String zzc;
    private final int zzd;

    public zzw(zzdqy zzdqyVar, zzv zzvVar, String str, int i10) {
        this.zza = zzdqyVar;
        this.zzb = zzvVar;
        this.zzc = str;
        this.zzd = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzddo
    public final void zze(zzbk zzbkVar) {
        String str;
        if (zzbkVar != null && this.zzd != 2) {
            if (!TextUtils.isEmpty(zzbkVar.zzc)) {
                try {
                    str = new JSONObject(zzbkVar.zzc).optString(BoxError.FIELD_REQUEST_ID);
                } catch (JSONException e10) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e10, "RenderSignals.getRequestId");
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    this.zzb.zze(str, zzbkVar.zzc, this.zza);
                    return;
                }
                return;
            }
            this.zzb.zze(this.zzc, zzbkVar.zzb, this.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddo
    public final void zzf(String str) {
    }
}
