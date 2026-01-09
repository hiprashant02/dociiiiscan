package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;
/* compiled from: VersionedParcelParcel.java */
/* loaded from: classes.dex */
class a extends VersionedParcel {

    /* renamed from: d  reason: collision with root package name */
    private final SparseIntArray f6781d;

    /* renamed from: e  reason: collision with root package name */
    private final Parcel f6782e;

    /* renamed from: f  reason: collision with root package name */
    private final int f6783f;

    /* renamed from: g  reason: collision with root package name */
    private final int f6784g;

    /* renamed from: h  reason: collision with root package name */
    private final String f6785h;

    /* renamed from: i  reason: collision with root package name */
    private int f6786i;

    /* renamed from: j  reason: collision with root package name */
    private int f6787j;

    /* renamed from: k  reason: collision with root package name */
    private int f6788k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new androidx.collection.a(), new androidx.collection.a(), new androidx.collection.a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void A(byte[] bArr) {
        if (bArr != null) {
            this.f6782e.writeInt(bArr.length);
            this.f6782e.writeByteArray(bArr);
            return;
        }
        this.f6782e.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f6782e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void E(int i10) {
        this.f6782e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void G(Parcelable parcelable) {
        this.f6782e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void I(String str) {
        this.f6782e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i10 = this.f6786i;
        if (i10 >= 0) {
            int i11 = this.f6781d.get(i10);
            int dataPosition = this.f6782e.dataPosition();
            this.f6782e.setDataPosition(i11);
            this.f6782e.writeInt(dataPosition - i11);
            this.f6782e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        Parcel parcel = this.f6782e;
        int dataPosition = parcel.dataPosition();
        int i10 = this.f6787j;
        if (i10 == this.f6783f) {
            i10 = this.f6784g;
        }
        int i11 = i10;
        return new a(parcel, dataPosition, i11, this.f6785h + "  ", this.f6778a, this.f6779b, this.f6780c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean g() {
        if (this.f6782e.readInt() != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] i() {
        int readInt = this.f6782e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f6782e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f6782e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean m(int i10) {
        while (this.f6787j < this.f6784g) {
            int i11 = this.f6788k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f6782e.setDataPosition(this.f6787j);
            int readInt = this.f6782e.readInt();
            this.f6788k = this.f6782e.readInt();
            this.f6787j += readInt;
        }
        if (this.f6788k == i10) {
            return true;
        }
        return false;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int o() {
        return this.f6782e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T q() {
        return (T) this.f6782e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        return this.f6782e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void w(int i10) {
        a();
        this.f6786i = i10;
        this.f6781d.put(i10, this.f6782e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void y(boolean z10) {
        this.f6782e.writeInt(z10 ? 1 : 0);
    }

    private a(Parcel parcel, int i10, int i11, String str, androidx.collection.a<String, Method> aVar, androidx.collection.a<String, Method> aVar2, androidx.collection.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f6781d = new SparseIntArray();
        this.f6786i = -1;
        this.f6788k = -1;
        this.f6782e = parcel;
        this.f6783f = i10;
        this.f6784g = i11;
        this.f6787j = i10;
        this.f6785h = str;
    }
}
