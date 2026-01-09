package com.cv.lufick.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.ironsource.b9;
import h6.d;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
/* compiled from: FileDataModel.java */
/* loaded from: classes2.dex */
public class p extends com.mikepenz.fastadapter.items.a<p, RecyclerView.e0> implements bh.a<p, sg.l>, Parcelable, com.cv.lufick.common.misc.a {
    public static final Parcelable.Creator<p> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private long f13923a;

    /* renamed from: b  reason: collision with root package name */
    protected String f13924b;

    /* renamed from: c  reason: collision with root package name */
    private String f13925c;

    /* renamed from: d  reason: collision with root package name */
    private int f13926d;

    /* renamed from: e  reason: collision with root package name */
    private int f13927e;

    /* renamed from: f  reason: collision with root package name */
    private long f13928f;

    /* renamed from: g  reason: collision with root package name */
    private int f13929g;

    /* renamed from: h  reason: collision with root package name */
    private int f13930h;

    /* renamed from: i  reason: collision with root package name */
    public ViewSourceMode f13931i;

    /* renamed from: j  reason: collision with root package name */
    private long f13932j;

    /* renamed from: k  reason: collision with root package name */
    public String f13933k;

    /* renamed from: l  reason: collision with root package name */
    private int f13934l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f13935m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f13936n;

    /* renamed from: o  reason: collision with root package name */
    protected int f13937o;

    /* renamed from: p  reason: collision with root package name */
    private String f13938p;

    /* renamed from: q  reason: collision with root package name */
    private int f13939q;

    /* renamed from: r  reason: collision with root package name */
    private int f13940r;

    /* renamed from: s  reason: collision with root package name */
    private String f13941s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f13942t;

    /* renamed from: u  reason: collision with root package name */
    public int f13943u;

    /* renamed from: v  reason: collision with root package name */
    public String f13944v;

    /* renamed from: w  reason: collision with root package name */
    public String f13945w;

    /* renamed from: x  reason: collision with root package name */
    public float f13946x;

    /* renamed from: y  reason: collision with root package name */
    public String f13947y;

