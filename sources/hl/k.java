package hl;
/* compiled from: Composers.kt */
/* loaded from: classes5.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public final m0 f44594a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f44595b;

    public k(m0 writer) {
        kotlin.jvm.internal.r.g(writer, "writer");
        this.f44594a = writer;
        this.f44595b = true;
    }

    public final boolean a() {
        return this.f44595b;
    }

    public void b() {
        this.f44595b = true;
    }

    public void c() {
        this.f44595b = false;
    }

    public void d(byte b10) {
        this.f44594a.writeLong(b10);
    }

    public final void e(char c10) {
        this.f44594a.a(c10);
    }

    public void f(double d10) {
        this.f44594a.c(String.valueOf(d10));
    }

    public void g(float f10) {
        this.f44594a.c(String.valueOf(f10));
    }

    public void h(int i10) {
        this.f44594a.writeLong(i10);
    }

    public void i(long j10) {
        this.f44594a.writeLong(j10);
    }

    public final void j(String v10) {
        kotlin.jvm.internal.r.g(v10, "v");
        this.f44594a.c(v10);
    }

    public void k(short s10) {
        this.f44594a.writeLong(s10);
    }

    public void l(boolean z10) {
        this.f44594a.c(String.valueOf(z10));
    }

    public final void m(String value) {
        kotlin.jvm.internal.r.g(value, "value");
        this.f44594a.b(value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void n(boolean z10) {
        this.f44595b = z10;
    }

    public void o() {
    }

    public void p() {
    }
}
