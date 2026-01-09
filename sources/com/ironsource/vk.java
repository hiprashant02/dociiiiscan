package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class vk implements ls<JSONObject> {

    /* renamed from: a  reason: collision with root package name */
    private final ls<String> f28125a;

    public vk(ls<String> serverResponse) {
        kotlin.jvm.internal.r.g(serverResponse, "serverResponse");
        this.f28125a = serverResponse;
    }

    @Override // com.ironsource.ls
    /* renamed from: b */
    public JSONObject a() {
        return new JSONObject(this.f28125a.a());
    }
}
