package fl;

import kotlin.jvm.internal.r;
/* compiled from: Decoding.kt */
/* loaded from: classes5.dex */
public interface e {

    /* compiled from: Decoding.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static <T> T a(e eVar, cl.b<T> deserializer) {
            r.g(deserializer, "deserializer");
            return deserializer.deserialize(eVar);
        }
    }

    e C(el.f fVar);

    byte F();

    il.c a();

    c c(el.f fVar);

    int e(el.f fVar);

    int g();

    Void h();

    long j();

    <T> T o(cl.b<T> bVar);

    short p();

    float r();

    double u();

    boolean v();

    char w();

    String x();

    boolean z();
}
