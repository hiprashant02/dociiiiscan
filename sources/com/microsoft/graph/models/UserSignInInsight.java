package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserSignInInsight extends GovernanceInsight {
    @a
    @c(alternate = {"LastSignInDateTime"}, value = "lastSignInDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f38476e;

    @Override // com.microsoft.graph.models.GovernanceInsight, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
