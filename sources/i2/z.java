package i2;

import java.util.List;
import java.util.Set;
/* compiled from: WorkTagDao.kt */
/* loaded from: classes.dex */
public interface z {

    /* compiled from: WorkTagDao.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @Deprecated
        public static void a(z zVar, String id2, Set<String> tags) {
            kotlin.jvm.internal.r.g(id2, "id");
            kotlin.jvm.internal.r.g(tags, "tags");
            z.super.e(id2, tags);
        }
    }

    List<String> b(String str);

    void c(String str);

    void d(y yVar);

    default void e(String id2, Set<String> tags) {
        kotlin.jvm.internal.r.g(id2, "id");
        kotlin.jvm.internal.r.g(tags, "tags");
        for (String str : tags) {
            d(new y(str, id2));
        }
    }
}
