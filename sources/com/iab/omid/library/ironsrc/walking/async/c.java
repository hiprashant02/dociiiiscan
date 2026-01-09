package com.iab.omid.library.ironsrc.walking.async;

import com.iab.omid.library.ironsrc.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class c implements b.a {

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<Runnable> f21069a;

    /* renamed from: b  reason: collision with root package name */
    private final ThreadPoolExecutor f21070b;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayDeque<b> f21071c = new ArrayDeque<>();

    /* renamed from: d  reason: collision with root package name */
    private b f21072d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f21069a = linkedBlockingQueue;
        this.f21070b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f21071c.poll();
        this.f21072d = poll;
        if (poll != null) {
            poll.a(this.f21070b);
        }
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f21071c.add(bVar);
        if (this.f21072d == null) {
            a();
        }
    }

    @Override // com.iab.omid.library.ironsrc.walking.async.b.a
    public void a(b bVar) {
        this.f21072d = null;
        a();
    }
}
