package ub;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public final class s implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ t f53595a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ s(t tVar, r rVar) {
        this.f53595a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        i iVar;
        iVar = this.f53595a.f53598b;
        iVar.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f53595a.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        i iVar;
        iVar = this.f53595a.f53598b;
        iVar.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f53595a.c().post(new q(this));
    }
}
