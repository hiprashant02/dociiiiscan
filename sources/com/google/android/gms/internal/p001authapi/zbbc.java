package com.google.android.gms.internal.p001authapi;

import android.os.Build;
import com.google.api.client.googleapis.media.MediaHttpDownloader;
/* compiled from: com.google.android.gms:play-services-auth@@20.5.0 */
/* renamed from: com.google.android.gms.internal.auth-api.zbbc  reason: invalid package */
/* loaded from: classes3.dex */
public final class zbbc {
    public static final int zba;

    static {
        int i10;
        if (Build.VERSION.SDK_INT >= 31) {
            i10 = MediaHttpDownloader.MAXIMUM_CHUNK_SIZE;
        } else {
            i10 = 0;
        }
        zba = i10;
    }
}
