package ub;

import android.os.Bundle;
import android.os.Parcel;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public abstract class g extends b implements h {
    public g() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // ub.b
    protected final boolean T(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 2) {
            c.b(parcel);
            zzb((Bundle) c.a(parcel, Bundle.CREATOR));
            return true;
        }
        return false;
    }
}
