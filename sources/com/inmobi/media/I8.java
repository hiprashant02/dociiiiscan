package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class I8 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f21572a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I8(L8 videoView) {
        super(Looper.getMainLooper());
        kotlin.jvm.internal.r.g(videoView, "videoView");
        this.f21572a = new WeakReference(videoView);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        C8 c82;
        G8 playbackEventListener;
        kotlin.jvm.internal.r.g(msg, "msg");
        L8 l82 = (L8) this.f21572a.get();
        if (l82 != null && msg.what == 1) {
            int duration = l82.getDuration();
            int currentPosition = l82.getCurrentPosition();
            if (duration != -1 && currentPosition != 0) {
                Object tag = l82.getTag();
                if (tag instanceof C8) {
                    c82 = (C8) tag;
                } else {
                    c82 = null;
                }
                if (c82 != null) {
                    Object obj = c82.f21404t.get("didCompleteQ1");
                    kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj).booleanValue() && (currentPosition * 4) - duration >= 0) {
                        c82.f21404t.put("didCompleteQ1", Boolean.TRUE);
                        H8 quartileCompletedListener = l82.getQuartileCompletedListener();
                        kotlin.jvm.internal.r.d(quartileCompletedListener);
                        ((Z7) quartileCompletedListener).a((byte) 0);
                    }
                    Object obj2 = c82.f21404t.get("didCompleteQ2");
                    kotlin.jvm.internal.r.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj2).booleanValue() && (currentPosition * 2) - duration >= 0) {
                        c82.f21404t.put("didCompleteQ2", Boolean.TRUE);
                        H8 quartileCompletedListener2 = l82.getQuartileCompletedListener();
                        if (quartileCompletedListener2 != null) {
                            ((Z7) quartileCompletedListener2).a((byte) 1);
                        }
                    }
                    Object obj3 = c82.f21404t.get("didCompleteQ3");
                    kotlin.jvm.internal.r.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) obj3).booleanValue() && (currentPosition * 4) - (duration * 3) >= 0) {
                        c82.f21404t.put("didCompleteQ3", Boolean.TRUE);
                        H8 quartileCompletedListener3 = l82.getQuartileCompletedListener();
                        if (quartileCompletedListener3 != null) {
                            ((Z7) quartileCompletedListener3).a((byte) 2);
                        }
                    }
                    if ((currentPosition / duration) * 100 > c82.D) {
                        Object obj4 = c82.f21404t.get("didQ4Fire");
                        kotlin.jvm.internal.r.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) obj4).booleanValue() && (playbackEventListener = l82.getPlaybackEventListener()) != null) {
                            ((C0807a8) playbackEventListener).a((byte) 5);
                        }
                    }
                }
            }
            sendEmptyMessageDelayed(1, 1000L);
        }
        super.handleMessage(msg);
    }
}
