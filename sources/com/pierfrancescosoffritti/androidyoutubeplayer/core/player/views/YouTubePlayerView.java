package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.i;
import androidx.lifecycle.l;
import bi.f;
import ci.g;
import com.pierfrancescosoffritti.androidyoutubeplayer.R$styleable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.r;
import xj.e0;
import zh.d;
/* compiled from: YouTubePlayerView.kt */
/* loaded from: classes3.dex */
public final class YouTubePlayerView extends ci.b implements i {

    /* renamed from: a  reason: collision with root package name */
    private final List<zh.b> f40608a;

    /* renamed from: b  reason: collision with root package name */
    private final b f40609b;

    /* renamed from: c  reason: collision with root package name */
    private final ci.a f40610c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f40611d;

    /* compiled from: YouTubePlayerView.kt */
    /* loaded from: classes3.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40612a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f40612a = iArr;
        }
    }

    /* compiled from: YouTubePlayerView.kt */
    /* loaded from: classes3.dex */
    public static final class b implements zh.b {
        b() {
        }

        @Override // zh.b
        public void a() {
            if (!YouTubePlayerView.this.f40608a.isEmpty()) {
                for (zh.b bVar : YouTubePlayerView.this.f40608a) {
                    bVar.a();
                }
                return;
            }
            throw new IllegalStateException("To enter fullscreen you need to first register a FullscreenListener.");
        }

        @Override // zh.b
        public void b(View fullscreenView, jk.a<e0> exitFullscreen) {
            r.g(fullscreenView, "fullscreenView");
            r.g(exitFullscreen, "exitFullscreen");
            if (!YouTubePlayerView.this.f40608a.isEmpty()) {
                for (zh.b bVar : YouTubePlayerView.this.f40608a) {
                    bVar.b(fullscreenView, exitFullscreen);
                }
                return;
            }
            throw new IllegalStateException("To enter fullscreen you need to first register a FullscreenListener.");
        }
    }

    /* compiled from: YouTubePlayerView.kt */
    /* loaded from: classes3.dex */
    public static final class c extends zh.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f40614a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ YouTubePlayerView f40615b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f40616c;

        c(String str, YouTubePlayerView youTubePlayerView, boolean z10) {
            this.f40614a = str;
            this.f40615b = youTubePlayerView;
            this.f40616c = z10;
        }

        @Override // zh.a, zh.d
        public void e(yh.a youTubePlayer) {
            boolean z10;
            r.g(youTubePlayer, "youTubePlayer");
            String str = this.f40614a;
            if (str != null) {
                YouTubePlayerView youTubePlayerView = this.f40615b;
                boolean z11 = this.f40616c;
                if (youTubePlayerView.f40610c.getCanPlay$core_release() && z11) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                f.a(youTubePlayer, z10, str, 0.0f);
            }
            youTubePlayer.d(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouTubePlayerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ViewGroup.LayoutParams b10;
        r.g(context, "context");
        this.f40608a = new ArrayList();
        b bVar = new b();
        this.f40609b = bVar;
        ci.a aVar = new ci.a(context, bVar, null, 0, 12, null);
        this.f40610c = aVar;
        b10 = g.b();
        addView(aVar, b10);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.YouTubePlayerView, 0, 0);
        r.f(obtainStyledAttributes, "context.theme.obtainStyl….YouTubePlayerView, 0, 0)");
        this.f40611d = obtainStyledAttributes.getBoolean(R$styleable.YouTubePlayerView_enableAutomaticInitialization, true);
        boolean z10 = obtainStyledAttributes.getBoolean(R$styleable.YouTubePlayerView_autoPlay, false);
        boolean z11 = obtainStyledAttributes.getBoolean(R$styleable.YouTubePlayerView_handleNetworkEvents, true);
        String string = obtainStyledAttributes.getString(R$styleable.YouTubePlayerView_videoId);
        obtainStyledAttributes.recycle();
        if (z10 && string == null) {
            throw new IllegalStateException("YouTubePlayerView: videoId is not set but autoPlay is set to true. This combination is not allowed.");
        }
        c cVar = new c(string, this, z10);
        if (this.f40611d) {
            aVar.f(cVar, z11, ai.a.f514b.a());
        }
    }

    private final void f() {
        this.f40610c.i();
    }

    private final void g() {
        this.f40610c.j();
    }

    public final boolean e(d youTubePlayerListener) {
        r.g(youTubePlayerListener, "youTubePlayerListener");
        return this.f40610c.getWebViewYouTubePlayer$core_release().c(youTubePlayerListener);
    }

    public final boolean getEnableAutomaticInitialization() {
        return this.f40611d;
    }

    public final void h() {
        this.f40610c.k();
    }

    @Override // androidx.lifecycle.i
    public void onStateChanged(l source, Lifecycle.Event event) {
        r.g(source, "source");
        r.g(event, "event");
        int i10 = a.f40612a[event.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    h();
                    return;
                }
                return;
            }
            g();
            return;
        }
        f();
    }

    public final void setCustomPlayerUi(View view) {
        r.g(view, "view");
        this.f40610c.setCustomPlayerUi(view);
    }

    public final void setEnableAutomaticInitialization(boolean z10) {
        this.f40611d = z10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public YouTubePlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        r.g(context, "context");
    }
}
