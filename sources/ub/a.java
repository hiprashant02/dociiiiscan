package ub;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public class a implements IInterface {

    /* renamed from: a  reason: collision with root package name */
    private final IBinder f53581a;

    /* renamed from: b  reason: collision with root package name */
    private final String f53582b = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    /* JADX INFO: Access modifiers changed from: protected */
    public a(IBinder iBinder, String str) {
        this.f53581a = iBinder;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Parcel T() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f53582b);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void U(int i10, Parcel parcel) {
        try {
            this.f53581a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f53581a;
    }
}
