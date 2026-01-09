package com.google.android.gms.internal.ads;

import org.opencv.android.LoaderCallbackInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public class zzfa {
    public final int zzd;

    public static String zze(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) ((i10 >> 24) & LoaderCallbackInterface.INIT_FAILED));
        sb2.append((char) ((i10 >> 16) & LoaderCallbackInterface.INIT_FAILED));
        sb2.append((char) ((i10 >> 8) & LoaderCallbackInterface.INIT_FAILED));
        sb2.append((char) (i10 & LoaderCallbackInterface.INIT_FAILED));
        return sb2.toString();
    }

    public String toString() {
        return zze(this.zzd);
    }
}
