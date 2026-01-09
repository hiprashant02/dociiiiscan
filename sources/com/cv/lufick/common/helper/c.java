package com.cv.lufick.common.helper;

import android.content.res.Resources;
import android.util.Log;
import androidx.camera.camera2.Camera2Config;
import androidx.camera.core.y;
import androidx.work.Worker;
import com.cv.lufick.common.helper.c2;
import com.facebook.spectrum.d;
import com.google.android.gms.ads.initialization.InitializationStatus;
import g5.j5;
import java.util.Locale;
/* compiled from: AppConfig.java */
/* loaded from: classes2.dex */
public class c extends k1.b implements y.b {

    /* renamed from: b  reason: collision with root package name */
    public static Locale f13325b;

    /* renamed from: c  reason: collision with root package name */
    private static c f13326c;

    /* renamed from: d  reason: collision with root package name */
    public static Class<?> f13327d;

    /* renamed from: e  reason: collision with root package name */
    public static Class<?> f13328e;

    /* renamed from: f  reason: collision with root package name */
    public static Class<?> f13329f;

    /* renamed from: g  reason: collision with root package name */
    public static Class<?> f13330g;

    /* renamed from: h  reason: collision with root package name */
    public static Class<?> f13331h;

    /* renamed from: i  reason: collision with root package name */
    public static Class<?> f13332i;

    /* renamed from: j  reason: collision with root package name */
    public static Class<?> f13333j;

    /* renamed from: k  reason: collision with root package name */
    public static Class<?> f13334k;

    /* renamed from: l  reason: collision with root package name */
    public static Class<?> f13335l;

    /* renamed from: m  reason: collision with root package name */
    public static Class<?> f13336m;

    /* renamed from: n  reason: collision with root package name */
    public static Class<?> f13337n;

    /* renamed from: o  reason: collision with root package name */
    public static Class<? extends Worker> f13338o;

    /* renamed from: p  reason: collision with root package name */
    public static Class<?> f13339p;

    /* renamed from: a  reason: collision with root package name */
    u4 f13340a;

    public static c d() {
        return f13326c;
    }

    public static Resources e() {
        return d().getResources();
    }

    public synchronized g c() {
        return g.f13393a;
    }

    public u4 f() {
        if (this.f13340a == null) {
            this.f13340a = new u4(this);
        }
        return this.f13340a;
    }

    @Override // androidx.camera.core.y.b
    public androidx.camera.core.y getCameraXConfig() {
        return Camera2Config.c();
    }

    public void i(Throwable th2) {
        try {
            o6.a.h(th2);
        } catch (Throwable unused) {
            Log.e(getClass().getSimpleName(), "Error:", th2);
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f13326c = this;
        try {
            androidx.appcompat.app.g.I(true);
        } catch (Exception e10) {
            i(e10);
        }
        try {
            com.facebook.spectrum.d.a(this, new d.e());
        } catch (Throwable th2) {
            i(th2);
        }
        j5.c(-1, new j5.a() { // from class: com.cv.lufick.common.helper.a
            @Override // g5.j5.a
            public final void a() {
                c.g();
            }
        });
        e0.W();
        if (d().f().d("IS_FIRST_CONSENT_CHECKED", false)) {
            c2.e(getApplicationContext(), new c2.a() { // from class: com.cv.lufick.common.helper.b
                @Override // com.cv.lufick.common.helper.c2.a
                public final void a(InitializationStatus initializationStatus) {
                    c.h(initializationStatus);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(InitializationStatus initializationStatus) {
    }
}
