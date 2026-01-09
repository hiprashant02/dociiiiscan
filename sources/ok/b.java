package ok;

import kotlin.jvm.internal.j;
import yj.h0;
/* compiled from: Progressions.kt */
/* loaded from: classes5.dex */
public class b implements Iterable<Integer>, kk.a {

    /* renamed from: d  reason: collision with root package name */
    public static final a f49577d = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f49578a;

    /* renamed from: b  reason: collision with root package name */
    private final int f49579b;

    /* renamed from: c  reason: collision with root package name */
    private final int f49580c;

    /* compiled from: Progressions.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final b a(int i10, int i11, int i12) {
            return new b(i10, i11, i12);
        }
    }

    public b(int i10, int i11, int i12) {
        if (i12 != 0) {
            if (i12 != Integer.MIN_VALUE) {
                this.f49578a = i10;
                this.f49579b = ek.c.b(i10, i11, i12);
                this.f49580c = i12;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final int b() {
        return this.f49578a;
    }

    public final int c() {
        return this.f49579b;
    }

    public final int d() {
        return this.f49580c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!isEmpty() || !((b) obj).isEmpty()) {
                b bVar = (b) obj;
                if (this.f49578a != bVar.f49578a || this.f49579b != bVar.f49579b || this.f49580c != bVar.f49580c) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    /* renamed from: f */
    public h0 iterator() {
        return new c(this.f49578a, this.f49579b, this.f49580c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f49578a * 31) + this.f49579b) * 31) + this.f49580c;
    }

    public boolean isEmpty() {
        if (this.f49580c > 0) {
            if (this.f49578a > this.f49579b) {
                return true;
            }
        } else if (this.f49578a < this.f49579b) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f49580c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f49578a);
            sb2.append("..");
            sb2.append(this.f49579b);
            sb2.append(" step ");
            i10 = this.f49580c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f49578a);
            sb2.append(" downTo ");
            sb2.append(this.f49579b);
            sb2.append(" step ");
            i10 = -this.f49580c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
