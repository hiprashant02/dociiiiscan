package b6;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.TextView;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudLoginActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.model.i;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.concurrent.Callable;
/* compiled from: DriveLogin.java */
/* loaded from: classes2.dex */
public class e implements CloudLoginActivity.b {

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f7584d = {"https://www.googleapis.com/auth/drive.file"};

    /* renamed from: a  reason: collision with root package name */
    CloudLoginActivity f7585a;

    /* renamed from: b  reason: collision with root package name */
    GoogleSignInClient f7586b;

    /* renamed from: c  reason: collision with root package name */
    boolean f7587c = false;

    public e(CloudLoginActivity cloudLoginActivity) {
        this.f7585a = cloudLoginActivity;
    }

    private void g(Task<GoogleSignInAccount> task) {
        try {
            if (task != null) {
                GoogleSignInAccount result = task.getResult(ApiException.class);
                if (result != null) {
                    String email = result.getEmail();
                    String displayName = result.getDisplayName();
                    if (displayName != null) {
                        displayName = displayName.trim();
                    }
                    if (email != null) {
                        email = email.trim();
                    }
                    if (TextUtils.isEmpty(displayName) && !TextUtils.isEmpty(email)) {
                        displayName = email;
                    }
                    if (TextUtils.isEmpty(email)) {
                        email = "No Email";
                    }
                    if (TextUtils.isEmpty(displayName)) {
                        displayName = "No Name";
                    }
                    i iVar = new i(SType.GOOGLE_DRIVE, "", email);
                    iVar.n(email);
                    iVar.A("root");
                    iVar.p(q3.e(R.string.google_drive));
                    if (result.getPhotoUrl() != null) {
                        iVar.o(result.getPhotoUrl().toString());
                    }
                    iVar.B(displayName);
                    this.f7585a.U(iVar);
                    k();
                    return;
                }
                throw new DSException(q3.e(R.string.Sign_in_failed), false);
            }
            this.f7585a.f13032c.setText(R.string.Sign_in_failed);
        } catch (ApiException e10) {
            TextView textView = this.f7585a.f13032c;
            textView.setText(q3.e(R.string.Sign_in_failed) + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + e10.getStatusCode() + ":" + e10.getMessage());
        } catch (Exception e11) {
            TextView textView2 = this.f7585a.f13032c;
            textView2.setText(q3.e(R.string.Sign_in_failed) + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + o6.a.h(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object h() {
        GoogleSignInClient googleSignInClient = this.f7586b;
        if (googleSignInClient != null) {
            Tasks.await(googleSignInClient.signOut());
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object i(m2.e eVar) {
        if (!eVar.m()) {
            Toast.makeText(this.f7585a, q3.e(R.string.logout_success), 1).show();
            this.f7585a.finish();
            return null;
        } else if (eVar.i() != null) {
            Toast.makeText(this.f7585a, eVar.i().getMessage(), 1).show();
            return null;
        } else {
            return null;
        }
    }

    public static void j(i iVar) {
        Tasks.await(GoogleSignIn.getClient(com.cv.lufick.common.helper.c.d(), new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().requestProfile().requestScopes(new Scope(f7584d[0]), new Scope[0]).build()).signOut());
        LocalDatabase.I0().n();
    }

    private void k() {
        try {
            for (i iVar : CVDatabaseHandler.c2().a1()) {
                if (iVar.j() == SType.GOOGLE_DRIVE && this.f7587c) {
                    w4.z1(this.f7585a, q3.e(R.string.logout_existing_account_info));
                    return;
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void a() {
        m2.e.d(new Callable() { // from class: b6.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object h10;
                h10 = e.this.h();
                return h10;
            }
        }).f(new m2.d() { // from class: b6.d
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object i10;
                i10 = e.this.i(eVar);
                return i10;
            }
        });
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void b(int i10, int i11, Intent intent) {
        if (i10 == 1241) {
            g(GoogleSignIn.getSignedInAccountFromIntent(intent));
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void c() {
        this.f7586b = GoogleSignIn.getClient((Activity) this.f7585a, new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().requestProfile().requestScopes(new Scope(f7584d[0]), new Scope[0]).build());
        if (GoogleSignIn.getLastSignedInAccount(com.cv.lufick.common.helper.c.d()) != null) {
            this.f7587c = true;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void d() {
        this.f7585a.startActivityForResult(this.f7586b.getSignInIntent(), 1241);
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public int getIcon() {
        return R.drawable.drive;
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public String getName() {
        return q3.e(R.string.login_to_google_drive);
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void onResume() {
    }
}
