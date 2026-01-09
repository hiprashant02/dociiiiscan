package y5;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.barteksc.pdfviewer.PDFView;
/* compiled from: PageDisplayInfoModel.java */
/* loaded from: classes2.dex */
public class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f55153a;

    /* renamed from: b  reason: collision with root package name */
    private float f55154b;

    /* renamed from: c  reason: collision with root package name */
    private float f55155c;

    /* renamed from: d  reason: collision with root package name */
    private float f55156d;

    /* compiled from: PageDisplayInfoModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<s> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public s createFromParcel(Parcel parcel) {
            return new s(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public s[] newArray(int i10) {
            return new s[i10];
        }
    }

    public s(PDFView pDFView) {
        this.f55153a = 1;
        this.f55154b = 0.0f;
        this.f55155c = 0.0f;
        this.f55156d = 1.0f;
        if (pDFView != null) {
            this.f55153a = pDFView.getCurrentPage();
            this.f55154b = pDFView.getCurrentXOffset();
            this.f55155c = pDFView.getCurrentYOffset();
            this.f55156d = pDFView.getZoom();
        }
    }

    public int a() {
        return this.f55153a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float e() {
        return this.f55156d;
    }

    public float f() {
        return this.f55154b;
    }

    public float g() {
        return this.f55155c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f55153a);
        parcel.writeFloat(this.f55154b);
        parcel.writeFloat(this.f55155c);
        parcel.writeFloat(this.f55156d);
    }

    protected s(Parcel parcel) {
        this.f55153a = 1;
        this.f55154b = 0.0f;
        this.f55155c = 0.0f;
        this.f55156d = 1.0f;
        this.f55153a = parcel.readInt();
        this.f55154b = parcel.readFloat();
        this.f55155c = parcel.readFloat();
        this.f55156d = parcel.readFloat();
    }
}
