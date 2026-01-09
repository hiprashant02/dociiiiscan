package com.iab.omid.library.inmobi.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.inmobi.internal.d;
import com.iab.omid.library.inmobi.walking.TreeWalker;
/* loaded from: classes2.dex */
public class i implements d.a, com.iab.omid.library.inmobi.devicevolume.c {

    /* renamed from: f  reason: collision with root package name */
    private static i f20863f;

    /* renamed from: a  reason: collision with root package name */
    private float f20864a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    private final com.iab.omid.library.inmobi.devicevolume.e f20865b;

    /* renamed from: c  reason: collision with root package name */
    private final com.iab.omid.library.inmobi.devicevolume.b f20866c;

    /* renamed from: d  reason: collision with root package name */
    private com.iab.omid.library.inmobi.devicevolume.d f20867d;

    /* renamed from: e  reason: collision with root package name */
    private c f20868e;

    public i(com.iab.omid.library.inmobi.devicevolume.e eVar, com.iab.omid.library.inmobi.devicevolume.b bVar) {
        this.f20865b = eVar;
        this.f20866c = bVar;
    }

    private c a() {
        if (this.f20868e == null) {
            this.f20868e = c.c();
        }
        return this.f20868e;
    }

    public static i c() {
        if (f20863f == null) {
            f20863f = new i(new com.iab.omid.library.inmobi.devicevolume.e(), new com.iab.omid.library.inmobi.devicevolume.b());
        }
        return f20863f;
    }

    public float b() {
        return this.f20864a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f20867d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f20867d.d();
    }

    @Override // com.iab.omid.library.inmobi.devicevolume.c
    public void a(float f10) {
        this.f20864a = f10;
        for (com.iab.omid.library.inmobi.adsession.a aVar : a().a()) {
            aVar.getAdSessionStatePublisher().a(f10);
        }
    }

    public void a(Context context) {
        this.f20867d = this.f20865b.a(new Handler(), context, this.f20866c.a(), this);
    }

    @Override // com.iab.omid.library.inmobi.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
