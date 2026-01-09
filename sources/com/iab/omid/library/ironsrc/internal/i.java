package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.ironsrc.internal.d;
import com.iab.omid.library.ironsrc.walking.TreeWalker;
/* loaded from: classes2.dex */
public class i implements d.a, com.iab.omid.library.ironsrc.devicevolume.c {

    /* renamed from: f  reason: collision with root package name */
    private static i f20998f;

    /* renamed from: a  reason: collision with root package name */
    private float f20999a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.devicevolume.e f21000b;

    /* renamed from: c  reason: collision with root package name */
    private final com.iab.omid.library.ironsrc.devicevolume.b f21001c;

    /* renamed from: d  reason: collision with root package name */
    private com.iab.omid.library.ironsrc.devicevolume.d f21002d;

    /* renamed from: e  reason: collision with root package name */
    private c f21003e;

    public i(com.iab.omid.library.ironsrc.devicevolume.e eVar, com.iab.omid.library.ironsrc.devicevolume.b bVar) {
        this.f21000b = eVar;
        this.f21001c = bVar;
    }

    private c a() {
        if (this.f21003e == null) {
            this.f21003e = c.c();
        }
        return this.f21003e;
    }

    public static i c() {
        if (f20998f == null) {
            f20998f = new i(new com.iab.omid.library.ironsrc.devicevolume.e(), new com.iab.omid.library.ironsrc.devicevolume.b());
        }
        return f20998f;
    }

    public float b() {
        return this.f20999a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f21002d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f21002d.d();
    }

    @Override // com.iab.omid.library.ironsrc.devicevolume.c
    public void a(float f10) {
        this.f20999a = f10;
        for (com.iab.omid.library.ironsrc.adsession.a aVar : a().a()) {
            aVar.getAdSessionStatePublisher().a(f10);
        }
    }

    public void a(Context context) {
        this.f21002d = this.f21000b.a(new Handler(), context, this.f21001c.a(), this);
    }

    @Override // com.iab.omid.library.ironsrc.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
