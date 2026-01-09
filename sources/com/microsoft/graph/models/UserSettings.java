package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UserSettings extends Entity {
    @a
    @c(alternate = {"ContributionToContentDiscoveryAsOrganizationDisabled"}, value = "contributionToContentDiscoveryAsOrganizationDisabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f38473d;
    @a
    @c(alternate = {"ContributionToContentDiscoveryDisabled"}, value = "contributionToContentDiscoveryDisabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f38474e;
    @a
    @c(alternate = {"ShiftPreferences"}, value = "shiftPreferences")

    /* renamed from: f  reason: collision with root package name */
    public ShiftPreferences f38475f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
