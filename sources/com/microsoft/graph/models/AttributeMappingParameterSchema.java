package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttributeMappingParameterSchema implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31547a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31548b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowMultipleOccurrences"}, value = "allowMultipleOccurrences")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f31549c;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f31550d;
    @a
    @c(alternate = {"Required"}, value = "required")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31551e;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: f  reason: collision with root package name */
    public AttributeType f31552f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31548b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
