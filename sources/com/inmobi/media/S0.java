package com.inmobi.media;

import java.util.LinkedList;
/* loaded from: classes4.dex */
public final class S0 {

    /* renamed from: a  reason: collision with root package name */
    public final Q0 f21943a;

    /* renamed from: b  reason: collision with root package name */
    public final C1078sc f21944b;

    /* renamed from: c  reason: collision with root package name */
    public long f21945c;

    /* renamed from: d  reason: collision with root package name */
    public long f21946d;

    /* renamed from: e  reason: collision with root package name */
    public long f21947e;

    /* renamed from: f  reason: collision with root package name */
    public long f21948f;

    /* renamed from: g  reason: collision with root package name */
    public long f21949g;

    /* renamed from: h  reason: collision with root package name */
    public long f21950h;

    /* renamed from: i  reason: collision with root package name */
    public long f21951i;

    /* renamed from: j  reason: collision with root package name */
    public final R0 f21952j;

    public S0(Q0 adUnit) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f21943a = adUnit;
        this.f21944b = new C1078sc();
        this.f21952j = new R0(this);
    }

    public final String a() {
        C1136x0 y10;
        LinkedList<C0903h> f10;
        Object L;
        String w10;
        Q0 q02 = this.f21943a;
        if (q02 != null && (y10 = q02.y()) != null && (f10 = y10.f()) != null) {
            L = yj.z.L(f10);
            C0903h c0903h = (C0903h) L;
            if (c0903h != null && (w10 = c0903h.w()) != null) {
                return w10;
            }
        }
        return "";
    }
}
