package zh;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlaybackQuality;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlaybackRate;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerError;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerState;
import kotlin.jvm.internal.r;
/* compiled from: AbstractYouTubePlayerListener.kt */
/* loaded from: classes3.dex */
public abstract class a implements d {
    @Override // zh.d
    public void a(yh.a youTubePlayer, PlayerConstants$PlayerState state) {
        r.g(youTubePlayer, "youTubePlayer");
        r.g(state, "state");
    }

    @Override // zh.d
    public void b(yh.a youTubePlayer, float f10) {
        r.g(youTubePlayer, "youTubePlayer");
    }

    @Override // zh.d
    public void c(yh.a youTubePlayer, PlayerConstants$PlaybackQuality playbackQuality) {
        r.g(youTubePlayer, "youTubePlayer");
        r.g(playbackQuality, "playbackQuality");
    }

    @Override // zh.d
    public void d(yh.a youTubePlayer, float f10) {
        r.g(youTubePlayer, "youTubePlayer");
    }

    @Override // zh.d
    public void e(yh.a youTubePlayer) {
        r.g(youTubePlayer, "youTubePlayer");
    }

    @Override // zh.d
    public void f(yh.a youTubePlayer, float f10) {
        r.g(youTubePlayer, "youTubePlayer");
    }

    @Override // zh.d
    public void g(yh.a youTubePlayer, PlayerConstants$PlaybackRate playbackRate) {
        r.g(youTubePlayer, "youTubePlayer");
        r.g(playbackRate, "playbackRate");
    }

    @Override // zh.d
    public void h(yh.a youTubePlayer, String videoId) {
        r.g(youTubePlayer, "youTubePlayer");
        r.g(videoId, "videoId");
    }

    @Override // zh.d
    public void i(yh.a youTubePlayer, PlayerConstants$PlayerError error) {
        r.g(youTubePlayer, "youTubePlayer");
        r.g(error, "error");
    }

    @Override // zh.d
    public void j(yh.a youTubePlayer) {
        r.g(youTubePlayer, "youTubePlayer");
    }
}
