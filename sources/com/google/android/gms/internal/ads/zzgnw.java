package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgnw extends RuntimeException {
    public zzgnw(String str) {
        super(str);
    }

    public static Object zza(zzgnv zzgnvVar) {
        try {
            return zzgnvVar.zza();
        } catch (Exception e10) {
            throw new zzgnw(e10);
        }
    }

    public zzgnw(String str, Throwable th2) {
        super(str, th2);
    }

    public zzgnw(Throwable th2) {
        super(th2);
    }
}
