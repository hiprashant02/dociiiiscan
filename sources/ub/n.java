package ub;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public final class n extends j {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ t f53591b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(t tVar) {
        this.f53591b = tVar;
    }

    @Override // ub.j
    public final void a() {
        IInterface iInterface;
        i iVar;
        Context context;
        ServiceConnection serviceConnection;
        t tVar = this.f53591b;
        iInterface = tVar.f53609m;
        if (iInterface != null) {
            iVar = tVar.f53598b;
            iVar.d("Unbind from service.", new Object[0]);
            t tVar2 = this.f53591b;
            context = tVar2.f53597a;
            serviceConnection = tVar2.f53608l;
            context.unbindService(serviceConnection);
            this.f53591b.f53603g = false;
            this.f53591b.f53609m = null;
            this.f53591b.f53608l = null;
        }
        this.f53591b.t();
    }
}
