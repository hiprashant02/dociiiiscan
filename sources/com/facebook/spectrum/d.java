package com.facebook.spectrum;

import android.content.Context;
import android.util.Log;
import com.facebook.jni.b;
import com.facebook.soloader.t;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: SpectrumSoLoader.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicBoolean f16052a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    private static c f16053b;

    /* compiled from: SpectrumSoLoader.java */
    /* loaded from: classes2.dex */
    public static class b implements c {
        @Override // com.facebook.spectrum.d.c
        public void a(String str) {
            t.t(str);
        }

        @Override // com.facebook.spectrum.d.c
        public void b(Context context) {
            try {
                t.l(context, 0);
            } catch (IOException e10) {
                Log.e("FacebookSoLoaderWrapper", "SoLoader.init() failed", e10);
            }
        }
    }

    /* compiled from: SpectrumSoLoader.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(String str);

        void b(Context context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpectrumSoLoader.java */
    /* renamed from: com.facebook.spectrum.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0314d implements b.a {
        private C0314d() {
        }

        @Override // com.facebook.jni.b.a
        public void a(String str) {
            d.b(str);
        }
    }

    public static void a(Context context, c cVar) {
        if (!f16052a.getAndSet(true)) {
            f16053b = cVar;
            cVar.b(context);
            com.facebook.jni.b.f15921a = new C0314d();
            return;
        }
        throw new IllegalStateException("SpectrumSoLoader must not be initialized more than once");
    }

    public static void b(String str) {
        AtomicBoolean atomicBoolean = f16052a;
        synchronized (atomicBoolean) {
            if (!atomicBoolean.getAndSet(true)) {
                f16053b = new b();
            }
        }
        f16053b.a(str);
    }

    /* compiled from: SpectrumSoLoader.java */
    /* loaded from: classes2.dex */
    public static class e implements c {
        @Override // com.facebook.spectrum.d.c
        public void a(String str) {
            System.loadLibrary(str);
        }

        @Override // com.facebook.spectrum.d.c
        public void b(Context context) {
        }
    }
}
