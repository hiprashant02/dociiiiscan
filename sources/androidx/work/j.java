package androidx.work;
/* compiled from: InputMergerFactory.kt */
/* loaded from: classes.dex */
public abstract class j {
    public abstract i a(String str);

    public final i b(String className) {
        kotlin.jvm.internal.r.g(className, "className");
        i a10 = a(className);
        if (a10 == null) {
            return k.a(className);
        }
        return a10;
    }
}
