package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentRequestWorkflowExtension extends CustomCalloutExtension {
    @a
    @c(alternate = {"CallbackConfiguration"}, value = "callbackConfiguration")

    /* renamed from: i  reason: collision with root package name */
    public CustomExtensionCallbackConfiguration f30809i;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: j  reason: collision with root package name */
    public String f30810j;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f30811k;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: l  reason: collision with root package name */
    public String f30812l;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: m  reason: collision with root package name */
    public OffsetDateTime f30813m;

    @Override // com.microsoft.graph.models.CustomCalloutExtension, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
