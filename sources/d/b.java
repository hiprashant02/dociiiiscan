package d;

import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import d.a;
/* compiled from: ResultReceiver.java */
/* loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final boolean f41256a = false;

    /* renamed from: b  reason: collision with root package name */
    final Handler f41257b = null;

    /* renamed from: c  reason: collision with root package name */
    d.a f41258c;

    /* compiled from: ResultReceiver.java */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* compiled from: ResultReceiver.java */
    /* renamed from: d.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class BinderC0501b extends a.AbstractBinderC0499a {
        BinderC0501b() {
        }

        @Override // d.a
        public void v(int i10, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f41257b;
            if (handler != null) {
                handler.post(new c(i10, bundle));
            } else {
                bVar.a(i10, bundle);
            }
        }
    }

    /* compiled from: ResultReceiver.java */
    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final int f41260a;

        /* renamed from: b  reason: collision with root package name */
        final Bundle f41261b;

        c(int i10, Bundle bundle) {
            this.f41260a = i10;
            this.f41261b = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(this.f41260a, this.f41261b);
        }
    }

    b(Parcel parcel) {
        this.f41258c = a.AbstractBinderC0499a.T(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            if (this.f41258c == null) {
                this.f41258c = new BinderC0501b();
            }
            parcel.writeStrongBinder(this.f41258c.asBinder());
        }
    }

    protected void a(int i10, Bundle bundle) {
    }
}
