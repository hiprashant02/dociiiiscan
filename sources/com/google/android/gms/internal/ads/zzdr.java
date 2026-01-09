package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdr implements Handler.Callback {
    public final /* synthetic */ zzdw zza;

    public /* synthetic */ zzdr(zzdw zzdwVar) {
        this.zza = zzdwVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        zzdw.zzg(this.zza, message);
        return true;
    }
}
