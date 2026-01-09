package g6;

import android.content.Intent;
import android.widget.Toast;
import com.android.volley.VolleyError;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudLoginActivity;
import com.cv.lufick.common.helper.q3;
import com.microsoft.identity.client.AuthenticationCallback;
import com.microsoft.identity.client.IAccount;
import com.microsoft.identity.client.IAuthenticationResult;
import com.microsoft.identity.client.ISingleAccountPublicClientApplication;
import com.microsoft.identity.client.exception.MsalException;
import java.net.URL;
import java.util.concurrent.CompletableFuture;
import okhttp3.Request;
import org.json.JSONObject;
/* compiled from: OneDriveLoginByMSAL.java */
/* loaded from: classes2.dex */
public class l implements CloudLoginActivity.b {

    /* renamed from: a */
    CloudLoginActivity f43688a;

    /* renamed from: b */
    qg.j<Request> f43689b;

    /* renamed from: c */
    public ISingleAccountPublicClientApplication f43690c;

    /* renamed from: d */
    public IAccount f43691d;

    /* renamed from: f */
    final String f43693f = "https://graph.microsoft.com/v1.0/me";

    /* renamed from: e */
    p f43692e = new p();

    /* compiled from: OneDriveLoginByMSAL.java */
    /* loaded from: classes2.dex */
    public class a implements AuthenticationCallback {
        a() {
            l.this = r1;
        }

        @Override // com.microsoft.identity.client.AuthenticationCallback
        public void onCancel() {
            Toast.makeText(l.this.f43688a, "Login cancelled", 0).show();
        }

        @Override // com.microsoft.identity.client.SilentAuthenticationCallback
        public void onError(MsalException msalException) {
            o6.a.h(msalException);
            CloudLoginActivity cloudLoginActivity = l.this.f43688a;
            Toast.makeText(cloudLoginActivity, "Authentication failed: " + msalException.getMessage(), 1).show();
        }

        @Override // com.microsoft.identity.client.SilentAuthenticationCallback
        public void onSuccess(IAuthenticationResult iAuthenticationResult) {
            l.this.f43691d = iAuthenticationResult.getAccount();
            l.this.m(iAuthenticationResult);
        }
    }

    /* compiled from: OneDriveLoginByMSAL.java */
    /* loaded from: classes2.dex */
    public class b extends ig.a {

        /* renamed from: c */
        final /* synthetic */ IAuthenticationResult f43695c;

        b(IAuthenticationResult iAuthenticationResult) {
            l.this = r1;
            this.f43695c = iAuthenticationResult;
        }

        @Override // ig.b
        public CompletableFuture<String> a(URL url) {
            if (b(url)) {
                return CompletableFuture.completedFuture(this.f43695c.getAccessToken());
            }
            return null;
        }
    }

