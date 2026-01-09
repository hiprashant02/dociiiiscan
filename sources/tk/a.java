package tk;

import android.os.Looper;
import java.util.List;
import sk.z1;
import xk.u;
/* compiled from: HandlerDispatcher.kt */
/* loaded from: classes5.dex */
public final class a implements u {
    @Override // xk.u
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // xk.u
    public z1 b(List<? extends u> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new c(e.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // xk.u
    public int c() {
        return 1073741823;
    }
}
