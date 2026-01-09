package d3;

import d3.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: GroupedLinkedMap.java */
/* loaded from: classes.dex */
class g<K extends m, V> {

    /* renamed from: a  reason: collision with root package name */
    private final a<K, V> f41279a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<K, a<K, V>> f41280b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GroupedLinkedMap.java */
    /* loaded from: classes.dex */
    public static class a<K, V> {

        /* renamed from: a  reason: collision with root package name */
        final K f41281a;

        /* renamed from: b  reason: collision with root package name */
        private List<V> f41282b;

        /* renamed from: c  reason: collision with root package name */
        a<K, V> f41283c;

        /* renamed from: d  reason: collision with root package name */
        a<K, V> f41284d;

        a() {
            this(null);
        }

        public void a(V v10) {
            if (this.f41282b == null) {
                this.f41282b = new ArrayList();
            }
            this.f41282b.add(v10);
        }

        public V b() {
            int c10 = c();
            if (c10 > 0) {
                return this.f41282b.remove(c10 - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.f41282b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(K k10) {
            this.f41284d = this;
            this.f41283c = this;
            this.f41281a = k10;
        }
    }

    private void b(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f41279a;
        aVar.f41284d = aVar2;
        aVar.f41283c = aVar2.f41283c;
        g(aVar);
    }

    private void c(a<K, V> aVar) {
        e(aVar);
        a<K, V> aVar2 = this.f41279a;
        aVar.f41284d = aVar2.f41284d;
        aVar.f41283c = aVar2;
        g(aVar);
    }

    private static <K, V> void e(a<K, V> aVar) {
        a<K, V> aVar2 = aVar.f41284d;
        aVar2.f41283c = aVar.f41283c;
        aVar.f41283c.f41284d = aVar2;
    }

    private static <K, V> void g(a<K, V> aVar) {
        aVar.f41283c.f41284d = aVar;
        aVar.f41284d.f41283c = aVar;
    }

    public V a(K k10) {
        a<K, V> aVar = this.f41280b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            this.f41280b.put(k10, aVar);
        } else {
            k10.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(K k10, V v10) {
        a<K, V> aVar = this.f41280b.get(k10);
        if (aVar == null) {
            aVar = new a<>(k10);
            c(aVar);
            this.f41280b.put(k10, aVar);
        } else {
            k10.a();
        }
        aVar.a(v10);
    }

    public V f() {
        for (a aVar = this.f41279a.f41284d; !aVar.equals(this.f41279a); aVar = aVar.f41284d) {
            V v10 = (V) aVar.b();
            if (v10 != null) {
                return v10;
            }
            e(aVar);
            this.f41280b.remove(aVar.f41281a);
            ((m) aVar.f41281a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f41279a.f41283c;
        boolean z10 = false;
        while (!aVar.equals(this.f41279a)) {
            sb2.append('{');
            sb2.append(aVar.f41281a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f41283c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
