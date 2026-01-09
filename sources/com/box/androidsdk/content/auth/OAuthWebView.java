package com.box.androidsdk.content.auth;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.TextView;
import com.box.sdk.android.R$drawable;
import com.box.sdk.android.R$id;
import com.box.sdk.android.R$layout;
import com.box.sdk.android.R$string;
import com.inmobi.commons.core.configs.CrashConfig;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Formatter;
import w2.g;
/* loaded from: classes.dex */
public class OAuthWebView extends WebView {

    /* renamed from: a  reason: collision with root package name */
    private String f9314a;

    /* renamed from: b  reason: collision with root package name */
    private String f9315b;

    /* loaded from: classes.dex */
    public static class WebViewException extends Exception {

        /* renamed from: a  reason: collision with root package name */
        private final int f9316a;

        /* renamed from: b  reason: collision with root package name */
        private final String f9317b;

        /* renamed from: c  reason: collision with root package name */
        private final String f9318c;

        public WebViewException(int i10, String str, String str2) {
            this.f9316a = i10;
            this.f9317b = str;
            this.f9318c = str2;
        }

        public String a() {
            return this.f9317b;
        }

        public int b() {
            return this.f9316a;
        }
    }

    /* loaded from: classes.dex */
    private static class c extends Exception {
        private c() {
        }
    }

    /* loaded from: classes.dex */
    public static class d extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        private boolean f9322a;

        /* renamed from: b  reason: collision with root package name */
        private f f9323b;

        /* renamed from: c  reason: collision with root package name */
        private String f9324c;

        /* renamed from: d  reason: collision with root package name */
        private e f9325d;

        /* renamed from: e  reason: collision with root package name */
        private g f9326e;

        /* renamed from: f  reason: collision with root package name */
        private Handler f9327f = new Handler(Looper.getMainLooper());

        /* loaded from: classes.dex */
        class a implements DialogInterface.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ HttpAuthHandler f9328a;

