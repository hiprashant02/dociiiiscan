package com.google.android.gms.internal.measurement;

import android.os.Build;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes3.dex */
public final class zzbs {
    public static final int zza;

    static {
        int i10;
        if (Build.VERSION.SDK_INT >= 31) {
            i10 = MediaHttpDownloader.MAXIMUM_CHUNK_SIZE;
        } else {
            i10 = 0;
        }
        zza = i10;
    }
}
