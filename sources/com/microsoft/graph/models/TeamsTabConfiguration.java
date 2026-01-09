package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TeamsTabConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37641a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37642b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContentUrl"}, value = "contentUrl")

    /* renamed from: c  reason: collision with root package name */
    public String f37643c;
    @a
    @c(alternate = {"EntityId"}, value = "entityId")

    /* renamed from: d  reason: collision with root package name */
    public String f37644d;
    @a
    @c(alternate = {"RemoveUrl"}, value = "removeUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f37645e;
    @a
    @c(alternate = {"WebsiteUrl"}, value = "websiteUrl")

    /* renamed from: f  reason: collision with root package name */
    public String f37646f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37642b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
