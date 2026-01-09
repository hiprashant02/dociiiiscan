package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class NicEvidence extends AlertEvidence {
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: j  reason: collision with root package name */
    public IpEvidence f39840j;
    @a
    @c(alternate = {"MacAddress"}, value = "macAddress")

    /* renamed from: k  reason: collision with root package name */
    public String f39841k;
    @a
    @c(alternate = {"Vlans"}, value = "vlans")

    /* renamed from: l  reason: collision with root package name */
    public List<String> f39842l;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
