package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SnackbarManager.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: e  reason: collision with root package name */
    private static d f17748e;

    /* renamed from: a  reason: collision with root package name */
    private final Object f17749a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Handler f17750b = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: c  reason: collision with root package name */
    private c f17751c;

    /* renamed from: d  reason: collision with root package name */
    private c f17752d;

    /* compiled from: SnackbarManager.java */
    /* loaded from: classes3.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            d.this.d((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SnackbarManager.java */
    /* loaded from: classes3.dex */
    public interface b {
        void a();

        void b(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SnackbarManager.java */
    /* loaded from: classes3.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<b> f17754a;

        /* renamed from: b  reason: collision with root package name */
        int f17755b;

        /* renamed from: c  reason: collision with root package name */
        boolean f17756c;

        c(int i10, b bVar) {
            this.f17754a = new WeakReference<>(bVar);
            this.f17755b = i10;
        }

        boolean a(b bVar) {
            if (bVar != null && this.f17754a.get() == bVar) {
                return true;
            }
            return false;
        }
    }

    private d() {
    }

    private boolean a(c cVar, int i10) {
        b bVar = cVar.f17754a.get();
        if (bVar != null) {
            this.f17750b.removeCallbacksAndMessages(cVar);
            bVar.b(i10);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d c() {
        if (f17748e == null) {
            f17748e = new d();
        }
        return f17748e;
    }

    private boolean g(b bVar) {
        c cVar = this.f17751c;
        if (cVar != null && cVar.a(bVar)) {
            return true;
        }
        return false;
    }

    private boolean h(b bVar) {
        c cVar = this.f17752d;
        if (cVar != null && cVar.a(bVar)) {
            return true;
        }
        return false;
    }

    private void m(c cVar) {
        int i10 = cVar.f17755b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            if (i10 == -1) {
                i10 = 1500;
            } else {
                i10 = 2750;
            }
        }
        this.f17750b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f17750b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }

    private void o() {
        c cVar = this.f17752d;
        if (cVar != null) {
            this.f17751c = cVar;
            this.f17752d = null;
            b bVar = cVar.f17754a.get();
            if (bVar != null) {
                bVar.a();
            } else {
                this.f17751c = null;
            }
        }
    }

    public void b(b bVar, int i10) {
        synchronized (this.f17749a) {
            if (g(bVar)) {
                a(this.f17751c, i10);
            } else if (h(bVar)) {
                a(this.f17752d, i10);
            }
        }
    }

    void d(c cVar) {
        synchronized (this.f17749a) {
            if (this.f17751c == cVar || this.f17752d == cVar) {
                a(cVar, 2);
            }
        }
    }

    public boolean e(b bVar) {
        boolean g10;
        synchronized (this.f17749a) {
            g10 = g(bVar);
        }
        return g10;
    }

    public boolean f(b bVar) {
        boolean z10;
        synchronized (this.f17749a) {
            if (!g(bVar) && !h(bVar)) {
                z10 = false;
            }
            z10 = true;
        }
        return z10;
    }

    public void i(b bVar) {
        synchronized (this.f17749a) {
            if (g(bVar)) {
                this.f17751c = null;
                if (this.f17752d != null) {
                    o();
                }
            }
        }
    }

    public void j(b bVar) {
        synchronized (this.f17749a) {
            if (g(bVar)) {
                m(this.f17751c);
            }
        }
    }

    public void k(b bVar) {
        synchronized (this.f17749a) {
            if (g(bVar)) {
                c cVar = this.f17751c;
                if (!cVar.f17756c) {
                    cVar.f17756c = true;
                    this.f17750b.removeCallbacksAndMessages(cVar);
                }
            }
        }
    }

    public void l(b bVar) {
        synchronized (this.f17749a) {
            if (g(bVar)) {
                c cVar = this.f17751c;
                if (cVar.f17756c) {
                    cVar.f17756c = false;
                    m(cVar);
                }
            }
        }
    }

    public void n(int i10, b bVar) {
        synchronized (this.f17749a) {
            if (g(bVar)) {
                c cVar = this.f17751c;
                cVar.f17755b = i10;
                this.f17750b.removeCallbacksAndMessages(cVar);
                m(this.f17751c);
                return;
            }
            if (h(bVar)) {
                this.f17752d.f17755b = i10;
            } else {
                this.f17752d = new c(i10, bVar);
            }
            c cVar2 = this.f17751c;
            if (cVar2 != null && a(cVar2, 4)) {
                return;
            }
            this.f17751c = null;
            o();
        }
    }
}
