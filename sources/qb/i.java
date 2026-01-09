package qb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class i extends a implements k {
    /* JADX INFO: Access modifiers changed from: package-private */
    public i(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qb.k
    public final void Q(String str, Bundle bundle, m mVar) {
        Parcel T = T();
        T.writeString(str);
        h.c(T, bundle);
        T.writeStrongBinder(mVar);
        U(2, T);
    }
}
