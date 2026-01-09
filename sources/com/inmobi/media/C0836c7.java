package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
/* renamed from: com.inmobi.media.c7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0836c7 extends BroadcastReceiver implements R6 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22332a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0881f7 f22333b;

    public C0836c7(C0881f7 c0881f7, String jsCallbackNamespace) {
        kotlin.jvm.internal.r.g(jsCallbackNamespace, "jsCallbackNamespace");
        this.f22333b = c0881f7;
        this.f22332a = jsCallbackNamespace;
    }

    @Override // com.inmobi.media.R6
    public final void a() {
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        d10.unregisterReceiver(this);
    }

    @Override // com.inmobi.media.R6
    public final void b() {
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        AbstractC1152y2.a(d10, this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(intent, "intent");
        if (kotlin.jvm.internal.r.b("android.media.RINGER_MODE_CHANGED", intent.getAction())) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2);
            InterfaceC0879f5 interfaceC0879f5 = this.f22333b.f22450b;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("MraidMediaProcessor", "Ringer mode action changed: " + intExtra);
            }
            C0881f7 c0881f7 = this.f22333b;
            String str = this.f22332a;
            if (2 != intExtra) {
                z10 = true;
            } else {
                z10 = false;
            }
            InterfaceC0879f5 interfaceC0879f52 = c0881f7.f22450b;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).c("MraidMediaProcessor", "fireDeviceMuteChangeEvent");
            }
            Ya ya2 = c0881f7.f22449a;
            if (ya2 != null) {
                ya2.a(str, "fireDeviceMuteChangeEvent(" + z10 + ");");
            }
        }
    }
}
