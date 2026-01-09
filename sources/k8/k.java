package k8;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ConsoleMessage;
import android.webkit.MimeTypeMap;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import b2.j;
import com.android.volley.VolleyError;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.pdfeditor.WEditorActivity;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationErrorResponse;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import kotlin.text.x;
import u2.o;
/* compiled from: WebViewController.kt */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a */
    private final WEditorActivity f47498a;

    /* renamed from: b */
    private final WebView f47499b;

    /* compiled from: WebViewController.kt */
    /* loaded from: classes2.dex */
    public static final class a implements j.c {

        /* renamed from: a */
        private Context f47500a;

        public a(Context context) {
            r.g(context, "context");
            this.f47500a = context;
        }

        private final String b(String str) {
            boolean w10;
            boolean w11;
            boolean w12;
            w10 = u.w(str, ".js", false, 2, null);
            if (!w10) {
                w11 = u.w(str, ".mjs", false, 2, null);
                if (!w11) {
                    w12 = u.w(str, ".wasm", false, 2, null);
                    if (w12) {
                        return "application/wasm";
                    }
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
                    if (mimeTypeFromExtension == null) {
                        return "text/plain";
                    }
                    return mimeTypeFromExtension;
                }
                return "application/javascript";
            }
            return "application/javascript";
        }

        @Override // b2.j.c
        public WebResourceResponse a(String spath) {
            r.g(spath, "spath");
            if (TextUtils.isEmpty(spath)) {
                spath = com.vungle.ads.internal.e.AD_INDEX_FILE_NAME;
            }
            String str = "www/" + spath;
            try {
                Context context = this.f47500a;
                if (context == null) {
                    r.x("context");
                    context = null;
                }
                InputStream open = context.getAssets().open(str);
                r.f(open, "open(...)");
                return new WebResourceResponse(b(str), null, open);
            } catch (IOException e10) {
                Log.e("CustomAssetsPathHandler", "Error opening asset path: " + spath, e10);
                return new WebResourceResponse(null, null, null);
            }
        }
    }

    /* compiled from: WebViewController.kt */
    /* loaded from: classes2.dex */
    public static final class c extends WebChromeClient {
        c() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage message) {
            r.g(message, "message");
            Log.d("JS_ERROR_MSG", message.message() + " -- From line " + message.lineNumber() + " of " + message.sourceId());
            return true;
        }
    }

    public k(WEditorActivity wEditorActivity, WebView webView) {
        r.g(wEditorActivity, "wEditorActivity");
        r.g(webView, "webView");
        this.f47498a = wEditorActivity;
        this.f47499b = webView;
    }

    private final InputStream b(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        r.f(byteArray, "toByteArray(...)");
        return new ByteArrayInputStream(byteArray);
    }

    public static final void f(k kVar) {
        kVar.f47499b.loadUrl("https://localhost/index.html");
    }

    private final WebResourceResponse g(String str) {
        Throwable th2;
        boolean Q;
        String str2;
        Bitmap.CompressFormat compressFormat;
        boolean Q2;
        boolean Q3;
        boolean Q4;
        Throwable th3 = null;
        try {
            Locale ROOT = Locale.ROOT;
            r.f(ROOT, "ROOT");
            String lowerCase = str.toLowerCase(ROOT);
            r.f(lowerCase, "toLowerCase(...)");
            Q = x.Q(lowerCase, ".jpg", false, 2, null);
            if (!Q) {
                r.f(ROOT, "ROOT");
                String lowerCase2 = str.toLowerCase(ROOT);
                r.f(lowerCase2, "toLowerCase(...)");
                Q2 = x.Q(lowerCase2, ".jpeg", false, 2, null);
                if (!Q2) {
                    r.f(ROOT, "ROOT");
                    String lowerCase3 = str.toLowerCase(ROOT);
                    r.f(lowerCase3, "toLowerCase(...)");
                    Q3 = x.Q(lowerCase3, ".png", false, 2, null);
                    if (Q3) {
                        str2 = "image/png";
                        compressFormat = Bitmap.CompressFormat.PNG;
                    } else {
                        r.f(ROOT, "ROOT");
                        String lowerCase4 = str.toLowerCase(ROOT);
                        r.f(lowerCase4, "toLowerCase(...)");
                        Q4 = x.Q(lowerCase4, ".webp", false, 2, null);
                        if (!Q4) {
                            return null;
                        }
                        str2 = "image/webp";
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    }
                    return new WebResourceResponse(str2, "UTF-8", b(h(str), compressFormat));
                }
            }
            str2 = "image/jpg";
            compressFormat = Bitmap.CompressFormat.JPEG;
            return new WebResourceResponse(str2, "UTF-8", b(h(str), compressFormat));
        } catch (Exception e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                th2 = cause.getCause();
            } else {
                th2 = null;
            }
            int i10 = 404;
            if (th2 instanceof VolleyError) {
                Throwable cause2 = e10.getCause();
                if (cause2 != null) {
                    th3 = cause2.getCause();
                }
                r.e(th3, "null cannot be cast to non-null type com.android.volley.VolleyError");
                t2.d dVar = ((VolleyError) th3).f8682a;
                if (dVar != null) {
                    i10 = dVar.f52793a;
                }
            }
            Charset UTF_8 = StandardCharsets.UTF_8;
            r.f(UTF_8, "UTF_8");
            byte[] bytes = MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR.getBytes(UTF_8);
            r.f(bytes, "getBytes(...)");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "text/plain; charset=utf-8");
            return new WebResourceResponse("text/plain", "UTF-8", i10, MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR, hashMap, byteArrayInputStream);
        }
    }

    public final WebResourceResponse c(String url) {
        int i10;
        r.g(url, "url");
        new String();
        com.android.volley.e a10 = o.a(this.f47498a);
        r.f(a10, "newRequestQueue(...)");
        u2.m d10 = u2.m.d();
        r.f(d10, "newFuture(...)");
        a10.a(new u2.n(0, url, d10, d10));
        try {
            byte[] bytes = ((String) d10.get()).getBytes(kotlin.text.e.f48076b);
            r.f(bytes, "getBytes(...)");
            return new WebResourceResponse("application/json", "UTF-8", new ByteArrayInputStream(bytes));
        } catch (Exception e10) {
            int i11 = 404;
            Throwable cause = e10.getCause();
            if (cause instanceof VolleyError) {
                t2.d dVar = ((VolleyError) cause).f8682a;
                if (dVar != null) {
                    if (dVar != null) {
                        i10 = dVar.f52793a;
                    } else {
                        i10 = 404;
                    }
                    i11 = i10;
                }
                Charset UTF_8 = StandardCharsets.UTF_8;
                r.f(UTF_8, "UTF_8");
                byte[] bytes2 = MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR.getBytes(UTF_8);
                r.f(bytes2, "getBytes(...)");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes2);
                HashMap hashMap = new HashMap();
                hashMap.put("Content-Type", "text/plain; charset=utf-8");
                return new WebResourceResponse("text/plain", "UTF-8", i11, MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR, hashMap, byteArrayInputStream);
            }
            return new WebResourceResponse(null, null, 404, MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR, null, null);
        }
    }

    public final void d() {
        j.a d10 = new j.a().c("localhost").d(true);
        WEditorActivity wEditorActivity = this.f47498a;
        j.a a10 = d10.a("/w_asset_dir_cache/", new j.b(wEditorActivity, x3.H(wEditorActivity)));
        WEditorActivity wEditorActivity2 = this.f47498a;
        b2.j b10 = a10.a("/w_asset_dir/", new j.b(wEditorActivity2, x3.I(wEditorActivity2))).a("/", new a(this.f47498a)).b();
        r.f(b10, "build(...)");
        this.f47499b.setWebViewClient(new b(b10));
        WebSettings settings = this.f47499b.getSettings();
        r.f(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        this.f47499b.requestFocusFromTouch();
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setDomStorageEnabled(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        this.f47499b.setLayerType(2, null);
        this.f47499b.setHorizontalScrollBarEnabled(false);
        this.f47499b.setVerticalScrollBarEnabled(false);
        this.f47499b.setWebChromeClient(new c());
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).postDelayed(new j(this), 100L);
    }

    public final Bitmap h(String url) {
        r.g(url, "url");
        R r10 = com.bumptech.glide.b.v(this.f47498a).c().Q0(url).g(com.bumptech.glide.load.engine.i.f9680a).E0(200, 200).get();
        r.f(r10, "get(...)");
        return (Bitmap) r10;
    }

    public final WebResourceResponse i(String newUrl) {
        boolean Q;
        r.g(newUrl, "newUrl");
        Locale ROOT = Locale.ROOT;
        r.f(ROOT, "ROOT");
        String lowerCase = newUrl.toLowerCase(ROOT);
        r.f(lowerCase, "toLowerCase(...)");
        Q = x.Q(lowerCase, ".json", false, 2, null);
        if (Q) {
            return c(newUrl);
        }
        return g(newUrl);
    }

    /* compiled from: WebViewController.kt */
    /* loaded from: classes2.dex */
    public static final class b extends WebViewClientCompat {

        /* renamed from: c */
        final /* synthetic */ b2.j f47502c;

        b(b2.j jVar) {
            k.this = r1;
            this.f47502c = jVar;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest request) {
            boolean Q;
            String G;
            r.g(request, "request");
            Log.e("WEditorActivity", "shouldInterceptRequest: " + request.getUrl());
            String uri = request.getUrl().toString();
            r.f(uri, "toString(...)");
            Q = x.Q(uri, "pdfeditorapi", false, 2, null);
            if (Q) {
                G = u.G(uri, "https://localhost", "https://www.lufick.com", false, 4, null);
                return k.this.i(G);
            }
            return this.f47502c.a(request.getUrl());
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
        }
    }
}
