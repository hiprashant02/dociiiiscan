package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TermsAndConditionsAcceptanceStatus extends Entity {
    @a
    @c(alternate = {"AcceptedDateTime"}, value = "acceptedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37761d;
    @a
    @c(alternate = {"AcceptedVersion"}, value = "acceptedVersion")

    /* renamed from: e  reason: collision with root package name */
    public Integer f37762e;
    @a
    @c(alternate = {"UserDisplayName"}, value = "userDisplayName")

    /* renamed from: f  reason: collision with root package name */
    public String f37763f;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: g  reason: collision with root package name */
    public String f37764g;
    @a
    @c(alternate = {"TermsAndConditions"}, value = "termsAndConditions")

    /* renamed from: h  reason: collision with root package name */
    public TermsAndConditions f37765h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
