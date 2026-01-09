package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EntitlementManagementSettings extends Entity {
    @a
    @c(alternate = {"DurationUntilExternalUserDeletedAfterBlocked"}, value = "durationUntilExternalUserDeletedAfterBlocked")

    /* renamed from: d  reason: collision with root package name */
    public Duration f33699d;
    @a
    @c(alternate = {"ExternalUserLifecycleAction"}, value = "externalUserLifecycleAction")

    /* renamed from: e  reason: collision with root package name */
    public AccessPackageExternalUserLifecycleAction f33700e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
