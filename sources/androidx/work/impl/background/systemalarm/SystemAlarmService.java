package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.p;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.n;
import j2.y;
/* loaded from: classes.dex */
public class SystemAlarmService extends p implements g.c {

    /* renamed from: d  reason: collision with root package name */
    private static final String f7052d = n.i("SystemAlarmService");

    /* renamed from: b  reason: collision with root package name */
    private g f7053b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7054c;

    private void e() {
        g gVar = new g(this);
        this.f7053b = gVar;
        gVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.g.c
    public void b() {
        this.f7054c = true;
        n.e().a(f7052d, "All commands completed in dispatcher");
        y.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.p, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.f7054c = false;
    }

    @Override // androidx.lifecycle.p, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f7054c = true;
        this.f7053b.k();
    }

    @Override // androidx.lifecycle.p, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f7054c) {
            n.e().f(f7052d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f7053b.k();
            e();
            this.f7054c = false;
        }
        if (intent != null) {
            this.f7053b.a(intent, i11);
            return 3;
        }
        return 3;
    }
}
