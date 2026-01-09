package cp;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.util.Log;
import bp.g;
/* compiled from: ActivityPermissionHelper.java */
/* loaded from: classes5.dex */
class a extends d<Activity> {
    public a(Activity activity) {
        super(activity);
    }

    @Override // cp.d
    public void a(int i10, String... strArr) {
        androidx.core.app.b.g(c(), strArr, i10);
    }

    @Override // cp.d
    public Context b() {
        return c();
    }

    @Override // cp.d
    public boolean i(String str) {
        return androidx.core.app.b.j(c(), str);
    }

    @Override // cp.d
    public void j(String str, String str2, String str3, int i10, int i11, String... strArr) {
        FragmentManager fragmentManager = c().getFragmentManager();
        if (fragmentManager.findFragmentByTag("RationaleDialogFragment") instanceof g) {
            Log.d("ActPermissionHelper", "Found existing fragment, not showing rationale.");
        } else {
            g.a(str2, str3, str, i10, i11, strArr).b(fragmentManager, "RationaleDialogFragment");
        }
    }
}
