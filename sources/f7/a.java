package f7;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: ImageSizeEG.java */
/* loaded from: classes2.dex */
public final class a implements Parcelable {

    /* renamed from: a  reason: collision with root package name */
    public final int f42536a;

    /* renamed from: b  reason: collision with root package name */
    public final int f42537b;

    /* renamed from: c  reason: collision with root package name */
    public Bitmap.Config f42538c;

    /* renamed from: d  reason: collision with root package name */
    public static final a f42535d = new a(0, 0);
    public static final Parcelable.Creator<a> CREATOR = new C0533a();

    /* compiled from: ImageSizeEG.java */
    /* renamed from: f7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0533a implements Parcelable.Creator<a> {
        C0533a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, int i11) {
        this.f42536a = i10;
        this.f42537b = i11;
        this.f42538c = Bitmap.Config.ARGB_8888;
    }

    public boolean a() {
        int i10 = this.f42536a;
        a aVar = f42535d;
        if (i10 != aVar.f42536a && this.f42537b != aVar.f42537b) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f42536a == aVar.f42536a && this.f42537b == aVar.f42537b && this.f42538c == aVar.f42538c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11 = ((this.f42536a * 31) + this.f42537b) * 31;
        Bitmap.Config config = this.f42538c;
        if (config != null) {
            i10 = config.hashCode();
        } else {
            i10 = 0;
        }
        return i11 + i10;
    }

    public String toString() {
        return "ImageSize{width=" + this.f42536a + ", height=" + this.f42537b + ", config=" + this.f42538c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f42536a);
        parcel.writeInt(this.f42537b);
    }

    public a(int i10, int i11, Bitmap.Config config) {
        this.f42536a = i10;
        this.f42537b = i11;
        this.f42538c = config;
    }

    public a(int[] iArr) {
        this.f42536a = iArr[0];
        this.f42537b = iArr[1];
        this.f42538c = Bitmap.Config.ARGB_8888;
    }

    protected a(Parcel parcel) {
        this.f42536a = parcel.readInt();
        this.f42537b = parcel.readInt();
    }
}
