package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class x implements gt<JSONObject>, et<v> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, h2> f28320a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private int f28321b;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f28322a;

        static {
            int[] iArr = new int[dt.values().length];
            try {
                iArr[dt.LoadRequest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[dt.LoadSuccess.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[dt.ShowSuccess.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[dt.ShowFailed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[dt.Destroyed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f28322a = iArr;
        }
    }

    public final int a() {
        return this.f28321b;
    }

    @Override // com.ironsource.xe
    /* renamed from: b */
    public JSONObject a(ft mode) {
        kotlin.jvm.internal.r.g(mode, "mode");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, h2> entry : this.f28320a.entrySet()) {
            String key = entry.getKey();
            JSONObject a10 = entry.getValue().a(mode);
            if (a10.length() > 0) {
                jSONObject.put(key, a10);
            }
        }
        return jSONObject;
    }

    private final void b(v vVar) {
        int i10;
        int i11;
        int i12 = a.f28322a[vVar.f().ordinal()];
        if (i12 == 2) {
            i10 = this.f28321b + 1;
        } else if ((i12 != 3 && i12 != 4 && i12 != 5) || (i11 = this.f28321b) <= 0) {
            return;
        } else {
            i10 = i11 - 1;
        }
        this.f28321b = i10;
    }

    @Override // com.ironsource.et
    public void a(v record) {
        kotlin.jvm.internal.r.g(record, "record");
        String c10 = record.c();
        Map<String, h2> map = this.f28320a;
        h2 h2Var = map.get(c10);
        if (h2Var == null) {
            h2Var = new h2();
            map.put(c10, h2Var);
        }
        h2Var.a(record.a(new w()));
        b(record);
    }

    public final boolean b() {
        return !this.f28320a.isEmpty();
    }
}
