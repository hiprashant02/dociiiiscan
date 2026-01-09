package com.cv.lufick.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.TrashQueryEnum;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import java.util.ArrayList;
/* compiled from: EditorSourceDataModel.java */
/* loaded from: classes2.dex */
public class o extends n implements Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* renamed from: b  reason: collision with root package name */
    private long[] f13910b;

    /* renamed from: c  reason: collision with root package name */
    private String f13911c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f13912d;

    /* renamed from: e  reason: collision with root package name */
    public EDITING_MODE f13913e;

    /* renamed from: f  reason: collision with root package name */
    public Single_Document f13914f;

    /* renamed from: g  reason: collision with root package name */
    public int f13915g;

    /* renamed from: h  reason: collision with root package name */
    public int f13916h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f13917i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f13918j;

    /* renamed from: k  reason: collision with root package name */
    public String f13919k;

    /* renamed from: l  reason: collision with root package name */
    public ColorOptionEnum f13920l;

    /* renamed from: m  reason: collision with root package name */
    public CameraCropOptionItems f13921m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f13922n;

    /* compiled from: EditorSourceDataModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<o> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public o[] newArray(int i10) {
            return new o[i10];
        }
    }

    protected o(Parcel parcel) {
        this.f13912d = false;
        this.f13913e = EDITING_MODE.DEFAULT_PHOTO_EDITING;
        this.f13914f = Single_Document.NONE;
        this.f13918j = false;
        this.f13920l = null;
        this.f13921m = null;
        this.f13922n = false;
        this.f13910b = parcel.createLongArray();
        this.f13911c = parcel.readString();
        this.f13912d = parcel.readByte() != 0;
        this.f13915g = parcel.readInt();
        this.f13916h = parcel.readInt();
        this.f13917i = parcel.readByte() != 0;
        this.f13918j = parcel.readByte() != 0;
        this.f13919k = parcel.readString();
        this.f13922n = parcel.readByte() != 0;
        this.f13913e = parcel.readInt() != 0 ? EDITING_MODE.valueOf(parcel.readString()) : null;
        this.f13914f = parcel.readInt() != 0 ? Single_Document.valueOf(parcel.readString()) : null;
        this.f13920l = parcel.readInt() != 0 ? ColorOptionEnum.valueOf(parcel.readString()) : null;
        this.f13921m = parcel.readInt() != 0 ? CameraCropOptionItems.valueOf(parcel.readString()) : null;
    }

    public ArrayList<p> a() {
        if (this.f13909a == null) {
            this.f13909a = new ArrayList<>();
            for (long j10 : this.f13910b) {
                p P1 = CVDatabaseHandler.c2().P1(j10, false, TrashQueryEnum.ALL_SKIP_TRASH_FILTER);
                if (P1 != null) {
                    this.f13909a.add(P1);
                }
            }
        }
        return this.f13909a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        return this.f13922n;
    }

    public void f(long[] jArr) {
        this.f13910b = jArr;
    }

    public void g(int i10) {
        this.f13916h = i10;
    }

    public int getHeight() {
        return this.f13916h;
    }

    public int getWidth() {
        return this.f13915g;
    }

    public void h(String str) {
        this.f13911c = str;
    }

    public void i(boolean z10) {
        this.f13922n = z10;
    }

    public void j(int i10) {
        this.f13915g = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11;
        int i12;
        int i13;
        parcel.writeLongArray(this.f13910b);
        parcel.writeString(this.f13911c);
        parcel.writeByte(this.f13912d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f13915g);
        parcel.writeInt(this.f13916h);
        parcel.writeByte(this.f13917i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13918j ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f13919k);
        parcel.writeByte(this.f13922n ? (byte) 1 : (byte) 0);
        int i14 = 1;
        if (this.f13913e != null) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        parcel.writeInt(i11);
        EDITING_MODE editing_mode = this.f13913e;
        if (editing_mode != null) {
            parcel.writeString(editing_mode.name());
        }
        if (this.f13914f != null) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        parcel.writeInt(i12);
        Single_Document single_Document = this.f13914f;
        if (single_Document != null) {
            parcel.writeString(single_Document.name());
        }
        if (this.f13920l != null) {
            i13 = 1;
        } else {
            i13 = 0;
        }
        parcel.writeInt(i13);
        ColorOptionEnum colorOptionEnum = this.f13920l;
        if (colorOptionEnum != null) {
            parcel.writeString(colorOptionEnum.name());
        }
        if (this.f13921m == null) {
            i14 = 0;
        }
        parcel.writeInt(i14);
        CameraCropOptionItems cameraCropOptionItems = this.f13921m;
        if (cameraCropOptionItems != null) {
            parcel.writeString(cameraCropOptionItems.name());
        }
    }

    public o() {
        this.f13912d = false;
        this.f13913e = EDITING_MODE.DEFAULT_PHOTO_EDITING;
        this.f13914f = Single_Document.NONE;
        this.f13918j = false;
        this.f13920l = null;
        this.f13921m = null;
        this.f13922n = false;
    }
}
