package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.function.Consumer;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdkv implements Consumer {
    public final /* synthetic */ zzbzp zza;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Bundle bundle = new Bundle();
        bundle.putString("mediaUrl", (String) obj);
        this.zza.zzc(bundle);
    }
}
