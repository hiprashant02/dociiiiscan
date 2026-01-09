package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
/* loaded from: classes4.dex */
public final class Y implements Parcelable {
    public static final Parcelable.Creator<Y> CREATOR = new X();

    /* renamed from: a  reason: collision with root package name */
    public final long f22081a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22082b;

    /* renamed from: c  reason: collision with root package name */
    public Map f22083c;

    /* renamed from: d  reason: collision with root package name */
    public String f22084d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22085e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22086f;

    /* renamed from: g  reason: collision with root package name */
    public String f22087g;

    /* renamed from: h  reason: collision with root package name */
    public String f22088h;

    /* renamed from: i  reason: collision with root package name */
    public String f22089i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f22090j;

    /* renamed from: k  reason: collision with root package name */
    public String f22091k;

    public Y(long j10, String str, String str2, String str3, kotlin.jvm.internal.j jVar) {
        this.f22088h = "";
        this.f22089i = "activity";
        this.f22081a = j10;
        this.f22082b = str;
        this.f22085e = str2;
        this.f22082b = str == null ? "" : str;
        this.f22086f = str3;
    }

    public static /* synthetic */ void c() {
    }

    public final String d() {
        String str = this.f22087g;
        kotlin.jvm.internal.r.d(str);
        return str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f22091k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y10 = (Y) obj;
        if (this.f22081a == y10.f22081a && kotlin.jvm.internal.r.b(this.f22089i, y10.f22089i) && kotlin.jvm.internal.r.b(this.f22082b, y10.f22082b) && kotlin.jvm.internal.r.b(this.f22085e, y10.f22085e)) {
            return true;
        }
        return false;
    }

    public final Map<String, String> f() {
        return this.f22083c;
    }

    public final long g() {
        return this.f22081a;
    }

    public final String h() {
        return "im";
    }

    public int hashCode() {
        int i10;
        long j10 = this.f22081a;
        int i11 = ((int) (j10 ^ (j10 >>> 32))) * 31;
        String str = this.f22085e;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return this.f22089i.hashCode() + ((i11 + i10) * 30);
    }

    public final String i() {
        return this.f22084d;
    }

    public final String j() {
        return this.f22089i;
    }

    public final long l() {
        return this.f22081a;
    }

    public final String m() {
        return this.f22086f;
    }

    public final String o() {
        return this.f22082b;
    }

    public final boolean p() {
        return this.f22090j;
    }

    public String toString() {
        return String.valueOf(this.f22081a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.r.g(dest, "dest");
        dest.writeLong(this.f22081a);
        dest.writeString(this.f22089i);
        dest.writeString(this.f22085e);
    }

    public final String b() {
        return this.f22085e;
    }

    public final void a(Map<String, String> map) {
        this.f22083c = map;
    }

    public final void b(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f22089i = str;
    }

    public final String a() {
        return this.f22088h;
    }

    public final void a(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f22088h = str;
    }

    public Y(Parcel parcel, kotlin.jvm.internal.j jVar) {
        this.f22088h = "";
        String str = "activity";
        this.f22089i = "activity";
        this.f22081a = parcel.readLong();
        String readString = parcel.readString();
        if (readString != null && !kotlin.jvm.internal.r.b(readString, "activity") && kotlin.jvm.internal.r.b(readString, "others")) {
            str = "others";
        }
        this.f22089i = str;
        this.f22085e = parcel.readString();
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void n() {
    }
}
