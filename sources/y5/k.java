package y5;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.pdf_helper.IPDFFontFamily;
/* compiled from: PDFLinkModel.java */
/* loaded from: classes2.dex */
public class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public String f55118a;

    /* renamed from: b  reason: collision with root package name */
    public String f55119b;

    /* renamed from: c  reason: collision with root package name */
    public String f55120c;

    /* renamed from: d  reason: collision with root package name */
    public IPDFFontFamily f55121d;

    /* renamed from: e  reason: collision with root package name */
    public int f55122e;

    /* renamed from: f  reason: collision with root package name */
    public sj.a f55123f;

    /* renamed from: g  reason: collision with root package name */
    public int f55124g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f55125h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f55126i;

    /* compiled from: PDFLinkModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<k> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public k[] newArray(int i10) {
            return new k[i10];
        }
    }

    public k() {
        this.f55121d = IPDFFontFamily.TIMES_ROMAN;
        this.f55122e = 14;
        this.f55123f = sj.a.D;
        this.f55124g = 0;
        this.f55125h = true;
        this.f55126i = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f55118a);
        parcel.writeString(this.f55119b);
        parcel.writeString(this.f55120c);
        parcel.writeInt(this.f55122e);
        parcel.writeInt(this.f55124g);
        parcel.writeByte(this.f55125h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f55126i ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.f55123f);
        parcel.writeString(this.f55121d.name());
    }

    protected k(Parcel parcel) {
        this.f55121d = IPDFFontFamily.TIMES_ROMAN;
        this.f55122e = 14;
        this.f55123f = sj.a.D;
        this.f55124g = 0;
        this.f55125h = true;
        this.f55126i = false;
        this.f55118a = parcel.readString();
        this.f55119b = parcel.readString();
        this.f55120c = parcel.readString();
        this.f55122e = parcel.readInt();
        this.f55124g = parcel.readInt();
        this.f55125h = parcel.readByte() != 0;
        this.f55126i = parcel.readByte() != 0;
        this.f55123f = (sj.a) parcel.readSerializable();
        this.f55121d = IPDFFontFamily.valueOf(parcel.readString());
    }
}
