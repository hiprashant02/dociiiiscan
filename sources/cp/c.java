package cp;

import android.util.Log;
import androidx.fragment.app.w;
import bp.h;
/* compiled from: BaseSupportPermissionsHelper.java */
/* loaded from: classes5.dex */
public abstract class c<T> extends d<T> {
    public c(T t10) {
        super(t10);
    }

    @Override // cp.d
    public void j(String str, String str2, String str3, int i10, int i11, String... strArr) {
        w l10 = l();
        if (l10.k0("RationaleDialogFragmentCompat") instanceof h) {
            Log.d("BSPermissionsHelper", "Found existing fragment, not showing rationale.");
        } else {
            h.q(str, str2, str3, i10, i11, strArr).r(l10, "RationaleDialogFragmentCompat");
        }
    }

    public abstract w l();
}
