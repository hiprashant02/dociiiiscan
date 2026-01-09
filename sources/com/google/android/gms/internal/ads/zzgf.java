package com.google.android.gms.internal.ads;

import java.io.IOException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public class zzgf extends IOException {
    public final int zza;

    public zzgf(int i10) {
        this.zza = i10;
    }

    public zzgf(String str, int i10) {
        super(str);
        this.zza = i10;
    }

    public zzgf(String str, Throwable th2, int i10) {
        super(str, th2);
        this.zza = i10;
    }

    public zzgf(Throwable th2, int i10) {
        super(th2);
        this.zza = i10;
    }
}
