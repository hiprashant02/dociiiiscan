package yh;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlaybackQuality;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlaybackRate;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerError;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerState;
import java.util.Collection;
import kotlin.jvm.internal.r;
import kotlin.text.u;
/* compiled from: YouTubePlayerBridge.kt */
/* loaded from: classes3.dex */
public final class m {

    /* renamed from: c */
    public static final a f55243c = new a(null);

    /* renamed from: a */
    private final b f55244a;

    /* renamed from: b */
    private final Handler f55245b;

    /* compiled from: YouTubePlayerBridge.kt */
    /* loaded from: classes3.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: YouTubePlayerBridge.kt */
    /* loaded from: classes3.dex */
    public interface b {
        void a();

        yh.a getInstance();

        Collection<zh.d> getListeners();
    }

    public m(b youTubePlayerOwner) {
        r.g(youTubePlayerOwner, "youTubePlayerOwner");
        this.f55244a = youTubePlayerOwner;
        this.f55245b = new Handler(Looper.getMainLooper());
    }

    private final PlayerConstants$PlaybackQuality l(String str) {
        boolean x10;
        boolean x11;
        boolean x12;
        boolean x13;
        boolean x14;
        boolean x15;
        boolean x16;
        x10 = u.x(str, "small", true);
        if (!x10) {
            x11 = u.x(str, "medium", true);
            if (!x11) {
                x12 = u.x(str, "large", true);
                if (!x12) {
                    x13 = u.x(str, "hd720", true);
                    if (!x13) {
                        x14 = u.x(str, "hd1080", true);
                        if (!x14) {
                            x15 = u.x(str, "highres", true);
                            if (!x15) {
                                x16 = u.x(str, "default", true);
                                if (x16) {
                                    return PlayerConstants$PlaybackQuality.DEFAULT;
                                }
                                return PlayerConstants$PlaybackQuality.UNKNOWN;
                            }
                            return PlayerConstants$PlaybackQuality.HIGH_RES;
                        }
                        return PlayerConstants$PlaybackQuality.HD1080;
                    }
                    return PlayerConstants$PlaybackQuality.HD720;
                }
                return PlayerConstants$PlaybackQuality.LARGE;
            }
            return PlayerConstants$PlaybackQuality.MEDIUM;
        }
        return PlayerConstants$PlaybackQuality.SMALL;
    }

    private final PlayerConstants$PlaybackRate m(String str) {
        boolean x10;
        boolean x11;
        boolean x12;
        boolean x13;
        boolean x14;
        x10 = u.x(str, "0.25", true);
        if (!x10) {
            x11 = u.x(str, "0.5", true);
            if (!x11) {
                x12 = u.x(str, "1", true);
                if (!x12) {
                    x13 = u.x(str, "1.5", true);
                    if (!x13) {
                        x14 = u.x(str, "2", true);
                        if (x14) {
                            return PlayerConstants$PlaybackRate.RATE_2;
                        }
                        return PlayerConstants$PlaybackRate.UNKNOWN;
                    }
                    return PlayerConstants$PlaybackRate.RATE_1_5;
                }
                return PlayerConstants$PlaybackRate.RATE_1;
            }
            return PlayerConstants$PlaybackRate.RATE_0_5;
        }
        return PlayerConstants$PlaybackRate.RATE_0_25;
    }

    private final PlayerConstants$PlayerError n(String str) {
        boolean x10;
        boolean x11;
        boolean x12;
        boolean x13;
        boolean x14;
        x10 = u.x(str, "2", true);
        if (!x10) {
            x11 = u.x(str, "5", true);
            if (!x11) {
                x12 = u.x(str, "100", true);
                if (!x12) {
                    x13 = u.x(str, "101", true);
                    if (!x13) {
                        x14 = u.x(str, "150", true);
                        if (x14) {
                            return PlayerConstants$PlayerError.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER;
                        }
                        return PlayerConstants$PlayerError.UNKNOWN;
                    }
                    return PlayerConstants$PlayerError.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER;
                }
                return PlayerConstants$PlayerError.VIDEO_NOT_FOUND;
            }
            return PlayerConstants$PlayerError.HTML_5_PLAYER;
        }
        return PlayerConstants$PlayerError.INVALID_PARAMETER_IN_REQUEST;
    }

