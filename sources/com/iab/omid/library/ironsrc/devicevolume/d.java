package com.iab.omid.library.ironsrc.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
/* loaded from: classes2.dex */
public final class d extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    private final Context f20968a;

    /* renamed from: b  reason: collision with root package name */
    private final AudioManager f20969b;

    /* renamed from: c  reason: collision with root package name */
    private final a f20970c;

    /* renamed from: d  reason: collision with root package name */
    private final c f20971d;

    /* renamed from: e  reason: collision with root package name */
    private float f20972e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f20968a = context;
        this.f20969b = (AudioManager) context.getSystemService("audio");
        this.f20970c = aVar;
        this.f20971d = cVar;
    }

    private float a() {
        return this.f20970c.a(this.f20969b.getStreamVolume(3), this.f20969b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f20971d.a(this.f20972e);
    }

    public void c() {
        this.f20972e = a();
        b();
        this.f20968a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f20968a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float a10 = a();
        if (a(a10)) {
            this.f20972e = a10;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f20972e;
    }
}
