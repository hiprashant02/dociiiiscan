package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Message;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzen implements zzdp {
    private Message zza;

    private zzen() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzen(zzeo zzeoVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdp
    public final void zza() {
        Message message = this.zza;
        message.getClass();
        message.sendToTarget();
        this.zza = null;
        zzep.zzm(this);
    }

    public final zzen zzb(Message message, zzep zzepVar) {
        this.zza = message;
        return this;
    }

    public final boolean zzc(Handler handler) {
        Message message = this.zza;
        message.getClass();
        boolean sendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
        this.zza = null;
        zzep.zzm(this);
        return sendMessageAtFrontOfQueue;
    }
}
