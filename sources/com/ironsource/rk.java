package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class rk {

    /* renamed from: c  reason: collision with root package name */
    private static rk f26942c;

    /* renamed from: a  reason: collision with root package name */
    private final HashSet<ImpressionDataListener> f26943a = new HashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, List<String>> f26944b = new ConcurrentHashMap<>();

    rk() {
    }

    public static synchronized rk b() {
        rk rkVar;
        synchronized (rk.class) {
            if (f26942c == null) {
                f26942c = new rk();
            }
            rkVar = f26942c;
        }
        return rkVar;
    }

    public HashSet<ImpressionDataListener> a() {
        return this.f26943a;
    }

    public ConcurrentHashMap<String, List<String>> c() {
        return this.f26944b;
    }

    public void d() {
        synchronized (this) {
            this.f26943a.clear();
        }
    }

    public void a(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f26943a.add(impressionDataListener);
        }
    }

    public void b(ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.f26943a.remove(impressionDataListener);
        }
    }

    public void a(String str, List<String> list) {
        this.f26944b.put(str, list);
    }
}
