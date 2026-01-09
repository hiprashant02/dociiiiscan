package sc;

import com.google.firebase.firestore.model.FieldIndex;
import com.google.protobuf.k;
/* compiled from: IndexByteEncoder.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final g f52373a = new g();

    /* renamed from: b  reason: collision with root package name */
    private final a f52374b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final b f52375c = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexByteEncoder.java */
    /* loaded from: classes2.dex */
    public class a extends sc.b {
        a() {
        }

        @Override // sc.b
        public void a(k kVar) {
            d.this.f52373a.h(kVar);
        }

        @Override // sc.b
        public void b(double d10) {
            d.this.f52373a.j(d10);
        }

        @Override // sc.b
        public void c() {
            d.this.f52373a.n();
        }

        @Override // sc.b
        public void d(long j10) {
            d.this.f52373a.r(j10);
        }

        @Override // sc.b
        public void e(String str) {
            d.this.f52373a.v(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexByteEncoder.java */
    /* loaded from: classes2.dex */
    public class b extends sc.b {
        b() {
        }

        @Override // sc.b
        public void a(k kVar) {
            d.this.f52373a.i(kVar);
        }

        @Override // sc.b
        public void b(double d10) {
            d.this.f52373a.k(d10);
        }

        @Override // sc.b
        public void c() {
            d.this.f52373a.o();
        }

        @Override // sc.b
        public void d(long j10) {
            d.this.f52373a.s(j10);
        }

        @Override // sc.b
        public void e(String str) {
            d.this.f52373a.w(str);
        }
    }

    public sc.b b(FieldIndex.Segment.Kind kind) {
        if (kind.equals(FieldIndex.Segment.Kind.DESCENDING)) {
            return this.f52375c;
        }
        return this.f52374b;
    }

    public byte[] c() {
        return this.f52373a.a();
    }

    public void d(byte[] bArr) {
        this.f52373a.c(bArr);
    }
}
