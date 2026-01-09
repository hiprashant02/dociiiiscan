package com.ironsource;

import java.util.HashMap;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class tv {

    /* renamed from: b  reason: collision with root package name */
    private int f27858b = 4;

    /* renamed from: c  reason: collision with root package name */
    private int f27859c = 4;

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, Boolean> f27857a = new a();

    /* loaded from: classes4.dex */
    class a extends HashMap<String, Boolean> {
        a() {
            boolean z10;
            if (tv.this.f27858b == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            put(vg.f28086k, Boolean.valueOf(z10));
            put(vg.f28087l, Boolean.valueOf(tv.this.f27859c == 0));
            Boolean bool = Boolean.FALSE;
            put(vg.f28088m, bool);
            put(vg.f28089n, bool);
        }
    }

    public JSONObject a() {
        return new JSONObject(this.f27857a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, int i10, boolean z10) {
        if (this.f27857a.containsKey(str)) {
            this.f27857a.put(str, Boolean.valueOf(i10 == 0));
        }
        this.f27857a.put(vg.f28088m, Boolean.valueOf(z10));
        this.f27857a.put(vg.f28089n, Boolean.valueOf((this.f27857a.get(vg.f28087l).booleanValue() || this.f27857a.get(vg.f28086k).booleanValue()) && this.f27857a.get(vg.f28088m).booleanValue()));
    }
}
