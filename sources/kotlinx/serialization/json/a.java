package kotlinx.serialization.json;

import hl.d0;
import hl.e0;
import hl.p0;
import hl.s0;
import hl.u0;
import kotlinx.serialization.json.internal.WriteMode;
/* compiled from: Json.kt */
/* loaded from: classes5.dex */
public abstract class a implements cl.m {

    /* renamed from: d  reason: collision with root package name */
    public static final C0615a f48137d = new C0615a(null);

    /* renamed from: a  reason: collision with root package name */
    private final f f48138a;

    /* renamed from: b  reason: collision with root package name */
    private final il.c f48139b;

    /* renamed from: c  reason: collision with root package name */
    private final hl.v f48140c;

    /* compiled from: Json.kt */
    /* renamed from: kotlinx.serialization.json.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0615a extends a {
        public /* synthetic */ C0615a(kotlin.jvm.internal.j jVar) {
            this();
        }

        private C0615a() {
            super(new f(false, false, false, false, false, false, null, false, false, null, false, false, 4095, null), il.d.a(), null);
        }
    }

    public /* synthetic */ a(f fVar, il.c cVar, kotlin.jvm.internal.j jVar) {
        this(fVar, cVar);
    }

    @Override // cl.g
    public il.c a() {
        return this.f48139b;
    }

    @Override // cl.m
    public final <T> T b(cl.b<T> deserializer, String string) {
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        kotlin.jvm.internal.r.g(string, "string");
        s0 s0Var = new s0(string);
        T t10 = (T) new p0(this, WriteMode.OBJ, s0Var, deserializer.getDescriptor(), null).o(deserializer);
        s0Var.w();
        return t10;
    }

    @Override // cl.m
    public final <T> String c(cl.i<? super T> serializer, T t10) {
        kotlin.jvm.internal.r.g(serializer, "serializer");
        e0 e0Var = new e0();
        try {
            d0.a(this, e0Var, serializer, t10);
            return e0Var.toString();
        } finally {
            e0Var.g();
        }
    }

    public final <T> T d(cl.b<T> deserializer, h element) {
        kotlin.jvm.internal.r.g(deserializer, "deserializer");
        kotlin.jvm.internal.r.g(element, "element");
        return (T) u0.a(this, element, deserializer);
    }

    public final f e() {
        return this.f48138a;
    }

    public final hl.v f() {
        return this.f48140c;
    }

    private a(f fVar, il.c cVar) {
        this.f48138a = fVar;
        this.f48139b = cVar;
        this.f48140c = new hl.v();
    }
}
