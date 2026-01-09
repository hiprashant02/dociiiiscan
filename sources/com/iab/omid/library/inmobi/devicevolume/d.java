package com.iab.omid.library.inmobi.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
/* loaded from: classes2.dex */
public final class d extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    private final Context f20833a;

    /* renamed from: b  reason: collision with root package name */
    private final AudioManager f20834b;

    /* renamed from: c  reason: collision with root package name */
    private final a f20835c;

    /* renamed from: d  reason: collision with root package name */
    private final c f20836d;

    /* renamed from: e  reason: collision with root package name */
    private float f20837e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f20833a = context;
        this.f20834b = (AudioManager) context.getSystemService("audio");
        this.f20835c = aVar;
        this.f20836d = cVar;
    }

    private float a() {
        return this.f20835c.a(this.f20834b.getStreamVolume(3), this.f20834b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f20836d.a(this.f20837e);
    }

    public void c() {
        this.f20837e = a();
        b();
        this.f20833a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f20833a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float a10 = a();
        if (a(a10)) {
            this.f20837e = a10;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f20837e;
    }
}
