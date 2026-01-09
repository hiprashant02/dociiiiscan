package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MobileAppAssignment extends Entity {
    @a
    @c(alternate = {"Intent"}, value = "intent")

    /* renamed from: d  reason: collision with root package name */
    public InstallIntent f35089d;
    @a
    @c(alternate = {"Settings"}, value = "settings")

    /* renamed from: e  reason: collision with root package name */
    public MobileAppAssignmentSettings f35090e;
    @a
    @c(alternate = {"Target"}, value = "target")

    /* renamed from: f  reason: collision with root package name */
    public DeviceAndAppManagementAssignmentTarget f35091f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
