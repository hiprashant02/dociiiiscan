package i4;

import android.os.Handler;
import android.os.Looper;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final Handler f44882a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f44883b = Charset.forName("UTF-8");

    public static boolean a() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }
}
