package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
/* renamed from: com.inmobi.media.b7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0821b7 extends BroadcastReceiver implements R6 {

    /* renamed from: a  reason: collision with root package name */
    public final String f22271a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0881f7 f22272b;

    public C0821b7(C0881f7 c0881f7, String jsCallbackNamespace) {
        kotlin.jvm.internal.r.g(jsCallbackNamespace, "jsCallbackNamespace");
        this.f22272b = c0881f7;
        this.f22271a = jsCallbackNamespace;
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
        AbstractC1152y2.a(d10, this, new IntentFilter("android.intent.action.HEADSET_PLUG"));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(intent, "intent");
        if (kotlin.jvm.internal.r.b("android.intent.action.HEADSET_PLUG", intent.getAction())) {
            boolean z10 = false;
            int intExtra = intent.getIntExtra("state", 0);
            InterfaceC0879f5 interfaceC0879f5 = this.f22272b.f22450b;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("MraidMediaProcessor", "Headphone plugged state changed: " + intExtra);
            }
            C0881f7 c0881f7 = this.f22272b;
            String str = this.f22271a;
            if (1 == intExtra) {
                z10 = true;
            }
            InterfaceC0879f5 interfaceC0879f52 = c0881f7.f22450b;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).c("MraidMediaProcessor", "fireHeadphonePluggedEvent");
            }
            Ya ya2 = c0881f7.f22449a;
            if (ya2 != null) {
                ya2.a(str, "fireHeadphonePluggedEvent(" + z10 + ");");
            }
        }
    }
}
