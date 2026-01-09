package com.iab.omid.library.bytedance2.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
/* loaded from: classes2.dex */
public final class d extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    private final Context f20704a;

    /* renamed from: b  reason: collision with root package name */
    private final AudioManager f20705b;

    /* renamed from: c  reason: collision with root package name */
    private final a f20706c;

    /* renamed from: d  reason: collision with root package name */
    private final c f20707d;

    /* renamed from: e  reason: collision with root package name */
    private float f20708e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f20704a = context;
        this.f20705b = (AudioManager) context.getSystemService("audio");
        this.f20706c = aVar;
        this.f20707d = cVar;
    }

    private float a() {
        return this.f20706c.a(this.f20705b.getStreamVolume(3), this.f20705b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f20707d.a(this.f20708e);
    }

    public void c() {
        this.f20708e = a();
        b();
        this.f20704a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f20704a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float a10 = a();
        if (a(a10)) {
            this.f20708e = a10;
            b();
        }
    }

    private boolean a(float f10) {
        return f10 != this.f20708e;
    }
}
