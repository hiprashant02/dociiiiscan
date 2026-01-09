package qb;

import android.os.IBinder;
import android.os.IInterface;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public abstract class j extends g implements k {
    public static k U(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        if (queryLocalInterface instanceof k) {
            return (k) queryLocalInterface;
        }
        return new i(iBinder);
    }
}
