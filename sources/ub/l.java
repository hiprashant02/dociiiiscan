package ub;

import android.os.IBinder;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f53588a;

    public /* synthetic */ l(t tVar) {
        this.f53588a = tVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        t.h(this.f53588a);
    }
}
