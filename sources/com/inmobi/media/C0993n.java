package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* renamed from: com.inmobi.media.n  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0993n extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (kotlin.jvm.internal.r.b(str, "android.media.VOLUME_CHANGED_ACTION")) {
            C1065s.c();
        }
    }
}
