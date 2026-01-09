package com.cv.lufick.common.model;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: StatesHolder.java */
/* loaded from: classes2.dex */
public class e0 implements Parcelable {
    public static final Parcelable.Creator<e0> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public p f13845a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13846b = false;

    /* compiled from: StatesHolder.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<e0> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public e0 createFromParcel(Parcel parcel) {
            return new e0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public e0[] newArray(int i10) {
            return new e0[i10];
        }
    }

    public e0(p pVar) {
        this.f13845a = pVar;
    }

    public p a() {
        return this.f13845a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        p pVar = this.f13845a;
        p pVar2 = ((e0) obj).f13845a;
        if (pVar != null) {
            return pVar.equals(pVar2);
        }
        if (pVar2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        p pVar = this.f13845a;
        if (pVar != null) {
            return pVar.hashCode();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f13845a, i10);
    }

    protected e0(Parcel parcel) {
        this.f13845a = (p) parcel.readParcelable(p.class.getClassLoader());
    }
}
