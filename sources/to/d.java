package to;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBusException;
import to.f;
import to.g;
/* compiled from: EventBusBuilder.java */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: m  reason: collision with root package name */
    private static final ExecutorService f53199m = Executors.newCachedThreadPool();

    /* renamed from: e  reason: collision with root package name */
    boolean f53204e;

    /* renamed from: g  reason: collision with root package name */
    boolean f53206g;

    /* renamed from: h  reason: collision with root package name */
    boolean f53207h;

    /* renamed from: j  reason: collision with root package name */
    List<uo.b> f53209j;

    /* renamed from: k  reason: collision with root package name */
    f f53210k;

    /* renamed from: l  reason: collision with root package name */
    g f53211l;

    /* renamed from: a  reason: collision with root package name */
    boolean f53200a = true;

    /* renamed from: b  reason: collision with root package name */
    boolean f53201b = true;

    /* renamed from: c  reason: collision with root package name */
    boolean f53202c = true;

    /* renamed from: d  reason: collision with root package name */
    boolean f53203d = true;

    /* renamed from: f  reason: collision with root package name */
    boolean f53205f = true;

    /* renamed from: i  reason: collision with root package name */
    ExecutorService f53208i = f53199m;

    public c a() {
        return new c(this);
    }

    public d b(boolean z10) {
        this.f53205f = z10;
        return this;
    }

    Object c() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f d() {
        f fVar = this.f53210k;
        if (fVar != null) {
            return fVar;
        }
        if (f.a.c() && c() != null) {
            return new f.a("EventBus");
        }
        return new f.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g e() {
        Object c10;
        g gVar = this.f53211l;
        if (gVar != null) {
            return gVar;
        }
        if (!f.a.c() || (c10 = c()) == null) {
            return null;
        }
        return new g.a((Looper) c10);
    }

    public c f() {
        c cVar;
        synchronized (c.class) {
            if (c.f53170s == null) {
                c.f53170s = a();
                cVar = c.f53170s;
            } else {
                throw new EventBusException("Default instance already exists. It may be only set once before it's used the first time to ensure consistent behavior.");
            }
        }
        return cVar;
    }

    public d g(boolean z10) {
        this.f53201b = z10;
        return this;
    }

    public d h(boolean z10) {
        this.f53203d = z10;
        return this;
    }
}
