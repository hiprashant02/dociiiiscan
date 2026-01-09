package to;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;
/* compiled from: SubscriberMethod.java */
/* loaded from: classes5.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    final Method f53231a;

    /* renamed from: b  reason: collision with root package name */
    final ThreadMode f53232b;

    /* renamed from: c  reason: collision with root package name */
    final Class<?> f53233c;

    /* renamed from: d  reason: collision with root package name */
    final int f53234d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f53235e;

    /* renamed from: f  reason: collision with root package name */
    String f53236f;

    public n(Method method, Class<?> cls, ThreadMode threadMode, int i10, boolean z10) {
        this.f53231a = method;
        this.f53232b = threadMode;
        this.f53233c = cls;
        this.f53234d = i10;
        this.f53235e = z10;
    }

    private synchronized void a() {
        if (this.f53236f == null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(this.f53231a.getDeclaringClass().getName());
            sb2.append('#');
            sb2.append(this.f53231a.getName());
            sb2.append('(');
            sb2.append(this.f53233c.getName());
            this.f53236f = sb2.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            a();
            n nVar = (n) obj;
            nVar.a();
            return this.f53236f.equals(nVar.f53236f);
        }
        return false;
    }

    public int hashCode() {
        return this.f53231a.hashCode();
    }
}
