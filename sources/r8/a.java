package r8;

import com.ironsource.cc;
/* compiled from: DumpWriter.java */
/* loaded from: classes2.dex */
public abstract class a {

    /* compiled from: DumpWriter.java */
    /* renamed from: r8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0691a extends a {

        /* renamed from: a  reason: collision with root package name */
        private StringBuilder f51848a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f51849b = false;

        public C0691a(StringBuilder sb2) {
            this.f51848a = sb2;
        }

        private void g() {
            if (this.f51849b) {
                this.f51848a.append(", ");
            } else {
                this.f51849b = true;
            }
        }

        @Override // r8.a
        public a a(String str) {
            g();
            StringBuilder sb2 = this.f51848a;
            sb2.append(str);
            sb2.append(cc.T);
            this.f51849b = false;
            return this;
        }

        @Override // r8.a
        public a b() {
            this.f51848a.append(")");
            this.f51849b = true;
            return this;
        }

        @Override // r8.a
        public a c(String str) {
            if (str != null) {
                this.f51848a.append(str);
            }
            this.f51848a.append("(");
            this.f51849b = false;
            return this;
        }

        @Override // r8.a
        public a f(String str) {
            g();
            this.f51848a.append(str);
            return this;
        }
    }

    public abstract a a(String str);

    public abstract a b();

    public abstract a c(String str);

    public a d(String str) {
        if (str == null) {
            f("null");
        } else {
            f(d.h(str));
        }
        return this;
    }

    public a e(b bVar) {
        if (bVar == null) {
            f("null");
        } else {
            c(bVar.b());
            bVar.a(this);
            b();
        }
        return this;
    }

    public abstract a f(String str);
}
