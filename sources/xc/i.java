package xc;

import android.os.AsyncTask;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.concurrent.Executor;
/* compiled from: Executors.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final Executor f54716a = TaskExecutors.MAIN_THREAD;

    /* renamed from: b  reason: collision with root package name */
    public static final Executor f54717b = new p1.b();

    /* renamed from: c  reason: collision with root package name */
    public static final Executor f54718c = new q(4, AsyncTask.THREAD_POOL_EXECUTOR);
}
