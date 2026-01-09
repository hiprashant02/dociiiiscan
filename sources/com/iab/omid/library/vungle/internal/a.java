package com.iab.omid.library.vungle.internal;

import android.content.Context;
import com.iab.omid.library.vungle.internal.d;
import java.util.Date;
/* loaded from: classes2.dex */
public class a implements d.a {

    /* renamed from: f  reason: collision with root package name */
    private static a f21108f = new a(new d());

    /* renamed from: a  reason: collision with root package name */
    protected com.iab.omid.library.vungle.utils.f f21109a = new com.iab.omid.library.vungle.utils.f();

    /* renamed from: b  reason: collision with root package name */
    private Date f21110b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f21111c;

    /* renamed from: d  reason: collision with root package name */
    private d f21112d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f21113e;

    private a(d dVar) {
        this.f21112d = dVar;
    }

    public static a a() {
        return f21108f;
    }

    private void c() {
        if (this.f21111c && this.f21110b != null) {
            for (com.iab.omid.library.vungle.adsession.a aVar : c.c().a()) {
                aVar.d().a(b());
            }
        }
    }

    public Date b() {
        Date date = this.f21110b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a10 = this.f21109a.a();
        Date date = this.f21110b;
        if (date == null || a10.after(date)) {
            this.f21110b = a10;
            c();
        }
    }

    public void a(Context context) {
        if (this.f21111c) {
            return;
        }
        this.f21112d.a(context);
        this.f21112d.a(this);
        this.f21112d.e();
        this.f21113e = this.f21112d.c();
        this.f21111c = true;
    }

    @Override // com.iab.omid.library.vungle.internal.d.a
    public void a(boolean z10) {
        if (!this.f21113e && z10) {
            d();
        }
        this.f21113e = z10;
    }
}
