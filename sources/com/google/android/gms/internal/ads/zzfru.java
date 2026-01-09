package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.function.Consumer;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfru implements Consumer {
    public final /* synthetic */ Bundle zza;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = zzfsf.zzb;
        this.zza.putString("thirdPartyAuthCallerId", (String) obj);
    }
}