    /* compiled from: OneDriveLoginByMSAL.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(IAccount iAccount, ISingleAccountPublicClientApplication iSingleAccountPublicClientApplication);
    }

    public l(CloudLoginActivity cloudLoginActivity) {
        this.f43688a = cloudLoginActivity;
    }

    private AuthenticationCallback o() {
        return new a();
    }

    public static String[] p() {
        return new String[]{"user.read", "Files.ReadWrite", "Files.ReadWrite.All"};
    }

    private void q(IAuthenticationResult iAuthenticationResult) {
        try {
            this.f43689b = qg.j.g().h(new b(iAuthenticationResult)).i();
        } catch (Exception e10) {
            o6.a.h(e10);
            CloudLoginActivity cloudLoginActivity = this.f43688a;
            Toast.makeText(cloudLoginActivity, "Error: " + e10.getMessage(), 0).show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void r(com.microsoft.identity.client.IAuthenticationResult r6, org.json.JSONObject r7) {
        /*
            r5 = this;
            r0 = 0
            java.lang.String r1 = "displayName"
            java.lang.String r1 = r7.getString(r1)     // Catch: org.json.JSONException -> L18
            java.lang.String r1 = r1.trim()     // Catch: org.json.JSONException -> L18
            java.lang.String r2 = "userPrincipalName"
            java.lang.String r2 = r7.getString(r2)     // Catch: org.json.JSONException -> L16
            java.lang.String r0 = r2.trim()     // Catch: org.json.JSONException -> L16
            goto L1d
        L16:
            r2 = move-exception
            goto L1a
        L18:
            r2 = move-exception
            r1 = r0
        L1a:
            o6.a.h(r2)
        L1d:
            com.cv.lufick.common.model.i r2 = new com.cv.lufick.common.model.i
            com.cv.lufick.common.misc.SType r3 = com.cv.lufick.common.misc.SType.ONE_DRIVE
            java.lang.String r4 = ""
            java.lang.String r6 = r6.getAccessToken()
            r2.<init>(r3, r4, r6)
            boolean r6 = android.text.TextUtils.isEmpty(r1)
            if (r6 == 0) goto L37
            boolean r6 = android.text.TextUtils.isEmpty(r0)
            if (r6 != 0) goto L37
            r1 = r0
        L37:
            boolean r6 = android.text.TextUtils.isEmpty(r0)
            if (r6 == 0) goto L3f
            java.lang.String r0 = "No Email"
        L3f:
            boolean r6 = android.text.TextUtils.isEmpty(r1)
            if (r6 == 0) goto L47
            java.lang.String r1 = "No Name"
        L47:
            r2.n(r0)
            r6 = 2131953298(0x7f130692, float:1.9543063E38)
            java.lang.String r6 = com.cv.lufick.common.helper.q3.e(r6)
            r2.p(r6)
            java.lang.String r6 = "root"
            r2.A(r6)
            r2.B(r1)
            com.cv.lufick.cloudsystem.CloudLoginActivity r6 = r5.f43688a
            r6.U(r2)
            r5.n(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.l.r(com.microsoft.identity.client.IAuthenticationResult, org.json.JSONObject):void");
    }

    public /* synthetic */ Object v() {
        if (this.f43690c != null) {
            this.f43692e.k(this.f43688a, new i());
            this.f43690c = null;
            this.f43691d = null;
        }
        return null;
    }

    public /* synthetic */ Object w(m2.e eVar) {
        if (!eVar.m()) {
            Toast.makeText(this.f43688a, q3.e(R.string.logout_success), 1).show();
            this.f43688a.finish();
            return null;
        } else if (eVar.i() != null) {
            Toast.makeText(this.f43688a, eVar.i().getMessage(), 1).show();
            return null;
        } else {
            return null;
        }
    }

    public /* synthetic */ void x() {
        this.f43692e.l(this.f43688a, o());
    }

    public /* synthetic */ void y(IAccount iAccount, ISingleAccountPublicClientApplication iSingleAccountPublicClientApplication) {
        this.f43691d = iAccount;
        this.f43690c = iSingleAccountPublicClientApplication;
        if (iSingleAccountPublicClientApplication == null) {
            return;
        }
        if (iAccount != null) {
            this.f43692e.k(this.f43688a, new h(this));
        } else {
            this.f43692e.l(this.f43688a, o());
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void a() {
        m2.e.d(new e(this)).f(new f(this));
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void d() {
        try {
            this.f43692e.e(this.f43688a, new g(this));
        } catch (Exception e10) {
            o6.a.h(e10);
            CloudLoginActivity cloudLoginActivity = this.f43688a;
            Toast.makeText(cloudLoginActivity, "Login error: " + e10.getMessage(), 0).show();
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public int getIcon() {
        return R.drawable.ic_onedrive_circle;
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public String getName() {
        return q3.e(R.string.login_to_one_drive);
    }

    public void m(IAuthenticationResult iAuthenticationResult) {
        com.cv.lufick.common.helper.c.d().f().o("auth_token_key", iAuthenticationResult.getAccessToken());
        q(iAuthenticationResult);
        g6.a.a(this.f43688a, "https://graph.microsoft.com/v1.0/me", iAuthenticationResult.getAccessToken(), new j(this, iAuthenticationResult), new k());
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void onResume() {
        if (this.f43690c != null) {
            this.f43692e.i(this.f43688a, new d());
        }
    }

    public static /* synthetic */ void u() {
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void c() {
    }

    private void n(JSONObject jSONObject) {
    }

    public static /* synthetic */ void s(VolleyError volleyError) {
    }

    public static /* synthetic */ void t(IAccount iAccount, ISingleAccountPublicClientApplication iSingleAccountPublicClientApplication) {
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void b(int i10, int i11, Intent intent) {
    }
}
