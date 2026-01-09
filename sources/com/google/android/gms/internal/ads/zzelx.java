package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.provider.Settings;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzelx implements Callable {
    public final /* synthetic */ ContentResolver zza;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ContentResolver contentResolver = this.zza;
        String string = Settings.Secure.getString(contentResolver, "advertising_id");
        boolean z10 = false;
        if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 0) == 1) {
            z10 = true;
        }
        return new zzelz(string, z10);
    }
}
