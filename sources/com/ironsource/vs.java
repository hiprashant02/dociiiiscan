package com.ironsource;

import com.ironsource.ci;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.sdk.controller.FeaturesManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class vs implements ci, ci.a {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, x> f28159a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final qn f28160b = new qn();

    /* renamed from: c  reason: collision with root package name */
    private final ReadWriteLock f28161c = new ReentrantReadWriteLock();

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f28162a;

        static {
            int[] iArr = new int[us.values().length];
            try {
                iArr[us.CurrentlyLoadedAdsAndFullHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[us.CurrentlyLoadedAds.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[us.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28162a = iArr;
        }
    }

    private final void b() {
        ts configuration = FeaturesManager.getInstance().getSessionHistoryConfig();
        qn qnVar = this.f28160b;
        kotlin.jvm.internal.r.f(configuration, "configuration");
        qnVar.a(a(configuration));
        this.f28160b.a(a());
    }

    @Override // com.ironsource.ci
    public int a(IronSource.AD_UNIT adFormat) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        this.f28161c.readLock().lock();
        try {
            x xVar = this.f28159a.get(adFormat.toString());
            return xVar != null ? xVar.a() : 0;
        } finally {
            this.f28161c.readLock().unlock();
        }
    }

    @Override // com.ironsource.ci
    public List<String> a() {
        List<String> i02;
        this.f28161c.readLock().lock();
        try {
            Map<String, x> map = this.f28159a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, x> entry : map.entrySet()) {
                if (entry.getValue().b()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            i02 = yj.z.i0(linkedHashMap.keySet());
            return i02;
        } finally {
            this.f28161c.readLock().unlock();
        }
    }

    @Override // com.ironsource.ci
    public Map<String, JSONObject> a(ts configuration) {
        Map<String, JSONObject> k10;
        kotlin.jvm.internal.r.g(configuration, "configuration");
        this.f28161c.readLock().lock();
        try {
            int i10 = a.f28162a[configuration.a().ordinal()];
            if (i10 == 1) {
                k10 = yj.m0.k(xj.u.a(ge.f24567w1, a(ft.FullHistory)), xj.u.a(ge.f24570x1, a(ft.CurrentlyLoadedAds)));
            } else if (i10 == 2) {
                k10 = yj.m0.k(xj.u.a(ge.f24570x1, a(ft.CurrentlyLoadedAds)));
            } else if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            } else {
                k10 = yj.m0.g();
            }
            return k10;
        } finally {
            this.f28161c.readLock().unlock();
        }
    }

    @Override // com.ironsource.ci
    public JSONObject a(ft mode) {
        kotlin.jvm.internal.r.g(mode, "mode");
        this.f28161c.readLock().lock();
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, x> entry : this.f28159a.entrySet()) {
                String key = entry.getKey();
                JSONObject a10 = entry.getValue().a(mode);
                if (a10.length() > 0) {
                    jSONObject.put(key, a10);
                }
            }
            return jSONObject;
        } finally {
            this.f28161c.readLock().unlock();
        }
    }

    @Override // com.ironsource.ci.a
    public void a(ws historyRecord) {
        kotlin.jvm.internal.r.g(historyRecord, "historyRecord");
        this.f28161c.writeLock().lock();
        try {
            o0 a10 = historyRecord.a();
            String valueOf = String.valueOf(a10 != null ? a10.b() : null);
            Map<String, x> map = this.f28159a;
            x xVar = map.get(valueOf);
            if (xVar == null) {
                xVar = new x();
                map.put(valueOf, xVar);
            }
            xVar.a(historyRecord.a(new ct()));
            this.f28161c.writeLock().unlock();
            b();
        } catch (Throwable th2) {
            this.f28161c.writeLock().unlock();
            throw th2;
        }
    }
}
