package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedEBookAssignment extends Entity {
    @a
    @c(alternate = {"InstallIntent"}, value = "installIntent")

    /* renamed from: d  reason: collision with root package name */
    public InstallIntent f34848d;
    @a
    @c(alternate = {"Target"}, value = "target")

    /* renamed from: e  reason: collision with root package name */
    public DeviceAndAppManagementAssignmentTarget f34849e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
