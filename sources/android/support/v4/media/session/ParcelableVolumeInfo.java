package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public int f614a;

    /* renamed from: b  reason: collision with root package name */
    public int f615b;

    /* renamed from: c  reason: collision with root package name */
    public int f616c;

    /* renamed from: d  reason: collision with root package name */
    public int f617d;

    /* renamed from: e  reason: collision with root package name */
    public int f618e;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ParcelableVolumeInfo[] newArray(int i10) {
            return new ParcelableVolumeInfo[i10];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f614a = parcel.readInt();
        this.f616c = parcel.readInt();
        this.f617d = parcel.readInt();
        this.f618e = parcel.readInt();
        this.f615b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f614a);
        parcel.writeInt(this.f616c);
        parcel.writeInt(this.f617d);
        parcel.writeInt(this.f618e);
        parcel.writeInt(this.f615b);
    }
}