    private final PlayerConstants$PlayerState o(String str) {
        boolean x10;
        boolean x11;
        boolean x12;
        boolean x13;
        boolean x14;
        boolean x15;
        x10 = u.x(str, "UNSTARTED", true);
        if (!x10) {
            x11 = u.x(str, "ENDED", true);
            if (!x11) {
                x12 = u.x(str, "PLAYING", true);
                if (!x12) {
                    x13 = u.x(str, "PAUSED", true);
                    if (!x13) {
                        x14 = u.x(str, "BUFFERING", true);
                        if (!x14) {
                            x15 = u.x(str, "CUED", true);
                            if (x15) {
                                return PlayerConstants$PlayerState.VIDEO_CUED;
                            }
                            return PlayerConstants$PlayerState.UNKNOWN;
                        }
                        return PlayerConstants$PlayerState.BUFFERING;
                    }
                    return PlayerConstants$PlayerState.PAUSED;
                }
                return PlayerConstants$PlayerState.PLAYING;
            }
            return PlayerConstants$PlayerState.ENDED;
        }
        return PlayerConstants$PlayerState.UNSTARTED;
    }

    public static final void p(m this$0) {
        r.g(this$0, "this$0");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.j(this$0.f55244a.getInstance());
        }
    }

    public static final void q(m this$0, PlayerConstants$PlayerError playerError) {
        r.g(this$0, "this$0");
        r.g(playerError, "$playerError");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.i(this$0.f55244a.getInstance(), playerError);
        }
    }

    public static final void r(m this$0, PlayerConstants$PlaybackQuality playbackQuality) {
        r.g(this$0, "this$0");
        r.g(playbackQuality, "$playbackQuality");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.c(this$0.f55244a.getInstance(), playbackQuality);
        }
    }

    public static final void s(m this$0, PlayerConstants$PlaybackRate playbackRate) {
        r.g(this$0, "this$0");
        r.g(playbackRate, "$playbackRate");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.g(this$0.f55244a.getInstance(), playbackRate);
        }
    }

    public static final void t(m this$0) {
        r.g(this$0, "this$0");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.e(this$0.f55244a.getInstance());
        }
    }

    public static final void u(m this$0, PlayerConstants$PlayerState playerState) {
        r.g(this$0, "this$0");
        r.g(playerState, "$playerState");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.a(this$0.f55244a.getInstance(), playerState);
        }
    }

    public static final void v(m this$0, float f10) {
        r.g(this$0, "this$0");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.b(this$0.f55244a.getInstance(), f10);
        }
    }

    public static final void w(m this$0, float f10) {
        r.g(this$0, "this$0");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.f(this$0.f55244a.getInstance(), f10);
        }
    }

    public static final void x(m this$0, String videoId) {
        r.g(this$0, "this$0");
        r.g(videoId, "$videoId");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.h(this$0.f55244a.getInstance(), videoId);
        }
    }

    public static final void y(m this$0, float f10) {
        r.g(this$0, "this$0");
        for (zh.d dVar : this$0.f55244a.getListeners()) {
            dVar.d(this$0.f55244a.getInstance(), f10);
        }
    }

    public static final void z(m this$0) {
        r.g(this$0, "this$0");
        this$0.f55244a.a();
    }

    @JavascriptInterface
    public final boolean sendApiChange() {
        return this.f55245b.post(new f(this));
    }

    @JavascriptInterface
    public final void sendError(String error) {
        r.g(error, "error");
        this.f55245b.post(new c(this, n(error)));
    }

    @JavascriptInterface
    public final void sendPlaybackQualityChange(String quality) {
        r.g(quality, "quality");
        this.f55245b.post(new d(this, l(quality)));
    }

    @JavascriptInterface
    public final void sendPlaybackRateChange(String rate) {
        r.g(rate, "rate");
        this.f55245b.post(new j(this, m(rate)));
    }

    @JavascriptInterface
    public final boolean sendReady() {
        return this.f55245b.post(new e(this));
    }

    @JavascriptInterface
    public final void sendStateChange(String state) {
        r.g(state, "state");
        this.f55245b.post(new l(this, o(state)));
    }

    @JavascriptInterface
    public final void sendVideoCurrentTime(String seconds) {
        r.g(seconds, "seconds");
        try {
            this.f55245b.post(new g(this, Float.parseFloat(seconds)));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final void sendVideoDuration(String seconds) {
        r.g(seconds, "seconds");
        try {
            if (TextUtils.isEmpty(seconds)) {
                seconds = "0";
            }
            this.f55245b.post(new k(this, Float.parseFloat(seconds)));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendVideoId(String videoId) {
        r.g(videoId, "videoId");
        return this.f55245b.post(new h(this, videoId));
    }

    @JavascriptInterface
    public final void sendVideoLoadedFraction(String fraction) {
        r.g(fraction, "fraction");
        try {
            this.f55245b.post(new yh.b(this, Float.parseFloat(fraction)));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendYouTubeIFrameAPIReady() {
        return this.f55245b.post(new i(this));
    }
}
