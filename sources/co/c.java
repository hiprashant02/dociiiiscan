package co;

import co.g;
import co.i;
import co.j;
import java.io.Serializable;
import java.util.Stack;
/* loaded from: classes5.dex */
class c implements Serializable, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private u f8197a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8198b;

    /* renamed from: c  reason: collision with root package name */
    private int f8199c;

    /* renamed from: d  reason: collision with root package name */
    private int f8200d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f8201e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f8202f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(int i10) {
        this.f8198b = i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public c clone() {
        c cVar = new c(this.f8198b);
        cVar.f8197a = this.f8197a;
        cVar.f8199c = this.f8199c;
        cVar.f8200d = this.f8200d;
        cVar.f8201e = this.f8201e;
        cVar.f8202f = this.f8202f;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        if (this.f8201e && !this.f8202f) {
            return this.f8199c;
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f8200d;
    }

    public u d() {
        return this.f8197a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(int i10) {
        this.f8197a = null;
        this.f8199c = this.f8198b;
        this.f8200d = i10;
        this.f8201e = true;
        this.f8202f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.f8202f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(u uVar) {
        this.f8197a = uVar;
        int a10 = uVar.a();
        this.f8199c = a10;
        if (a10 == this.f8198b) {
            this.f8202f = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Stack<u> stack, k kVar, byte[] bArr, byte[] bArr2, j jVar) {
        if (jVar != null) {
            if (!this.f8202f && this.f8201e) {
                j jVar2 = (j) new j.b().g(jVar.b()).h(jVar.c()).p(this.f8200d).n(jVar.e()).o(jVar.f()).f(jVar.a()).l();
                g gVar = (g) new g.b().g(jVar2.b()).h(jVar2.c()).n(this.f8200d).k();
                kVar.h(kVar.g(bArr2, jVar2), bArr);
                u a10 = v.a(kVar, kVar.e(jVar2), (i) new i.b().g(jVar2.b()).h(jVar2.c()).n(this.f8200d).l());
                while (!stack.isEmpty() && stack.peek().a() == a10.a() && stack.peek().a() != this.f8198b) {
                    g gVar2 = (g) new g.b().g(gVar.b()).h(gVar.c()).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a()).k();
                    u b10 = v.b(kVar, stack.pop(), a10, gVar2);
                    u uVar = new u(b10.a() + 1, b10.b());
                    gVar = (g) new g.b().g(gVar2.b()).h(gVar2.c()).m(gVar2.e() + 1).n(gVar2.f()).f(gVar2.a()).k();
                    a10 = uVar;
                }
                u uVar2 = this.f8197a;
                if (uVar2 == null) {
                    this.f8197a = a10;
                } else if (uVar2.a() == a10.a()) {
                    g gVar3 = (g) new g.b().g(gVar.b()).h(gVar.c()).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a()).k();
                    a10 = new u(this.f8197a.a() + 1, v.b(kVar, this.f8197a, a10, gVar3).b());
                    this.f8197a = a10;
                    g gVar4 = (g) new g.b().g(gVar3.b()).h(gVar3.c()).m(gVar3.e() + 1).n(gVar3.f()).f(gVar3.a()).k();
                } else {
                    stack.push(a10);
                }
                if (this.f8197a.a() == this.f8198b) {
                    this.f8202f = true;
                    return;
                }
                this.f8199c = a10.a();
                this.f8200d++;
                return;
            }
            throw new IllegalStateException("finished or not initialized");
        }
        throw new NullPointerException("otsHashAddress == null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isInitialized() {
        return this.f8201e;
    }
}
