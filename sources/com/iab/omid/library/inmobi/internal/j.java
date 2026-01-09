package com.iab.omid.library.inmobi.internal;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.lang.ref.WeakReference;
/* loaded from: classes2.dex */
public class j {

    /* renamed from: d  reason: collision with root package name */
    private static j f20869d = new j();

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Context> f20870a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f20871b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f20872c = false;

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
                z10 = jVar.f20872c;
                z11 = true;
            } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                jVar = j.this;
                z10 = jVar.f20872c;
                z11 = false;
            } else {
                return;
            }
            jVar.a(z11, z10);
            j.this.f20871b = z11;
        }
    }

    public static j b() {
        return f20869d;
    }

    public void a() {
        Context context = this.f20870a.get();
        if (context == null) {
            return;
        }
        boolean isDeviceLocked = ((KeyguardManager) context.getSystemService("keyguard")).isDeviceLocked();
        a(this.f20871b, isDeviceLocked);
        this.f20872c = isDeviceLocked;
    }

    public void a(Context context) {
        if (context == null) {
            return;
        }
        this.f20870a = new WeakReference<>(context);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        context.registerReceiver(new a(), intentFilter);
    }

    public void a(boolean z10, boolean z11) {
        if ((z11 || z10) == (this.f20872c || this.f20871b)) {
            return;
        }
        for (com.iab.omid.library.inmobi.adsession.a aVar : c.c().b()) {
            aVar.getAdSessionStatePublisher().b(z11 || z10);
        }
    }
}
