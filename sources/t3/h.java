package t3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: LruCache.java */
/* loaded from: classes.dex */
public class h<T, Y> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<T, a<Y>> f52816a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b  reason: collision with root package name */
    private final long f52817b;

    /* renamed from: c  reason: collision with root package name */
    private long f52818c;

    /* renamed from: d  reason: collision with root package name */
    private long f52819d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LruCache.java */
    /* loaded from: classes.dex */
    public static final class a<Y> {

        /* renamed from: a  reason: collision with root package name */
        final Y f52820a;

        /* renamed from: b  reason: collision with root package name */
        final int f52821b;

        a(Y y10, int i10) {
            this.f52820a = y10;
            this.f52821b = i10;
        }
    }

    public h(long j10) {
        this.f52817b = j10;
        this.f52818c = j10;
    }

    private void f() {
        m(this.f52818c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Y g(T t10) {
        Y y10;
        a<Y> aVar = this.f52816a.get(t10);
        if (aVar != null) {
            y10 = aVar.f52820a;
        } else {
            y10 = null;
        }
        return y10;
    }

    public synchronized long h() {
        return this.f52818c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int i(Y y10) {
        return 1;
    }

    public synchronized Y k(T t10, Y y10) {
        a<Y> aVar;
        int i10 = i(y10);
        long j10 = i10;
        Y y11 = null;
        if (j10 >= this.f52818c) {
            j(t10, y10);
            return null;
        }
        if (y10 != null) {
            this.f52819d += j10;
        }
        Map<T, a<Y>> map = this.f52816a;
        if (y10 == null) {
            aVar = null;
        } else {
            aVar = new a<>(y10, i10);
        }
        a<Y> put = map.put(t10, aVar);
        if (put != null) {
            this.f52819d -= put.f52821b;
            if (!put.f52820a.equals(y10)) {
                j(t10, put.f52820a);
            }
        }
        f();
        if (put != null) {
            y11 = put.f52820a;
        }
        return y11;
    }

    public synchronized Y l(T t10) {
        a<Y> remove = this.f52816a.remove(t10);
        if (remove == null) {
            return null;
        }
        this.f52819d -= remove.f52821b;
        return remove.f52820a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void m(long j10) {
        while (this.f52819d > j10) {
            Iterator<Map.Entry<T, a<Y>>> it2 = this.f52816a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it2.next();
            a<Y> value = next.getValue();
            this.f52819d -= value.f52821b;
            T key = next.getKey();
            it2.remove();
            j(key, value.f52820a);
        }
    }

    protected void j(T t10, Y y10) {
    }
}
