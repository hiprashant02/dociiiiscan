package com.cv.lufick.common.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.PDFOperation;
import java.util.ArrayList;
/* compiled from: PDFJpegOpenModel.java */
/* loaded from: classes2.dex */
public class y implements Parcelable {
    public static final Parcelable.Creator<y> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public Context f14018a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<Long> f14019b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<Long> f14020c;

    /* renamed from: d  reason: collision with root package name */
    public PDFOperation f14021d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f14022e;

    /* renamed from: f  reason: collision with root package name */
    public FileTypeEnum f14023f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f14024g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f14025h;

    /* compiled from: PDFJpegOpenModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<y> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public y createFromParcel(Parcel parcel) {
            return new y(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public y[] newArray(int i10) {
            return new y[i10];
        }
    }

    public y(Context context) {
        this.f14018a = context;
        this.f14019b = new ArrayList<>();
        this.f14020c = new ArrayList<>();
    }

    public boolean a() {
        int i10;
        if (this.f14018a == null) {
            return true;
        }
        ArrayList<Long> arrayList = this.f14020c;
        if (arrayList != null) {
            i10 = arrayList.size() + 0;
        } else {
            i10 = 0;
        }
        ArrayList<Long> arrayList2 = this.f14019b;
        if (arrayList2 != null) {
            i10 += arrayList2.size();
        }
        if (i10 == 0) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e() {
        if (this.f14019b != null) {
            this.f14019b = new ArrayList<>(this.f14019b);
        }
        if (this.f14020c != null) {
            this.f14020c = new ArrayList<>(this.f14020c);
        }
    }

    public y f(boolean z10) {
        this.f14025h = z10;
        return this;
    }

    public y g(boolean z10) {
        this.f14024g = z10;
        return this;
    }

    public y h(p pVar) {
        this.f14019b = com.cv.lufick.common.helper.e0.A(com.cv.lufick.common.helper.e0.y(pVar));
        return this;
    }

    public y i(ArrayList<p> arrayList) {
        this.f14019b = com.cv.lufick.common.helper.e0.A(arrayList);
        return this;
    }

    public y j(ArrayList<q> arrayList) {
        this.f14020c = com.cv.lufick.common.helper.e0.E(arrayList);
        return this;
    }

    public y l(PDFOperation pDFOperation) {
        this.f14021d = pDFOperation;
        return this;
    }

    public y m(FileTypeEnum fileTypeEnum) {
        this.f14023f = fileTypeEnum;
        return this;
    }

    public y n(boolean z10) {
        this.f14022e = z10;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11;
        parcel.writeList(this.f14019b);
        parcel.writeList(this.f14020c);
        parcel.writeByte(this.f14022e ? (byte) 1 : (byte) 0);
        PDFOperation pDFOperation = this.f14021d;
        int i12 = -1;
        if (pDFOperation != null) {
            i11 = pDFOperation.ordinal();
        } else {
            i11 = -1;
        }
        parcel.writeInt(i11);
        FileTypeEnum fileTypeEnum = this.f14023f;
        if (fileTypeEnum != null) {
            i12 = fileTypeEnum.ordinal();
        }
        parcel.writeInt(i12);
        parcel.writeByte(this.f14024g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f14025h ? (byte) 1 : (byte) 0);
    }

    protected y(Parcel parcel) {
        ArrayList<Long> arrayList = new ArrayList<>();
        this.f14019b = arrayList;
        parcel.readList(arrayList, Long.class.getClassLoader());
        ArrayList<Long> arrayList2 = new ArrayList<>();
        this.f14020c = arrayList2;
        parcel.readList(arrayList2, Long.class.getClassLoader());
        this.f14022e = parcel.readByte() != 0;
        int readInt = parcel.readInt();
        this.f14021d = readInt >= 0 ? PDFOperation.values()[readInt] : null;
        int readInt2 = parcel.readInt();
        this.f14023f = readInt2 >= 0 ? FileTypeEnum.values()[readInt2] : null;
        this.f14024g = parcel.readByte() != 0;
        this.f14025h = parcel.readByte() != 0;
    }
}
