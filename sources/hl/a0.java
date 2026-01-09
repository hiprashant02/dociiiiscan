package hl;

import com.ironsource.b9;
import el.k;
import java.util.Arrays;
/* compiled from: JsonPath.kt */
/* loaded from: classes5.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    private Object[] f44554a = new Object[8];

    /* renamed from: b  reason: collision with root package name */
    private int[] f44555b;

    /* renamed from: c  reason: collision with root package name */
    private int f44556c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JsonPath.kt */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f44557a = new a();

        private a() {
        }
    }

    public a0() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f44555b = iArr;
        this.f44556c = -1;
    }

    private final void e() {
        int i10 = this.f44556c * 2;
        Object[] copyOf = Arrays.copyOf(this.f44554a, i10);
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        this.f44554a = copyOf;
        int[] copyOf2 = Arrays.copyOf(this.f44555b, i10);
        kotlin.jvm.internal.r.f(copyOf2, "copyOf(this, newSize)");
        this.f44555b = copyOf2;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$");
        int i10 = this.f44556c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f44554a[i11];
            if (obj instanceof el.f) {
                el.f fVar = (el.f) obj;
                if (kotlin.jvm.internal.r.b(fVar.d(), k.b.f42179a)) {
                    if (this.f44555b[i11] != -1) {
                        sb2.append(b9.i.f23666d);
                        sb2.append(this.f44555b[i11]);
                        sb2.append(b9.i.f23668e);
                    }
                } else {
                    int i12 = this.f44555b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(fVar.f(i12));
                    }
                }
            } else if (obj != a.f44557a) {
                sb2.append(b9.i.f23666d);
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append(b9.i.f23668e);
            }
        }
        String sb3 = sb2.toString();
        kotlin.jvm.internal.r.f(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public final void b() {
        int i10 = this.f44556c;
        int[] iArr = this.f44555b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f44556c = i10 - 1;
        }
        int i11 = this.f44556c;
        if (i11 != -1) {
            this.f44556c = i11 - 1;
        }
    }

    public final void c(el.f sd2) {
        kotlin.jvm.internal.r.g(sd2, "sd");
        int i10 = this.f44556c + 1;
        this.f44556c = i10;
        if (i10 == this.f44554a.length) {
            e();
        }
        this.f44554a[i10] = sd2;
    }

    public final void d() {
        int[] iArr = this.f44555b;
        int i10 = this.f44556c;
        if (iArr[i10] == -2) {
            this.f44554a[i10] = a.f44557a;
        }
    }

    public final void f(Object obj) {
        int[] iArr = this.f44555b;
        int i10 = this.f44556c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f44556c = i11;
            if (i11 == this.f44554a.length) {
                e();
            }
        }
        Object[] objArr = this.f44554a;
        int i12 = this.f44556c;
        objArr[i12] = obj;
        this.f44555b[i12] = -2;
    }

    public final void g(int i10) {
        this.f44555b[this.f44556c] = i10;
    }

    public String toString() {
        return a();
    }
}
