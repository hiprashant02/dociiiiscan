package t7;

import android.graphics.ColorMatrix;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: ParceColorMatrix.java */
/* loaded from: classes2.dex */
public class h extends ColorMatrix implements Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* compiled from: ParceColorMatrix.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<h> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public h[] newArray(int i10) {
            return new h[i10];
        }
    }

    public h() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloatArray(getArray());
    }

    protected h(Parcel parcel) {
        set(parcel.createFloatArray());
    }
}
