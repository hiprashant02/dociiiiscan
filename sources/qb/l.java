package qb;

import android.os.Bundle;
import android.os.Parcel;
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public abstract class l extends g implements m {
    public l() {
        super("com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // qb.g
    protected final boolean T(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            if (i10 != 3) {
                return false;
            }
            h.b(parcel);
            zzb((Bundle) h.a(parcel, Bundle.CREATOR));
            return true;
        }
        h.b(parcel);
        G((Bundle) h.a(parcel, Bundle.CREATOR));
        return true;
    }
}
