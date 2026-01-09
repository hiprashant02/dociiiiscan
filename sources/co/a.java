package co;

import co.g;
import co.i;
import co.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
/* loaded from: classes5.dex */
public final class a implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private transient k f8180a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8181b;

    /* renamed from: c  reason: collision with root package name */
    private final List<c> f8182c;

    /* renamed from: d  reason: collision with root package name */
    private int f8183d;

    /* renamed from: e  reason: collision with root package name */
    private u f8184e;

    /* renamed from: f  reason: collision with root package name */
    private List<u> f8185f;

    /* renamed from: g  reason: collision with root package name */
    private Map<Integer, LinkedList<u>> f8186g;

    /* renamed from: h  reason: collision with root package name */
    private Stack<u> f8187h;

    /* renamed from: i  reason: collision with root package name */
    private Map<Integer, u> f8188i;

    /* renamed from: j  reason: collision with root package name */
    private int f8189j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f8190k;

    /* renamed from: l  reason: collision with root package name */
    private transient int f8191l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(a aVar) {
        this.f8180a = new k(aVar.f8180a.d());
        this.f8181b = aVar.f8181b;
        this.f8183d = aVar.f8183d;
        this.f8184e = aVar.f8184e;
        ArrayList arrayList = new ArrayList();
        this.f8185f = arrayList;
        arrayList.addAll(aVar.f8185f);
        this.f8186g = new TreeMap();
        for (Integer num : aVar.f8186g.keySet()) {
            this.f8186g.put(num, (LinkedList) aVar.f8186g.get(num).clone());
        }
        Stack<u> stack = new Stack<>();
        this.f8187h = stack;
        stack.addAll(aVar.f8187h);
        this.f8182c = new ArrayList();
        for (c cVar : aVar.f8182c) {
            this.f8182c.add(cVar.clone());
        }
        this.f8188i = new TreeMap(aVar.f8188i);
        this.f8189j = aVar.f8189j;
        this.f8191l = aVar.f8191l;
        this.f8190k = aVar.f8190k;
    }

    private c a() {
        c cVar = null;
        for (c cVar2 : this.f8182c) {
            if (!cVar2.g() && cVar2.isInitialized() && (cVar == null || cVar2.b() < cVar.b() || (cVar2.b() == cVar.b() && cVar2.c() < cVar.c()))) {
                cVar = cVar2;
            }
        }
        return cVar;
    }

    private void e(byte[] bArr, byte[] bArr2, j jVar) {
        if (jVar != null) {
            i iVar = (i) new i.b().g(jVar.b()).h(jVar.c()).l();
            g gVar = (g) new g.b().g(jVar.b()).h(jVar.c()).k();
            for (int i10 = 0; i10 < (1 << this.f8181b); i10++) {
                jVar = (j) new j.b().g(jVar.b()).h(jVar.c()).p(i10).n(jVar.e()).o(jVar.f()).f(jVar.a()).l();
                k kVar = this.f8180a;
                kVar.h(kVar.g(bArr2, jVar), bArr);
                n e10 = this.f8180a.e(jVar);
                iVar = (i) new i.b().g(iVar.b()).h(iVar.c()).n(i10).o(iVar.f()).p(iVar.g()).f(iVar.a()).l();
                u a10 = v.a(this.f8180a, e10, iVar);
                gVar = (g) new g.b().g(gVar.b()).h(gVar.c()).n(i10).f(gVar.a()).k();
                while (!this.f8187h.isEmpty() && this.f8187h.peek().a() == a10.a()) {
                    int a11 = i10 / (1 << a10.a());
                    if (a11 == 1) {
                        this.f8185f.add(a10);
                    }
                    if (a11 == 3 && a10.a() < this.f8181b - this.f8183d) {
                        this.f8182c.get(a10.a()).h(a10);
                    }
                    if (a11 >= 3 && (a11 & 1) == 1 && a10.a() >= this.f8181b - this.f8183d && a10.a() <= this.f8181b - 2) {
                        if (this.f8186g.get(Integer.valueOf(a10.a())) == null) {
                            LinkedList<u> linkedList = new LinkedList<>();
                            linkedList.add(a10);
                            this.f8186g.put(Integer.valueOf(a10.a()), linkedList);
                        } else {
                            this.f8186g.get(Integer.valueOf(a10.a())).add(a10);
                        }
                    }
                    g gVar2 = (g) new g.b().g(gVar.b()).h(gVar.c()).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a()).k();
                    u b10 = v.b(this.f8180a, this.f8187h.pop(), a10, gVar2);
                    u uVar = new u(b10.a() + 1, b10.b());
                    gVar = (g) new g.b().g(gVar2.b()).h(gVar2.c()).m(gVar2.e() + 1).n(gVar2.f()).f(gVar2.a()).k();
                    a10 = uVar;
                }
                this.f8187h.push(a10);
            }
            this.f8184e = this.f8187h.pop();
            return;
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    private void f(byte[] bArr, byte[] bArr2, j jVar) {
        List<u> list;
        u removeFirst;
        if (jVar != null) {
            if (!this.f8190k) {
                int i10 = this.f8189j;
                if (i10 <= this.f8191l - 1) {
                    int b10 = a0.b(i10, this.f8181b);
                    if (((this.f8189j >> (b10 + 1)) & 1) == 0 && b10 < this.f8181b - 1) {
                        this.f8188i.put(Integer.valueOf(b10), this.f8185f.get(b10));
                    }
                    i iVar = (i) new i.b().g(jVar.b()).h(jVar.c()).l();
                    g gVar = (g) new g.b().g(jVar.b()).h(jVar.c()).k();
                    if (b10 == 0) {
                        jVar = (j) new j.b().g(jVar.b()).h(jVar.c()).p(this.f8189j).n(jVar.e()).o(jVar.f()).f(jVar.a()).l();
                        k kVar = this.f8180a;
                        kVar.h(kVar.g(bArr2, jVar), bArr);
                        this.f8185f.set(0, v.a(this.f8180a, this.f8180a.e(jVar), (i) new i.b().g(iVar.b()).h(iVar.c()).n(this.f8189j).o(iVar.f()).p(iVar.g()).f(iVar.a()).l()));
                    } else {
                        int i11 = b10 - 1;
                        k kVar2 = this.f8180a;
                        kVar2.h(kVar2.g(bArr2, jVar), bArr);
                        u b11 = v.b(this.f8180a, this.f8185f.get(i11), this.f8188i.get(Integer.valueOf(i11)), (g) new g.b().g(gVar.b()).h(gVar.c()).m(i11).n(this.f8189j >> b10).f(gVar.a()).k());
                        this.f8185f.set(b10, new u(b11.a() + 1, b11.b()));
                        this.f8188i.remove(Integer.valueOf(i11));
                        for (int i12 = 0; i12 < b10; i12++) {
                            if (i12 < this.f8181b - this.f8183d) {
                                list = this.f8185f;
                                removeFirst = this.f8182c.get(i12).d();
                            } else {
                                list = this.f8185f;
                                removeFirst = this.f8186g.get(Integer.valueOf(i12)).removeFirst();
                            }
                            list.set(i12, removeFirst);
                        }
                        int min = Math.min(b10, this.f8181b - this.f8183d);
                        for (int i13 = 0; i13 < min; i13++) {
                            int i14 = this.f8189j + 1 + ((1 << i13) * 3);
                            if (i14 < (1 << this.f8181b)) {
                                this.f8182c.get(i13).e(i14);
                            }
                        }
                    }
                    for (int i15 = 0; i15 < ((this.f8181b - this.f8183d) >> 1); i15++) {
                        c a10 = a();
                        if (a10 != null) {
                            a10.i(this.f8187h, this.f8180a, bArr, bArr2, jVar);
                        }
                    }
                    this.f8189j++;
                    return;
                }
                throw new IllegalStateException("index out of bounds");
            }
            throw new IllegalStateException("index already used");
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    private void g() {
        if (this.f8185f != null) {
            if (this.f8186g != null) {
                if (this.f8187h != null) {
                    if (this.f8182c != null) {
                        if (this.f8188i != null) {
                            if (a0.l(this.f8181b, this.f8189j)) {
                                return;
                            }
                            throw new IllegalStateException("index in BDS state out of bounds");
                        }
                        throw new IllegalStateException("keep == null");
                    }
                    throw new IllegalStateException("treeHashInstances == null");
                }
                throw new IllegalStateException("stack == null");
            }
            throw new IllegalStateException("retain == null");
        }
        throw new IllegalStateException("authenticationPath == null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int b() {
        return this.f8189j;
    }

    public int c() {
        return this.f8191l;
    }

    public a d(byte[] bArr, byte[] bArr2, j jVar) {
        return new a(this, bArr, bArr2, jVar);
    }

    public a h(org.bouncycastle.asn1.q qVar) {
        return new a(this, qVar);
    }

    private a(a aVar, org.bouncycastle.asn1.q qVar) {
        this.f8180a = new k(new m(qVar));
        this.f8181b = aVar.f8181b;
        this.f8183d = aVar.f8183d;
        this.f8184e = aVar.f8184e;
        ArrayList arrayList = new ArrayList();
        this.f8185f = arrayList;
        arrayList.addAll(aVar.f8185f);
        this.f8186g = new TreeMap();
        for (Integer num : aVar.f8186g.keySet()) {
            this.f8186g.put(num, (LinkedList) aVar.f8186g.get(num).clone());
        }
        Stack<u> stack = new Stack<>();
        this.f8187h = stack;
        stack.addAll(aVar.f8187h);
        this.f8182c = new ArrayList();
        for (c cVar : aVar.f8182c) {
            this.f8182c.add(cVar.clone());
        }
        this.f8188i = new TreeMap(aVar.f8188i);
        this.f8189j = aVar.f8189j;
        this.f8191l = aVar.f8191l;
        this.f8190k = aVar.f8190k;
        g();
    }

    private a(a aVar, byte[] bArr, byte[] bArr2, j jVar) {
        this.f8180a = new k(aVar.f8180a.d());
        this.f8181b = aVar.f8181b;
        this.f8183d = aVar.f8183d;
        this.f8184e = aVar.f8184e;
        ArrayList arrayList = new ArrayList();
        this.f8185f = arrayList;
        arrayList.addAll(aVar.f8185f);
        this.f8186g = new TreeMap();
        for (Integer num : aVar.f8186g.keySet()) {
            this.f8186g.put(num, (LinkedList) aVar.f8186g.get(num).clone());
        }
        Stack<u> stack = new Stack<>();
        this.f8187h = stack;
        stack.addAll(aVar.f8187h);
        this.f8182c = new ArrayList();
        for (c cVar : aVar.f8182c) {
            this.f8182c.add(cVar.clone());
        }
        this.f8188i = new TreeMap(aVar.f8188i);
        this.f8189j = aVar.f8189j;
        this.f8191l = aVar.f8191l;
        this.f8190k = false;
        f(bArr, bArr2, jVar);
    }

    private a(k kVar, int i10, int i11, int i12) {
        this.f8180a = kVar;
        this.f8181b = i10;
        this.f8191l = i12;
        this.f8183d = i11;
        if (i11 <= i10 && i11 >= 2) {
            int i13 = i10 - i11;
            if (i13 % 2 == 0) {
                this.f8185f = new ArrayList();
                this.f8186g = new TreeMap();
                this.f8187h = new Stack<>();
                this.f8182c = new ArrayList();
                for (int i14 = 0; i14 < i13; i14++) {
                    this.f8182c.add(new c(i14));
                }
                this.f8188i = new TreeMap();
                this.f8189j = 0;
                this.f8190k = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(x xVar, int i10, int i11) {
        this(xVar.i(), xVar.b(), xVar.c(), i11);
        this.f8191l = i10;
        this.f8189j = i11;
        this.f8190k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(x xVar, byte[] bArr, byte[] bArr2, j jVar) {
        this(xVar.i(), xVar.b(), xVar.c(), (1 << xVar.b()) - 1);
        e(bArr, bArr2, jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(x xVar, byte[] bArr, byte[] bArr2, j jVar, int i10) {
        this(xVar.i(), xVar.b(), xVar.c(), (1 << xVar.b()) - 1);
        e(bArr, bArr2, jVar);
        while (this.f8189j < i10) {
            f(bArr, bArr2, jVar);
            this.f8190k = false;
        }
    }
}
