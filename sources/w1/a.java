package w1;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: ProcessLock.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static final C0733a f54035e = new C0733a(null);

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, Lock> f54036f = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private final boolean f54037a;

    /* renamed from: b  reason: collision with root package name */
    private final File f54038b;

    /* renamed from: c  reason: collision with root package name */
    private final Lock f54039c;

    /* renamed from: d  reason: collision with root package name */
    private FileChannel f54040d;

    /* compiled from: ProcessLock.kt */
    /* renamed from: w1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0733a {
        private C0733a() {
        }

        public /* synthetic */ C0733a(j jVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Lock b(String str) {
            Lock lock;
            synchronized (a.f54036f) {
                Map map = a.f54036f;
                Object obj = map.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    map.put(str, obj);
                }
                lock = (Lock) obj;
            }
            return lock;
        }
    }

    public a(String name, File lockDir, boolean z10) {
        r.g(name, "name");
        r.g(lockDir, "lockDir");
        this.f54037a = z10;
        File file = new File(lockDir, name + ".lck");
        this.f54038b = file;
        C0733a c0733a = f54035e;
        String absolutePath = file.getAbsolutePath();
        r.f(absolutePath, "lockFile.absolutePath");
        this.f54039c = c0733a.b(absolutePath);
    }

    public static /* synthetic */ void c(a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = aVar.f54037a;
        }
        aVar.b(z10);
    }

    public final void b(boolean z10) {
        this.f54039c.lock();
        if (z10) {
            try {
                File parentFile = this.f54038b.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f54038b).getChannel();
                channel.lock();
                this.f54040d = channel;
            } catch (IOException e10) {
                this.f54040d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e10);
            }
        }
    }

    public final void d() {
        try {
            FileChannel fileChannel = this.f54040d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f54039c.unlock();
    }
}
