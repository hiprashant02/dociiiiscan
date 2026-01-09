package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.ge;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostSecurityState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33935a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33936b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Fqdn"}, value = "fqdn")

    /* renamed from: c  reason: collision with root package name */
    public String f33937c;
    @a
    @c(alternate = {"IsAzureAdJoined"}, value = "isAzureAdJoined")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f33938d;
    @a
    @c(alternate = {"IsAzureAdRegistered"}, value = "isAzureAdRegistered")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f33939e;
    @a
    @c(alternate = {"IsHybridAzureDomainJoined"}, value = "isHybridAzureDomainJoined")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f33940f;
    @a
    @c(alternate = {"NetBiosName"}, value = "netBiosName")

    /* renamed from: g  reason: collision with root package name */
    public String f33941g;
    @a
    @c(alternate = {"Os"}, value = ge.E)

    /* renamed from: h  reason: collision with root package name */
    public String f33942h;
    @a
    @c(alternate = {"PrivateIpAddress"}, value = "privateIpAddress")

    /* renamed from: i  reason: collision with root package name */
    public String f33943i;
    @a
    @c(alternate = {"PublicIpAddress"}, value = "publicIpAddress")

    /* renamed from: j  reason: collision with root package name */
    public String f33944j;
    @a
    @c(alternate = {"RiskScore"}, value = "riskScore")

    /* renamed from: k  reason: collision with root package name */
    public String f33945k;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33936b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
