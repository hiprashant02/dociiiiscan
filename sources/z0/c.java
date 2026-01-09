package z0;

import java.util.ArrayList;
import yj.r;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PoolingContainer.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f55494a = new ArrayList<>();

    public final void a() {
        int l10;
        for (l10 = r.l(this.f55494a); -1 < l10; l10--) {
            this.f55494a.get(l10).a();
        }
    }
}
