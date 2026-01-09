package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PublicationFacet implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36260a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36261b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CheckedOutBy"}, value = "checkedOutBy")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f36262c;
    @a
    @c(alternate = {"Level"}, value = "level")

    /* renamed from: d  reason: collision with root package name */
    public String f36263d;
    @a
    @c(alternate = {"VersionId"}, value = "versionId")

    /* renamed from: e  reason: collision with root package name */
    public String f36264e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36261b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
