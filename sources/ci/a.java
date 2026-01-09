package ci;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import bi.b;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants$PlayerState;
import java.util.LinkedHashSet;
import java.util.Set;
import jk.l;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: LegacyYouTubePlayerView.kt */
/* loaded from: classes3.dex */
public final class a extends ci.b {

    /* renamed from: a  reason: collision with root package name */
    private final ci.c f8106a;

    /* renamed from: b  reason: collision with root package name */
    private final bi.b f8107b;

    /* renamed from: c  reason: collision with root package name */
    private final bi.e f8108c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f8109d;

    /* renamed from: e  reason: collision with root package name */
    private jk.a<e0> f8110e;

    /* renamed from: f  reason: collision with root package name */
    private final Set<zh.c> f8111f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8112g;

    /* compiled from: LegacyYouTubePlayerView.kt */
    /* renamed from: ci.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0134a extends zh.a {
        C0134a() {
        }

        @Override // zh.a, zh.d
        public void a(yh.a youTubePlayer, PlayerConstants$PlayerState state) {
            r.g(youTubePlayer, "youTubePlayer");
            r.g(state, "state");
            if (state == PlayerConstants$PlayerState.PLAYING && !a.this.g()) {
                youTubePlayer.pause();
            }
        }
    }

    /* compiled from: LegacyYouTubePlayerView.kt */
    /* loaded from: classes3.dex */
    public static final class b extends zh.a {
        b() {
        }

        @Override // zh.a, zh.d
        public void e(yh.a youTubePlayer) {
            r.g(youTubePlayer, "youTubePlayer");
            a.this.setYouTubePlayerReady$core_release(true);
            for (zh.c cVar : a.this.f8111f) {
                cVar.a(youTubePlayer);
            }
            a.this.f8111f.clear();
            youTubePlayer.d(this);
        }
    }

    /* compiled from: LegacyYouTubePlayerView.kt */
    /* loaded from: classes3.dex */
    static final class d extends s implements jk.a<e0> {

        /* renamed from: e  reason: collision with root package name */
        public static final d f8116e = new d();

        d() {
            super(0);
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LegacyYouTubePlayerView.kt */
    /* loaded from: classes3.dex */
    public static final class e extends s implements jk.a<e0> {

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ ai.a f8118f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ zh.d f8119g;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LegacyYouTubePlayerView.kt */
        /* renamed from: ci.a$e$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C0135a extends s implements l<yh.a, e0> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ zh.d f8120e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0135a(zh.d dVar) {
                super(1);
                this.f8120e = dVar;
            }

            public final void a(yh.a it2) {
                r.g(it2, "it");
                it2.c(this.f8120e);
            }

            @Override // jk.l
            public /* bridge */ /* synthetic */ e0 invoke(yh.a aVar) {
                a(aVar);
                return e0.f54843a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ai.a aVar, zh.d dVar) {
            super(0);
            this.f8118f = aVar;
            this.f8119g = dVar;
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
            a.this.getWebViewYouTubePlayer$core_release().e(new C0135a(this.f8119g), this.f8118f);
        }
    }

    public /* synthetic */ a(Context context, zh.b bVar, AttributeSet attributeSet, int i10, int i11, j jVar) {
        this(context, bVar, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    public final void f(zh.d youTubePlayerListener, boolean z10, ai.a playerOptions) {
        r.g(youTubePlayerListener, "youTubePlayerListener");
        r.g(playerOptions, "playerOptions");
        if (!this.f8109d) {
            if (z10) {
                this.f8107b.d();
            }
            e eVar = new e(playerOptions, youTubePlayerListener);
            this.f8110e = eVar;
            if (!z10) {
                eVar.invoke();
                return;
            }
            return;
        }
        throw new IllegalStateException("This YouTubePlayerView has already been initialized.");
    }

    public final boolean g() {
        if (!this.f8112g && !this.f8106a.f()) {
            return false;
        }
        return true;
    }

    public final boolean getCanPlay$core_release() {
        return this.f8112g;
    }

    public final ci.c getWebViewYouTubePlayer$core_release() {
        return this.f8106a;
    }

    public final boolean h() {
        return this.f8109d;
    }

    public final void i() {
        this.f8108c.k();
        this.f8112g = true;
    }

    public final void j() {
        this.f8106a.getYoutubePlayer$core_release().pause();
        this.f8108c.l();
        this.f8112g = false;
    }

    public final void k() {
        this.f8107b.a();
        removeView(this.f8106a);
        this.f8106a.removeAllViews();
        this.f8106a.destroy();
    }

    public final void setCustomPlayerUi(View view) {
        r.g(view, "view");
        removeViews(1, getChildCount() - 1);
        addView(view);
    }

    public final void setYouTubePlayerReady$core_release(boolean z10) {
        this.f8109d = z10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, zh.b listener, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        r.g(context, "context");
        r.g(listener, "listener");
        ci.c cVar = new ci.c(context, listener, null, 0, 12, null);
        this.f8106a = cVar;
        Context applicationContext = context.getApplicationContext();
        r.f(applicationContext, "context.applicationContext");
        bi.b bVar = new bi.b(applicationContext);
        this.f8107b = bVar;
        bi.e eVar = new bi.e();
        this.f8108c = eVar;
        this.f8110e = d.f8116e;
        this.f8111f = new LinkedHashSet();
        this.f8112g = true;
        addView(cVar, new FrameLayout.LayoutParams(-1, -1));
        cVar.c(eVar);
        cVar.c(new C0134a());
        cVar.c(new b());
        bVar.c().add(new c());
    }

    /* compiled from: LegacyYouTubePlayerView.kt */
    /* loaded from: classes3.dex */
    public static final class c implements b.a {
        c() {
        }

        @Override // bi.b.a
        public void onNetworkAvailable() {
            if (!a.this.h()) {
                a.this.f8110e.invoke();
            } else {
                a.this.f8108c.m(a.this.getWebViewYouTubePlayer$core_release().getYoutubePlayer$core_release());
            }
        }

        @Override // bi.b.a
        public void onNetworkUnavailable() {
        }
    }
}
