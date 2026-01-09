package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.inmobi.media.C0811ac;
/* renamed from: com.inmobi.media.ac  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0811ac extends BroadcastReceiver {
    public static final void a(Intent intent, Context context) {
        kotlin.jvm.internal.r.g(intent, "$intent");
        kotlin.jvm.internal.r.g(context, "$context");
        C0841cc.a(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(intent, "intent");
        Kb.a(new Runnable() { // from class: af.x4
            @Override // java.lang.Runnable
            public final void run() {
                C0811ac.a(intent, context);
            }
        });
    }
}
