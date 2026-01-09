package com.google.android.gms.internal.ads;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbbb implements BaseGmsClient.BaseOnConnectionFailedListener {
    final /* synthetic */ zzbzp zza;
    final /* synthetic */ zzbbc zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbbb(zzbbc zzbbcVar, zzbzp zzbzpVar) {
        this.zza = zzbzpVar;
        this.zzb = zzbbcVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseOnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        Object obj;
        obj = this.zzb.zzd;
        synchronized (obj) {
            this.zza.zzd(new RuntimeException("Connection failed."));
        }
    }
}
