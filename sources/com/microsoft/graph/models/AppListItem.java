package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.im;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppListItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31304a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31305b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: c  reason: collision with root package name */
    public String f31306c;
    @a
    @c(alternate = {"AppStoreUrl"}, value = "appStoreUrl")

    /* renamed from: d  reason: collision with root package name */
    public String f31307d;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: e  reason: collision with root package name */
    public String f31308e;
    @a
    @c(alternate = {"Publisher"}, value = im.f24805b)

    /* renamed from: f  reason: collision with root package name */
    public String f31309f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31305b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
