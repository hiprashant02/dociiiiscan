package cp;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.List;
/* compiled from: PermissionHelper.java */
/* loaded from: classes5.dex */
public abstract class d<T> {

    /* renamed from: a  reason: collision with root package name */
    private T f41247a;

    public d(T t10) {
        this.f41247a = t10;
    }

    public static d<? extends Activity> d(Activity activity) {
        if (activity instanceof androidx.appcompat.app.d) {
            return new b((androidx.appcompat.app.d) activity);
        }
        return new a(activity);
    }

    public static d<Fragment> e(Fragment fragment) {
        return new e(fragment);
    }

    private boolean h(String... strArr) {
        for (String str : strArr) {
            if (i(str)) {
                return true;
            }
        }
        return false;
    }

    public abstract void a(int i10, String... strArr);

    public abstract Context b();

    public T c() {
        return this.f41247a;
    }

    public boolean f(String str) {
        return !i(str);
    }

    public void g(String str, String str2, String str3, int i10, int i11, String... strArr) {
        if (h(strArr)) {
            j(str, str2, str3, i10, i11, strArr);
        } else {
            a(i11, strArr);
        }
    }

    public abstract boolean i(String str);

    public abstract void j(String str, String str2, String str3, int i10, int i11, String... strArr);

    public boolean k(List<String> list) {
        for (String str : list) {
            if (f(str)) {
                return true;
            }
        }
        return false;
    }
}
