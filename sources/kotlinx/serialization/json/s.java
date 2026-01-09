package kotlinx.serialization.json;

import kotlin.LazyThreadSafetyMode;
/* compiled from: JsonElement.kt */
@cl.h(with = t.class)
/* loaded from: classes5.dex */
public final class s extends x {

    /* renamed from: c  reason: collision with root package name */
    public static final s f48187c = new s();

    /* renamed from: d  reason: collision with root package name */
    private static final String f48188d = "null";

    /* renamed from: e  reason: collision with root package name */
    private static final /* synthetic */ xj.j<cl.c<Object>> f48189e;

    /* compiled from: JsonElement.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<cl.c<Object>> {

        /* renamed from: e  reason: collision with root package name */
        public static final a f48190e = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: b */
        public final cl.c<Object> invoke() {
            return t.f48191a;
        }
    }

    static {
        xj.j<cl.c<Object>> b10;
        b10 = xj.l.b(LazyThreadSafetyMode.PUBLICATION, a.f48190e);
        f48189e = b10;
    }

    private s() {
        super(null);
    }

    @Override // kotlinx.serialization.json.x
    public String a() {
        return f48188d;
    }
}
