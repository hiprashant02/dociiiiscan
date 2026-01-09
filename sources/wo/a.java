package wo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* compiled from: OpenCVEngineInterface.java */
/* loaded from: classes5.dex */
public interface a extends IInterface {

    /* compiled from: OpenCVEngineInterface.java */
    /* renamed from: wo.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static abstract class AbstractBinderC0743a extends Binder implements a {

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: OpenCVEngineInterface.java */
        /* renamed from: wo.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static class C0744a implements a {

            /* renamed from: b  reason: collision with root package name */
            public static a f54452b;

            /* renamed from: a  reason: collision with root package name */
            private IBinder f54453a;

            C0744a(IBinder iBinder) {
                this.f54453a = iBinder;
            }

            @Override // wo.a
            public String R(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.opencv.engine.OpenCVEngineInterface");
                    obtain.writeString(str);
                    if (!this.f54453a.transact(4, obtain, obtain2, 0) && AbstractBinderC0743a.U() != null) {
                        return AbstractBinderC0743a.U().R(str);
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f54453a;
            }

            @Override // wo.a
            public int k() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.opencv.engine.OpenCVEngineInterface");
                    if (!this.f54453a.transact(1, obtain, obtain2, 0) && AbstractBinderC0743a.U() != null) {
                        return AbstractBinderC0743a.U().k();
                    }
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // wo.a
            public boolean n(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.opencv.engine.OpenCVEngineInterface");
                    obtain.writeString(str);
                    boolean z10 = false;
                    if (!this.f54453a.transact(3, obtain, obtain2, 0) && AbstractBinderC0743a.U() != null) {
                        return AbstractBinderC0743a.U().n(str);
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z10 = true;
                    }
                    return z10;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // wo.a
            public String y(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("org.opencv.engine.OpenCVEngineInterface");
                    obtain.writeString(str);
                    if (!this.f54453a.transact(2, obtain, obtain2, 0) && AbstractBinderC0743a.U() != null) {
                        return AbstractBinderC0743a.U().y(str);
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static a T(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("org.opencv.engine.OpenCVEngineInterface");
            if (queryLocalInterface != null && (queryLocalInterface instanceof a)) {
                return (a) queryLocalInterface;
            }
            return new C0744a(iBinder);
        }

        public static a U() {
            return C0744a.f54452b;
        }
    }

    String R(String str);

    int k();

    boolean n(String str);

    String y(String str);
}
