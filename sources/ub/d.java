package ub;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public final class d extends a implements f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // ub.f
    public final void B(String str, Bundle bundle, h hVar) {
        Parcel T = T();
        T.writeString(str);
        c.c(T, bundle);
        c.d(T, hVar);
        U(2, T);
    }
}