    /* compiled from: FileDataModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<p> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public p createFromParcel(Parcel parcel) {
            return new p(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public p[] newArray(int i10) {
            return new p[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public p(Parcel parcel) {
        this.f13935m = false;
        this.f13936n = false;
        this.f13946x = 0.0f;
        this.f13947y = CaptureTypeMenuEnum.DOCUMENT.name();
        this.f13923a = parcel.readLong();
        this.f13924b = parcel.readString();
        this.f13925c = parcel.readString();
        this.f13926d = parcel.readInt();
        this.f13927e = parcel.readInt();
        this.f13928f = parcel.readLong();
        this.f13929g = parcel.readInt();
        this.f13930h = parcel.readInt();
        this.f13932j = parcel.readLong();
        this.f13933k = parcel.readString();
        this.f13934l = parcel.readInt();
        this.f13935m = parcel.readByte() != 0;
        this.f13936n = parcel.readByte() != 0;
        this.f13937o = parcel.readInt();
        this.f13938p = parcel.readString();
        this.f13939q = parcel.readInt();
        this.f13940r = parcel.readInt();
        this.f13941s = parcel.readString();
        this.f13942t = parcel.readByte() != 0;
        this.f13943u = parcel.readInt();
        this.f13944v = parcel.readString();
        this.f13945w = parcel.readString();
        this.f13946x = parcel.readFloat();
        this.f13947y = parcel.readString();
    }

    public static File P(String str) {
        File file = new File(str, ".ScannedImages");
        if (!file.exists() && !file.mkdirs()) {
            throw new RuntimeException("Unable to create ScannedImages Directory" + file.getPath());
        }
        return file;
    }

    public static File f(String str) {
        File file = new File(str, ".Backup");
        if (!file.exists() && !file.mkdirs()) {
            throw new RuntimeException("Unable to create Backup Directory " + file.getPath());
        }
        return file;
    }

    private String i(String str) {
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (TextUtils.equals(str, "ColorOptionEnum.COLOR_FILTER_1")) {
            return ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER.name();
        }
        if (TextUtils.equals(str, "ColorOptionEnum.COLOR_FILTER_2")) {
            return ColorOptionEnum.NATIVE_COLOR_FILTER.name();
        }
        if (TextUtils.equals(str, "ColorOptionEnum.COLOR_FILTER_3")) {
            return ColorOptionEnum.BW.name();
        }
        if (TextUtils.equals(str, "ColorOptionEnum.BW_FILTER_1")) {
            return ColorOptionEnum.NEW_BLACK_AND_WHITE.name();
        }
        if (TextUtils.equals(str, "ColorOptionEnum.BW_FILTER_2")) {
            return ColorOptionEnum.BW_OPEN_CV_FILTER.name();
        }
        return str;
    }

    public static long[] o(ArrayList<p> arrayList) {
        long[] jArr = new long[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            jArr[i10] = arrayList.get(i10).B();
        }
        return jArr;
    }

    public boolean A() {
        return this.f13936n;
    }

    public long B() {
        return this.f13923a;
    }

    public int C() {
        return this.f13934l;
    }

    public int D() {
        return this.f13937o;
    }

    public String E() {
        try {
            if (!TextUtils.isEmpty(this.f13947y) && !TextUtils.equals(this.f13947y, "null")) {
                CaptureTypeMenuEnum.valueOf(this.f13947y);
                return this.f13947y;
            }
            return CaptureTypeMenuEnum.DOCUMENT.name();
        } catch (Exception e10) {
            o6.a.h(e10);
            return CaptureTypeMenuEnum.DOCUMENT.name();
        }
    }

    public int F() {
        return this.f13926d;
    }

    public int G() {
        return this.f13940r;
    }

    public int H() {
        return this.f13939q;
    }

    public JSONObject I() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", this.f13923a);
            String str = this.f13924b;
            String str2 = "null";
            if (str == null) {
                str = "null";
            }
            jSONObject.put(b9.h.D0, str);
            String str3 = this.f13925c;
            if (str3 == null) {
                str3 = "null";
            }
            jSONObject.put("date", str3);
            jSONObject.put("isDeleted", this.f13926d);
            jSONObject.put("imageSize", this.f13927e);
            jSONObject.put("folderId", this.f13928f);
            jSONObject.put("cloudSync", this.f13930h);
            jSONObject.put("cloudSyncDate", this.f13932j);
            jSONObject.put("imageIsNotClicked", this.f13937o);
            jSONObject.put("isTrashed", this.f13940r);
            String str4 = this.f13941s;
            if (str4 != null) {
                str2 = str4;
            }
            jSONObject.put("trashDate", str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("FileDataModelInfo", jSONObject);
            return jSONObject2;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public String J() {
        return this.f13938p;
    }

    public String K() {
        if (this.f13924b == null) {
            this.f13924b = "";
        }
        return this.f13924b;
    }

    public String L(Integer num) {
        if (!TextUtils.isEmpty(this.f13924b)) {
            return this.f13924b;
        }
        String str = "";
        if (num != null) {
            str = " - Page " + num;
        }
        q S1 = CVDatabaseHandler.c2().S1(this.f13928f);
        if (S1 != null && !TextUtils.isEmpty(S1.D())) {
            return S1.D() + str;
        }
        return "Page 1";
    }

    public File M() {
        return com.cv.lufick.common.helper.e0.o(this.f13928f, this.f13923a);
    }

    public File N() {
        if (M().exists()) {
            return M();
        }
        if (O().exists()) {
            return O();
        }
        return M();
    }

    public File O() {
        return com.cv.lufick.common.helper.e0.F(this.f13928f, this.f13923a);
    }

    public File Q() {
        String i10 = x3.i(com.cv.lufick.common.helper.c.d());
        return R(P(i10), f(i10));
    }

    public File R(File file, File file2) {
        File G = com.cv.lufick.common.helper.e0.G(file, this.f13928f, this.f13923a);
        if (G.exists()) {
            return G;
        }
        File p10 = com.cv.lufick.common.helper.e0.p(file2, this.f13928f, this.f13923a);
        if (p10.exists()) {
            return p10;
        }
        return G;
    }

    public String S() {
        return "" + M() + "|" + O();
    }

    public String U() {
        return this.f13924b;
    }

    public String W() {
        return this.f13941s;
    }

    public boolean X() {
        if (this.f13930h == 1) {
            return true;
        }
        return false;
    }

    public void Y(int i10) {
        this.f13930h = i10;
    }

    public void Z(long j10) {
        this.f13932j = j10;
    }

    public void b0(String str) {
        this.f13925c = str;
    }

    public void d0(String str) {
        this.f13944v = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e0(float f10) {
        this.f13946x = f10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj) && this.f13923a == ((p) obj).f13923a) {
            return true;
        }
        return false;
    }

    public void f0(String str) {
        this.f13945w = str;
    }

    public int g() {
        return this.f13930h;
    }

    public void g0(long j10) {
        this.f13928f = j10;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.file_list_normal;
    }

    @Override // sg.l
    public int getType() {
        return R.id.file_list_normal_id;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public RecyclerView.e0 getViewHolder(View view) {
        return new d.b(view);
    }

    public long h() {
        return this.f13932j;
    }

    public void h0(boolean z10) {
        this.f13936n = z10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        long j10 = this.f13923a;
        return (super.hashCode() * 31) + ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // bh.a
    public boolean isDraggable() {
        return true;
    }

    public String j() {
        return this.f13925c;
    }

    public void j0(long j10) {
        this.f13923a = j10;
    }

    public void k0(int i10) {
        this.f13934l = i10;
    }

    public String l() {
        return this.f13944v;
    }

    public void l0(int i10) {
        this.f13937o = i10;
    }

    public float m() {
        return this.f13946x;
    }

    public void m0(String str) {
        this.f13947y = str;
    }

    public String n(String str) {
        if (!TextUtils.isEmpty(this.f13924b)) {
            return this.f13924b;
        }
        return str;
    }

    public void n0(int i10) {
        this.f13926d = i10;
    }

    public String p() {
        return i(this.f13945w);
    }

    public void p0(int i10) {
        this.f13940r = i10;
    }

    public void r0(int i10) {
        this.f13929g = i10;
    }

    public void t0(String str) {
        this.f13938p = str;
    }

    public void v0(String str) {
        this.f13924b = str;
    }

    public void w0(String str) {
        this.f13941s = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f13923a);
        parcel.writeString(this.f13924b);
        parcel.writeString(this.f13925c);
        parcel.writeInt(this.f13926d);
        parcel.writeInt(this.f13927e);
        parcel.writeLong(this.f13928f);
        parcel.writeInt(this.f13929g);
        parcel.writeInt(this.f13930h);
        parcel.writeLong(this.f13932j);
        parcel.writeString(this.f13933k);
        parcel.writeInt(this.f13934l);
        parcel.writeByte(this.f13935m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13936n ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f13937o);
        parcel.writeString(this.f13938p);
        parcel.writeInt(this.f13939q);
        parcel.writeInt(this.f13940r);
        parcel.writeString(this.f13941s);
        parcel.writeByte(this.f13942t ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f13943u);
        parcel.writeString(this.f13944v);
        parcel.writeString(this.f13945w);
        parcel.writeFloat(this.f13946x);
        parcel.writeString(this.f13947y);
    }

    public long z() {
        return this.f13928f;
    }

    public p() {
        this.f13935m = false;
        this.f13936n = false;
        this.f13946x = 0.0f;
        this.f13947y = CaptureTypeMenuEnum.DOCUMENT.name();
    }
}
