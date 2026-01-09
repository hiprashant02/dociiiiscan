package com.iab.omid.library.inmobi.internal;

import android.content.Context;
import com.iab.omid.library.inmobi.internal.d;
import java.util.Date;
/* loaded from: classes2.dex */
public class a implements d.a {

    /* renamed from: f  reason: collision with root package name */
    private static a f20838f = new a(new d());

    /* renamed from: a  reason: collision with root package name */
    protected com.iab.omid.library.inmobi.utils.f f20839a = new com.iab.omid.library.inmobi.utils.f();

    /* renamed from: b  reason: collision with root package name */
    private Date f20840b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f20841c;

    /* renamed from: d  reason: collision with root package name */
    private d f20842d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f20843e;

    private a(d dVar) {
        this.f20842d = dVar;
    }

    public static a a() {
        return f20838f;
    }

    private void c() {
        if (this.f20841c && this.f20840b != null) {
            for (com.iab.omid.library.inmobi.adsession.a aVar : c.c().a()) {
                aVar.getAdSessionStatePublisher().a(b());
            }
        }
    }

    public Date b() {
        Date date = this.f20840b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a10 = this.f20839a.a();
        Date date = this.f20840b;
        if (date == null || a10.after(date)) {
            this.f20840b = a10;
            c();
        }
    }

    public void a(Context context) {
        if (this.f20841c) {
            return;
        }
        this.f20842d.a(context);
        this.f20842d.a(this);
        this.f20842d.e();
        this.f20843e = this.f20842d.c();
        this.f20841c = true;
    }

    @Override // com.iab.omid.library.inmobi.internal.d.a
    public void a(boolean z10) {
        if (!this.f20843e && z10) {
            d();
        }
        this.f20843e = z10;
    }
}