            a(HttpAuthHandler httpAuthHandler) {
                this.f9328a = httpAuthHandler;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                this.f9328a.cancel();
                d.this.f9323b.c(new b(0, null));
            }
        }

        /* loaded from: classes.dex */
        class b implements DialogInterface.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f9330a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ HttpAuthHandler f9331b;

            b(View view, HttpAuthHandler httpAuthHandler) {
                this.f9330a = view;
                this.f9331b = httpAuthHandler;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                this.f9331b.proceed(((EditText) this.f9330a.findViewById(R$id.username_edit)).getText().toString(), ((EditText) this.f9330a.findViewById(R$id.password_edit)).getText().toString());
            }
        }

        /* loaded from: classes.dex */
        class c implements DialogInterface.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SslErrorHandler f9333a;

            c(SslErrorHandler sslErrorHandler) {
                this.f9333a = sslErrorHandler;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                d.this.f9322a = true;
                this.f9333a.cancel();
                d.this.f9323b.c(new b(0, null));
            }
        }

        /* renamed from: com.box.androidsdk.content.auth.OAuthWebView$d$d  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class DialogInterface$OnClickListenerC0152d implements DialogInterface.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ WebView f9335a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ SslError f9336b;

            DialogInterface$OnClickListenerC0152d(WebView webView, SslError sslError) {
                this.f9335a = webView;
                this.f9336b = sslError;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                d.this.i(this.f9335a.getContext(), this.f9336b);
            }
        }

        /* loaded from: classes.dex */
        class e implements DialogInterface.OnDismissListener {
            e() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (!d.this.f9322a) {
                    d.this.f9323b.c(new b(0, null));
                }
            }
        }

        /* loaded from: classes.dex */
        public interface f {
            void a(String str, String str2);

            boolean c(b bVar);

            void e(String str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class g implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final String f9339a;

            /* renamed from: b  reason: collision with root package name */
            final WeakReference<WebView> f9340b;

            public g(WebView webView, String str) {
                this.f9339a = str;
                this.f9340b = new WeakReference<>(webView);
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.onReceivedError(this.f9340b.get(), -8, "loading timed out", this.f9339a);
            }
        }

        public d(f fVar, String str) {
            this.f9323b = fVar;
            this.f9324c = str;
        }

        private String d(Context context, Date date) {
            if (date == null) {
                return "";
            }
            return DateFormat.getDateFormat(context).format(date);
        }

        private View e(Context context, SslCertificate sslCertificate) {
            View inflate = LayoutInflater.from(context).inflate(R$layout.ssl_certificate, (ViewGroup) null);
            SslCertificate.DName issuedTo = sslCertificate.getIssuedTo();
            if (issuedTo != null) {
                ((TextView) inflate.findViewById(R$id.to_common)).setText(issuedTo.getCName());
                ((TextView) inflate.findViewById(R$id.to_org)).setText(issuedTo.getOName());
                ((TextView) inflate.findViewById(R$id.to_org_unit)).setText(issuedTo.getUName());
            }
            SslCertificate.DName issuedBy = sslCertificate.getIssuedBy();
            if (issuedBy != null) {
                ((TextView) inflate.findViewById(R$id.by_common)).setText(issuedBy.getCName());
                ((TextView) inflate.findViewById(R$id.by_org)).setText(issuedBy.getOName());
                ((TextView) inflate.findViewById(R$id.by_org_unit)).setText(issuedBy.getUName());
            }
            ((TextView) inflate.findViewById(R$id.issued_on)).setText(d(context, sslCertificate.getValidNotBeforeDate()));
            ((TextView) inflate.findViewById(R$id.expires_on)).setText(d(context, sslCertificate.getValidNotAfterDate()));
            return inflate;
        }

        private Uri f(String str) {
            Uri parse = Uri.parse(str);
            if (!w2.g.g(this.f9324c)) {
                Uri parse2 = Uri.parse(this.f9324c);
                if (parse2.getScheme() == null || !parse2.getScheme().equals(parse.getScheme()) || !parse2.getAuthority().equals(parse.getAuthority())) {
                    return null;
                }
                return parse;
            }
            return parse;
        }

        private String g(Uri uri, String str) {
            if (uri == null) {
                return null;
            }
            try {
                return uri.getQueryParameter(str);
            } catch (Exception unused) {
                return null;
            }
        }

        public void h(e eVar) {
            this.f9325d = eVar;
        }

        protected void i(Context context, SslError sslError) {
            new AlertDialog.Builder(context).setTitle(R$string.boxsdk_Security_Warning).setView(e(context, sslError.getCertificate())).create().show();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            g gVar = this.f9326e;
            if (gVar != null) {
                this.f9327f.removeCallbacks(gVar);
            }
            super.onPageFinished(webView, str);
            e eVar = this.f9325d;
            if (eVar != null) {
                eVar.d(webView, str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            try {
                Uri f10 = f(str);
                String g10 = g(f10, "code");
                if (!w2.g.g(g10) && (webView instanceof OAuthWebView) && !w2.g.g(((OAuthWebView) webView).getStateString())) {
                    if (!((OAuthWebView) webView).getStateString().equals(f10.getQueryParameter("state"))) {
                        throw new c();
                    }
                }
                if (!w2.g.g(g(f10, "error"))) {
                    this.f9323b.c(new b(0, null));
                } else if (!w2.g.g(g10)) {
                    String g11 = g(f10, "base_domain");
                    if (g11 != null) {
                        this.f9323b.a(g10, g11);
                    } else {
                        this.f9323b.e(g10);
                    }
                }
            } catch (c unused) {
                this.f9323b.c(new b(1, null));
            }
            g gVar = this.f9326e;
            if (gVar != null) {
                this.f9327f.removeCallbacks(gVar);
            }
            g gVar2 = new g(webView, str);
            this.f9326e = gVar2;
            this.f9327f.postDelayed(gVar2, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i10, String str, String str2) {
            g gVar = this.f9326e;
            if (gVar != null) {
                this.f9327f.removeCallbacks(gVar);
            }
            if (this.f9323b.c(new b(new WebViewException(i10, str, str2)))) {
                return;
            }
            if (i10 != -8) {
                if (i10 == -6 || i10 == -2) {
                    if (!w2.g.h(webView.getContext())) {
                        String e10 = w2.g.e(webView.getContext(), "offline.html");
                        Formatter formatter = new Formatter();
                        formatter.format(e10, webView.getContext().getString(R$string.boxsdk_no_offline_access), webView.getContext().getString(R$string.boxsdk_no_offline_access_detail), webView.getContext().getString(R$string.boxsdk_no_offline_access_todo));
                        webView.loadDataWithBaseURL(null, formatter.toString(), "text/html", "UTF-8", null);
                        formatter.close();
                    }
                }
                super.onReceivedError(webView, i10, str, str2);
            }
            String e11 = w2.g.e(webView.getContext(), "offline.html");
            Formatter formatter2 = new Formatter();
            formatter2.format(e11, webView.getContext().getString(R$string.boxsdk_unable_to_connect), webView.getContext().getString(R$string.boxsdk_unable_to_connect_detail), webView.getContext().getString(R$string.boxsdk_unable_to_connect_todo));
            webView.loadDataWithBaseURL(null, formatter2.toString(), "text/html", "UTF-8", null);
            formatter2.close();
            super.onReceivedError(webView, i10, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
            View inflate = LayoutInflater.from(webView.getContext()).inflate(R$layout.boxsdk_alert_dialog_text_entry, (ViewGroup) null);
            new AlertDialog.Builder(webView.getContext()).setTitle(R$string.boxsdk_alert_dialog_text_entry).setView(inflate).setPositiveButton(R$string.boxsdk_alert_dialog_ok, new b(inflate, httpAuthHandler)).setNegativeButton(R$string.boxsdk_alert_dialog_cancel, new a(httpAuthHandler)).create().show();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            String string;
            g gVar = this.f9326e;
            if (gVar != null) {
                this.f9327f.removeCallbacks(gVar);
            }
            Resources resources = webView.getContext().getResources();
            StringBuilder sb2 = new StringBuilder(resources.getString(R$string.boxsdk_There_are_problems_with_the_security_certificate_for_this_site));
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
            int primaryError = sslError.getPrimaryError();
            if (primaryError != 0) {
                if (primaryError != 1) {
                    if (primaryError != 2) {
                        if (primaryError != 3) {
                            if (primaryError != 4) {
                                if (primaryError != 5) {
                                    string = resources.getString(R$string.boxsdk_ssl_error_warning_INVALID);
                                } else {
                                    string = resources.getString(R$string.boxsdk_ssl_error_warning_INVALID);
                                }
                            } else {
                                string = webView.getResources().getString(R$string.boxsdk_ssl_error_warning_DATE_INVALID);
                            }
                        } else {
                            string = resources.getString(R$string.boxsdk_ssl_error_warning_UNTRUSTED);
                        }
                    } else {
                        string = resources.getString(R$string.boxsdk_ssl_error_warning_ID_MISMATCH);
                    }
                } else {
                    string = resources.getString(R$string.boxsdk_ssl_error_warning_EXPIRED);
                }
            } else {
                string = resources.getString(R$string.boxsdk_ssl_error_warning_NOT_YET_VALID);
            }
            sb2.append(string);
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
            sb2.append(resources.getString(R$string.boxsdk_ssl_should_not_proceed));
            this.f9322a = false;
            AlertDialog.Builder negativeButton = new AlertDialog.Builder(webView.getContext()).setTitle(R$string.boxsdk_Security_Warning).setMessage(sb2.toString()).setIcon(R$drawable.boxsdk_dialog_warning).setNegativeButton(R$string.boxsdk_Go_back, new c(sslErrorHandler));
            negativeButton.setNeutralButton(R$string.boxsdk_ssl_error_details, new DialogInterface$OnClickListenerC0152d(webView, sslError));
            AlertDialog create = negativeButton.create();
            create.setOnDismissListener(new e());
            create.show();
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void d(WebView webView, String str);
    }

    public OAuthWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(Uri.Builder builder) {
        String d10 = g.d();
        this.f9314a = d10;
        builder.appendQueryParameter("state", d10);
        loadUrl(builder.build().toString());
    }

    public void b(String str, String str2) {
        a(c(str, str2));
    }

    protected Uri.Builder c(String str, String str2) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(AuthenticationConstants.HTTPS_PROTOCOL_STRING);
        builder.authority("account.box.com");
        builder.appendPath("api");
        builder.appendPath("oauth2");
        builder.appendPath("authorize");
        builder.appendQueryParameter("response_type", "code");
        builder.appendQueryParameter("client_id", str);
        builder.appendQueryParameter("redirect_uri", str2);
        String str3 = this.f9315b;
        if (str3 != null) {
            builder.appendQueryParameter("box_login", str3);
        }
        return builder;
    }

    public String getStateString() {
        return this.f9314a;
    }

    public void setBoxAccountEmail(String str) {
        this.f9315b = str;
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f9319a;

        /* renamed from: b  reason: collision with root package name */
        public String f9320b;

        /* renamed from: c  reason: collision with root package name */
        public WebViewException f9321c;

        public b(int i10, String str) {
            this.f9319a = i10;
            this.f9320b = str;
        }

        public b(WebViewException webViewException) {
            this(2, null);
            this.f9321c = webViewException;
        }
    }
}
