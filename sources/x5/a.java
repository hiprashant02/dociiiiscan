package x5;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* compiled from: AppExecutors.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final ExecutorService f54632a = Executors.newFixedThreadPool(4);

    public static void a(Runnable runnable) {
        f54632a.execute(runnable);
    }
}
