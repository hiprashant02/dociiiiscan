package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.OnFailureListener;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfnf implements OnFailureListener {
    public final /* synthetic */ zzfni zza;

    public /* synthetic */ zzfnf(zzfni zzfniVar) {
        this.zza = zzfniVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        zzfni.zzd(this.zza, exc);
    }
}
