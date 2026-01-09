package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ev {

    /* renamed from: b  reason: collision with root package name */
    private NetworkSettings f24269b;

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<String> f24268a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private JSONObject f24270c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f24271d = true;

    public static ev a() {
        return new ev();
    }

    public JSONObject b() {
        return this.f24270c;
    }

    public NetworkSettings c() {
        return this.f24269b;
    }

    public ArrayList<String> d() {
        return this.f24268a;
    }

    public boolean e() {
        return this.f24271d;
    }

    public void a(NetworkSettings networkSettings) {
        this.f24269b = networkSettings;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f24268a.add(str);
    }

    public void a(JSONObject jSONObject) {
        this.f24270c = jSONObject;
    }

    public void a(boolean z10) {
        this.f24271d = z10;
    }
}
