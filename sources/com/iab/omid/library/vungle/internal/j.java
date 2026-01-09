package com.iab.omid.library.vungle.internal;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.lang.ref.WeakReference;
/* loaded from: classes2.dex */
public class j {

    /* renamed from: d  reason: collision with root package name */
    private static j f21139d = new j();

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Context> f21140a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f21141b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f21142c = false;

    /* loaded from: classes2.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            j jVar;
            boolean z10;
            boolean z11;
            if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                jVar = j.this;
                z10 = jVar.f21142c;
                z11 = true;
            } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                jVar = j.this;
                z10 = jVar.f21142c;
                z11 = false;
            } else {
                return;
            }
            jVar.a(z11, z10);
            j.this.f21141b = z11;
        }
    }

    public static j b() {
        return f21139d;
    }

    public void a() {
        Context context = this.f21140a.get();
        if (context == null) {
            return;
        }
        boolean isDeviceLocked = ((KeyguardManager) context.getSystemService("keyguard")).isDeviceLocked();
        a(this.f21141b, isDeviceLocked);
        this.f21142c = isDeviceLocked;
    }

    public void a(Context context) {
        if (context == null) {
            return;
        }
        this.f21140a = new WeakReference<>(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new a(), intentFilter);
    }

    public void a(boolean z10, boolean z11) {
        if ((z11 || z10) == (this.f21142c || this.f21141b)) {
            return;
        }
        for (com.iab.omid.library.vungle.adsession.a aVar : c.c().b()) {
            aVar.d().b(z11 || z10);
        }
    }
}
