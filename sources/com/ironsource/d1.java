package com.ironsource;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class d1 implements e1 {

    /* renamed from: b  reason: collision with root package name */
    public static final a f23918b = new a(null);

    /* renamed from: c  reason: collision with root package name */
    private static final String f23919c = "ext_";

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, String> f23920a = new HashMap();

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    @Override // com.ironsource.e1
    public void a(String key, String value) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        this.f23920a.put(key, value);
    }

    @Override // com.ironsource.e1
    public void b(String key, String value) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        Map<String, String> map = this.f23920a;
        map.put("ext_" + key, value);
    }

    @Override // com.ironsource.e1
    public Map<String, String> get() {
        return this.f23920a;
    }

    @Override // com.ironsource.e1
    public void a(HashMap<String, String> params) {
        kotlin.jvm.internal.r.g(params, "params");
        this.f23920a.putAll(params);
    }
}
