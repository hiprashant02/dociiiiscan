package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IpEvidence extends AlertEvidence {
    @a
    @c(alternate = {"CountryLetterCode"}, value = "countryLetterCode")

    /* renamed from: j  reason: collision with root package name */
    public String f39774j;
    @a
    @c(alternate = {"IpAddress"}, value = "ipAddress")

    /* renamed from: k  reason: collision with root package name */
    public String f39775k;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
