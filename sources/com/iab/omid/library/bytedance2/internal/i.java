package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.bytedance2.internal.d;
import com.iab.omid.library.bytedance2.walking.TreeWalker;
/* loaded from: classes2.dex */
public class i implements com.iab.omid.library.bytedance2.devicevolume.c, d.a {

    /* renamed from: f  reason: collision with root package name */
    private static i f20734f;

    /* renamed from: a  reason: collision with root package name */
    private float f20735a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.devicevolume.e f20736b;

    /* renamed from: c  reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.devicevolume.b f20737c;

    /* renamed from: d  reason: collision with root package name */
    private com.iab.omid.library.bytedance2.devicevolume.d f20738d;

    /* renamed from: e  reason: collision with root package name */
    private c f20739e;

    public i(com.iab.omid.library.bytedance2.devicevolume.e eVar, com.iab.omid.library.bytedance2.devicevolume.b bVar) {
        this.f20736b = eVar;
        this.f20737c = bVar;
    }

    private c a() {
        if (this.f20739e == null) {
            this.f20739e = c.c();
        }
        return this.f20739e;
    }

    public static i c() {
        if (f20734f == null) {
            f20734f = new i(new com.iab.omid.library.bytedance2.devicevolume.e(), new com.iab.omid.library.bytedance2.devicevolume.b());
        }
        return f20734f;
    }

    public float b() {
        return this.f20735a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.f20738d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.f20738d.d();
    }

    @Override // com.iab.omid.library.bytedance2.devicevolume.c
    public void a(float f10) {
        this.f20735a = f10;
        for (com.iab.omid.library.bytedance2.adsession.a aVar : a().a()) {
            aVar.getAdSessionStatePublisher().a(f10);
        }
    }

    public void a(Context context) {
        this.f20738d = this.f20736b.a(new Handler(), context, this.f20737c.a(), this);
    }

    @Override // com.iab.omid.library.bytedance2.internal.d.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
