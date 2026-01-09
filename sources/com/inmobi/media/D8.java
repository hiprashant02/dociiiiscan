package com.inmobi.media;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class D8 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f21408a;

    public D8(E8 controller) {
        kotlin.jvm.internal.r.g(controller, "controller");
        this.f21408a = new WeakReference(controller);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        L8 l82;
        kotlin.jvm.internal.r.g(msg, "msg");
        if (msg.what == 2) {
            E8 e82 = (E8) this.f21408a.get();
            if (e82 != null) {
                L8 l83 = e82.f21454d;
                if (l83 != null) {
                    int currentPosition = l83.getCurrentPosition();
                    int duration = l83.getDuration();
                    if (duration != 0) {
                        e82.f21458h.setProgress((currentPosition * 100) / duration);
                    }
                }
                if (e82.f21455e && (l82 = e82.f21454d) != null && l82.isPlaying()) {
                    Message obtainMessage = obtainMessage(2);
                    kotlin.jvm.internal.r.f(obtainMessage, "obtainMessage(...)");
                    sendMessageDelayed(obtainMessage, 200L);
                    return;
                }
                return;
            }
            return;
        }
        super.handleMessage(msg);
    }
}
