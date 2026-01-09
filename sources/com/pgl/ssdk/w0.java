package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.a1;
/* loaded from: classes3.dex */
public class w0 {

    /* renamed from: a  reason: collision with root package name */
    private final z0<x0> f40593a;

    /* renamed from: b  reason: collision with root package name */
    private a1 f40594b;

    /* loaded from: classes3.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final w0 f40595a = new w0();
    }

    public static w0 a() {
        return b.f40595a;
    }

    public a1 b() {
        if (this.f40594b == null) {
            synchronized (w0.class) {
                if (this.f40594b == null) {
                    this.f40594b = a("ssdk_net_handler");
                }
            }
        }
        return this.f40594b;
    }

    public a1 c() {
        if (this.f40594b == null) {
            synchronized (w0.class) {
                if (this.f40594b == null) {
                    this.f40594b = a("ssdk_handler");
                }
            }
        }
        return this.f40594b;
    }

    private w0() {
        this.f40593a = z0.a(2);
    }

    public a1 a(String str) {
        return b(null, str);
    }

    private x0 a(a1.a aVar, String str) {
        if (n0.b().a()) {
            return null;
        }
        try {
            HandlerThread handlerThread = new HandlerThread(str);
            handlerThread.start();
            return new x0(handlerThread, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }

    public a1 b(a1.a aVar, String str) {
        x0 a10 = this.f40593a.a();
        if (a10 != null) {
            a10.a(aVar);
            a10.a(str);
            return a10;
        }
        return a(aVar, str);
    }
}
