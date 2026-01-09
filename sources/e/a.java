package e;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
/* compiled from: ContextAwareHelper.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final Set<b> f41738a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    private volatile Context f41739b;

    public void a(b bVar) {
        if (this.f41739b != null) {
            bVar.a(this.f41739b);
        }
        this.f41738a.add(bVar);
    }

    public void b() {
        this.f41739b = null;
    }

    public void c(Context context) {
        this.f41739b = context;
        for (b bVar : this.f41738a) {
            bVar.a(context);
        }
    }

    public Context d() {
        return this.f41739b;
    }

    public void e(b bVar) {
        this.f41738a.remove(bVar);
    }
}
