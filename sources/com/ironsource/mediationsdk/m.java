package com.ironsource.mediationsdk;

import com.ironsource.bm;
import com.ironsource.m5;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    private HashSet<ImpressionDataListener> f25778a;

    /* renamed from: b  reason: collision with root package name */
    protected com.ironsource.s f25779b;

    /* renamed from: c  reason: collision with root package name */
    protected IronSourceSegment f25780c;

    /* renamed from: d  reason: collision with root package name */
    protected AdInfo f25781d;

    public m(HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        new HashSet();
        this.f25778a = hashSet;
        this.f25779b = new com.ironsource.s();
        this.f25780c = ironSourceSegment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(m5 m5Var, String str) {
        HashSet hashSet;
        if (m5Var == null) {
            IronLog.INTERNAL.verbose("no auctionResponseItem or listener");
            return;
        }
        ImpressionData a10 = m5Var.a(str);
        if (a10 != null) {
            synchronized (this) {
                hashSet = (HashSet) this.f25778a.clone();
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ImpressionDataListener impressionDataListener = (ImpressionDataListener) it2.next();
                IronLog ironLog = IronLog.CALLBACK;
                ironLog.info("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + a10);
                impressionDataListener.onImpressionSuccess(a10);
            }
        }
    }

    public void b(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f25778a.add(impressionDataListener);
        }
    }

    public void c() {
        synchronized (this) {
            this.f25778a.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String e() {
        return "fallback_" + System.currentTimeMillis();
    }

    public void f() {
        this.f25781d = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(IronSource.AD_UNIT ad_unit) {
        this.f25779b.a(ad_unit, false);
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.f25780c = ironSourceSegment;
    }

    public void a(ImpressionData impressionData, bm bmVar) {
        if (impressionData != null) {
            this.f25781d = new AdInfo(impressionData, bmVar);
        }
    }

    public void a(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f25778a.remove(impressionDataListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        this.f25779b.a(ad_unit, jSONObject != null ? jSONObject.optBoolean(d.f25428f, false) : false);
    }
}
