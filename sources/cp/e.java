package cp;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
/* compiled from: SupportFragmentPermissionHelper.java */
/* loaded from: classes5.dex */
class e extends c<Fragment> {
    public e(Fragment fragment) {
        super(fragment);
    }

    @Override // cp.d
    public void a(int i10, String... strArr) {
        c().requestPermissions(strArr, i10);
    }

    @Override // cp.d
    public Context b() {
        return c().getActivity();
    }

    @Override // cp.d
    public boolean i(String str) {
        return c().shouldShowRequestPermissionRationale(str);
    }

    @Override // cp.c
    public w l() {
        return c().getChildFragmentManager();
    }
}
