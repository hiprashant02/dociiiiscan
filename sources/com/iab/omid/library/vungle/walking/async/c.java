package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class c implements b.a {

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<Runnable> f21204a;

    /* renamed from: b  reason: collision with root package name */
    private final ThreadPoolExecutor f21205b;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayDeque<b> f21206c = new ArrayDeque<>();

    /* renamed from: d  reason: collision with root package name */
    private b f21207d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f21204a = linkedBlockingQueue;
        this.f21205b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f21206c.poll();
        this.f21207d = poll;
        if (poll != null) {
            poll.a(this.f21205b);
        }
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f21206c.add(bVar);
        if (this.f21207d == null) {
            a();
        }
    }

    @Override // com.iab.omid.library.vungle.walking.async.b.a
    public void a(b bVar) {
        this.f21207d = null;
        a();
    }
}
