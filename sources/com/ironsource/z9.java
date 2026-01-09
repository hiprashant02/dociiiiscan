package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
/* loaded from: classes4.dex */
public final class z9 implements ca {

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f28620a;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences.Editor f28621b;

    public z9(Context context, String fileName) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(fileName, "fileName");
        SharedPreferences sharedPreferences = context.getSharedPreferences(fileName, 0);
        this.f28620a = sharedPreferences;
        this.f28621b = sharedPreferences.edit();
    }

    @Override // com.ironsource.ca
    public void a(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        this.f28621b.remove(key).apply();
    }

    @Override // com.ironsource.ca
    public Map<String, ?> allData() {
        Map<String, ?> all = this.f28620a.getAll();
        kotlin.jvm.internal.r.f(all, "sharedPreferences.all");
        return all;
    }

    @Override // com.ironsource.ca
    public String getString(String key, String str) {
        kotlin.jvm.internal.r.g(key, "key");
        try {
            return this.f28620a.getString(key, str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ironsource.ca
    public void a(String key, String value) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        this.f28621b.putString(key, value).apply();
    }
}
