package v5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.lowagie.text.PageSize;
import com.lowagie.text.e0;
/* compiled from: PdfEditingOptions.java */
/* loaded from: classes2.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    e0 f53880a;

    /* renamed from: b  reason: collision with root package name */
    String f53881b;

    /* renamed from: c  reason: collision with root package name */
    boolean f53882c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f53883d;

    /* compiled from: PdfEditingOptions.java */
    /* loaded from: classes2.dex */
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

    public b() {
        this.f53881b = "Auto size";
        this.f53882c = true;
    }

    public e0 a() {
        return this.f53880a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f53881b;
    }

    public boolean f() {
        return this.f53882c;
    }

    public void g() {
        this.f53880a = null;
        this.f53881b = "Auto size";
        this.f53882c = true;
        this.f53883d = false;
    }

    public void h(e0 e0Var) {
        this.f53880a = e0Var;
    }

    public void i(String str) {
        this.f53881b = str;
    }

    public void j(boolean z10) {
        this.f53882c = z10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f53881b);
        parcel.writeByte(this.f53882c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f53883d ? (byte) 1 : (byte) 0);
    }

    protected b(Parcel parcel) {
        this.f53881b = "Auto size";
        this.f53882c = true;
        this.f53881b = parcel.readString();
        this.f53882c = parcel.readByte() != 0;
        this.f53883d = parcel.readByte() != 0;
        this.f53880a = TextUtils.equals(this.f53881b, "Auto size") ? null : PageSize.getRectangle(this.f53881b);
    }
}
