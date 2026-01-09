package com.iab.omid.library.inmobi.walking.async;

import com.iab.omid.library.inmobi.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class c implements b.a {

    /* renamed from: a  reason: collision with root package name */
    private final BlockingQueue<Runnable> f20934a;

    /* renamed from: b  reason: collision with root package name */
    private final ThreadPoolExecutor f20935b;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayDeque<b> f20936c = new ArrayDeque<>();

    /* renamed from: d  reason: collision with root package name */
    private b f20937d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f20934a = linkedBlockingQueue;
        this.f20935b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b poll = this.f20936c.poll();
        this.f20937d = poll;
        if (poll != null) {
            poll.a(this.f20935b);
        }
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f20936c.add(bVar);
        if (this.f20937d == null) {
            a();
        }
    }

    @Override // com.iab.omid.library.inmobi.walking.async.b.a
    public void a(b bVar) {
        this.f20937d = null;
        a();
    }
}
