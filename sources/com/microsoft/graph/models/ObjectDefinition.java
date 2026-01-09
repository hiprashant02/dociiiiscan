package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ObjectDefinition implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35204a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35205b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Attributes"}, value = "attributes")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<AttributeDefinition> f35206c;
    @a
    @c(alternate = {"Metadata"}, value = "metadata")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<ObjectDefinitionMetadataEntry> f35207d;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: e  reason: collision with root package name */
    public String f35208e;
    @a
    @c(alternate = {"SupportedApis"}, value = "supportedApis")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f35209f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35205b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
