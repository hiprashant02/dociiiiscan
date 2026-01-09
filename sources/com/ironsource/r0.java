package com.ironsource;

import com.ironsource.p0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class r0 implements p0, p0.a {

    /* renamed from: a  reason: collision with root package name */
    private final ReadWriteLock f26912a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, o0> f26913b;

    public r0() {
        this(null, 1, null);
    }

    @Override // com.ironsource.p0
    public o0 a(String adId) {
        kotlin.jvm.internal.r.g(adId, "adId");
        this.f26912a.readLock().lock();
        try {
            return this.f26913b.get(adId);
        } finally {
            this.f26912a.readLock().unlock();
        }
    }

    public r0(ReadWriteLock readWriteLock) {
        kotlin.jvm.internal.r.g(readWriteLock, "readWriteLock");
        this.f26912a = readWriteLock;
        this.f26913b = new LinkedHashMap();
    }

    @Override // com.ironsource.p0
    public List<o0> a() {
        List<o0> i02;
        this.f26912a.readLock().lock();
        i02 = yj.z.i0(this.f26913b.values());
        this.f26912a.readLock().unlock();
        return i02;
    }

    public /* synthetic */ r0(ReadWriteLock readWriteLock, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? new ReentrantReadWriteLock() : readWriteLock);
    }

    @Override // com.ironsource.p0.a
    public void a(n1 adStatus, String adId) {
        kotlin.jvm.internal.r.g(adStatus, "adStatus");
        kotlin.jvm.internal.r.g(adId, "adId");
        this.f26912a.writeLock().lock();
        try {
            o0 o0Var = this.f26913b.get(adId);
            if (o0Var != null) {
                o0Var.a(adStatus);
                o0Var.a(System.currentTimeMillis() / 1000.0d);
            }
        } finally {
            this.f26912a.writeLock().unlock();
        }
    }

    @Override // com.ironsource.p0.a
    public void a(o0 adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f26912a.writeLock().lock();
        try {
            if (this.f26913b.get(adInfo.c()) == null) {
                this.f26913b.put(adInfo.c(), adInfo);
            }
        } finally {
            this.f26912a.writeLock().unlock();
        }
    }

    @Override // com.ironsource.p0.a
    public void a(JSONObject json, n1 adStatus, String adId) {
        kotlin.jvm.internal.r.g(json, "json");
        kotlin.jvm.internal.r.g(adStatus, "adStatus");
        kotlin.jvm.internal.r.g(adId, "adId");
        this.f26912a.writeLock().lock();
        try {
            o0 o0Var = this.f26913b.get(adId);
            if (o0Var != null) {
                String bundleId = json.optString("bundleId");
                kotlin.jvm.internal.r.f(bundleId, "bundleId");
                boolean z10 = true;
                if (bundleId.length() > 0) {
                    o0Var.a(bundleId);
                }
                String dynamicDemandSourceId = json.optString("dynamicDemandSource");
                kotlin.jvm.internal.r.f(dynamicDemandSourceId, "dynamicDemandSourceId");
                if (dynamicDemandSourceId.length() <= 0) {
                    z10 = false;
                }
                if (z10) {
                    o0Var.a(jg.f24939b.a(dynamicDemandSourceId));
                }
                o0Var.a(adStatus);
            }
        } finally {
            this.f26912a.writeLock().unlock();
        }
    }
}
