package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: SelectChannelVersionLock.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, Lock> f10500a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static ReentrantLock f10501b = new ReentrantLock();

    /* renamed from: c  reason: collision with root package name */
    private String f10502c;

    /* renamed from: d  reason: collision with root package name */
    private FileLock f10503d;

    private b(String str, FileLock fileLock) {
        this.f10502c = str;
        this.f10503d = fileLock;
    }

    public static b a(String str) {
        f10501b.lock();
        try {
            FileLock a10 = FileLock.a(str);
            Map<String, Lock> map = f10500a;
            Lock lock = map.get(str);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put(str, lock);
            }
            lock.lock();
            return new b(str, a10);
        } catch (Exception e10) {
            f10501b.unlock();
            throw e10;
        }
    }

    public final void a() {
        try {
            this.f10503d.a();
            this.f10503d.b();
            Lock lock = f10500a.get(this.f10502c);
            if (lock != null) {
                lock.unlock();
            }
        } finally {
            f10501b.unlock();
        }
    }
}
