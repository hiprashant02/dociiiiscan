package androidx.work;
/* compiled from: InputMerger.kt */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7316a;

    static {
        String i10 = n.i("InputMerger");
        kotlin.jvm.internal.r.f(i10, "tagWithPrefix(\"InputMerger\")");
        f7316a = i10;
    }

    public static final i a(String className) {
        kotlin.jvm.internal.r.g(className, "className");
        try {
            Object newInstance = Class.forName(className).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            kotlin.jvm.internal.r.e(newInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (i) newInstance;
        } catch (Exception e10) {
            n e11 = n.e();
            String str = f7316a;
            e11.d(str, "Trouble instantiating " + className, e10);
            return null;
        }
    }
}
