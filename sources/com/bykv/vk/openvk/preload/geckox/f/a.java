package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: ChannelUpdateLock.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, Lock> f10497a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private FileLock f10498b;

    /* renamed from: c  reason: collision with root package name */
    private String f10499c;

    private a(String str, FileLock fileLock) {
        this.f10499c = str;
        this.f10498b = fileLock;
    }

    public static a a(String str) {
        Map<String, Lock> map = f10497a;
        synchronized (map) {
            Lock lock = map.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put(str, lock);
            }
            if (lock.tryLock()) {
                try {
                    FileLock c10 = FileLock.c(str);
                    if (c10 == null) {
                        lock.unlock();
                        return null;
                    }
                    return new a(str, c10);
                } catch (Exception e10) {
                    lock.lock();
                    com.bykv.vk.openvk.preload.geckox.utils.a.a(new RuntimeException(e10));
                    return null;
                }
            }
            return null;
        }
    }

    public final void a() {
        Map<String, Lock> map = f10497a;
        synchronized (map) {
            this.f10498b.a();
            this.f10498b.b();
            map.get(this.f10499c).unlock();
        }
    }
}
