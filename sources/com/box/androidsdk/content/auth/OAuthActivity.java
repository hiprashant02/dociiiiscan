package com.box.androidsdk.content.auth;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.FragmentTransaction;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.Toast;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.OAuthWebView;
import com.box.androidsdk.content.auth.c;
import com.box.androidsdk.content.auth.d;
import com.box.androidsdk.content.f;
import com.box.androidsdk.content.models.BoxError;
import com.box.androidsdk.content.models.BoxSession;
import com.box.sdk.android.R$id;
import com.box.sdk.android.R$layout;
import com.box.sdk.android.R$string;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import w2.g;
/* loaded from: classes.dex */
public class OAuthActivity extends Activity implements d.b, OAuthWebView.d.f, OAuthWebView.e {

    /* renamed from: n  reason: collision with root package name */
    private static Dialog f9292n;

    /* renamed from: a  reason: collision with root package name */
    private String f9293a;

    /* renamed from: b  reason: collision with root package name */
    private String f9294b;

    /* renamed from: c  reason: collision with root package name */
    private String f9295c;

    /* renamed from: d  reason: collision with root package name */
    private String f9296d;

    /* renamed from: e  reason: collision with root package name */
    private String f9297e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f9298f;

    /* renamed from: g  reason: collision with root package name */
    protected OAuthWebView f9299g;

    /* renamed from: h  reason: collision with root package name */
    protected OAuthWebView.d f9300h;

    /* renamed from: k  reason: collision with root package name */
    private BoxSession f9303k;

    /* renamed from: i  reason: collision with root package name */
    private boolean f9301i = false;

    /* renamed from: j  reason: collision with root package name */
    private int f9302j = 0;

    /* renamed from: l  reason: collision with root package name */
    private AtomicBoolean f9304l = new AtomicBoolean(false);

