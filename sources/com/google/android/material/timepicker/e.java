package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TimeModel.java */
/* loaded from: classes3.dex */
public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final b f18077a;

    /* renamed from: b  reason: collision with root package name */
    private final b f18078b;

    /* renamed from: c  reason: collision with root package name */
    final int f18079c;

    /* renamed from: d  reason: collision with root package name */
    int f18080d;

    /* renamed from: e  reason: collision with root package name */
    int f18081e;

    /* renamed from: f  reason: collision with root package name */
    int f18082f;

    /* renamed from: g  reason: collision with root package name */
    int f18083g;

    /* compiled from: TimeModel.java */
    /* loaded from: classes3.dex */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e() {
        this(0);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return e(resources, charSequence, "%02d");
    }

    public static String e(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int f(int i10) {
        if (i10 >= 12) {
            return 1;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f18080d == eVar.f18080d && this.f18081e == eVar.f18081e && this.f18079c == eVar.f18079c && this.f18082f == eVar.f18082f) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18079c), Integer.valueOf(this.f18080d), Integer.valueOf(this.f18081e), Integer.valueOf(this.f18082f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f18080d);
        parcel.writeInt(this.f18081e);
        parcel.writeInt(this.f18082f);
        parcel.writeInt(this.f18079c);
    }

    public e(int i10) {
        this(0, 0, 10, i10);
    }

    public e(int i10, int i11, int i12, int i13) {
        this.f18080d = i10;
        this.f18081e = i11;
        this.f18082f = i12;
        this.f18079c = i13;
        this.f18083g = f(i10);
        this.f18077a = new b(59);
        this.f18078b = new b(i13 == 1 ? 23 : 12);
    }

    protected e(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
