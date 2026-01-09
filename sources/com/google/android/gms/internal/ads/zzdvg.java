package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public class zzdvg extends Exception {
    private final int zza;

    public zzdvg(int i10) {
        this.zza = i10;
    }

    public final int zza() {
        return this.zza;
    }

    public zzdvg(int i10, String str) {
        super(str);
        this.zza = i10;
    }

    public zzdvg(int i10, String str, Throwable th2) {
        super(str, th2);
        this.zza = 1;
    }
}
