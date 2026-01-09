package q7;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* compiled from: NoImageColorFilter.java */
/* loaded from: classes2.dex */
public class d extends b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* compiled from: NoImageColorFilter.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d() {
        super(100, q3.e(R.string.none));
    }

    @Override // q7.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // q7.b
    public Bitmap f(int i10) {
        return null;
    }

    @Override // q7.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    protected d(Parcel parcel) {
        super(parcel);
    }
}
