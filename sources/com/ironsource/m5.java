package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class m5 {
    public static final String A = "nurl";

    /* renamed from: o  reason: collision with root package name */
    public static final String f25281o = "adMarkup";

    /* renamed from: p  reason: collision with root package name */
    public static final String f25282p = "instance";

    /* renamed from: q  reason: collision with root package name */
    public static final String f25283q = "adData";

    /* renamed from: r  reason: collision with root package name */
    public static final String f25284r = "price";

    /* renamed from: s  reason: collision with root package name */
    public static final String f25285s = "serverData";

    /* renamed from: t  reason: collision with root package name */
    public static final String f25286t = "loadTimeout";

    /* renamed from: u  reason: collision with root package name */
    public static final String f25287u = "order";

    /* renamed from: v  reason: collision with root package name */
    public static final String f25288v = "show";

    /* renamed from: w  reason: collision with root package name */
    public static final String f25289w = "price";

    /* renamed from: x  reason: collision with root package name */
    public static final String f25290x = "notifications";

    /* renamed from: y  reason: collision with root package name */
    public static final String f25291y = "burl";

    /* renamed from: z  reason: collision with root package name */
    public static final String f25292z = "lurl";

    /* renamed from: a  reason: collision with root package name */
    private String f25293a;

    /* renamed from: b  reason: collision with root package name */
    private String f25294b;

    /* renamed from: c  reason: collision with root package name */
    private JSONObject f25295c;

    /* renamed from: d  reason: collision with root package name */
    private String f25296d;

    /* renamed from: e  reason: collision with root package name */
    private Integer f25297e;

    /* renamed from: f  reason: collision with root package name */
    private int f25298f;

    /* renamed from: g  reason: collision with root package name */
    private int f25299g;

    /* renamed from: h  reason: collision with root package name */
    private int f25300h;

    /* renamed from: i  reason: collision with root package name */
    private final List<String> f25301i;

    /* renamed from: j  reason: collision with root package name */
    private final List<String> f25302j;

    /* renamed from: k  reason: collision with root package name */
    private final List<String> f25303k;

    /* renamed from: l  reason: collision with root package name */
    private ImpressionData f25304l;

    /* renamed from: m  reason: collision with root package name */
    private bm f25305m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f25306n;

    public m5(String str) {
        this.f25293a = null;
        this.f25294b = "";
        this.f25295c = null;
        this.f25296d = "";
        this.f25297e = null;
        this.f25298f = -1;
        this.f25299g = -1;
        this.f25300h = -1;
        this.f25301i = new ArrayList();
        this.f25302j = new ArrayList();
        this.f25303k = new ArrayList();
        this.f25304l = null;
        this.f25305m = null;
        this.f25306n = true;
        this.f25293a = str;
    }

    public ImpressionData a(String str) {
        ImpressionData impressionData = this.f25304l;
        if (impressionData != null) {
            ImpressionData impressionData2 = new ImpressionData(impressionData);
            impressionData2.replaceMacroForPlacementWithValue(com.ironsource.mediationsdk.d.f25440r, str);
            return impressionData2;
        }
        return null;
    }

    public List<String> b() {
        return this.f25301i;
    }

    public String c() {
        return this.f25293a;
    }

    public bm d() {
        return this.f25305m;
    }

    public int e() {
        return this.f25298f;
    }

    public Integer f() {
        return this.f25297e;
    }

    public List<String> g() {
        return this.f25302j;
    }

    public List<String> h() {
        return this.f25303k;
    }

    public String i() {
        return this.f25296d;
    }

    public int j() {
        return this.f25300h;
    }

    public String k() {
        return this.f25294b;
    }

    public int l() {
        return this.f25299g;
    }

    public boolean m() {
        return this.f25306n;
    }

    public m5(JSONObject jSONObject) {
        this(jSONObject, -1, null);
    }

    public JSONObject a() {
        return this.f25295c;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083 A[Catch: Exception -> 0x00e3, TryCatch #0 {Exception -> 0x00e3, blocks: (B:3:0x0044, B:5:0x004a, B:6:0x0050, B:8:0x0056, B:12:0x0069, B:13:0x006b, B:15:0x0083, B:16:0x0096, B:18:0x00b4, B:20:0x00be, B:22:0x00c6, B:23:0x00d5, B:9:0x005b, B:11:0x0061), top: B:28:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b4 A[Catch: Exception -> 0x00e3, TryCatch #0 {Exception -> 0x00e3, blocks: (B:3:0x0044, B:5:0x004a, B:6:0x0050, B:8:0x0056, B:12:0x0069, B:13:0x006b, B:15:0x0083, B:16:0x0096, B:18:0x00b4, B:20:0x00be, B:22:0x00c6, B:23:0x00d5, B:9:0x005b, B:11:0x0061), top: B:28:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c6 A[Catch: Exception -> 0x00e3, TryCatch #0 {Exception -> 0x00e3, blocks: (B:3:0x0044, B:5:0x004a, B:6:0x0050, B:8:0x0056, B:12:0x0069, B:13:0x006b, B:15:0x0083, B:16:0x0096, B:18:0x00b4, B:20:0x00be, B:22:0x00c6, B:23:0x00d5, B:9:0x005b, B:11:0x0061), top: B:28:0x0044 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m5(org.json.JSONObject r16, int r17, org.json.JSONObject r18) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.m5.<init>(org.json.JSONObject, int, org.json.JSONObject):void");
    }

    private void a(JSONObject jSONObject, int i10) {
        this.f25298f = i10;
        this.f25299g = i10;
        this.f25300h = i10;
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(f25288v, i10);
            this.f25299g = optInt;
            this.f25300h = jSONObject.optInt("price", optInt);
        }
    }

    private void a(JSONObject jSONObject, String str, List<String> list) {
        if (jSONObject.has(str)) {
            list.addAll(nk.b(jSONObject.getJSONArray(str)));
        }
    }
}
