package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.browser.customtabs.d;
import com.inmobi.ads.R;
/* renamed from: com.inmobi.media.h2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0906h2 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final String f22510a;

    /* renamed from: b  reason: collision with root package name */
    public final C0891g2 f22511b;

    /* renamed from: c  reason: collision with root package name */
    public final InterfaceC0831c2 f22512c;

    /* renamed from: d  reason: collision with root package name */
    public final Aa f22513d;

    /* renamed from: e  reason: collision with root package name */
    public final C1086t6 f22514e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22515f;

    /* renamed from: g  reason: collision with root package name */
    public final C1042q3 f22516g;

    /* renamed from: h  reason: collision with root package name */
    public final Context f22517h;

    /* renamed from: i  reason: collision with root package name */
    public final C1055r3 f22518i;

    public C0906h2(String urlToLoad, C0891g2 c0891g2, Context context, InterfaceC0831c2 interfaceC0831c2, Aa redirectionValidator, C1086t6 c1086t6, String api) {
        kotlin.jvm.internal.r.g(urlToLoad, "urlToLoad");
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(redirectionValidator, "redirectionValidator");
        kotlin.jvm.internal.r.g(api, "api");
        this.f22510a = urlToLoad;
        this.f22511b = c0891g2;
        this.f22512c = interfaceC0831c2;
        this.f22513d = redirectionValidator;
        this.f22514e = c1086t6;
        this.f22515f = api;
        C1042q3 c1042q3 = new C1042q3();
        this.f22516g = c1042q3;
        this.f22518i = new C1055r3(interfaceC0831c2, c1086t6);
        kotlin.jvm.internal.r.g(this, "connectionCallback");
        c1042q3.f22837c = this;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.r.f(applicationContext, "getApplicationContext(...)");
        this.f22517h = applicationContext;
        Kb.a(context, this);
    }

    public final void a() {
        String a10;
        C1042q3 c1042q3 = this.f22516g;
        Context context = this.f22517h;
        if (c1042q3.f22835a != null || context == null || (a10 = AbstractC1069s3.a(context)) == null) {
            return;
        }
        C1012o3 c1012o3 = new C1012o3(c1042q3);
        c1042q3.f22836b = c1012o3;
        androidx.browser.customtabs.c.a(context, a10, c1012o3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        C1042q3 c1042q3 = this.f22516g;
        Context context = this.f22517h;
        c1042q3.getClass();
        kotlin.jvm.internal.r.g(context, "context");
        C1012o3 c1012o3 = c1042q3.f22836b;
        if (c1012o3 != null) {
            context.unbindService(c1012o3);
            c1042q3.f22835a = null;
        }
        c1042q3.f22836b = null;
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
    }

    public final d.C0028d a(C0891g2 c0891g2) {
        Bitmap bitmap;
        C1042q3 c1042q3 = this.f22516g;
        androidx.browser.customtabs.c cVar = c1042q3.f22835a;
        d.C0028d e10 = new d.C0028d(cVar != null ? cVar.e(new C1027p3(c1042q3)) : null).e(2);
        kotlin.jvm.internal.r.f(e10, "setCloseButtonPosition(...)");
        try {
            e10.n(2);
            e10.o(false);
            e10.g(false);
            e10.c(false);
        } catch (Error unused) {
        }
        if (c0891g2.f22473b) {
            Context context = this.f22517h;
            int i10 = R.drawable.im_close_transparent;
            kotlin.jvm.internal.r.g(context, "<this>");
            Drawable drawable = androidx.core.content.b.getDrawable(context, i10);
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                kotlin.jvm.internal.r.f(bitmap, "getBitmap(...)");
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(drawable != null ? drawable.getIntrinsicWidth() : 24, drawable != null ? drawable.getIntrinsicHeight() : 24, Bitmap.Config.ARGB_8888);
                kotlin.jvm.internal.r.f(createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(createBitmap);
                if (drawable != null) {
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                }
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                bitmap = createBitmap;
            }
            e10.d(bitmap);
        }
        O3 h10 = N3.h();
        I9 a10 = J9.a(N3.g());
        if (a10 != I9.f21574b && a10 != I9.f21576d) {
            e10.i((int) (((int) (h10.f21782b * c0891g2.f22472a)) * h10.f21783c), 2);
        } else {
            int i11 = (int) (h10.f21781a * c0891g2.f22472a);
            e10.j((int) (i11 * h10.f21783c));
            e10.b(i11);
        }
        e10.p(true);
        return e10;
    }
}