    /* renamed from: m  reason: collision with root package name */
    private BroadcastReceiver f9305m = new a();

    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE") && g.h(context) && OAuthActivity.this.u()) {
                OAuthActivity.this.y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            OAuthActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends Thread {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9308a;

        c(String str) {
            this.f9308a = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                c.h hVar = com.box.androidsdk.content.auth.c.o().h(OAuthActivity.this.f9303k, this.f9308a).get();
                String stringExtra = OAuthActivity.this.getIntent().getStringExtra("restrictToUserId");
                if (!g.g(stringExtra) && !hVar.getUser().getId().equals(stringExtra)) {
                    throw new RuntimeException("Unexpected user logged in. Expected " + stringExtra + " received " + hVar.getUser().getId());
                }
                OAuthActivity.this.p(hVar);
            } catch (Exception e10) {
                e10.printStackTrace();
                OAuthActivity.this.o(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.h f9310a;

        d(c.h hVar) {
            this.f9310a = hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            OAuthActivity.this.n();
            Intent intent = new Intent();
            intent.putExtra("authinfo", this.f9310a);
            OAuthActivity.this.setResult(-1, intent);
            OAuthActivity.this.f9301i = true;
            OAuthActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OAuthWebView.b f9312a;

        e(OAuthWebView.b bVar) {
            this.f9312a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            OAuthActivity.this.n();
            OAuthActivity.this.c(this.f9312a);
            OAuthActivity.this.setResult(0);
        }
    }

    private void i() {
        OAuthWebView oAuthWebView = this.f9299g;
        if (oAuthWebView != null) {
            oAuthWebView.clearCache(true);
            this.f9299g.clearFormData();
            this.f9299g.clearHistory();
        }
        CookieSyncManager.createInstance(this);
        CookieManager.getInstance().removeAllCookie();
        deleteDatabase("webview.db");
        deleteDatabase("webviewCache.db");
        File cacheDir = getCacheDir();
        g.c(cacheDir);
        cacheDir.mkdir();
    }

    public static Intent j(Context context, BoxSession boxSession, boolean z10) {
        Intent k10 = k(context, boxSession.getClientId(), boxSession.getClientSecret(), boxSession.getRedirectUrl(), z10);
        k10.putExtra("session", boxSession);
        if (!g.g(boxSession.getUserId())) {
            k10.putExtra("restrictToUserId", boxSession.getUserId());
        }
        return k10;
    }

    public static Intent k(Context context, String str, String str2, String str3, boolean z10) {
        Intent intent = new Intent(context, OAuthActivity.class);
        intent.putExtra("client_id", str);
        intent.putExtra("client_secret", str2);
        if (!g.g(str3)) {
            intent.putExtra("redirect_uri", str3);
        }
        intent.putExtra("loginviaboxapp", z10);
        return intent;
    }

    private OAuthWebView.b q(Exception exc) {
        BoxException boxException;
        BoxError b10;
        String str;
        String string = getString(R$string.boxsdk_Authentication_fail);
        if (exc != null) {
            boolean z10 = exc instanceof ExecutionException;
            Exception exc2 = exc;
            if (z10) {
                exc2 = ((ExecutionException) exc).getCause();
            }
            if ((exc2 instanceof BoxException) && (b10 = (boxException = (BoxException) exc2).b()) != null) {
                if (boxException.e() != 403 && boxException.e() != 401 && !b10.getError().equals("unauthorized_device")) {
                    str = string + ":";
                } else {
                    str = string + ":" + ((Object) getResources().getText(R$string.boxsdk_Authentication_fail_forbidden)) + "\n";
                }
                return new OAuthWebView.b(3, str + b10.getErrorDescription());
            }
            string = string + ":" + exc2;
        }
        return new OAuthWebView.b(-1, string);
    }

    @Override // com.box.androidsdk.content.auth.OAuthWebView.d.f
    public void a(String str, String str2) {
        if (this.f9302j == 0) {
            this.f9299g.setVisibility(4);
        }
        x(str, str2);
    }

    @Override // com.box.androidsdk.content.auth.d.b
    public void b(c.h hVar) {
        if (hVar != null) {
            com.box.androidsdk.content.auth.c.o().w(hVar, this);
            p(hVar);
        }
    }

    @Override // com.box.androidsdk.content.auth.OAuthWebView.d.f
    public boolean c(OAuthWebView.b bVar) {
        if (bVar.f9319a == 2) {
            if (bVar.f9321c.b() == -6 || bVar.f9321c.b() == -2 || bVar.f9321c.b() == -8) {
                return false;
            }
            Resources resources = getResources();
            Toast.makeText(this, String.format("%s\n%s: %s", resources.getString(R$string.boxsdk_Authentication_fail), resources.getString(R$string.boxsdk_details), bVar.f9321c.b() + TokenAuthenticationScheme.SCHEME_DELIMITER + bVar.f9321c.a()), 1).show();
        } else if (g.g(bVar.f9320b)) {
            Toast.makeText(this, R$string.boxsdk_Authentication_fail, 1).show();
        } else {
            int i10 = bVar.f9319a;
            if (i10 != 1) {
                if (i10 != 3) {
                    Toast.makeText(this, R$string.boxsdk_Authentication_fail, 1).show();
                } else {
                    new AlertDialog.Builder(this).setTitle(R$string.boxsdk_Authentication_fail).setMessage(R$string.boxsdk_Authentication_fail_forbidden).setPositiveButton(R$string.boxsdk_button_ok, new b()).create().show();
                    return true;
                }
            } else {
                Resources resources2 = getResources();
                Toast.makeText(this, String.format("%s\n%s: %s", resources2.getString(R$string.boxsdk_Authentication_fail), resources2.getString(R$string.boxsdk_details), resources2.getString(R$string.boxsdk_Authentication_fail_url_mismatch)), 1).show();
            }
        }
        finish();
        return true;
    }

    @Override // com.box.androidsdk.content.auth.OAuthWebView.e
    public void d(WebView webView, String str) {
        n();
    }

    @Override // com.box.androidsdk.content.auth.OAuthWebView.d.f
    public void e(String str) {
        a(str, null);
    }

    @Override // com.box.androidsdk.content.auth.d.b
    public void f() {
        if (getFragmentManager().findFragmentByTag("choose_auth") != null) {
            getFragmentManager().popBackStack();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        i();
        if (!this.f9301i) {
            com.box.androidsdk.content.auth.c.o().x(null, null);
        }
        super.finish();
    }

    protected OAuthWebView l() {
        OAuthWebView oAuthWebView = (OAuthWebView) findViewById(t());
        oAuthWebView.setVisibility(0);
        oAuthWebView.getSettings().setJavaScriptEnabled(true);
        oAuthWebView.getSettings().setSaveFormData(false);
        oAuthWebView.getSettings().setSavePassword(false);
        return oAuthWebView;
    }

    protected OAuthWebView.d m() {
        return new OAuthWebView.d(this, this.f9297e);
    }

    protected synchronized void n() {
        Dialog dialog = f9292n;
        if (dialog != null && dialog.isShowing()) {
            try {
                f9292n.dismiss();
            } catch (IllegalArgumentException unused) {
            }
            f9292n = null;
        } else if (f9292n != null) {
            f9292n = null;
        }
    }

    protected void o(Exception exc) {
        runOnUiThread(new e(q(exc)));
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        if (-1 == i11 && 1 == i10) {
            String stringExtra = intent.getStringExtra("userId");
            String stringExtra2 = intent.getStringExtra("authcode");
            if (g.f(stringExtra2) && !g.f(stringExtra)) {
                c.h hVar = com.box.androidsdk.content.auth.c.o().s(this).get(stringExtra);
                if (hVar != null) {
                    b(hVar);
                } else {
                    c(new OAuthWebView.b(0, ""));
                }
            } else if (!g.f(stringExtra2)) {
                x(stringExtra2, null);
            }
        } else if (i11 == 0) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (getFragmentManager().findFragmentByTag("choose_auth") != null) {
            finish();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (f.f9384k) {
            getWindow().addFlags(UserMetadata.MAX_INTERNAL_KEY_SIZE);
        }
        setContentView(s());
        registerReceiver(this.f9305m, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f9293a = intent.getStringExtra("client_id");
        this.f9294b = intent.getStringExtra("client_secret");
        this.f9295c = intent.getStringExtra("box_device_id");
        this.f9296d = intent.getStringExtra("box_device_name");
        this.f9297e = intent.getStringExtra("redirect_uri");
        this.f9302j = intent.getBooleanExtra("loginviaboxapp", false) ? 1 : 0;
        this.f9304l.getAndSet(false);
        this.f9303k = (BoxSession) intent.getSerializableExtra("session");
        if (bundle != null) {
            this.f9298f = bundle.getBoolean("loggingInViaBoxApp");
        }
        BoxSession boxSession = this.f9303k;
        if (boxSession != null) {
            boxSession.setApplicationContext(getApplicationContext());
            return;
        }
        BoxSession boxSession2 = new BoxSession(this, null, this.f9293a, this.f9294b, this.f9297e);
        this.f9303k = boxSession2;
        boxSession2.setDeviceId(this.f9295c);
        this.f9303k.setDeviceName(this.f9296d);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        unregisterReceiver(this.f9305m);
        this.f9304l.set(false);
        n();
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (u()) {
            y();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("loggingInViaBoxApp", this.f9298f);
        super.onSaveInstanceState(bundle);
    }

    protected void p(c.h hVar) {
        runOnUiThread(new d(hVar));
    }

    protected Intent r() {
        Intent intent = new Intent("com.box.android.action.AUTHENTICATE_VIA_BOX_APP");
        List<ResolveInfo> queryIntentActivities = getPackageManager().queryIntentActivities(intent, 65600);
        if (queryIntentActivities != null && queryIntentActivities.size() >= 1) {
            String string = getResources().getString(R$string.boxsdk_box_app_signature);
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                if (string.equals(getPackageManager().getPackageInfo(resolveInfo.activityInfo.packageName, 64).signatures[0].toCharsString())) {
                    intent.setPackage(resolveInfo.activityInfo.packageName);
                    Map<String, c.h> s10 = com.box.androidsdk.content.auth.c.o().s(this);
                    if (s10 != null && s10.size() > 0) {
                        ArrayList<String> arrayList = new ArrayList<>(s10.size());
                        for (Map.Entry<String, c.h> entry : s10.entrySet()) {
                            if (entry.getValue().getUser() != null) {
                                arrayList.add(entry.getValue().getUser().toJson());
                            }
                        }
                        if (arrayList.size() > 0) {
                            intent.putStringArrayListExtra("boxusers", arrayList);
                        }
                    }
                    return intent;
                }
                continue;
            }
        }
        return null;
    }

    protected int s() {
        return R$layout.boxsdk_activity_oauth;
    }

    protected int t() {
        return R$id.oauthview;
    }

    boolean u() {
        if (this.f9298f) {
            return false;
        }
        OAuthWebView oAuthWebView = this.f9299g;
        if (oAuthWebView != null && oAuthWebView.getUrl() != null && this.f9299g.getUrl().startsWith("http")) {
            return false;
        }
        return true;
    }

    protected Dialog v() {
        return ProgressDialog.show(this, getText(R$string.boxsdk_Authenticating), getText(R$string.boxsdk_Please_wait));
    }

    protected synchronized void w() {
        try {
            Dialog dialog = f9292n;
            if (dialog != null) {
                if (dialog.isShowing()) {
                }
            } else {
                f9292n = v();
            }
        } catch (Exception unused) {
            f9292n = null;
        }
    }

    protected void x(String str, String str2) {
        if (this.f9304l.getAndSet(true)) {
            return;
        }
        w();
        if (str2 != null) {
            this.f9303k.getAuthInfo().i(str2);
            w2.b.f("setting Base Domain", str2, new RuntimeException("base domain being used"));
        }
        new c(str).start();
    }

    protected void y() {
        if (this.f9302j != 1 && !getIntent().getBooleanExtra("disableAccountChoosing", false) && getFragmentManager().findFragmentByTag("choose_auth") == null) {
            Map<String, c.h> s10 = com.box.androidsdk.content.auth.c.o().s(this);
            if (g.g(getIntent().getStringExtra("restrictToUserId")) && s10 != null && s10.size() > 0) {
                FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
                beginTransaction.replace(R$id.oauth_container, com.box.androidsdk.content.auth.d.a(this), "choose_auth");
                beginTransaction.addToBackStack("choose_auth");
                beginTransaction.commit();
            }
        }
        int i10 = this.f9302j;
        if (i10 != 0) {
            if (i10 == 1) {
                Intent r10 = r();
                if (r10 != null) {
                    r10.putExtra("client_id", this.f9293a);
                    r10.putExtra("redirect_uri", this.f9297e);
                    if (!g.g(getIntent().getStringExtra("restrictToUserId"))) {
                        r10.putExtra("restrictToUserId", getIntent().getStringExtra("restrictToUserId"));
                    }
                    this.f9298f = true;
                    startActivityForResult(r10, 1);
                    return;
                }
            } else {
                return;
            }
        }
        w();
        this.f9299g = l();
        OAuthWebView.d m10 = m();
        this.f9300h = m10;
        m10.h(this);
        this.f9299g.setWebViewClient(this.f9300h);
        if (this.f9303k.getBoxAccountEmail() != null) {
            this.f9299g.setBoxAccountEmail(this.f9303k.getBoxAccountEmail());
        }
        this.f9299g.b(this.f9293a, this.f9297e);
    }
}
