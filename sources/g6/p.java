package g6;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudLoginActivity;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.exceptions.DSException;
import com.microsoft.identity.client.AcquireTokenSilentParameters;
import com.microsoft.identity.client.AuthenticationCallback;
import com.microsoft.identity.client.IAccount;
import com.microsoft.identity.client.IPublicClientApplication;
import com.microsoft.identity.client.ISingleAccountPublicClientApplication;
import com.microsoft.identity.client.PublicClientApplication;
import com.microsoft.identity.client.SignInParameters;
import com.microsoft.identity.client.exception.MsalException;
import g6.l;
import java.util.Arrays;
/* compiled from: OneDriveLoginHelper.java */
/* loaded from: classes2.dex */
public class p {

    /* renamed from: a */
    public ISingleAccountPublicClientApplication f43699a;

    /* renamed from: b */
    public IAccount f43700b;

    /* compiled from: OneDriveLoginHelper.java */
    /* loaded from: classes2.dex */
    public class a implements IPublicClientApplication.ISingleAccountApplicationCreatedListener {

        /* renamed from: a */
        final /* synthetic */ Context f43701a;

        /* renamed from: b */
        final /* synthetic */ l.c f43702b;

        a(Context context, l.c cVar) {
            p.this = r1;
            this.f43701a = context;
            this.f43702b = cVar;
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.ISingleAccountApplicationCreatedListener
        public void onCreated(ISingleAccountPublicClientApplication iSingleAccountPublicClientApplication) {
            p pVar = p.this;
            pVar.f43699a = iSingleAccountPublicClientApplication;
            pVar.i(this.f43701a, this.f43702b);
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.ISingleAccountApplicationCreatedListener
        public void onError(MsalException msalException) {
            o6.a.h(msalException);
            Context context = this.f43701a;
            Toast.makeText(context, "Error:" + msalException.getMessage(), 1).show();
        }
    }

    /* compiled from: OneDriveLoginHelper.java */
    /* loaded from: classes2.dex */
    public class b implements ISingleAccountPublicClientApplication.CurrentAccountCallback {

        /* renamed from: a */
        final /* synthetic */ l.c f43704a;

        /* renamed from: b */
        final /* synthetic */ Context f43705b;

        b(l.c cVar, Context context) {
            p.this = r1;
            this.f43704a = cVar;
            this.f43705b = context;
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.CurrentAccountCallback
        public void onAccountChanged(IAccount iAccount, IAccount iAccount2) {
            p.this.f43700b = iAccount2;
            if (iAccount2 == null) {
                Toast.makeText(this.f43705b, "Account signOut Successfully", 1).show();
            }
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.CurrentAccountCallback
        public void onAccountLoaded(IAccount iAccount) {
            p pVar = p.this;
            pVar.f43700b = iAccount;
            this.f43704a.a(iAccount, pVar.f43699a);
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.CurrentAccountCallback
        public void onError(MsalException msalException) {
            o6.a.h(msalException);
            Context context = this.f43705b;
            Toast.makeText(context, "Error:" + msalException.getMessage(), 1).show();
        }
    }

    /* compiled from: OneDriveLoginHelper.java */
    /* loaded from: classes2.dex */
    public class c implements ISingleAccountPublicClientApplication.SignOutCallback {

        /* renamed from: a */
        final /* synthetic */ d f43707a;

        /* renamed from: b */
        final /* synthetic */ Activity f43708b;

        c(d dVar, Activity activity) {
            p.this = r1;
            this.f43707a = dVar;
            this.f43708b = activity;
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.SignOutCallback
        public void onError(MsalException msalException) {
            String h10 = o6.a.h(msalException);
            Activity activity = this.f43708b;
            Toast.makeText(activity, "Error:" + h10, 0).show();
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.SignOutCallback
        public void onSignOut() {
            this.f43707a.a();
            Toast.makeText(this.f43708b, (int) R.string.logout_success, 0).show();
        }
    }

    /* compiled from: OneDriveLoginHelper.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a();
    }

    public static /* synthetic */ void f() {
        LocalDatabase.I0().n();
    }

    public static /* synthetic */ void g() {
        LocalDatabase.I0().n();
    }

    public /* synthetic */ void h(Activity activity, IAccount iAccount, ISingleAccountPublicClientApplication iSingleAccountPublicClientApplication) {
        k(activity, new o());
    }

    public String d() {
        ISingleAccountPublicClientApplication createSingleAccountPublicClientApplication = PublicClientApplication.createSingleAccountPublicClientApplication(com.cv.lufick.common.helper.c.d(), (int) R.raw.auth_config_single_account);
        if (createSingleAccountPublicClientApplication.getCurrentAccount() != null && createSingleAccountPublicClientApplication.getCurrentAccount().getCurrentAccount() != null) {
            IAccount currentAccount = createSingleAccountPublicClientApplication.getCurrentAccount().getCurrentAccount();
            return createSingleAccountPublicClientApplication.acquireTokenSilent(new AcquireTokenSilentParameters.Builder().fromAuthority(currentAccount.getAuthority()).withScopes(Arrays.asList(l.p())).forAccount(currentAccount).build()).getAccessToken();
        }
        throw DSException.b(null);
    }

    public void e(Context context, l.c cVar) {
        PublicClientApplication.createSingleAccountPublicClientApplication(context, (int) R.raw.auth_config_single_account, new a(context, cVar));
    }

    public void i(Context context, l.c cVar) {
        ISingleAccountPublicClientApplication iSingleAccountPublicClientApplication = this.f43699a;
        if (iSingleAccountPublicClientApplication == null) {
            return;
        }
        iSingleAccountPublicClientApplication.getCurrentAccountAsync(new b(cVar, context));
    }

    public void j(Activity activity) {
        try {
            if (this.f43699a != null) {
                k(activity, new m());
            } else {
                e(activity, new n(this, activity));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void k(Activity activity, d dVar) {
        this.f43699a.signOut(new c(dVar, activity));
    }

    public void l(CloudLoginActivity cloudLoginActivity, AuthenticationCallback authenticationCallback) {
        if (this.f43699a == null) {
            Toast.makeText(cloudLoginActivity, "Public client application is not initialized.", 0).show();
            return;
        }
        try {
            this.f43699a.signIn(SignInParameters.builder().withScopes(Arrays.asList(l.p())).withActivity(cloudLoginActivity).withCallback(authenticationCallback).build());
        } catch (Exception e10) {
            o6.a.h(e10);
            Toast.makeText(cloudLoginActivity, "SignIn Error:" + e10.getMessage(), 0).show();
        }
    }
}
