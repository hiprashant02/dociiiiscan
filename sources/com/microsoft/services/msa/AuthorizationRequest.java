package com.microsoft.services.msa;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.apache.http.client.HttpClient;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class AuthorizationRequest implements j {

    /* renamed from: a  reason: collision with root package name */
    private final Activity f40158a;

    /* renamed from: b  reason: collision with root package name */
    private final HttpClient f40159b;

    /* renamed from: c  reason: collision with root package name */
    private final String f40160c;

    /* renamed from: d  reason: collision with root package name */
    private final b f40161d;

    /* renamed from: e  reason: collision with root package name */
    private final String f40162e;

    /* renamed from: f  reason: collision with root package name */
    private final String f40163f;

    /* renamed from: g  reason: collision with root package name */
    private final h f40164g;

    /* loaded from: classes4.dex */
    private enum UriComparator implements Comparator<Uri> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Uri uri, Uri uri2) {
            String[] strArr = {uri.getScheme(), uri.getAuthority(), uri.getPath()};
            String[] strArr2 = {uri2.getScheme(), uri2.getAuthority(), uri2.getPath()};
            for (int i10 = 0; i10 < 3; i10++) {
                String str = strArr[i10];
                if (str == null && strArr2[i10] == null) {
                    return 0;
                }
                int compareTo = str.compareTo(strArr2[i10]);
                if (compareTo != 0) {
                    return compareTo;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class a extends Dialog implements DialogInterface.OnCancelListener {

        /* renamed from: a  reason: collision with root package name */
        private WebView f40165a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f40166b;

        /* renamed from: com.microsoft.services.msa.AuthorizationRequest$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        private class C0450a extends WebViewClient {

            /* renamed from: a  reason: collision with root package name */
            private final CookieManager f40168a;

            /* renamed from: b  reason: collision with root package name */
            private final Set<String> f40169b;

            public C0450a() {
                CookieSyncManager.createInstance(a.this.getContext());
                this.f40168a = CookieManager.getInstance();
                this.f40169b = new HashSet();
            }

            private void a() {
                if (a.this.isShowing() && AuthorizationRequest.this.f40158a != null && !AuthorizationRequest.this.f40158a.isFinishing()) {
                    a.this.dismiss();
                }
            }

            private void b(String str) {
                String[] split;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                for (String str2 : TextUtils.split(str, "; ")) {
                    this.f40169b.add(str2.substring(0, str2.indexOf(b9.i.f23662b)));
                }
            }

            private void c() {
                SharedPreferences sharedPreferences = a.this.getContext().getSharedPreferences("com.microsoft.live", 0);
                this.f40169b.addAll(Arrays.asList(TextUtils.split(sharedPreferences.getString("cookies", ""), SchemaConstants.SEPARATOR_COMMA)));
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString("cookies", TextUtils.join(SchemaConstants.SEPARATOR_COMMA, this.f40169b));
                edit.commit();
                this.f40169b.clear();
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                boolean z10;
                Uri parse = Uri.parse(str);
                if (AuthorizationRequest.this.f40164g.getLogoutUri().getHost().equals(parse.getHost())) {
                    b(this.f40168a.getCookie(str));
                }
                if (UriComparator.INSTANCE.compare(parse, AuthorizationRequest.this.f40164g.getDesktopUri()) == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    return;
                }
                c();
                AuthorizationRequest.this.m(parse);
                a();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i10, String str, String str2) {
                if (i10 != -10) {
                    AuthorizationRequest.this.n("", str, str2);
                    a();
                }
            }
        }

        public a(Uri uri) {
            super(AuthorizationRequest.this.f40158a, 16973840);
            setOwnerActivity(AuthorizationRequest.this.f40158a);
            if (uri != null) {
                this.f40166b = uri;
                return;
            }
            throw new AssertionError();
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            AuthorizationRequest.this.a(new LiveAuthException("The user cancelled the login operation."));
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setOnCancelListener(this);
            LinearLayout linearLayout = new LinearLayout(getContext());
            if (this.f40165a == null) {
                WebView webView = new WebView(getContext());
                this.f40165a = webView;
                webView.setWebViewClient(new C0450a());
                this.f40165a.getSettings().setJavaScriptEnabled(true);
                this.f40165a.loadUrl(this.f40166b.toString());
                this.f40165a.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                this.f40165a.setVisibility(0);
            }
            linearLayout.addView(this.f40165a);
            linearLayout.setVisibility(0);
            linearLayout.forceLayout();
            addContentView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public AuthorizationRequest(Activity activity, HttpClient httpClient, String str, String str2, String str3, h hVar) {
        if (activity != null) {
            if (httpClient != null) {
                if (!TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty(str2)) {
                        this.f40158a = activity;
                        this.f40159b = httpClient;
                        this.f40160c = str;
                        this.f40164g = hVar;
                        this.f40161d = new b();
                        this.f40162e = str2;
                        this.f40163f = str3;
                        return;
                    }
                    throw new AssertionError();
                }
                throw new AssertionError();
            }
            throw new AssertionError();
        }
        throw new AssertionError();
    }

    private String i() {
        return ScreenSize.determineScreenSize(this.f40158a).getDeviceType().getDisplayParameter().toString().toLowerCase(Locale.US);
    }

    private static Map<String, String> j(Uri uri) {
        String[] split = TextUtils.split(uri.getFragment(), "&");
        HashMap hashMap = new HashMap();
        for (String str : split) {
            int indexOf = str.indexOf(b9.i.f23662b);
            hashMap.put(str.substring(0, indexOf), str.substring(indexOf + 1));
        }
        return hashMap;
    }

    private void k(Map<String, String> map) {
        if (map != null) {
            try {
                b(m.b(map));
                return;
            } catch (LiveAuthException e10) {
                a(e10);
                return;
            }
        }
        throw new AssertionError();
    }

    private void l(String str) {
        if (!TextUtils.isEmpty(str)) {
            p pVar = new p(new com.microsoft.services.msa.a(this.f40159b, this.f40160c, str, this.f40164g));
            pVar.a(this);
            pVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(Uri uri) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (uri.getFragment() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (uri.getQuery() != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z10 && !z11) {
            z12 = true;
        } else {
            z12 = false;
        }
        boolean isHierarchical = uri.isHierarchical();
        if (z12) {
            o();
            return;
        }
        if (z10) {
            Map<String, String> j10 = j(uri);
            if (j10.containsKey("access_token") && j10.containsKey("token_type")) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                k(j10);
                return;
            }
            String str = j10.get("error");
            if (str != null) {
                n(str, j10.get("error_description"), j10.get("error_uri"));
                return;
            }
        }
        if (z11 && isHierarchical) {
            String queryParameter = uri.getQueryParameter("code");
            if (queryParameter != null) {
                l(queryParameter);
                return;
            }
            String queryParameter2 = uri.getQueryParameter("error");
            if (queryParameter2 != null) {
                n(queryParameter2, uri.getQueryParameter("error_description"), uri.getQueryParameter("error_uri"));
                return;
            }
        }
        if (z11 && !isHierarchical) {
            String[] split = uri.getQuery().split("&|=");
            for (int i10 = 0; i10 < split.length; i10 = 2) {
                if (split[i10].equals("code")) {
                    l(split[i10 + 1]);
                    return;
                }
            }
        }
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(String str, String str2, String str3) {
        a(new LiveAuthException(str, str2, str3));
    }

    private void o() {
        a(new LiveAuthException("An error occured while communicating with the server during the operation. Please try again later."));
    }

    @Override // com.microsoft.services.msa.j
    public void a(LiveAuthException liveAuthException) {
        this.f40161d.b(liveAuthException);
    }

    @Override // com.microsoft.services.msa.j
    public void b(k kVar) {
        this.f40161d.c(kVar);
    }

    public void g(j jVar) {
        this.f40161d.a(jVar);
    }

    public void h() {
        String i10 = i();
        String lowerCase = OAuth$ResponseType.CODE.toString().toLowerCase(Locale.US);
        Locale.getDefault().toString();
        Uri.Builder appendQueryParameter = this.f40164g.getAuthorizeUri().buildUpon().appendQueryParameter("client_id", this.f40160c).appendQueryParameter("scope", this.f40162e).appendQueryParameter(b9.h.f23614d, i10).appendQueryParameter("response_type", lowerCase).appendQueryParameter("redirect_uri", this.f40164g.getDesktopUri().toString());
        String str = this.f40163f;
        if (str != null) {
            appendQueryParameter.appendQueryParameter("login_hint", str);
            appendQueryParameter.appendQueryParameter("username", this.f40163f);
        }
        new a(appendQueryParameter.build()).show();
    }
}
