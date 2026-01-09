package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
/* compiled from: LifecycleService.kt */
/* loaded from: classes.dex */
public class p extends Service implements l {

    /* renamed from: a  reason: collision with root package name */
    private final h0 f5770a = new h0(this);

    @Override // androidx.lifecycle.l
    public Lifecycle getLifecycle() {
        return this.f5770a.a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        kotlin.jvm.internal.r.g(intent, "intent");
        this.f5770a.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f5770a.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f5770a.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i10) {
        this.f5770a.e();
        super.onStart(intent, i10);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        return super.onStartCommand(intent, i10, i11);
    }
}
