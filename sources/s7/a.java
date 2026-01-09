package s7;

import com.cv.lufick.common.misc.ExportModeEnum;
/* compiled from: AbstractBaseProcess.java */
/* loaded from: classes2.dex */
public abstract class a extends d7.b {

    /* renamed from: e  reason: collision with root package name */
    protected int f52286e;

    /* renamed from: f  reason: collision with root package name */
    protected int f52287f;

    /* renamed from: m  reason: collision with root package name */
    private InterfaceC0698a f52294m;

    /* renamed from: o  reason: collision with root package name */
    public boolean f52296o;

    /* renamed from: p  reason: collision with root package name */
    public float f52297p;

    /* renamed from: q  reason: collision with root package name */
    public float f52298q;

    /* renamed from: s  reason: collision with root package name */
    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b f52300s;

    /* renamed from: n  reason: collision with root package name */
    public boolean f52295n = false;

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f52288g = true;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f52289h = true;

    /* renamed from: i  reason: collision with root package name */
    private volatile boolean f52290i = true;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f52291j = true;

    /* renamed from: k  reason: collision with root package name */
    private int f52292k = -1;

    /* renamed from: l  reason: collision with root package name */
    private long f52293l = -1;

    /* renamed from: r  reason: collision with root package name */
    ExportModeEnum f52299r = ExportModeEnum.getDefault();

    /* compiled from: AbstractBaseProcess.java */
    /* renamed from: s7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0698a {
        void a(a aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a() {
        this.f52296o = false;
        this.f52296o = false;
    }

    @Override // d7.b
    public void c() {
        this.f52294m = null;
        this.f52291j = true;
    }

    public abstract void g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar);

    public void h() {
        this.f52289h |= this.f52288g;
        this.f52288g = true;
        InterfaceC0698a interfaceC0698a = this.f52294m;
        if (interfaceC0698a != null) {
            interfaceC0698a.a(this);
        }
    }

    public void i(boolean z10) {
        this.f52288g = z10;
        this.f52289h = z10;
    }

    protected abstract void j();

    public to.c k() {
        return this.f52300s.c();
    }

    public c l() {
        return this.f52300s.h();
    }

    public boolean n() {
        return this.f52296o;
    }

    public boolean o() {
        return this.f52288g;
    }

    protected abstract x6.a p(x6.a aVar);

    public void r() {
        this.f52288g = false;
        if (this.f52289h) {
            this.f52289h = false;
            h();
        }
    }

    public x6.a s(x6.a aVar) {
        long i10;
        int i11 = 0;
        if (this.f52291j) {
            j();
            this.f52291j = false;
        }
        if (aVar != null) {
            i11 = aVar.k();
        }
        if (aVar == null) {
            i10 = 0;
        } else {
            i10 = aVar.i();
        }
        if (this.f52293l != i10 || this.f52292k != i11) {
            this.f52290i = true;
            this.f52288g = true;
        }
        this.f52292k = i11;
        this.f52293l = i10;
        x6.a p10 = p(aVar);
        if (p10 != null && aVar != null && p10.o() == null) {
            p10.v(aVar.o());
        }
        return p10;
    }

    public void t(boolean z10) {
        this.f52296o = z10;
    }

    public void u(InterfaceC0698a interfaceC0698a) {
        this.f52294m = interfaceC0698a;
    }

    public void v(float f10) {
        this.f52298q = f10;
    }

    public void w(ExportModeEnum exportModeEnum) {
        this.f52299r = exportModeEnum;
    }

    public void x(float f10) {
        this.f52297p = f10;
    }

    public void y(int i10, int i11) {
        this.f52286e = i10;
        this.f52287f = i11;
    }

    public void z(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        this.f52300s = bVar;
    }

    public void q() {
    }

    public void m(int i10, int i11) {
    }
}
