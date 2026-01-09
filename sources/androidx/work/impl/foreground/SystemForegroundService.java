package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.p;
import androidx.work.impl.foreground.b;
import androidx.work.n;
/* loaded from: classes.dex */
public class SystemForegroundService extends p implements b.InterfaceC0102b {

    /* renamed from: f  reason: collision with root package name */
    private static final String f7133f = n.i("SystemFgService");

    /* renamed from: g  reason: collision with root package name */
    private static SystemForegroundService f7134g = null;

    /* renamed from: b  reason: collision with root package name */
    private Handler f7135b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7136c;

    /* renamed from: d  reason: collision with root package name */
    androidx.work.impl.foreground.b f7137d;

    /* renamed from: e  reason: collision with root package name */
    NotificationManager f7138e;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7139a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Notification f7140b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f7141c;

        a(int i10, Notification notification, int i11) {
            this.f7139a = i10;
            this.f7140b = notification;
            this.f7141c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                e.a(SystemForegroundService.this, this.f7139a, this.f7140b, this.f7141c);
            } else if (i10 >= 29) {
                d.a(SystemForegroundService.this, this.f7139a, this.f7140b, this.f7141c);
            } else {
                SystemForegroundService.this.startForeground(this.f7139a, this.f7140b);
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7143a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Notification f7144b;

        b(int i10, Notification notification) {
            this.f7143a = i10;
            this.f7144b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f7138e.notify(this.f7143a, this.f7144b);
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7146a;

        c(int i10) {
            this.f7146a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f7138e.cancel(this.f7146a);
        }
    }

    /* loaded from: classes.dex */
    static class d {
        static void a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    /* loaded from: classes.dex */
    static class e {
        static void a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                n.e().l(SystemForegroundService.f7133f, "Unable to start foreground service", e10);
            }
        }
    }

    private void f() {
        this.f7135b = new Handler(Looper.getMainLooper());
        this.f7138e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.b bVar = new androidx.work.impl.foreground.b(getApplicationContext());
        this.f7137d = bVar;
        bVar.n(this);
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0102b
    public void a(int i10, Notification notification) {
        this.f7135b.post(new b(i10, notification));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0102b
    public void c(int i10, int i11, Notification notification) {
        this.f7135b.post(new a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0102b
    public void d(int i10) {
        this.f7135b.post(new c(i10));
    }

    @Override // androidx.lifecycle.p, android.app.Service
    public void onCreate() {
        super.onCreate();
        f7134g = this;
        f();
    }

    @Override // androidx.lifecycle.p, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f7137d.l();
    }

    @Override // androidx.lifecycle.p, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f7136c) {
            n.e().f(f7133f, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f7137d.l();
            f();
            this.f7136c = false;
        }
        if (intent != null) {
            this.f7137d.m(intent);
            return 3;
        }
        return 3;
    }

    @Override // androidx.work.impl.foreground.b.InterfaceC0102b
    public void stop() {
        this.f7136c = true;
        n.e().a(f7133f, "All commands completed.");
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        f7134g = null;
        stopSelf();
    }
}
