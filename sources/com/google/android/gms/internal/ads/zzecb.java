package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import java.util.Objects;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzecb {
    private n1.a zza;
    private final Context zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzecb(Context context) {
        this.zzb = context;
    }

    public final com.google.common.util.concurrent.f zza() {
        try {
            n1.a a10 = n1.a.a(this.zzb);
            this.zza = a10;
            if (a10 == null) {
                return zzgbs.zzg(new IllegalStateException("MeasurementManagerFutures is null"));
            }
            return a10.b();
        } catch (Exception e10) {
            return zzgbs.zzg(e10);
        }
    }

    public final com.google.common.util.concurrent.f zzb(Uri uri, InputEvent inputEvent) {
        try {
            n1.a aVar = this.zza;
            Objects.requireNonNull(aVar);
            return aVar.c(uri, inputEvent);
        } catch (Exception e10) {
            return zzgbs.zzg(e10);
        }
    }
}
