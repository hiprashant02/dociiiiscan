package com.dropbox.core.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.dropbox.core.DbxException;
import com.dropbox.core.IncludeGrantedScopes;
import com.dropbox.core.TokenAccessType;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
/* loaded from: classes2.dex */
public class AuthActivity extends Activity {
    private static IncludeGrantedScopes A = null;

    /* renamed from: n  reason: collision with root package name */
    private static final String f15474n = "com.dropbox.core.android.AuthActivity";

    /* renamed from: o  reason: collision with root package name */
    private static d f15475o = new a();

    /* renamed from: p  reason: collision with root package name */
    private static final Object f15476p = new Object();

    /* renamed from: q  reason: collision with root package name */
    public static Intent f15477q = null;

    /* renamed from: r  reason: collision with root package name */
    private static String f15478r;

    /* renamed from: s  reason: collision with root package name */
    private static String f15479s;

    /* renamed from: t  reason: collision with root package name */
    private static String f15480t;

    /* renamed from: u  reason: collision with root package name */
    private static String[] f15481u;

    /* renamed from: v  reason: collision with root package name */
    private static String f15482v;

    /* renamed from: w  reason: collision with root package name */
    private static TokenAccessType f15483w;

    /* renamed from: x  reason: collision with root package name */
    private static n8.e f15484x;

    /* renamed from: y  reason: collision with root package name */
    private static n8.d f15485y;

    /* renamed from: z  reason: collision with root package name */
    private static String f15486z;

    /* renamed from: a  reason: collision with root package name */
    private String f15487a;

    /* renamed from: b  reason: collision with root package name */
    private String f15488b;

    /* renamed from: c  reason: collision with root package name */
    private String f15489c;

    /* renamed from: d  reason: collision with root package name */
    private String[] f15490d;

    /* renamed from: e  reason: collision with root package name */
    private String f15491e;

    /* renamed from: f  reason: collision with root package name */
    private TokenAccessType f15492f;

    /* renamed from: g  reason: collision with root package name */
    private com.dropbox.core.b f15493g;

    /* renamed from: h  reason: collision with root package name */
    private n8.e f15494h;

    /* renamed from: i  reason: collision with root package name */
    private n8.d f15495i;

    /* renamed from: j  reason: collision with root package name */
    private String f15496j;

    /* renamed from: k  reason: collision with root package name */
    private IncludeGrantedScopes f15497k;

    /* renamed from: l  reason: collision with root package name */
    private String f15498l = null;

    /* renamed from: m  reason: collision with root package name */
    private boolean f15499m = false;

    /* loaded from: classes2.dex */
    private enum TokenType {
        OAUTH2("oauth2:"),
        OAUTH2CODE("oauth2code:");
        
        private String string;

        TokenType(String str) {
            this.string = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.string;
        }
    }

    /* loaded from: classes2.dex */
    static class a implements d {
        a() {
        }

        @Override // com.dropbox.core.android.AuthActivity.d
        public SecureRandom a() {
            return com.dropbox.core.android.c.a();
        }
    }

    /* loaded from: classes2.dex */
    static class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Intent f15500a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f15501b;

