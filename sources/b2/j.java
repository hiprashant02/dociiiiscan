package b2;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import c2.a0;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* compiled from: WebViewAssetLoader.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    private final List<d> f7533a;

    /* compiled from: WebViewAssetLoader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f7534a;

        /* renamed from: b  reason: collision with root package name */
        private String f7535b = "appassets.androidplatform.net";

        /* renamed from: c  reason: collision with root package name */
        private final List<androidx.core.util.d<String, c>> f7536c = new ArrayList();

        public a a(String str, c cVar) {
            this.f7536c.add(androidx.core.util.d.a(str, cVar));
            return this;
        }

        public j b() {
            ArrayList arrayList = new ArrayList();
            for (androidx.core.util.d<String, c> dVar : this.f7536c) {
                arrayList.add(new d(this.f7535b, dVar.f4785a, this.f7534a, dVar.f4786b));
            }
            return new j(arrayList);
        }

        public a c(String str) {
            this.f7535b = str;
            return this;
        }

        public a d(boolean z10) {
            this.f7534a = z10;
            return this;
        }
    }

    /* compiled from: WebViewAssetLoader.java */
    /* loaded from: classes.dex */
    public static final class b implements c {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f7537b = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};

        /* renamed from: a  reason: collision with root package name */
        private final File f7538a;

        public b(Context context, File file) {
            try {
                this.f7538a = new File(a0.a(file));
                if (b(context)) {
                    return;
                }
                throw new IllegalArgumentException("The given directory \"" + file + "\" doesn't exist under an allowed app internal storage directory");
            } catch (IOException e10) {
                throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + file.getPath(), e10);
            }
        }

        private boolean b(Context context) {
            String a10 = a0.a(this.f7538a);
            String a11 = a0.a(context.getCacheDir());
            String a12 = a0.a(a0.c(context));
            if ((!a10.startsWith(a11) && !a10.startsWith(a12)) || a10.equals(a11) || a10.equals(a12)) {
                return false;
            }
            for (String str : f7537b) {
                if (a10.startsWith(a12 + str)) {
                    return false;
                }
            }
            return true;
        }

        @Override // b2.j.c
        public WebResourceResponse a(String str) {
            File b10;
            try {
                b10 = a0.b(this.f7538a, str);
            } catch (IOException e10) {
                Log.e("WebViewAssetLoader", "Error opening the requested path: " + str, e10);
            }
            if (b10 != null) {
                return new WebResourceResponse(a0.d(str), null, a0.f(b10));
            }
            Log.e("WebViewAssetLoader", String.format("The requested file: %s is outside the mounted directory: %s", str, this.f7538a));
            return new WebResourceResponse(null, null, null);
        }
    }

    /* compiled from: WebViewAssetLoader.java */
    /* loaded from: classes.dex */
    public interface c {
        WebResourceResponse a(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebViewAssetLoader.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final boolean f7539a;

        /* renamed from: b  reason: collision with root package name */
        final String f7540b;

        /* renamed from: c  reason: collision with root package name */
        final String f7541c;

        /* renamed from: d  reason: collision with root package name */
        final c f7542d;

        d(String str, String str2, boolean z10, c cVar) {
            if (!str2.isEmpty() && str2.charAt(0) == '/') {
                if (str2.endsWith("/")) {
                    this.f7540b = str;
                    this.f7541c = str2;
                    this.f7539a = z10;
                    this.f7542d = cVar;
                    return;
                }
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            throw new IllegalArgumentException("Path should start with a slash '/'.");
        }

        public String a(String str) {
            return str.replaceFirst(this.f7541c, "");
        }

        public c b(Uri uri) {
            if (uri.getScheme().equals("http") && !this.f7539a) {
                return null;
            }
            if ((!uri.getScheme().equals("http") && !uri.getScheme().equals(AuthenticationConstants.HTTPS_PROTOCOL_STRING)) || !uri.getAuthority().equals(this.f7540b) || !uri.getPath().startsWith(this.f7541c)) {
                return null;
            }
            return this.f7542d;
        }
    }

    j(List<d> list) {
        this.f7533a = list;
    }

    public WebResourceResponse a(Uri uri) {
        WebResourceResponse a10;
        for (d dVar : this.f7533a) {
            c b10 = dVar.b(uri);
            if (b10 != null && (a10 = b10.a(dVar.a(uri.getPath()))) != null) {
                return a10;
            }
        }
        return null;
    }
}
