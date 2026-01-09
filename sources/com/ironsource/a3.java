package com.ironsource;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
@Deprecated
/* loaded from: classes4.dex */
public class a3 implements Parcelable {
    public static final Parcelable.Creator<a3> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private String f23238a;

    /* renamed from: b  reason: collision with root package name */
    private String f23239b;

    /* renamed from: c  reason: collision with root package name */
    private String f23240c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f23241d;

    /* renamed from: e  reason: collision with root package name */
    private int f23242e;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<String> f23243f;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<String> f23244g;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<String> f23245h;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<String> f23246i;

    /* renamed from: j  reason: collision with root package name */
    private String f23247j;

    /* renamed from: k  reason: collision with root package name */
    private String f23248k;

    /* renamed from: l  reason: collision with root package name */
    private Map<String, String> f23249l;

    /* loaded from: classes4.dex */
    class a implements Parcelable.Creator<a3> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a3 createFromParcel(Parcel parcel) {
            return new a3(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a3[] newArray(int i10) {
            return new a3[i10];
        }
    }

    public a3() {
        i();
    }

    private Map<String, String> a(String str) {
        IronLog ironLog;
        String th2;
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
        } catch (JSONException e10) {
            o9.d().a(e10);
            ironLog = IronLog.INTERNAL;
            th2 = e10.toString();
            ironLog.error(th2);
            return hashMap;
        } catch (Throwable th3) {
            o9.d().a(th3);
            ironLog = IronLog.INTERNAL;
            th2 = th3.toString();
            ironLog.error(th2);
            return hashMap;
        }
        return hashMap;
    }

    private void i() {
        this.f23241d = false;
        this.f23242e = -1;
        this.f23243f = new ArrayList<>();
        this.f23244g = new ArrayList<>();
        this.f23245h = new ArrayList<>();
        this.f23246i = new ArrayList<>();
        this.f23248k = "";
        this.f23247j = "";
        this.f23249l = new HashMap();
    }

    public String b() {
        return this.f23240c;
    }

    public int c() {
        return this.f23242e;
    }

    public String d() {
        return this.f23247j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Map<String, String> e() {
        return this.f23249l;
    }

    public String f() {
        return this.f23248k;
    }

    public String g() {
        return this.f23238a;
    }

    public String h() {
        return this.f23239b;
    }

    public void j(String str) {
        this.f23239b = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append("shouldRestore:");
            sb2.append(this.f23241d);
            sb2.append(", ");
            sb2.append("displayedProduct:");
            sb2.append(this.f23242e);
            sb2.append(", ");
            sb2.append("ISReportInit:");
            sb2.append(this.f23243f);
            sb2.append(", ");
            sb2.append("ISInitSuccess:");
            sb2.append(this.f23244g);
            sb2.append(", ");
            sb2.append("ISAppKey");
            sb2.append(this.f23247j);
            sb2.append(", ");
            sb2.append("ISUserId");
            sb2.append(this.f23248k);
            sb2.append(", ");
            sb2.append("ISExtraParams");
            sb2.append(this.f23249l);
            sb2.append(", ");
        } catch (Throwable th2) {
            o9.d().a(th2);
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        try {
            parcel.writeByte(this.f23241d ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f23242e);
            parcel.writeString(this.f23238a);
            parcel.writeString(this.f23239b);
            parcel.writeString(this.f23240c);
            parcel.writeString(this.f23247j);
            parcel.writeString(this.f23248k);
            parcel.writeString(new JSONObject(this.f23249l).toString());
        } catch (Throwable th2) {
            o9.d().a(th2);
        }
    }

    private a3(Parcel parcel) {
        i();
        try {
            this.f23241d = parcel.readByte() != 0;
            this.f23242e = parcel.readInt();
            this.f23238a = parcel.readString();
            this.f23239b = parcel.readString();
            this.f23240c = parcel.readString();
            this.f23247j = parcel.readString();
            this.f23248k = parcel.readString();
            this.f23249l = a(parcel.readString());
        } catch (Throwable th2) {
            o9.d().a(th2);
            i();
        }
    }

    public void a() {
        this.f23242e = -1;
    }

    public void b(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z10) {
            this.f23246i.remove(str);
        } else if (this.f23246i.indexOf(str) == -1) {
            this.f23246i.add(str);
        }
    }

    public void c(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z10) {
            this.f23243f.remove(str);
        } else if (this.f23243f.indexOf(str) == -1) {
            this.f23243f.add(str);
        }
    }

    public void d(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z10) {
            this.f23245h.remove(str);
        } else if (this.f23245h.indexOf(str) == -1) {
            this.f23245h.add(str);
        }
    }

    public boolean e(String str) {
        return !TextUtils.isEmpty(str) && this.f23245h.indexOf(str) > -1;
    }

    public void f(String str) {
        this.f23240c = str;
    }

    public void g(String str) {
        this.f23247j = str;
    }

    public void h(String str) {
        this.f23248k = str;
    }

    public void i(String str) {
        this.f23238a = str;
    }

    public boolean j() {
        return this.f23241d;
    }

    /* synthetic */ a3(Parcel parcel, a aVar) {
        this(parcel);
    }

    public void a(int i10) {
        this.f23242e = i10;
    }

    public boolean b(String str) {
        return !TextUtils.isEmpty(str) && this.f23244g.indexOf(str) > -1;
    }

    public boolean c(String str) {
        return !TextUtils.isEmpty(str) && this.f23246i.indexOf(str) > -1;
    }

    public boolean d(String str) {
        return !TextUtils.isEmpty(str) && this.f23243f.indexOf(str) > -1;
    }

    public void a(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z10) {
            this.f23244g.remove(str);
        } else if (this.f23244g.indexOf(str) == -1) {
            this.f23244g.add(str);
        }
    }

    public void a(Map<String, String> map) {
        this.f23249l = map;
    }

    public void a(boolean z10) {
        this.f23241d = z10;
    }
}
