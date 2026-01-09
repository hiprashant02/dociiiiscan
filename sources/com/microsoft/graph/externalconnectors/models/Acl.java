package com.microsoft.graph.externalconnectors.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Acl implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30469a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30470b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AccessType"}, value = "accessType")

    /* renamed from: c  reason: collision with root package name */
    public AccessType f30471c;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: d  reason: collision with root package name */
    public AclType f30472d;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: e  reason: collision with root package name */
    public String f30473e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30470b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
