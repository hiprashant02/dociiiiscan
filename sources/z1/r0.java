package z1;

import android.view.View;
import android.view.WindowId;
/* compiled from: WindowIdApi18.java */
/* loaded from: classes.dex */
class r0 implements s0 {

    /* renamed from: a  reason: collision with root package name */
    private final WindowId f55624a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r0(View view) {
        this.f55624a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        if ((obj instanceof r0) && ((r0) obj).f55624a.equals(this.f55624a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f55624a.hashCode();
    }
}
