package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfsn implements zzfuo {
    public final /* synthetic */ String zza = "OverlayDisplayService";

    public /* synthetic */ zzfsn(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzfuo
    public final Object zza() {
        HandlerThread handlerThread = new HandlerThread(this.zza, 10);
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }
}
