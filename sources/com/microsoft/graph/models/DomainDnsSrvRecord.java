package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DomainDnsSrvRecord extends DomainDnsRecord {
    @a
    @c(alternate = {"NameTarget"}, value = "nameTarget")

    /* renamed from: i  reason: collision with root package name */
    public String f33335i;
    @a
    @c(alternate = {"Port"}, value = "port")

    /* renamed from: j  reason: collision with root package name */
    public Integer f33336j;
    @a
    @c(alternate = {"Priority"}, value = "priority")

    /* renamed from: k  reason: collision with root package name */
    public Integer f33337k;
    @a
    @c(alternate = {"Protocol"}, value = b9.i.C)

    /* renamed from: l  reason: collision with root package name */
    public String f33338l;
    @a
    @c(alternate = {"Service"}, value = "service")

    /* renamed from: m  reason: collision with root package name */
    public String f33339m;
    @a
    @c(alternate = {"Weight"}, value = "weight")

    /* renamed from: n  reason: collision with root package name */
    public Integer f33340n;

    @Override // com.microsoft.graph.models.DomainDnsRecord, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
