package e3;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import t3.k;
/* compiled from: DiskCacheWriteLocker.java */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f41811a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final b f41812b = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskCacheWriteLocker.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Lock f41813a = new ReentrantLock();

        /* renamed from: b  reason: collision with root package name */
        int f41814b;

        a() {
        }
    }

    /* compiled from: DiskCacheWriteLocker.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Queue<a> f41815a = new ArrayDeque();

        b() {
        }

        a a() {
            a poll;
            synchronized (this.f41815a) {
                poll = this.f41815a.poll();
            }
            if (poll == null) {
                return new a();
            }
            return poll;
        }

        void b(a aVar) {
            synchronized (this.f41815a) {
                if (this.f41815a.size() < 10) {
                    this.f41815a.offer(aVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        a aVar;
        synchronized (this) {
            aVar = this.f41811a.get(str);
            if (aVar == null) {
                aVar = this.f41812b.a();
                this.f41811a.put(str, aVar);
            }
            aVar.f41814b++;
        }
        aVar.f41813a.lock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        a aVar;
        synchronized (this) {
            aVar = (a) k.d(this.f41811a.get(str));
            int i10 = aVar.f41814b;
            if (i10 >= 1) {
                int i11 = i10 - 1;
                aVar.f41814b = i11;
                if (i11 == 0) {
                    a remove = this.f41811a.remove(str);
                    if (remove.equals(aVar)) {
                        this.f41812b.b(remove);
                    } else {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + remove + ", safeKey: " + str);
                    }
                }
            } else {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f41814b);
            }
        }
        aVar.f41813a.unlock();
    }
}
