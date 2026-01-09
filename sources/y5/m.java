package y5;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: PageAdjustInfo.java */
/* loaded from: classes2.dex */
public class m implements Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public int f55133a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f55134b;

    /* renamed from: c  reason: collision with root package name */
    public float f55135c;

    /* compiled from: PageAdjustInfo.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<m> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m(int i10, boolean z10, float f10) {
        this.f55133a = i10;
        this.f55134b = z10;
        this.f55135c = f10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f55133a);
        parcel.writeFloat(this.f55135c);
        parcel.writeByte(this.f55134b ? (byte) 1 : (byte) 0);
    }

    protected m(Parcel parcel) {
        this.f55133a = parcel.readInt();
        this.f55135c = parcel.readFloat();
        this.f55134b = parcel.readByte() != 0;
    }
}
