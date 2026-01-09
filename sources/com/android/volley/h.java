package com.android.volley;

import com.android.volley.Request;
import com.android.volley.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WaitingRequestManager.java */
/* loaded from: classes.dex */
public class h implements Request.b {

    /* renamed from: b  reason: collision with root package name */
    private final t2.e f8737b;

    /* renamed from: d  reason: collision with root package name */
    private final b f8739d;

    /* renamed from: e  reason: collision with root package name */
    private final BlockingQueue<Request<?>> f8740e;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, List<Request<?>>> f8736a = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final e f8738c = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(b bVar, BlockingQueue<Request<?>> blockingQueue, t2.e eVar) {
        this.f8737b = eVar;
        this.f8739d = bVar;
        this.f8740e = blockingQueue;
    }

    @Override // com.android.volley.Request.b
    public void a(Request<?> request, f<?> fVar) {
        List<Request<?>> remove;
        a.C0146a c0146a = fVar.f8724b;
        if (c0146a != null && !c0146a.a()) {
            String m10 = request.m();
            synchronized (this) {
                remove = this.f8736a.remove(m10);
            }
            if (remove != null) {
                if (g.f8728b) {
                    g.e("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(remove.size()), m10);
                }
                for (Request<?> request2 : remove) {
                    this.f8737b.a(request2, fVar);
                }
                return;
            }
            return;
        }
        b(request);
    }

    @Override // com.android.volley.Request.b
    public synchronized void b(Request<?> request) {
        BlockingQueue<Request<?>> blockingQueue;
        String m10 = request.m();
        List<Request<?>> remove = this.f8736a.remove(m10);
        if (remove != null && !remove.isEmpty()) {
            if (g.f8728b) {
                g.e("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(remove.size()), m10);
            }
            Request<?> remove2 = remove.remove(0);
            this.f8736a.put(m10, remove);
            remove2.I(this);
            e eVar = this.f8738c;
            if (eVar != null) {
                eVar.g(remove2);
            } else if (this.f8739d != null && (blockingQueue = this.f8740e) != null) {
                try {
                    blockingQueue.put(remove2);
                } catch (InterruptedException e10) {
                    g.c("Couldn't add request to queue. %s", e10.toString());
                    Thread.currentThread().interrupt();
                    this.f8739d.d();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean c(Request<?> request) {
        String m10 = request.m();
        if (this.f8736a.containsKey(m10)) {
            List<Request<?>> list = this.f8736a.get(m10);
            if (list == null) {
                list = new ArrayList<>();
            }
            request.b("waiting-for-response");
            list.add(request);
            this.f8736a.put(m10, list);
            if (g.f8728b) {
                g.b("Request for cacheKey=%s is in flight, putting on hold.", m10);
            }
            return true;
        }
        this.f8736a.put(m10, null);
        request.I(this);
        if (g.f8728b) {
            g.b("new request, sending to network %s", m10);
        }
        return false;
    }
}
