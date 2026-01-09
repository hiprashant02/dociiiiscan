package com.iab.omid.library.bytedance2.walking.async;

import com.iab.omid.library.bytedance2.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class c implements b.a {

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<Runnable> f20799a;

    /* renamed from: b  reason: collision with root package name */
    private final ThreadPoolExecutor f20800b;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayDeque<b> f20801c = new ArrayDeque<>();

    /* renamed from: d  reason: collision with root package name */
    private b f20802d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f20799a = linkedBlockingQueue;
        this.f20800b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f20801c.poll();
        this.f20802d = poll;
        if (poll != null) {
            poll.a(this.f20800b);
        }
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f20801c.add(bVar);
        if (this.f20802d == null) {
            a();
        }
    }

    @Override // com.iab.omid.library.bytedance2.walking.async.b.a
    public void a(b bVar) {
        this.f20802d = null;
        a();
    }
}
