package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C0903h;
import com.inmobi.media.C0917hd;
import com.inmobi.media.InterfaceC0932id;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
/* renamed from: com.inmobi.media.hd  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0917hd {

    /* renamed from: a  reason: collision with root package name */
    public static final C0917hd f22540a = new C0917hd();

    /* renamed from: b  reason: collision with root package name */
    public static final xj.j f22541b;

    /* renamed from: c  reason: collision with root package name */
    public static final xj.j f22542c;

    static {
        xj.j a10;
        xj.j a11;
        a10 = xj.l.a(C0902gd.f22503a);
        f22541b = a10;
        a11 = xj.l.a(C0887fd.f22470a);
        f22542c = a11;
    }

    public static void a(final C0903h ad2, final AdConfig adConfig, final InterfaceC0932id interfaceC0932id, final InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        ((ExecutorService) f22541b.getValue()).execute(new Runnable() { // from class: af.x5
            @Override // java.lang.Runnable
            public final void run() {
                C0917hd.b(C0903h.this, adConfig, interfaceC0932id, interfaceC0879f5);
            }
        });
    }

    public static final void b(C0903h ad2, AdConfig adConfig, InterfaceC0932id interfaceC0932id, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(ad2, "$ad");
        kotlin.jvm.internal.r.g(adConfig, "$adConfig");
        C0917hd c0917hd = f22540a;
        try {
            if (c0917hd.a(ad2.s(), interfaceC0932id)) {
                C0903h a10 = J.a(ad2, adConfig, interfaceC0879f5);
                if (a10 == null) {
                    c0917hd.a(ad2, false, (short) 75);
                } else {
                    c0917hd.a(a10, true, (short) 0);
                }
            }
        } catch (VastException e10) {
            c0917hd.a(ad2, false, e10.getTelemetryErrorCode());
        } catch (JSONException unused) {
            c0917hd.a(ad2, false, (short) 58);
        }
    }

    public final synchronized boolean a(String str, InterfaceC0932id interfaceC0932id) {
        List o10;
        xj.j jVar = f22542c;
        List list = (List) ((HashMap) jVar.getValue()).get(str);
        if (list == null) {
            o10 = yj.r.o(new WeakReference(interfaceC0932id));
            ((HashMap) jVar.getValue()).put(str, o10);
            return true;
        }
        list.add(new WeakReference(interfaceC0932id));
        return false;
    }

    public final synchronized void a(final C0903h c0903h, final boolean z10, final short s10) {
        xj.e0 e0Var;
        List<WeakReference> list = (List) ((HashMap) f22542c.getValue()).remove(c0903h.s());
        if (list != null) {
            for (WeakReference weakReference : list) {
                final InterfaceC0932id interfaceC0932id = (InterfaceC0932id) weakReference.get();
                if (interfaceC0932id != null) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.w5
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0917hd.a(InterfaceC0932id.this, c0903h, z10, s10);
                        }
                    });
                } else {
                    kotlin.jvm.internal.r.f("hd", "TAG");
                }
            }
            e0Var = xj.e0.f54843a;
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            kotlin.jvm.internal.r.f("hd", "TAG");
        }
    }

    public static final void a(InterfaceC0932id interfaceC0932id, C0903h ad2, boolean z10, short s10) {
        kotlin.jvm.internal.r.g(ad2, "$ad");
        interfaceC0932id.a(ad2, z10, s10);
    }
}
