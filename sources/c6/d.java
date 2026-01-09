package c6;

import android.content.Intent;
import android.text.TextUtils;
import android.widget.Toast;
import c6.f;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudLoginActivity;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.model.i;
import java.util.concurrent.Callable;
/* compiled from: DropBoxLogin.java */
/* loaded from: classes2.dex */
public class d implements CloudLoginActivity.b {

    /* renamed from: b  reason: collision with root package name */
    CloudLoginActivity f7932b;

    /* renamed from: a  reason: collision with root package name */
    String f7931a = "o3ac8m7x0ytr991";

    /* renamed from: c  reason: collision with root package name */
    String f7933c = null;

    /* renamed from: d  reason: collision with root package name */
    String f7934d = null;

    /* renamed from: e  reason: collision with root package name */
    e f7935e = new e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DropBoxLogin.java */
    /* loaded from: classes2.dex */
    public class a implements f.a {
        a() {
        }

        @Override // c6.f.a
        public void a(e9.c cVar) {
            String str;
            try {
                str = cVar.b().a().trim();
            } catch (Exception unused) {
                str = null;
            }
            String trim = cVar.a().trim();
            if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(d.this.f7933c)) {
                if (TextUtils.isEmpty(str)) {
                    str = trim;
                }
                i iVar = new i(SType.DROP_BOX, "", d.this.f7933c);
                iVar.n(trim);
                iVar.p(q3.e(R.string.drop_box));
                iVar.A(str);
                iVar.B(str);
                iVar.o(cVar.c());
                d.this.f7932b.U(iVar);
                return;
            }
            d.this.f7932b.X(q3.e(R.string.unable_to_process_request));
        }

        @Override // c6.f.a
        public void onError(Exception exc) {
            d.this.f7932b.Y(exc.getMessage());
        }
    }

    public d(CloudLoginActivity cloudLoginActivity) {
        this.f7932b = cloudLoginActivity;
    }

    private void g(String str) {
        this.f7935e.b(str);
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object h() {
        if (this.f7935e.a() != null) {
            this.f7935e.a().a().a();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object i(m2.e eVar) {
        if (!eVar.m()) {
            Toast.makeText(this.f7932b, q3.e(R.string.logout_success), 1).show();
            this.f7932b.finish();
            return null;
        } else if (eVar.i() != null) {
            Toast.makeText(this.f7932b, eVar.i().getMessage(), 1).show();
            return null;
        } else {
            return null;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void a() {
        m2.e.d(new Callable() { // from class: c6.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object h10;
                h10 = d.this.h();
                return h10;
            }
        }).f(new m2.d() { // from class: c6.c
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object i10;
                i10 = d.this.i(eVar);
                return i10;
            }
        });
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void d() {
        com.dropbox.core.android.a.d(this.f7932b, this.f7931a);
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public int getIcon() {
        return R.drawable.dropbox;
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public String getName() {
        return q3.e(R.string.login_to_drop_box);
    }

    protected void j() {
        new f(this.f7935e.a(), new a()).execute(new Void[0]);
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void onResume() {
        String str = this.f7933c;
        if (str == null) {
            String b10 = com.dropbox.core.android.a.b();
            this.f7933c = b10;
            if (b10 != null) {
                g(b10);
            } else {
                this.f7932b.Z(null);
            }
        } else {
            g(str);
        }
        this.f7934d = com.dropbox.core.android.a.c();
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void c() {
    }

    @Override // com.cv.lufick.cloudsystem.CloudLoginActivity.b
    public void b(int i10, int i11, Intent intent) {
    }
}
