package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.r;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DebugMetadata.kt */
/* loaded from: classes5.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f48029a = new i();

    /* renamed from: b  reason: collision with root package name */
    private static final a f48030b = new a(null, null, null);

    /* renamed from: c  reason: collision with root package name */
    private static a f48031c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DebugMetadata.kt */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Method f48032a;

        /* renamed from: b  reason: collision with root package name */
        public final Method f48033b;

        /* renamed from: c  reason: collision with root package name */
        public final Method f48034c;

        public a(Method method, Method method2, Method method3) {
            this.f48032a = method;
            this.f48033b = method2;
            this.f48034c = method3;
        }
    }

    private i() {
    }

    private final a a(kotlin.coroutines.jvm.internal.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f48031c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f48030b;
            f48031c = aVar3;
            return aVar3;
        }
    }

    public final String b(kotlin.coroutines.jvm.internal.a continuation) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Object obj;
        r.g(continuation, "continuation");
        a aVar = f48031c;
        if (aVar == null) {
            aVar = a(continuation);
        }
        if (aVar == f48030b || (method = aVar.f48032a) == null || (invoke = method.invoke(continuation.getClass(), new Object[0])) == null || (method2 = aVar.f48033b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = aVar.f48034c;
        if (method3 != null) {
            obj = method3.invoke(invoke2, new Object[0]);
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }
}
