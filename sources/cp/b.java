package cp;

import android.content.Context;
import androidx.fragment.app.w;
/* compiled from: AppCompatActivityPermissionsHelper.java */
/* loaded from: classes5.dex */
class b extends c<androidx.appcompat.app.d> {
    public b(androidx.appcompat.app.d dVar) {
        super(dVar);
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

    @Override // cp.c
    public w l() {
        return c().getSupportFragmentManager();
    }
}
