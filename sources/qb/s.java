package qb;

import android.os.IBinder;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s implements IBinder.DeathRecipient {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f51043a;

    public /* synthetic */ s(a0 a0Var) {
        this.f51043a = a0Var;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        a0.j(this.f51043a);
    }
}