        c(Intent intent, String str) {
            this.f15500a = intent;
            this.f15501b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.d(AuthActivity.f15474n, "running startActivity in handler");
            try {
                if (com.dropbox.core.android.b.a(AuthActivity.this, this.f15500a) == null) {
                    AuthActivity.this.t(this.f15501b);
                } else {
                    AuthActivity.this.startActivity(this.f15500a);
                }
                AuthActivity.this.f15498l = this.f15501b;
                AuthActivity.q(null, null, null);
            } catch (ActivityNotFoundException e10) {
                Log.e(AuthActivity.f15474n, "Could not launch intent. User may have restricted profile", e10);
                AuthActivity.this.finish();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        SecureRandom a();
    }

    /* loaded from: classes2.dex */
    private class e extends AsyncTask<Void, Void, n8.b> {

        /* renamed from: a  reason: collision with root package name */
        private final String f15503a;

        /* synthetic */ e(AuthActivity authActivity, String str, a aVar) {
            this(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public n8.b doInBackground(Void... voidArr) {
            try {
                return AuthActivity.this.f15493g.e(AuthActivity.this.f15494h, this.f15503a, AuthActivity.this.f15487a, null, AuthActivity.this.f15495i);
            } catch (DbxException e10) {
                String str = AuthActivity.f15474n;
                Log.e(str, "Token Request Failed: " + e10.getMessage());
                return null;
            }
        }

        private e(String str) {
            this.f15503a = str;
        }
    }

    private void h(Intent intent) {
        f15477q = intent;
        this.f15498l = null;
        q(null, null, null);
        finish();
    }

    public static boolean i(Context context, String str, boolean z10) {
        Intent intent = new Intent("android.intent.action.VIEW");
        String str2 = "db-" + str;
        intent.setData(Uri.parse(str2 + "://1/connect"));
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities != null && queryIntentActivities.size() != 0) {
            if (queryIntentActivities.size() > 1) {
                if (z10) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setTitle("Security alert");
                    builder.setMessage("Another app on your phone may be trying to pose as the app you are currently using. The malicious app can't access your account, but linking to Dropbox has been disabled as a precaution. Please contact support@dropbox.com.");
                    builder.setPositiveButton("OK", new b());
                    builder.show();
                } else {
                    Log.w(f15474n, "There are multiple apps registered for the AuthActivity URI scheme (" + str2 + ").  Another app may be trying to  impersonate this app, so authentication will be disabled.");
                }
                return false;
            }
            ResolveInfo resolveInfo = queryIntentActivities.get(0);
            if (resolveInfo != null && resolveInfo.activityInfo != null && context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            throw new IllegalStateException("There must be a " + AuthActivity.class.getName() + " within your app's package registered for your URI scheme (" + str2 + "). However, it appears that an activity in a different package is registered for that scheme instead. If you have multiple apps that all want to use the same accesstoken pair, designate one of them to do authentication and have the other apps launch it and then retrieve the token pair from it.");
        }
        throw new IllegalStateException("URI scheme in your app's manifest is not set up correctly. You should have a " + AuthActivity.class.getName() + " with the scheme: " + str2);
    }

    private String j() {
        Locale locale;
        if (this.f15492f != null) {
            String format = String.format(Locale.US, "%s=%s&%s=%s&%s=%s&%s=%s", "code_challenge", this.f15493g.c(), "code_challenge_method", "S256", "token_access_type", this.f15492f.toString(), "response_type", "code");
            if (this.f15496j != null) {
                format = format + String.format(locale, "&%s=%s", "scope", this.f15496j);
            }
            if (this.f15497k != null) {
                return format + String.format(locale, "&%s=%s", "include_granted_scopes", this.f15497k.toString());
            }
            return format;
        }
        throw new IllegalStateException("Extra Query Param should only be used in short live token flow.");
    }

    private String k() {
        String format = String.format(Locale.US, "oauth2code:%s:%s:%s", this.f15493g.c(), "S256", this.f15492f.toString());
        if (this.f15496j != null) {
            format = format + ":" + this.f15496j;
        }
        if (this.f15497k != null) {
            return format + ":" + this.f15497k.toString();
        }
        return format;
    }

    private String l() {
        byte[] bArr = new byte[16];
        n().nextBytes(bArr);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("oauth2:");
        for (int i10 = 0; i10 < 16; i10++) {
            sb2.append(String.format("%02x", Integer.valueOf(bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)));
        }
        return sb2.toString();
    }

    static Intent m() {
        Intent intent = new Intent("com.dropbox.android.AUTHENTICATE_V2");
        intent.setPackage("com.dropbox.android");
        return intent;
    }

    private static SecureRandom n() {
        d o10 = o();
        if (o10 != null) {
            return o10.a();
        }
        return new SecureRandom();
    }

    private static d o() {
        d dVar;
        synchronized (f15476p) {
            dVar = f15475o;
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent p(Context context, String str, String str2, String[] strArr, String str3, String str4, String str5, TokenAccessType tokenAccessType, n8.e eVar, n8.d dVar, String str6, IncludeGrantedScopes includeGrantedScopes) {
        if (str != null) {
            s(str, str2, strArr, str3, str4, str5, tokenAccessType, eVar, dVar, str6, includeGrantedScopes);
            return new Intent(context, AuthActivity.class);
        }
        throw new IllegalArgumentException("'appKey' can't be null");
    }

    static void q(String str, String str2, String[] strArr) {
        r(str, str2, strArr, null);
    }

    static void r(String str, String str2, String[] strArr, String str3) {
        s(str, str2, strArr, str3, null, null, null, null, null, null, null);
    }

    static void s(String str, String str2, String[] strArr, String str3, String str4, String str5, TokenAccessType tokenAccessType, n8.e eVar, n8.d dVar, String str6, IncludeGrantedScopes includeGrantedScopes) {
        f15478r = str;
        f15480t = str2;
        if (strArr == null) {
            strArr = new String[0];
        }
        f15481u = strArr;
        f15482v = str3;
        f15479s = str5;
        f15483w = tokenAccessType;
        f15484x = eVar;
        if (dVar != null) {
            f15485y = dVar;
        } else if (str4 != null) {
            n8.d dVar2 = n8.d.f49156e;
            f15485y = new n8.d(dVar2.h(), dVar2.i(), str4, dVar2.j());
        } else {
            f15485y = n8.d.f49156e;
        }
        f15486z = str6;
        A = includeGrantedScopes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str) {
        String str2;
        Locale locale = Locale.getDefault();
        Locale locale2 = new Locale(locale.getLanguage(), locale.getCountry());
        String[] strArr = this.f15490d;
        if (strArr.length > 0) {
            str2 = strArr[0];
        } else {
            str2 = "0";
        }
        ArrayList arrayList = new ArrayList(Arrays.asList("k", this.f15487a, cc.f23844q, str2, "api", this.f15488b, "state", str));
        if (this.f15492f != null) {
            arrayList.add("extra_query_params");
            arrayList.add(j());
        }
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(com.dropbox.core.c.g(locale2.toString(), this.f15495i.k(), "1/connect", (String[]) arrayList.toArray(new String[0])))));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f15487a = f15478r;
        this.f15488b = f15479s;
        this.f15489c = f15480t;
        this.f15490d = f15481u;
        this.f15491e = f15482v;
        this.f15492f = f15483w;
        this.f15494h = f15484x;
        this.f15495i = f15485y;
        this.f15496j = f15486z;
        this.f15497k = A;
        if (bundle == null) {
            f15477q = null;
            this.f15498l = null;
            this.f15493g = new com.dropbox.core.b();
        } else {
            this.f15498l = bundle.getString("SIS_KEY_AUTH_STATE_NONCE");
            this.f15493g = new com.dropbox.core.b(bundle.getString("SIS_KEY_PKCE_CODE_VERIFIER"));
        }
        setTheme(16973840);
        super.onCreate(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008e  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onNewIntent(android.content.Intent r10) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dropbox.core.android.AuthActivity.onNewIntent(android.content.Intent):void");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT < 29) {
            onTopResumedActivityChanged(true);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("SIS_KEY_AUTH_STATE_NONCE", this.f15498l);
        bundle.putString("SIS_KEY_PKCE_CODE_VERIFIER", this.f15493g.d());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onTopResumedActivityChanged(boolean z10) {
        boolean z11;
        String l10;
        if (!isFinishing() && z10) {
            if (this.f15498l == null && this.f15487a != null) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                h(null);
                return;
            }
            f15477q = null;
            if (this.f15499m) {
                Log.w(f15474n, "onResume called again before Handler run");
                return;
            }
            Intent m10 = m();
            if (this.f15492f != null) {
                l10 = k();
                m10.putExtra("AUTH_QUERY_PARAMS", j());
            } else {
                l10 = l();
            }
            m10.putExtra("CONSUMER_KEY", this.f15487a);
            m10.putExtra("CONSUMER_SIG", "");
            m10.putExtra("CALLING_PACKAGE", getPackageName());
            m10.putExtra("CALLING_CLASS", getClass().getName());
            m10.putExtra("AUTH_STATE", l10);
            m10.putExtra("DESIRED_UID", this.f15489c);
            m10.putExtra("ALREADY_AUTHED_UIDS", this.f15490d);
            m10.putExtra("SESSION_ID", this.f15491e);
            new Handler(Looper.getMainLooper()).post(new c(m10, l10));
            this.f15499m = true;
        }
    }
}
