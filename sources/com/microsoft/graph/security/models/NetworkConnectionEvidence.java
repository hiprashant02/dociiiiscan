package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class NetworkConnectionEvidence extends AlertEvidence {
    @a
    @c(alternate = {"DestinationAddress"}, value = "destinationAddress")

    /* renamed from: j  reason: collision with root package name */
    public IpEvidence f39835j;
    @a
    @c(alternate = {"DestinationPort"}, value = "destinationPort")

    /* renamed from: k  reason: collision with root package name */
    public Integer f39836k;
    @a
    @c(alternate = {"Protocol"}, value = b9.i.C)

    /* renamed from: l  reason: collision with root package name */
    public ProtocolType f39837l;
    @a
    @c(alternate = {"SourceAddress"}, value = "sourceAddress")

    /* renamed from: m  reason: collision with root package name */
    public IpEvidence f39838m;
    @a
    @c(alternate = {"SourcePort"}, value = "sourcePort")

    /* renamed from: n  reason: collision with root package name */
    public Integer f39839n;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
