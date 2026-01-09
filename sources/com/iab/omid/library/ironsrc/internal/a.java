package com.iab.omid.library.ironsrc.internal;

import android.content.Context;
import com.iab.omid.library.ironsrc.internal.d;
import java.util.Date;
/* loaded from: classes2.dex */
public class a implements d.a {

    /* renamed from: f  reason: collision with root package name */
    private static a f20973f = new a(new d());

    /* renamed from: a  reason: collision with root package name */
    protected com.iab.omid.library.ironsrc.utils.f f20974a = new com.iab.omid.library.ironsrc.utils.f();

    /* renamed from: b  reason: collision with root package name */
    private Date f20975b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f20976c;

    /* renamed from: d  reason: collision with root package name */
    private d f20977d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f20978e;

    private a(d dVar) {
        this.f20977d = dVar;
    }

    public static a a() {
        return f20973f;
    }

    private void c() {
        if (this.f20976c && this.f20975b != null) {
            for (com.iab.omid.library.ironsrc.adsession.a aVar : c.c().a()) {
                aVar.getAdSessionStatePublisher().a(b());
            }
        }
    }

    public Date b() {
        Date date = this.f20975b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a10 = this.f20974a.a();
        Date date = this.f20975b;
        if (date == null || a10.after(date)) {
            this.f20975b = a10;
            c();
        }
    }

    public void a(Context context) {
        if (this.f20976c) {
            return;
        }
        this.f20977d.a(context);
        this.f20977d.a(this);
        this.f20977d.e();
        this.f20978e = this.f20977d.c();
        this.f20976c = true;
    }

    @Override // com.iab.omid.library.ironsrc.internal.d.a
    public void a(boolean z10) {
        if (!this.f20978e && z10) {
            d();
        }
        this.f20978e = z10;
    }
}
