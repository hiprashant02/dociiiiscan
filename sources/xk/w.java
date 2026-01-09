package xk;

import java.util.List;
import kotlin.KotlinNothingValueException;
import sk.z1;
/* compiled from: MainDispatchers.kt */
/* loaded from: classes5.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f54948a = true;

    private static final x a(Throwable th2, String str) {
        if (f54948a) {
            return new x(th2, str);
        }
        if (th2 != null) {
            throw th2;
        }
        d();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ x b(Throwable th2, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return a(th2, str);
    }

    public static final boolean c(z1 z1Var) {
        return z1Var.G0() instanceof x;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final z1 e(u uVar, List<? extends u> list) {
        try {
            return uVar.b(list);
        } catch (Throwable th2) {
            return a(th2, uVar.a());
        }
    }
}
