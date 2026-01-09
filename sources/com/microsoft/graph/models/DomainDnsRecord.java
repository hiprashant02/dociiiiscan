package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxRealTimeServer;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DomainDnsRecord extends Entity {
    @a
    @c(alternate = {"IsOptional"}, value = "isOptional")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f33330d;
    @a
    @c(alternate = {"Label"}, value = "label")

    /* renamed from: e  reason: collision with root package name */
    public String f33331e;
    @a
    @c(alternate = {"RecordType"}, value = "recordType")

    /* renamed from: f  reason: collision with root package name */
    public String f33332f;
    @a
    @c(alternate = {"SupportedService"}, value = "supportedService")

    /* renamed from: g  reason: collision with root package name */
    public String f33333g;
    @a
    @c(alternate = {"Ttl"}, value = BoxRealTimeServer.FIELD_TTL)

    /* renamed from: h  reason: collision with root package name */
    public Integer f33334h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
