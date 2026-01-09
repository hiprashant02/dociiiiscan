package ci;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.ironsource.cc;
import com.pierfrancescosoffritti.androidyoutubeplayer.R$raw;
import java.io.InputStream;
import java.util.Collection;
import java.util.Set;
import jk.l;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlin.text.u;
import xj.e0;
import yh.m;
import yj.z;
/* compiled from: WebViewYouTubePlayer.kt */
/* loaded from: classes3.dex */
public final class c extends WebView implements m.b {

    /* renamed from: a  reason: collision with root package name */
    private final zh.b f8121a;

    /* renamed from: b  reason: collision with root package name */
    private final f f8122b;

    /* renamed from: c  reason: collision with root package name */
    private l<? super yh.a, e0> f8123c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f8124d;

    /* compiled from: WebViewYouTubePlayer.kt */
    /* loaded from: classes3.dex */
    public static final class a extends WebChromeClient {

        /* compiled from: WebViewYouTubePlayer.kt */
        /* renamed from: ci.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        static final class C0136a extends s implements jk.a<e0> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ WebChromeClient.CustomViewCallback f8126e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0136a(WebChromeClient.CustomViewCallback customViewCallback) {
                super(0);
                this.f8126e = customViewCallback;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f8126e.onCustomViewHidden();
            }
        }

        a() {
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
            if (defaultVideoPoster == null) {
                return Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
            }
            return defaultVideoPoster;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            super.onHideCustomView();
            c.this.f8121a.a();
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            r.g(view, "view");
            r.g(callback, "callback");
            super.onShowCustomView(view, callback);
            c.this.f8121a.b(view, new C0136a(callback));
        }
    }

    public /* synthetic */ c(Context context, zh.b bVar, AttributeSet attributeSet, int i10, int i11, j jVar) {
        this(context, bVar, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    private final void d(ai.a aVar) {
        String G;
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setCacheMode(-1);
        addJavascriptInterface(new m(this), "YouTubePlayerBridge");
        InputStream openRawResource = getResources().openRawResource(R$raw.ayp_youtube_player);
        r.f(openRawResource, "resources.openRawResourc…R.raw.ayp_youtube_player)");
        G = u.G(d.a(openRawResource), "<<injectedPlayerVars>>", aVar.toString(), false, 4, null);
        loadDataWithBaseURL(aVar.b(), G, "text/html", cc.N, null);
        setWebChromeClient(new a());
    }

    @Override // yh.m.b
    public void a() {
        l<? super yh.a, e0> lVar = this.f8123c;
        if (lVar == null) {
            r.x("youTubePlayerInitListener");
            lVar = null;
        }
        lVar.invoke(this.f8122b);
    }

    public final boolean c(zh.d listener) {
        r.g(listener, "listener");
        return this.f8122b.f().add(listener);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f8122b.i();
        super.destroy();
    }

    public final void e(l<? super yh.a, e0> initListener, ai.a aVar) {
        r.g(initListener, "initListener");
        this.f8123c = initListener;
        if (aVar == null) {
            aVar = ai.a.f514b.a();
        }
        d(aVar);
    }

    public final boolean f() {
        return this.f8124d;
    }

    @Override // yh.m.b
    public yh.a getInstance() {
        return this.f8122b;
    }

    @Override // yh.m.b
    public Collection<zh.d> getListeners() {
        Set m02;
        m02 = z.m0(this.f8122b.f());
        return m02;
    }

    public final yh.a getYoutubePlayer$core_release() {
        return this.f8122b;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        if (this.f8124d && (i10 == 8 || i10 == 4)) {
            return;
        }
        super.onWindowVisibilityChanged(i10);
    }

    public final void setBackgroundPlaybackEnabled$core_release(boolean z10) {
        this.f8124d = z10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, zh.b listener, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        r.g(context, "context");
        r.g(listener, "listener");
        this.f8121a = listener;
        this.f8122b = new f(this);
    }
}
