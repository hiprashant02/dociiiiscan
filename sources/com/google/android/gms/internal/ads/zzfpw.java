package com.google.android.gms.internal.ads;

import android.net.Network;
import java.net.URL;
import java.net.URLConnection;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfpw implements zzfpz {
    public final /* synthetic */ Network zza;
    public final /* synthetic */ URL zzb;

    public /* synthetic */ zzfpw(Network network, URL url) {
        this.zza = network;
        this.zzb = url;
    }

    @Override // com.google.android.gms.internal.ads.zzfpz
    public final URLConnection zza() {
        URLConnection openConnection;
        openConnection = this.zza.openConnection(this.zzb);
        return openConnection;
    }
}
