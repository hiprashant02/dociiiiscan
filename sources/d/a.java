package d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: IResultReceiver.java */
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* compiled from: IResultReceiver.java */
    /* loaded from: classes.dex */
    public static class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T b(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    void v(int i10, Bundle bundle);

    /* compiled from: IResultReceiver.java */
    /* renamed from: d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0499a extends Binder implements a {

        /* compiled from: IResultReceiver.java */
        /* renamed from: d.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0500a implements a {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f41255a;

            C0500a(IBinder iBinder) {
                this.f41255a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f41255a;
            }
        }

        public AbstractBinderC0499a() {
            attachInterface(this, "android.support.v4.os.IResultReceiver");
        }

        public static a T(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
            if (queryLocalInterface != null && (queryLocalInterface instanceof a)) {
                return (a) queryLocalInterface;
            }
            return new C0500a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("android.support.v4.os.IResultReceiver");
            }
            if (i10 != 1598968902) {
                if (i10 != 1) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                v(parcel.readInt(), (Bundle) b.b(parcel, Bundle.CREATOR));
                return true;
            }
            parcel2.writeString("android.support.v4.os.IResultReceiver");
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
