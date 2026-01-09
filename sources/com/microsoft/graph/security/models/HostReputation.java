package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostReputation extends Entity {
    @a
    @c(alternate = {"Classification"}, value = "classification")

    /* renamed from: d  reason: collision with root package name */
    public HostReputationClassification f39682d;
    @a
    @c(alternate = {"Rules"}, value = "rules")

    /* renamed from: e  reason: collision with root package name */
    public List<HostReputationRule> f39683e;
    @a
    @c(alternate = {"Score"}, value = "score")

    /* renamed from: f  reason: collision with root package name */
    public Integer f39684f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
