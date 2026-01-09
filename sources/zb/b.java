package zb;

import android.content.Context;
import bc.a;
import com.google.firebase.abt.AbtException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
/* compiled from: FirebaseABTesting.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final ad.b<bc.a> f55842a;

    /* renamed from: b  reason: collision with root package name */
    private final String f55843b;

    /* renamed from: c  reason: collision with root package name */
    private Integer f55844c = null;

    public b(Context context, ad.b<bc.a> bVar, String str) {
        this.f55842a = bVar;
        this.f55843b = str;
    }

    private void a(a.c cVar) {
        this.f55842a.get().e(cVar);
    }

    private void b(List<a> list) {
        ArrayDeque arrayDeque = new ArrayDeque(f());
        int i10 = i();
        for (a aVar : list) {
            while (arrayDeque.size() >= i10) {
                k(((a.c) arrayDeque.pollFirst()).f7629b);
            }
            a.c f10 = aVar.f(this.f55843b);
            a(f10);
            arrayDeque.offer(f10);
        }
    }

    private static List<a> c(List<Map<String, String>> list) {
        ArrayList arrayList = new ArrayList();
        for (Map<String, String> map : list) {
            arrayList.add(a.b(map));
        }
        return arrayList;
    }

    private boolean d(List<a> list, a aVar) {
        String c10 = aVar.c();
        String e10 = aVar.e();
        for (a aVar2 : list) {
            if (aVar2.c().equals(c10) && aVar2.e().equals(e10)) {
                return true;
            }
        }
        return false;
    }

    private List<a.c> f() {
        return this.f55842a.get().g(this.f55843b, "");
    }

    private ArrayList<a> g(List<a> list, List<a> list2) {
        ArrayList<a> arrayList = new ArrayList<>();
        for (a aVar : list) {
            if (!d(list2, aVar)) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private ArrayList<a.c> h(List<a> list, List<a> list2) {
        ArrayList<a.c> arrayList = new ArrayList<>();
        for (a aVar : list) {
            if (!d(list2, aVar)) {
                arrayList.add(aVar.f(this.f55843b));
            }
        }
        return arrayList;
    }

    private int i() {
        if (this.f55844c == null) {
            this.f55844c = Integer.valueOf(this.f55842a.get().f(this.f55843b));
        }
        return this.f55844c.intValue();
    }

    private void k(String str) {
        this.f55842a.get().clearConditionalUserProperty(str, null, null);
    }

    private void l(Collection<a.c> collection) {
        for (a.c cVar : collection) {
            k(cVar.f7629b);
        }
    }

    private void n(List<a> list) {
        if (list.isEmpty()) {
            j();
            return;
        }
        List<a> e10 = e();
        l(h(e10, list));
        b(g(list, e10));
    }

    private void o() {
        if (this.f55842a.get() != null) {
            return;
        }
        throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
    }

    public List<a> e() {
        o();
        List<a.c> f10 = f();
        ArrayList arrayList = new ArrayList();
        for (a.c cVar : f10) {
            arrayList.add(a.a(cVar));
        }
        return arrayList;
    }

    public void j() {
        o();
        l(f());
    }

    public void m(List<Map<String, String>> list) {
        o();
        if (list != null) {
            n(c(list));
            return;
        }
        throw new IllegalArgumentException("The replacementExperiments list is null.");
    }
}
