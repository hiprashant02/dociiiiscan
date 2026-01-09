package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.d;
/* renamed from: com.inmobi.media.o3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1012o3 extends androidx.browser.customtabs.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1042q3 f22785a;

    public C1012o3(C1042q3 c1042q3) {
        this.f22785a = c1042q3;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName name) {
        kotlin.jvm.internal.r.g(name, "name");
        this.f22785a.f22835a = null;
    }

    @Override // androidx.browser.customtabs.e
    public final void onCustomTabsServiceConnected(ComponentName name, androidx.browser.customtabs.c client) {
        d.C0028d c0028d;
        kotlin.jvm.internal.r.g(name, "name");
        kotlin.jvm.internal.r.g(client, "client");
        C1042q3 c1042q3 = this.f22785a;
        c1042q3.f22835a = client;
        C0906h2 c0906h2 = c1042q3.f22837c;
        if (c0906h2 != null) {
            Uri parse = Uri.parse(c0906h2.f22510a);
            kotlin.jvm.internal.r.f(parse, "parse(...)");
            C0891g2 c0891g2 = c0906h2.f22511b;
            androidx.browser.customtabs.i iVar = null;
            if (c0891g2 != null) {
                try {
                    c0028d = c0906h2.a(c0891g2);
                } catch (Error unused) {
                    C1042q3 c1042q32 = c0906h2.f22516g;
                    androidx.browser.customtabs.c cVar = c1042q32.f22835a;
                    if (cVar != null) {
                        iVar = cVar.e(new C1027p3(c1042q32));
                    }
                    c0028d = new d.C0028d(iVar);
                    c0028d.p(true);
                }
            } else {
                C1042q3 c1042q33 = c0906h2.f22516g;
                androidx.browser.customtabs.c cVar2 = c1042q33.f22835a;
                if (cVar2 != null) {
                    iVar = cVar2.e(new C1027p3(c1042q33));
                }
                c0028d = new d.C0028d(iVar);
                c0028d.p(true);
            }
            Context context = c0906h2.f22517h;
            androidx.browser.customtabs.d a10 = c0028d.a();
            kotlin.jvm.internal.r.f(a10, "build(...)");
            AbstractC0997n3.a(context, a10, parse, c0906h2.f22512c, c0906h2.f22514e, c0906h2.f22513d, c0906h2.f22515f);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        C1042q3 c1042q3 = this.f22785a;
        c1042q3.f22835a = null;
        C0906h2 c0906h2 = c1042q3.f22837c;
        if (c0906h2 != null) {
            C1086t6 c1086t6 = c0906h2.f22514e;
            if (c1086t6 != null) {
                c1086t6.f22940g = "IN_NATIVE";
            }
            InterfaceC0831c2 interfaceC0831c2 = c0906h2.f22512c;
            if (interfaceC0831c2 != null) {
                interfaceC0831c2.a(EnumC0910h6.f22525g, c1086t6, (Integer) 8009);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        kotlin.jvm.internal.r.g(name, "name");
        this.f22785a.f22835a = null;
    }
}
