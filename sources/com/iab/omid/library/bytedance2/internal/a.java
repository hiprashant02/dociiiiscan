package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import com.iab.omid.library.bytedance2.internal.d;
import java.util.Date;
/* loaded from: classes2.dex */
public class a implements d.a {

    /* renamed from: f  reason: collision with root package name */
    private static a f20709f = new a(new d());

    /* renamed from: a  reason: collision with root package name */
    protected com.iab.omid.library.bytedance2.utils.f f20710a = new com.iab.omid.library.bytedance2.utils.f();

    /* renamed from: b  reason: collision with root package name */
    private Date f20711b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f20712c;

    /* renamed from: d  reason: collision with root package name */
    private d f20713d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f20714e;

    private a(d dVar) {
        this.f20713d = dVar;
    }

    public static a a() {
        return f20709f;
    }

    private void c() {
        if (this.f20712c && this.f20711b != null) {
            for (com.iab.omid.library.bytedance2.adsession.a aVar : c.c().a()) {
                aVar.getAdSessionStatePublisher().a(b());
            }
        }
    }

    public Date b() {
        Date date = this.f20711b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a10 = this.f20710a.a();
        Date date = this.f20711b;
        if (date == null || a10.after(date)) {
            this.f20711b = a10;
            c();
        }
    }

    public void a(Context context) {
        if (this.f20712c) {
            return;
        }
        this.f20713d.a(context);
        this.f20713d.a(this);
        this.f20713d.e();
        this.f20714e = this.f20713d.c();
        this.f20712c = true;
    }

    @Override // com.iab.omid.library.bytedance2.internal.d.a
    public void a(boolean z10) {
        if (!this.f20714e && z10) {
            d();
        }
        this.f20714e = z10;
    }
}
