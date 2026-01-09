package j2;

import android.os.PowerManager;
import java.util.WeakHashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WakeLocks.kt */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    public static final z f46923a = new z();

    /* renamed from: b  reason: collision with root package name */
    private static final WeakHashMap<PowerManager.WakeLock, String> f46924b = new WeakHashMap<>();

    private z() {
    }

    public final WeakHashMap<PowerManager.WakeLock, String> a() {
        return f46924b;
    }
}
