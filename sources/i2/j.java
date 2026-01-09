package i2;

import java.util.List;
/* compiled from: SystemIdInfoDao.kt */
/* loaded from: classes.dex */
public interface j {

    /* compiled from: SystemIdInfoDao.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @Deprecated
        public static i a(j jVar, m id2) {
            kotlin.jvm.internal.r.g(id2, "id");
            return j.super.a(id2);
        }

        @Deprecated
        public static void b(j jVar, m id2) {
            kotlin.jvm.internal.r.g(id2, "id");
            j.super.i(id2);
        }
    }

    default i a(m id2) {
        kotlin.jvm.internal.r.g(id2, "id");
        return b(id2.b(), id2.a());
    }

    i b(String str, int i10);

    List<String> c();

    void f(String str, int i10);

    void g(i iVar);

    void h(String str);

    default void i(m id2) {
        kotlin.jvm.internal.r.g(id2, "id");
        f(id2.b(), id2.a());
    }
}
