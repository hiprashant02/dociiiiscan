package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IpAddress extends Host {
    @a
    @c(alternate = {"AutonomousSystem"}, value = "autonomousSystem")

    /* renamed from: s  reason: collision with root package name */
    public AutonomousSystem f39770s;
    @a
    @c(alternate = {"CountryOrRegion"}, value = "countryOrRegion")

    /* renamed from: t  reason: collision with root package name */
    public String f39771t;
    @a
    @c(alternate = {"HostingProvider"}, value = "hostingProvider")

    /* renamed from: u  reason: collision with root package name */
    public String f39772u;
    @a
    @c(alternate = {"Netblock"}, value = "netblock")

    /* renamed from: v  reason: collision with root package name */
    public String f39773v;

    @Override // com.microsoft.graph.security.models.Host, com.microsoft.graph.security.models.Artifact, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
