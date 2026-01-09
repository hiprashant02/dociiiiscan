package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class xp {

    /* renamed from: b  reason: collision with root package name */
    public static final a f28397b = new a(null);

    /* renamed from: c  reason: collision with root package name */
    public static final String f28398c = "enabled";

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f28399a;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public xp(JSONObject features) {
        Boolean bool;
        kotlin.jvm.internal.r.g(features, "features");
        if (features.has("enabled")) {
            bool = Boolean.valueOf(features.getBoolean("enabled"));
        } else {
            bool = null;
        }
        this.f28399a = bool;
    }

    public final Boolean a() {
        return this.f28399a;
    }
}
