package ci;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.r;
import yj.z;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WebViewYouTubePlayer.kt */
/* loaded from: classes3.dex */
public final class f implements yh.a {

    /* renamed from: a  reason: collision with root package name */
    private final WebView f8130a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f8131b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<zh.d> f8132c;

    public f(WebView webView) {
        r.g(webView, "webView");
        this.f8130a = webView;
        this.f8131b = new Handler(Looper.getMainLooper());
        this.f8132c = new LinkedHashSet();
    }

    private final void g(final WebView webView, final String str, Object... objArr) {
        String obj;
        final ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj2 : objArr) {
            if (obj2 instanceof String) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append('\'');
                sb2.append(obj2);
                sb2.append('\'');
                obj = sb2.toString();
            } else {
                obj = obj2.toString();
            }
            arrayList.add(obj);
        }
        this.f8131b.post(new Runnable() { // from class: ci.e
            @Override // java.lang.Runnable
            public final void run() {
                f.h(webView, str, arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(WebView this_invoke, String function, List stringArgs) {
        String S;
        r.g(this_invoke, "$this_invoke");
        r.g(function, "$function");
        r.g(stringArgs, "$stringArgs");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("javascript:");
        sb2.append(function);
        sb2.append('(');
        S = z.S(stringArgs, SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null);
        sb2.append(S);
        sb2.append(')');
        this_invoke.loadUrl(sb2.toString());
    }

    @Override // yh.a
    public void a(String videoId, float f10) {
        r.g(videoId, "videoId");
        g(this.f8130a, "cueVideo", videoId, Float.valueOf(f10));
    }

    @Override // yh.a
    public void b(String videoId, float f10) {
        r.g(videoId, "videoId");
        g(this.f8130a, "loadVideo", videoId, Float.valueOf(f10));
    }

    @Override // yh.a
    public boolean c(zh.d listener) {
        r.g(listener, "listener");
        return this.f8132c.add(listener);
    }

    @Override // yh.a
    public boolean d(zh.d listener) {
        r.g(listener, "listener");
        return this.f8132c.remove(listener);
    }

    public final Set<zh.d> f() {
        return this.f8132c;
    }

    public final void i() {
        this.f8132c.clear();
        this.f8131b.removeCallbacksAndMessages(null);
    }

    @Override // yh.a
    public void pause() {
        g(this.f8130a, "pauseVideo", new Object[0]);
    }
}
