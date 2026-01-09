package com.vungle.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.vungle.ads.internal.util.o;
/* compiled from: RingerModeReceiver.kt */
/* loaded from: classes5.dex */
public final class r extends BroadcastReceiver {
    private com.vungle.ads.internal.ui.j webClient;

    public final com.vungle.ads.internal.ui.j getWebClient() {
        return this.webClient;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        com.vungle.ads.internal.ui.j jVar;
        if (intent != null) {
            try {
                action = intent.getAction();
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                if (localizedMessage != null) {
                    o.Companion.e("RingerModeReceiver", localizedMessage);
                    return;
                }
                return;
            }
        } else {
            action = null;
        }
        if (kotlin.jvm.internal.r.b(action, "android.media.RINGER_MODE_CHANGED")) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", -1);
            o.a aVar = o.Companion;
            aVar.d("RingerModeReceiver", "receive ringermode: " + intExtra);
            if (intExtra != 0) {
                if (intExtra != 1) {
                    if (intExtra == 2 && (jVar = this.webClient) != null) {
                        jVar.notifySilentModeChange(false);
                        return;
                    }
                    return;
                }
                com.vungle.ads.internal.ui.j jVar2 = this.webClient;
                if (jVar2 != null) {
                    jVar2.notifySilentModeChange(true);
                    return;
                }
                return;
            }
            com.vungle.ads.internal.ui.j jVar3 = this.webClient;
            if (jVar3 != null) {
                jVar3.notifySilentModeChange(true);
            }
        }
    }

    public final void setWebClient(com.vungle.ads.internal.ui.j jVar) {
        this.webClient = jVar;
    }
}
