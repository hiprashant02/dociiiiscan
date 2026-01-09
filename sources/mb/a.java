package mb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.h;
/* compiled from: ExtendableSavedState.java */
/* loaded from: classes3.dex */
public class a extends a1.a {
    public static final Parcelable.Creator<a> CREATOR = new C0632a();

    /* renamed from: c  reason: collision with root package name */
    public final h<String, Bundle> f48838c;

    /* compiled from: ExtendableSavedState.java */
    /* renamed from: mb.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    class C0632a implements Parcelable.ClassLoaderCreator<a> {
        C0632a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b */
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* synthetic */ a(Parcel parcel, ClassLoader classLoader, C0632a c0632a) {
        this(parcel, classLoader);
    }

    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f48838c + "}";
    }

    @Override // a1.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        int size = this.f48838c.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i11 = 0; i11 < size; i11++) {
            strArr[i11] = this.f48838c.j(i11);
            bundleArr[i11] = this.f48838c.n(i11);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f48838c = new h<>();
    }

    private a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f48838c = new h<>(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            this.f48838c.put(strArr[i10], bundleArr[i10]);
        }
    }
}
