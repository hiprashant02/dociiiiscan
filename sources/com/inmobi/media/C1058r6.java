package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
/* renamed from: com.inmobi.media.r6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1058r6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z10;
        String str7;
        String str8;
        kotlin.jvm.internal.r.g(parcel, "parcel");
        kotlin.jvm.internal.r.g(parcel, "parcel");
        long readLong = parcel.readLong();
        String readString = parcel.readString();
        if (readString == null) {
            str = "";
        } else {
            str = readString;
        }
        String readString2 = parcel.readString();
        if (readString2 == null) {
            str2 = "";
        } else {
            str2 = readString2;
        }
        String readString3 = parcel.readString();
        if (readString3 == null) {
            str3 = "";
        } else {
            str3 = readString3;
        }
        String readString4 = parcel.readString();
        if (readString4 == null) {
            str4 = "";
        } else {
            str4 = readString4;
        }
        String readString5 = parcel.readString();
        if (readString5 == null) {
            str5 = "";
        } else {
            str5 = readString5;
        }
        String readString6 = parcel.readString();
        if (readString6 == null) {
            str6 = "";
        } else {
            str6 = readString6;
        }
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        String readString7 = parcel.readString();
        if (readString7 == null) {
            str7 = "";
        } else {
            str7 = readString7;
        }
        C1100u6 c1100u6 = new C1100u6(readLong, str, str2, str3, str4, str5, str6, z11, str7);
        String readString8 = parcel.readString();
        if (readString8 == null) {
            str8 = "";
        } else {
            str8 = readString8;
        }
        C1086t6 c1086t6 = new C1086t6(c1100u6, str8, parcel.readInt(), parcel.readLong());
        c1086t6.f22939f = parcel.readInt();
        c1086t6.f22940g = parcel.readString();
        return c1086t6;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new C1086t6[i10];
    }
}
