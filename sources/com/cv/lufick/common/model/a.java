package com.cv.lufick.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.helper.PDFOperation;
import java.io.File;
import java.util.ArrayList;
/* compiled from: AdvancePdfToolModel.java */
/* loaded from: classes2.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0284a();

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<Long> f13771a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<File> f13772b;

    /* renamed from: c  reason: collision with root package name */
    public PDFOperation f13773c;

    /* compiled from: AdvancePdfToolModel.java */
    /* renamed from: com.cv.lufick.common.model.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0284a implements Parcelable.Creator<a> {
        C0284a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a() {
    }

    public void a(ArrayList<Long> arrayList) {
        if (this.f13771a == null) {
            this.f13771a = new ArrayList<>();
        }
        this.f13771a.addAll(arrayList);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<Long> e() {
        return this.f13771a;
    }

    public void f(ArrayList<File> arrayList) {
        this.f13772b = arrayList;
    }

    public void g(PDFOperation pDFOperation) {
        this.f13773c = pDFOperation;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        String str;
        parcel.writeList(this.f13771a);
        parcel.writeList(this.f13772b);
        PDFOperation pDFOperation = this.f13773c;
        if (pDFOperation != null) {
            str = pDFOperation.name();
        } else {
            str = null;
        }
        parcel.writeString(str);
    }

    protected a(Parcel parcel) {
        ArrayList<Long> arrayList = new ArrayList<>();
        this.f13771a = arrayList;
        parcel.readList(arrayList, Long.class.getClassLoader());
        ArrayList<File> arrayList2 = new ArrayList<>();
        this.f13772b = arrayList2;
        parcel.readList(arrayList2, File.class.getClassLoader());
        String readString = parcel.readString();
        this.f13773c = readString != null ? PDFOperation.valueOf(readString) : null;
    }
}
