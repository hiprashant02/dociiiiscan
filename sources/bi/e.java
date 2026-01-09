package bi;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerError;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerState;
import kotlin.jvm.internal.r;
/* compiled from: PlaybackResumer.kt */
/* loaded from: classes3.dex */
public final class e extends zh.a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f7705a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f7706b;

    /* renamed from: c  reason: collision with root package name */
    private PlayerConstants$PlayerError f7707c;

    /* renamed from: d  reason: collision with root package name */
    private String f7708d;

    /* renamed from: e  reason: collision with root package name */
    private float f7709e;

    /* compiled from: PlaybackResumer.kt */
    /* loaded from: classes3.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7710a;

        static {
            int[] iArr = new int[PlayerConstants$PlayerState.values().length];
            try {
                iArr[PlayerConstants$PlayerState.ENDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerConstants$PlayerState.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerConstants$PlayerState.PLAYING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7710a = iArr;
        }
    }

    @Override // zh.a, zh.d
    public void a(yh.a youTubePlayer, PlayerConstants$PlayerState state) {
        r.g(youTubePlayer, "youTubePlayer");
        r.g(state, "state");
        int i10 = a.f7710a[state.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                this.f7706b = true;
                return;
            }
            return;
        }
        this.f7706b = false;
    }

    @Override // zh.a, zh.d
    public void b(yh.a youTubePlayer, float f10) {
        r.g(youTubePlayer, "youTubePlayer");
        this.f7709e = f10;
    }

    @Override // zh.a, zh.d
    public void h(yh.a youTubePlayer, String videoId) {
        r.g(youTubePlayer, "youTubePlayer");
        r.g(videoId, "videoId");
        this.f7708d = videoId;
    }

    @Override // zh.a, zh.d
    public void i(yh.a youTubePlayer, PlayerConstants$PlayerError error) {
        r.g(youTubePlayer, "youTubePlayer");
        r.g(error, "error");
        if (error == PlayerConstants$PlayerError.HTML_5_PLAYER) {
            this.f7707c = error;
        }
    }

    public final void k() {
        this.f7705a = true;
    }

    public final void l() {
        this.f7705a = false;
    }

    public final void m(yh.a youTubePlayer) {
        r.g(youTubePlayer, "youTubePlayer");
        String str = this.f7708d;
        if (str == null) {
            return;
        }
        boolean z10 = this.f7706b;
        if (z10 && this.f7707c == PlayerConstants$PlayerError.HTML_5_PLAYER) {
            f.a(youTubePlayer, this.f7705a, str, this.f7709e);
        } else if (!z10 && this.f7707c == PlayerConstants$PlayerError.HTML_5_PLAYER) {
            youTubePlayer.a(str, this.f7709e);
        }
        this.f7707c = null;
    }
}
