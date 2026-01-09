package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttributeDefinition implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31519a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31520b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Anchor"}, value = "anchor")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f31521c;
    @a
    @c(alternate = {"ApiExpressions"}, value = "apiExpressions")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<StringKeyStringValuePair> f31522d;
    @a
    @c(alternate = {"CaseExact"}, value = "caseExact")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31523e;
    @a
    @c(alternate = {"DefaultValue"}, value = "defaultValue")

    /* renamed from: f  reason: collision with root package name */
    public String f31524f;
    @a
    @c(alternate = {"FlowNullValues"}, value = "flowNullValues")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f31525g;
    @a
    @c(alternate = {"Metadata"}, value = "metadata")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<AttributeDefinitionMetadataEntry> f31526h;
    @a
    @c(alternate = {"Multivalued"}, value = "multivalued")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f31527i;
    @a
    @c(alternate = {"Mutability"}, value = "mutability")

    /* renamed from: j  reason: collision with root package name */
    public Mutability f31528j;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: k  reason: collision with root package name */
    public String f31529k;
    @a
    @c(alternate = {"ReferencedObjects"}, value = "referencedObjects")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<ReferencedObject> f31530l;
    @a
    @c(alternate = {"Required"}, value = "required")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f31531m;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: n  reason: collision with root package name */
    public AttributeType f31532n;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31520b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
