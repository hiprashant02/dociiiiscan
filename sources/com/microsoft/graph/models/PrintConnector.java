package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintConnector extends Entity {
    @a
    @c(alternate = {"AppVersion"}, value = b9.i.W)

    /* renamed from: d  reason: collision with root package name */
    public String f35899d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f35900e;
    @a
    @c(alternate = {"FullyQualifiedDomainName"}, value = "fullyQualifiedDomainName")

    /* renamed from: f  reason: collision with root package name */
    public String f35901f;
    @a
    @c(alternate = {"Location"}, value = "location")

    /* renamed from: g  reason: collision with root package name */
    public PrinterLocation f35902g;
    @a
    @c(alternate = {"OperatingSystem"}, value = "operatingSystem")

    /* renamed from: h  reason: collision with root package name */
    public String f35903h;
    @a
    @c(alternate = {"RegisteredDateTime"}, value = "registeredDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f35904i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
