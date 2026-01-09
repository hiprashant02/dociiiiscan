package qb;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class z implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a0 f51051a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ z(a0 a0Var, y yVar) {
        this.f51051a = a0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        p pVar;
        pVar = this.f51051a.f51012b;
        pVar.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f51051a.c().post(new w(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        p pVar;
        pVar = this.f51051a.f51012b;
        pVar.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f51051a.c().post(new x(this));
    }
}
