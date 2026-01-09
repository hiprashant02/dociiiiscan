package com.cv.lufick.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.cv.lufick.common.misc.SType;
import java.io.Serializable;
/* compiled from: CloudStorage.java */
/* loaded from: classes2.dex */
public class i implements Parcelable, Serializable {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public SType f13873a;

    /* renamed from: b  reason: collision with root package name */
    public String f13874b;

    /* renamed from: c  reason: collision with root package name */
    public String f13875c;

    /* renamed from: d  reason: collision with root package name */
    public String f13876d;

    /* renamed from: e  reason: collision with root package name */
    private String f13877e;

    /* renamed from: f  reason: collision with root package name */
    private String f13878f;

    /* renamed from: g  reason: collision with root package name */
    public String f13879g;

    /* renamed from: h  reason: collision with root package name */
    public String f13880h;

    /* compiled from: CloudStorage.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<i> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public i[] newArray(int i10) {
            return new i[i10];
        }
    }

    public i(SType sType, String str, String str2) {
        this.f13873a = sType;
        this.f13875c = str;
        this.f13874b = str2;
    }

    public void A(String str) {
        this.f13875c = str;
    }

    public void B(String str) {
        this.f13880h = str;
    }

    public String a() {
        return this.f13876d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f13873a.name() + this.f13874b + this.f13876d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f13873a != iVar.f13873a) {
            return false;
        }
        String str = this.f13874b;
        String str2 = iVar.f13874b;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public String f() {
        return this.f13879g;
    }

    public String g() {
        return this.f13878f;
    }

    public String getName() {
        return this.f13877e;
    }

    public String h() {
        return this.f13875c;
    }

    public int hashCode() {
        int i10;
        int hashCode = this.f13873a.hashCode() * 31;
        String str = this.f13874b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public String i() {
        if (!TextUtils.isEmpty(this.f13880h)) {
            return this.f13880h;
        }
        return this.f13873a.getDisplayName();
    }

    public SType j() {
        return this.f13873a;
    }

    public String l() {
        return this.f13874b;
    }

    public String m() {
        return this.f13880h;
    }

    public void n(String str) {
        this.f13876d = str;
    }

    public void o(String str) {
        this.f13879g = str;
    }

    public void p(String str) {
        this.f13877e = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        SType sType = this.f13873a;
        if (sType == null) {
            ordinal = -1;
        } else {
            ordinal = sType.ordinal();
        }
        parcel.writeInt(ordinal);
        parcel.writeString(this.f13874b);
        parcel.writeString(this.f13875c);
        parcel.writeString(this.f13876d);
        parcel.writeString(this.f13877e);
        parcel.writeString(this.f13878f);
    }

    public void z(String str) {
        this.f13878f = str;
    }

    protected i(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f13873a = readInt == -1 ? null : SType.values()[readInt];
        this.f13874b = parcel.readString();
        this.f13875c = parcel.readString();
        this.f13876d = parcel.readString();
        this.f13877e = parcel.readString();
        this.f13878f = parcel.readString();
    }
}
