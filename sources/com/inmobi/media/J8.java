package com.inmobi.media;

import android.media.MediaPlayer;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class J8 implements MediaPlayer.OnPreparedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L8 f21596a;

    public J8(L8 l82) {
        this.f21596a = l82;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mp) {
        C8 c82;
        Object obj;
        Boolean bool;
        Object obj2;
        HashMap hashMap;
        E8 e82;
        Object obj3;
        HashMap hashMap2;
        HashMap hashMap3;
        kotlin.jvm.internal.r.g(mp, "mp");
        if (this.f21596a.getMediaPlayer() == null) {
            return;
        }
        C0897g8 mediaPlayer = this.f21596a.getMediaPlayer();
        if (mediaPlayer != null) {
            mediaPlayer.f22494a = 2;
        }
        L8 l82 = this.f21596a;
        l82.f21678r = true;
        l82.f21677q = true;
        l82.f21676p = true;
        E8 e83 = l82.f21674n;
        if (e83 != null) {
            e83.setEnabled(true);
        }
        this.f21596a.f21665e = mp.getVideoWidth();
        this.f21596a.f21666f = mp.getVideoHeight();
        Object tag = this.f21596a.getTag();
        Boolean bool2 = null;
        if (tag instanceof C8) {
            c82 = (C8) tag;
        } else {
            c82 = null;
        }
        int i10 = 0;
        if (c82 != null) {
            Object obj4 = c82.f21404t.get("didCompleteQ4");
            kotlin.jvm.internal.r.e(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj4).booleanValue()) {
                this.f21596a.a(8, 0);
                Object obj5 = c82.f21404t.get("placementType");
                kotlin.jvm.internal.r.e(obj5, "null cannot be cast to non-null type kotlin.Byte");
                if (((Byte) obj5).byteValue() == 1) {
                    return;
                }
            }
        }
        G8 playbackEventListener = this.f21596a.getPlaybackEventListener();
        if (playbackEventListener != null) {
            ((C0807a8) playbackEventListener).a((byte) 0);
        }
        if (c82 != null && (hashMap3 = c82.f21404t) != null) {
            obj = hashMap3.get("didCompleteQ4");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (kotlin.jvm.internal.r.b(bool, Boolean.FALSE)) {
            Object obj6 = c82.f21404t.get("seekPosition");
            kotlin.jvm.internal.r.e(obj6, "null cannot be cast to non-null type kotlin.Int");
            i10 = ((Integer) obj6).intValue();
        }
        L8 l83 = this.f21596a;
        if (l83.f21665e != 0 && l83.f21666f != 0) {
            C0897g8 mediaPlayer2 = l83.getMediaPlayer();
            if (mediaPlayer2 != null && 3 == mediaPlayer2.f22495b) {
                if (c82 != null && (hashMap2 = c82.f21404t) != null) {
                    obj3 = hashMap2.get("isFullScreen");
                } else {
                    obj3 = null;
                }
                if (obj3 instanceof Boolean) {
                    bool2 = (Boolean) obj3;
                }
                if (kotlin.jvm.internal.r.b(bool2, Boolean.TRUE)) {
                    this.f21596a.start();
                }
                E8 e84 = this.f21596a.f21674n;
                if (e84 != null) {
                    e84.d();
                    return;
                }
                return;
            } else if (!this.f21596a.isPlaying()) {
                if ((i10 != 0 || this.f21596a.getCurrentPosition() > 0) && (e82 = this.f21596a.f21674n) != null) {
                    e82.d();
                    return;
                }
                return;
            } else {
                return;
            }
        }
        C0897g8 mediaPlayer3 = l83.getMediaPlayer();
        if (mediaPlayer3 != null && 3 == mediaPlayer3.f22495b) {
            if (c82 != null && (hashMap = c82.f21404t) != null) {
                obj2 = hashMap.get("isFullScreen");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof Boolean) {
                bool2 = (Boolean) obj2;
            }
            if (kotlin.jvm.internal.r.b(bool2, Boolean.TRUE)) {
                this.f21596a.start();
            }
        }
    }
}
