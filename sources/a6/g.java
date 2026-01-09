package a6;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.Toast;
import com.box.androidsdk.content.auth.c;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxUser;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudLoginActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.model.i;
import java.util.concurrent.Callable;
/* compiled from: BoxDriveLogin.java */
/* loaded from: classes2.dex */
public class g implements CloudLoginActivity.b, c.e {

    /* renamed from: a  reason: collision with root package name */
    CloudLoginActivity f68a;

    /* renamed from: b  reason: collision with root package name */
    BoxSession f69b;

    /* renamed from: c  reason: collision with root package name */
    com.box.androidsdk.content.c f70c;

    /* renamed from: d  reason: collision with root package name */
    com.box.androidsdk.content.b f71d;

    public g(CloudLoginActivity cloudLoginActivity) {
        this.f68a = cloudLoginActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.f70c = new com.box.androidsdk.content.c(this.f69b);
        this.f71d = new com.box.androidsdk.content.b(this.f69b);
        BoxUser user = this.f69b.getUser();
        String trim = user.getName().trim();
        String trim2 = user.getLogin().trim();
        if (TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
            trim = trim2;
        }
        if (TextUtils.isEmpty(trim2)) {
            trim2 = "No Email";
        }
        if (TextUtils.isEmpty(trim)) {
            trim = "No Name";
        }
        i iVar = new i(SType.BOX_DRIVE, "", user.getId());
        iVar.n(trim2);
        iVar.A("root");
        iVar.p(q3.e(R.string.box_drive));
        iVar.o(user.getAvatarURL());
        iVar.B(trim);
        this.f68a.U(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(Exception exc) {
        if (exc != null) {
            this.f68a.Y(exc.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(Exception exc) {
        if (exc != null) {
            this.f68a.Y(exc.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object m() {
        BoxSession boxSession = this.f69b;
        if (boxSession != null) {
            boxSession.logout().get();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(m2.e eVar) {
        if (!eVar.m()) {
            Toast.makeText(this.f68a, q3.e(R.string.logout_success), 1).show();
            this.f68a.finish();
            return null;
        } else if (eVar.i() != null) {
            Toast.makeText(this.f68a, eVar.i().getMessage(), 1).show();
            return null;
        } else {
            return null;
        }
    }

    public static void o(Activity activity) {
        a.w();
        new BoxSession(activity).logout().get();
        LocalDatabase.I0().n();
    }

    private void p() {
        try {
            for (i iVar : CVDatabaseHandler.c2().a1()) {
                if (iVar.j() == SType.BOX_DRIVE) {
                    w4.z1(this.f68a, q3.e(R.string.logout_existing_account_info));
                    return;
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void a() {
        m2.e.d(new Callable() { // from class: a6.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object m10;
                m10 = g.this.m();
                return m10;
            }
        }).f(new m2.d() { // from class: a6.d
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object n10;
                n10 = g.this.n(eVar);
                return n10;
            }
        });
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void c() {
        a.w();
        BoxSession boxSession = new BoxSession(this.f68a);
        this.f69b = boxSession;
        boxSession.setSessionAuthListener(this);
        c.h authInfo = this.f69b.getAuthInfo();
        if (authInfo != null && this.f69b.getUser() != null) {
            onAuthCreated(authInfo);
            p();
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void d() {
        this.f69b.authenticate(this.f68a);
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public int getIcon() {
        return R.drawable.ic_box_circle;
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public String getName() {
        return q3.e(R.string.login_to_box_drive);
    }

    @Override // com.box.androidsdk.content.auth.c.e
    public void onAuthCreated(c.h hVar) {
        this.f68a.runOnUiThread(new Runnable() { // from class: a6.e
            @Override // java.lang.Runnable
            public final void run() {
                g.this.j();
            }
        });
    }

    @Override // com.box.androidsdk.content.auth.c.e
    public void onAuthFailure(c.h hVar, final Exception exc) {
        this.f68a.runOnUiThread(new Runnable() { // from class: a6.f
            @Override // java.lang.Runnable
            public final void run() {
                g.this.k(exc);
            }
        });
        c();
    }

    @Override // com.box.androidsdk.content.auth.c.e
    public void onLoggedOut(c.h hVar, final Exception exc) {
        this.f68a.runOnUiThread(new Runnable() { // from class: a6.b
            @Override // java.lang.Runnable
            public final void run() {
                g.this.l(exc);
            }
        });
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void onResume() {
    }

    @Override // com.box.androidsdk.content.auth.c.e
    public void onRefreshed(c.h hVar) {
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void b(int i10, int i11, Intent intent) {
    }
}
