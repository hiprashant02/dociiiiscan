package com.iab.omid.library.vungle.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
/* loaded from: classes2.dex */
public final class d extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    private final Context f21103a;

    /* renamed from: b  reason: collision with root package name */
    private final AudioManager f21104b;

    /* renamed from: c  reason: collision with root package name */
    private final a f21105c;

    /* renamed from: d  reason: collision with root package name */
    private final c f21106d;

    /* renamed from: e  reason: collision with root package name */
    private float f21107e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f21103a = context;
        this.f21104b = (AudioManager) context.getSystemService("audio");
        this.f21105c = aVar;
        this.f21106d = cVar;
    }

    private float a() {
        return this.f21105c.a(this.f21104b.getStreamVolume(3), this.f21104b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f21106d.a(this.f21107e);
    }

    public void c() {
        this.f21107e = a();
        b();
        this.f21103a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f21103a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float a10 = a();
        if (a(a10)) {
            this.f21107e = a10;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f21107e;
    }
}
