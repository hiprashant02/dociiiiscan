package sf;
/* compiled from: GraphicsState.java */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private e f52397a;

    /* renamed from: b  reason: collision with root package name */
    private float f52398b;

    /* renamed from: c  reason: collision with root package name */
    private float f52399c;

    /* renamed from: d  reason: collision with root package name */
    private float f52400d;

    /* renamed from: e  reason: collision with root package name */
    private float f52401e;

    /* renamed from: f  reason: collision with root package name */
    private com.lowagie.text.pdf.j f52402f;

    /* renamed from: g  reason: collision with root package name */
    private float f52403g;

    /* renamed from: h  reason: collision with root package name */
    private int f52404h;

    /* renamed from: i  reason: collision with root package name */
    private float f52405i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f52406j;

    public c() {
        this.f52397a = new e();
        this.f52398b = 0.0f;
        this.f52399c = 0.0f;
        this.f52400d = 1.0f;
        this.f52401e = 0.0f;
        this.f52402f = null;
        this.f52403g = 0.0f;
        this.f52404h = 0;
        this.f52405i = 0.0f;
        this.f52406j = true;
    }

    public float a(float f10) {
        return ((f10 * this.f52403g) + this.f52398b + this.f52399c) * this.f52400d;
    }

    public float b(float f10) {
        return ((f10 * this.f52403g) + this.f52398b) * this.f52400d;
    }

    public float c() {
        return this.f52398b;
    }

    public e d() {
        return this.f52397a;
    }

    public com.lowagie.text.pdf.j e() {
        return this.f52402f;
    }

    public float f() {
        return this.f52402f.t(1, this.f52403g);
    }

    public float g() {
        return this.f52402f.t(3, this.f52403g);
    }

    public float h() {
        return this.f52403g;
    }

    public float i() {
        return this.f52400d;
    }

    public float j() {
        return this.f52401e;
    }

    public float k() {
        return this.f52399c;
    }

    public e l(e eVar) {
        e b10 = this.f52397a.b(eVar);
        this.f52397a = b10;
        return b10;
    }

    public void m(float f10) {
        this.f52398b = f10;
    }

    public void n(com.lowagie.text.pdf.j jVar) {
        this.f52402f = jVar;
    }

    public void o(float f10) {
        this.f52403g = f10;
    }

    public void p(float f10) {
        this.f52400d = f10;
    }

    public void q(float f10) {
        this.f52401e = f10;
    }

    public void r(int i10) {
        this.f52404h = i10;
    }

    public void s(float f10) {
        this.f52405i = f10;
    }

    public void t(float f10) {
        this.f52399c = f10;
    }

    public c(c cVar) {
        this.f52397a = cVar.f52397a;
        this.f52398b = cVar.f52398b;
        this.f52399c = cVar.f52399c;
        this.f52400d = cVar.f52400d;
        this.f52401e = cVar.f52401e;
        this.f52402f = cVar.f52402f;
        this.f52403g = cVar.f52403g;
        this.f52404h = cVar.f52404h;
        this.f52405i = cVar.f52405i;
        this.f52406j = cVar.f52406j;
    }
}
