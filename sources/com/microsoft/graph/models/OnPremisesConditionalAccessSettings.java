package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnPremisesConditionalAccessSettings extends Entity {
    @a
    @c(alternate = {"Enabled"}, value = "enabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f35258d;
    @a
    @c(alternate = {"ExcludedGroups"}, value = "excludedGroups")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<UUID> f35259e;
    @a
    @c(alternate = {"IncludedGroups"}, value = "includedGroups")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<UUID> f35260f;
    @a
    @c(alternate = {"OverrideDefaultRule"}, value = "overrideDefaultRule")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f35261g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
