package g5;

import android.app.Activity;
import android.os.Build;
import android.widget.Toast;
import bp.b;
import bp.c;
import com.cv.docscanner.R;
import java.util.List;
import pub.devrel.easypermissions.a;
/* compiled from: DPermissionHelper.java */
/* loaded from: classes2.dex */
public class h3 implements b.a {

    /* renamed from: a  reason: collision with root package name */
    androidx.appcompat.app.d f43115a;

    /* renamed from: b  reason: collision with root package name */
    public b8 f43116b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f43117c = false;

    public h3(androidx.appcompat.app.d dVar) {
        this.f43115a = dVar;
    }

    public static h3 g(Activity activity) {
        if (activity instanceof com.cv.lufick.common.activity.b) {
            return ((com.cv.lufick.common.activity.b) activity).getPermissionHelper();
        }
        return null;
    }

    @Override // bp.b.a
    public void a(int i10, List<String> list) {
        if (i10 == 101) {
            if (bp.b.h(this.f43115a, list)) {
                new a.b(this.f43115a).a().g();
            } else {
                Toast.makeText(this.f43115a, (int) R.string.external_permission, 1).show();
            }
        } else if (i10 == 104) {
            if (bp.b.h(this.f43115a, list)) {
                new a.b(this.f43115a).a().g();
                return;
            }
            Toast.makeText(this.f43115a, (int) R.string.external_permission, 1).show();
            if (this.f43117c) {
                this.f43115a.finish();
            }
        } else if (i10 == 103) {
            if (bp.b.h(this.f43115a, list)) {
                new a.b(this.f43115a).a().g();
                return;
            }
            Toast.makeText(this.f43115a, (int) R.string.camera_permission, 1).show();
            this.f43115a.finish();
        }
    }

    @Override // bp.b.a
    public void b(int i10, List<String> list) {
        String[] strArr;
        b8 b8Var = this.f43116b;
        if (b8Var != null && i10 == 101) {
            if (bp.b.a(this.f43115a, "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE")) {
                this.f43116b.a();
            } else {
                Toast.makeText(this.f43115a, (int) R.string.external_permission, 1).show();
            }
        } else if (b8Var != null && i10 == 104) {
            if (Build.VERSION.SDK_INT >= 33) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES"};
            } else {
                strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
            }
            if (bp.b.a(this.f43115a, strArr)) {
                this.f43116b.a();
                return;
            }
            Toast.makeText(this.f43115a, (int) R.string.external_permission, 1).show();
            if (this.f43117c) {
                this.f43115a.finish();
            }
        } else if (b8Var != null && i10 == 103) {
            if (bp.b.a(this.f43115a, "android.permission.CAMERA")) {
                this.f43116b.a();
                return;
            }
            Toast.makeText(this.f43115a, (int) R.string.camera_permission, 1).show();
            this.f43115a.finish();
        }
    }

    public boolean c(b8 b8Var) {
        this.f43116b = b8Var;
        String[] strArr = {"android.permission.CAMERA"};
        if (bp.b.a(this.f43115a, strArr)) {
            b8Var.a();
            return true;
        }
        bp.b.f(new c.b(this.f43115a, 103, strArr).b(R.string.camera_permission).a());
        return false;
    }

    public boolean d() {
        return bp.b.a(this.f43115a, "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public boolean e(b8 b8Var, boolean z10) {
        String[] strArr;
        this.f43116b = b8Var;
        if (Build.VERSION.SDK_INT >= 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES"};
        } else if (j8.n()) {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
        if (bp.b.a(this.f43115a, strArr)) {
            b8Var.a();
            return true;
        } else if (z10) {
            bp.b.e(this.f43115a, com.cv.lufick.common.helper.q3.e(R.string.external_permission), 104, strArr);
            return false;
        } else {
            return false;
        }
    }

    public boolean f(b8 b8Var) {
        this.f43116b = b8Var;
        String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        if (bp.b.a(this.f43115a, strArr)) {
            b8Var.a();
            return true;
        }
        bp.b.e(this.f43115a, com.cv.lufick.common.helper.q3.e(R.string.external_permission), 101, strArr);
        return false;
    }

    public void h(int i10) {
        if (i10 == 104) {
            Toast.makeText(this.f43115a, (int) R.string.external_permission, 1).show();
            if (this.f43117c) {
                this.f43115a.finish();
            }
        } else if (i10 == 103) {
            Toast.makeText(this.f43115a, (int) R.string.camera_permission, 1).show();
            this.f43115a.finish();
        }
    }
}
