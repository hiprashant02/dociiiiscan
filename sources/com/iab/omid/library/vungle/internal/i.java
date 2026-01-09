package com.iab.omid.library.vungle.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.vungle.internal.d;
import com.iab.omid.library.vungle.walking.TreeWalker;
/* loaded from: classes2.dex */
public class i implements d.a, com.iab.omid.library.vungle.devicevolume.c {

    /* renamed from: f  reason: collision with root package name */
    private static i f21133f;

    /* renamed from: a  reason: collision with root package name */
    private float f21134a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    private final com.iab.omid.library.vungle.devicevolume.e f21135b;

    /* renamed from: c  reason: collision with root package name */
    private final com.iab.omid.library.vungle.devicevolume.b f21136c;

    /* renamed from: d  reason: collision with root package name */
    private com.iab.omid.library.vungle.devicevolume.d f21137d;

    /* renamed from: e  reason: collision with root package name */
    private c f21138e;

    public i(com.iab.omid.library.vungle.devicevolume.e eVar, com.iab.omid.library.vungle.devicevolume.b bVar) {
        this.f21135b = eVar;
        this.f21136c = bVar;
    }

    private c a() {
        if (this.f21138e == null) {
            this.f21138e = c.c();
        }
        return this.f21138e;
    }

    public static i c() {
        if (f21133f == null) {
            f21133f = new i(new com.iab.omid.library.vungle.devicevolume.e(), new com.iab.omid.library.vungle.devicevolume.b());
        }
        return f21133f;
    }

    public float b() {
        return this.f21134a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f21137d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f21137d.d();
    }

    @Override // com.iab.omid.library.vungle.devicevolume.c
    public void a(float f10) {
        this.f21134a = f10;
        for (com.iab.omid.library.vungle.adsession.a aVar : a().a()) {
            aVar.d().a(f10);
        }
    }

    public void a(Context context) {
        this.f21137d = this.f21135b.a(new Handler(), context, this.f21136c.a(), this);
    }

    @Override // com.iab.omid.library.vungle.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
