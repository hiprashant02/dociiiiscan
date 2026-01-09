package ok;

import kotlin.jvm.internal.j;
/* compiled from: PrimitiveRanges.kt */
/* loaded from: classes5.dex */
public final class d extends b implements ok.a<Integer> {

    /* renamed from: e  reason: collision with root package name */
    public static final a f49585e = new a(null);

    /* renamed from: f  reason: collision with root package name */
    private static final d f49586f = new d(1, 0);

    /* compiled from: PrimitiveRanges.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final d a() {
            return d.f49586f;
        }
    }

    public d(int i10, int i11) {
        super(i10, i11, 1);
    }

    @Override // ok.a
    public /* bridge */ /* synthetic */ boolean a(Integer num) {
        return h(num.intValue());
    }

    @Override // ok.b
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (b() != dVar.b() || c() != dVar.c()) {
                }
            }
            return true;
        }
        return false;
    }

    public boolean h(int i10) {
        if (b() <= i10 && i10 <= c()) {
            return true;
        }
        return false;
    }

    @Override // ok.b
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (b() * 31) + c();
    }

    public Integer i() {
        return Integer.valueOf(c());
    }

    @Override // ok.b
    public boolean isEmpty() {
        if (b() > c()) {
            return true;
        }
        return false;
    }

    public Integer j() {
        return Integer.valueOf(b());
    }

    @Override // ok.b
    public String toString() {
        return b() + ".." + c();
    }
}
