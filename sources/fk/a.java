package fk;

import kotlin.jvm.internal.r;
/* compiled from: JDK7PlatformImplementations.kt */
/* loaded from: classes5.dex */
public class a extends ek.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JDK7PlatformImplementations.kt */
    /* renamed from: fk.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0539a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0539a f42637a = new C0539a();

        /* renamed from: b  reason: collision with root package name */
        public static final Integer f42638b;

        /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
        static {
            /*
                fk.a$a r0 = new fk.a$a
                r0.<init>()
                fk.a.C0539a.f42637a = r0
                r0 = 0
                java.lang.String r1 = "android.os.Build$VERSION"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L1f
                java.lang.String r2 = "SDK_INT"
                java.lang.reflect.Field r1 = r1.getField(r2)     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L1f
                boolean r2 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L1f
                if (r2 == 0) goto L1f
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L1f
                goto L20
            L1f:
                r1 = r0
            L20:
                if (r1 == 0) goto L2e
                int r2 = r1.intValue()
                if (r2 <= 0) goto L2a
                r2 = 1
                goto L2b
            L2a:
                r2 = 0
            L2b:
                if (r2 == 0) goto L2e
                r0 = r1
            L2e:
                fk.a.C0539a.f42638b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: fk.a.C0539a.<clinit>():void");
        }

        private C0539a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0539a.f42638b;
        if (num != null && num.intValue() < i10) {
            return false;
        }
        return true;
    }

    @Override // ek.a
    public void a(Throwable cause, Throwable exception) {
        r.g(cause, "cause");
        r.g(exception, "exception");
        if (c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
