package gl;

import java.lang.Enum;
import java.util.Arrays;
import kotlinx.serialization.SerializationException;
/* compiled from: Enums.kt */
/* loaded from: classes5.dex */
public final class e0<T extends Enum<T>> implements cl.c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T[] f43855a;

    /* renamed from: b  reason: collision with root package name */
    private el.f f43856b;

    /* renamed from: c  reason: collision with root package name */
    private final xj.j f43857c;

    /* compiled from: Enums.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<el.f> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ e0<T> f43858e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f43859f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e0<T> e0Var, String str) {
            super(0);
            this.f43858e = e0Var;
            this.f43859f = str;
        }

        @Override // jk.a
        /* renamed from: b */
        public final el.f invoke() {
            el.f fVar = ((e0) this.f43858e).f43856b;
            if (fVar == null) {
                return this.f43858e.c(this.f43859f);
            }
            return fVar;
        }
    }

    public e0(String serialName, T[] values) {
        xj.j a10;
        kotlin.jvm.internal.r.g(serialName, "serialName");
        kotlin.jvm.internal.r.g(values, "values");
        this.f43855a = values;
        a10 = xj.l.a(new a(this, serialName));
        this.f43857c = a10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final el.f c(String str) {
        d0 d0Var = new d0(str, this.f43855a.length);
        for (T t10 : this.f43855a) {
            q1.m(d0Var, t10.name(), false, 2, null);
        }
        return d0Var;
    }

    @Override // cl.b
    /* renamed from: d */
    public T deserialize(fl.e decoder) {
        kotlin.jvm.internal.r.g(decoder, "decoder");
        int e10 = decoder.e(getDescriptor());
        boolean z10 = false;
        if (e10 >= 0 && e10 < this.f43855a.length) {
            z10 = true;
        }
        if (z10) {
            return this.f43855a[e10];
        }
        throw new SerializationException(e10 + " is not among valid " + getDescriptor().i() + " enum values, values size is " + this.f43855a.length);
    }

    @Override // cl.i
    /* renamed from: e */
    public void serialize(fl.f encoder, T value) {
        int D;
        kotlin.jvm.internal.r.g(encoder, "encoder");
        kotlin.jvm.internal.r.g(value, "value");
        D = yj.n.D(this.f43855a, value);
        if (D != -1) {
            encoder.w(getDescriptor(), D);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().i());
        sb2.append(", must be one of ");
        String arrays = Arrays.toString(this.f43855a);
        kotlin.jvm.internal.r.f(arrays, "toString(this)");
        sb2.append(arrays);
        throw new SerializationException(sb2.toString());
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return (el.f) this.f43857c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().i() + '>';
    }
}
