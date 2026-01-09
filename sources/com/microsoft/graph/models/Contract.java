package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Contract extends DirectoryObject {
    @a
    @c(alternate = {"ContractType"}, value = "contractType")

    /* renamed from: e  reason: collision with root package name */
    public String f32545e;
    @a
    @c(alternate = {"CustomerId"}, value = "customerId")

    /* renamed from: f  reason: collision with root package name */
    public UUID f32546f;
    @a
    @c(alternate = {"DefaultDomainName"}, value = "defaultDomainName")

    /* renamed from: g  reason: collision with root package name */
    public String f32547g;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: h  reason: collision with root package name */
    public String f32548h;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
