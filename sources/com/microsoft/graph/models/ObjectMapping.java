package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ObjectMapping implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35219a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35220b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AttributeMappings"}, value = "attributeMappings")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<AttributeMapping> f35221c;
    @a
    @c(alternate = {"Enabled"}, value = "enabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f35222d;
    @a
    @c(alternate = {"FlowTypes"}, value = "flowTypes")

    /* renamed from: e  reason: collision with root package name */
    public EnumSet<ObjectFlowTypes> f35223e;
    @a
    @c(alternate = {"Metadata"}, value = "metadata")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<ObjectMappingMetadataEntry> f35224f;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: g  reason: collision with root package name */
    public String f35225g;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: h  reason: collision with root package name */
    public Filter f35226h;
    @a
    @c(alternate = {"SourceObjectName"}, value = "sourceObjectName")

    /* renamed from: i  reason: collision with root package name */
    public String f35227i;
    @a
    @c(alternate = {"TargetObjectName"}, value = "targetObjectName")

    /* renamed from: j  reason: collision with root package name */
    public String f35228j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35220b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
