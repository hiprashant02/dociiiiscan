package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SiteCollection implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37223a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37224b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DataLocationCode"}, value = "dataLocationCode")

    /* renamed from: c  reason: collision with root package name */
    public String f37225c;
    @a
    @c(alternate = {"Hostname"}, value = BoxUser.FIELD_HOSTNAME)

    /* renamed from: d  reason: collision with root package name */
    public String f37226d;
    @a
    @c(alternate = {"Root"}, value = "root")

    /* renamed from: e  reason: collision with root package name */
    public Root f37227e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37224b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
