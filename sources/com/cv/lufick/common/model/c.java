package com.cv.lufick.common.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.TrashQueryEnum;
import java.util.List;
import org.json.JSONObject;
/* compiled from: BatchEditorData.java */
/* loaded from: classes2.dex */
public class c extends d implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* renamed from: d  reason: collision with root package name */
    public List<Uri> f13792d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13793e;

    /* renamed from: f  reason: collision with root package name */
    public long f13794f;

    /* renamed from: g  reason: collision with root package name */
    public long f13795g;

    /* renamed from: h  reason: collision with root package name */
    public long f13796h;

    /* renamed from: i  reason: collision with root package name */
    public int f13797i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f13798j;

    /* renamed from: k  reason: collision with root package name */
    public String f13799k;

    /* renamed from: l  reason: collision with root package name */
    public int f13800l;

    /* renamed from: m  reason: collision with root package name */
    public String f13801m;

    /* renamed from: n  reason: collision with root package name */
    public int f13802n;

    /* renamed from: o  reason: collision with root package name */
    public int f13803o;

    /* renamed from: p  reason: collision with root package name */
    public String f13804p;

    /* compiled from: BatchEditorData.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c() {
        this.f13793e = false;
        this.f13797i = 0;
        this.f13798j = false;
        this.f13800l = 0;
        this.f13802n = 0;
        this.f13803o = 0;
        this.f13804p = null;
    }

    public e a() {
        if (this.f13814c == null && this.f13796h > 0) {
            this.f13814c = CVDatabaseHandler.c2().F1(this.f13796h);
        }
        return this.f13814c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public q e() {
        if (this.f13812a == null && this.f13794f > 0) {
            this.f13812a = CVDatabaseHandler.c2().S1(this.f13794f);
        }
        return this.f13812a;
    }

    public p f() {
        if (this.f13813b == null) {
            this.f13813b = CVDatabaseHandler.c2().P1(this.f13795g, false, TrashQueryEnum.ALL_SKIP_TRASH_FILTER);
        }
        return this.f13813b;
    }

    public JSONObject g() {
        String D;
        String S;
        Uri uri;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isCamera", this.f13793e);
            if (e() == null) {
                D = "null";
            } else {
                D = e().D();
            }
            jSONObject.put("folderBean", D);
            if (f() == null) {
                S = "null";
            } else {
                S = f().S();
            }
            jSONObject.put("imageDataModel", S);
            jSONObject.put("currentPosition", this.f13797i);
            jSONObject.put("singleFragMode", this.f13798j);
            String str = this.f13799k;
            if (str == null) {
                str = "null";
            }
            jSONObject.put("objCreatorName", str);
            if (this.f13792d != null) {
                for (int i10 = 0; i10 < this.f13792d.size(); i10++) {
                    String str2 = "uri_" + String.valueOf(i10);
                    if (this.f13792d.get(i10) == null) {
                        uri = "null";
                    } else {
                        uri = this.f13792d.get(i10);
                    }
                    jSONObject.put(str2, uri);
                }
            } else {
                jSONObject.put("uri", "null");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("BatchEditorData", jSONObject);
            return jSONObject2;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public void h(e eVar) {
        if (eVar != null) {
            this.f13796h = eVar.i();
            this.f13814c = eVar;
        }
    }

    public void i(q qVar) {
        if (qVar != null) {
            this.f13794f = qVar.A();
            this.f13812a = qVar;
        }
    }

    public void j(p pVar) {
        if (pVar != null) {
            this.f13795g = pVar.B();
            this.f13813b = pVar;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.f13792d);
        parcel.writeByte(this.f13793e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f13794f);
        parcel.writeLong(this.f13795g);
        parcel.writeLong(this.f13796h);
        parcel.writeInt(this.f13797i);
        parcel.writeByte(this.f13798j ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f13799k);
        parcel.writeInt(this.f13800l);
        parcel.writeString(this.f13801m);
        parcel.writeInt(this.f13802n);
        parcel.writeInt(this.f13803o);
        parcel.writeString(this.f13804p);
    }

    protected c(Parcel parcel) {
        this.f13793e = false;
        this.f13797i = 0;
        this.f13798j = false;
        this.f13800l = 0;
        this.f13802n = 0;
        this.f13803o = 0;
        this.f13804p = null;
        this.f13792d = parcel.createTypedArrayList(Uri.CREATOR);
        this.f13793e = parcel.readByte() != 0;
        this.f13794f = parcel.readLong();
        this.f13795g = parcel.readLong();
        this.f13796h = parcel.readLong();
        this.f13797i = parcel.readInt();
        this.f13798j = parcel.readByte() != 0;
        this.f13799k = parcel.readString();
        this.f13800l = parcel.readInt();
        this.f13801m = parcel.readString();
        this.f13802n = parcel.readInt();
        this.f13803o = parcel.readInt();
        this.f13804p = parcel.readString();
    }
}
