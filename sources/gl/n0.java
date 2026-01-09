package gl;

import java.util.Arrays;
/* compiled from: InlineClassDescriptor.kt */
/* loaded from: classes5.dex */
public final class n0 extends q1 {

    /* renamed from: m  reason: collision with root package name */
    private final boolean f43919m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String name, i0<?> generatedSerializer) {
        super(name, generatedSerializer, 1);
        kotlin.jvm.internal.r.g(name, "name");
        kotlin.jvm.internal.r.g(generatedSerializer, "generatedSerializer");
        this.f43919m = true;
    }

    @Override // gl.q1
    public boolean equals(Object obj) {
        boolean z10;
        if (this == obj) {
            return true;
        }
        if (obj instanceof n0) {
            el.f fVar = (el.f) obj;
            if (kotlin.jvm.internal.r.b(i(), fVar.i())) {
                n0 n0Var = (n0) obj;
                if (n0Var.isInline() && Arrays.equals(p(), n0Var.p())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && e() == fVar.e()) {
                    int e10 = e();
                    for (int i10 = 0; i10 < e10; i10++) {
                        if (kotlin.jvm.internal.r.b(h(i10).i(), fVar.h(i10).i()) && kotlin.jvm.internal.r.b(h(i10).d(), fVar.h(i10).d())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // gl.q1
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // gl.q1, el.f
    public boolean isInline() {
        return this.f43919m;
    }
}
