package com.bykv.vk.openvk.preload.a;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: GsonBuilder.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.b.c f10315a = com.bykv.vk.openvk.preload.a.b.c.f10204a;

    /* renamed from: b  reason: collision with root package name */
    private p f10316b = p.f10334a;

    /* renamed from: c  reason: collision with root package name */
    private c f10317c = b.f10061a;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Type, com.bykv.vk.openvk.preload.geckox.a.a.c<?>> f10318d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final List<r> f10319e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final List<r> f10320f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private boolean f10321g = false;

    /* renamed from: h  reason: collision with root package name */
    private int f10322h = 2;

    /* renamed from: i  reason: collision with root package name */
    private int f10323i = 2;

    /* renamed from: j  reason: collision with root package name */
    private boolean f10324j = false;

    /* renamed from: k  reason: collision with root package name */
    private boolean f10325k = false;

    /* renamed from: l  reason: collision with root package name */
    private boolean f10326l = true;

    /* renamed from: m  reason: collision with root package name */
    private boolean f10327m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f10328n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f10329o = false;

    public final e a(Type type, Object obj) {
        com.bykv.vk.openvk.preload.falconx.a.a.a(true);
        this.f10319e.add(com.bykv.vk.openvk.preload.a.b.a.m.a(com.bykv.vk.openvk.preload.a.c.a.a(type), (q) obj));
        return this;
    }

    public final d a() {
        ArrayList arrayList = new ArrayList(this.f10319e.size() + this.f10320f.size() + 3);
        arrayList.addAll(this.f10319e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f10320f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        int i10 = this.f10322h;
        int i11 = this.f10323i;
        if (i10 != 2 && i11 != 2) {
            a aVar = new a(Date.class, i10, i11);
            a aVar2 = new a(Timestamp.class, i10, i11);
            a aVar3 = new a(java.sql.Date.class, i10, i11);
            arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Date.class, aVar));
            arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(Timestamp.class, aVar2));
            arrayList.add(com.bykv.vk.openvk.preload.a.b.a.m.a(java.sql.Date.class, aVar3));
        }
        return new d(this.f10315a, this.f10317c, this.f10318d, this.f10326l, this.f10316b, this.f10322h, this.f10323i, this.f10319e, this.f10320f, arrayList);
    }
}
