package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageResourceRequest extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30895d;
    @a
    @c(alternate = {"RequestType"}, value = "requestType")

    /* renamed from: e  reason: collision with root package name */
    public AccessPackageRequestType f30896e;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: f  reason: collision with root package name */
    public AccessPackageRequestState f30897f;
    @a
    @c(alternate = {"Catalog"}, value = "catalog")

    /* renamed from: g  reason: collision with root package name */
    public AccessPackageCatalog f30898g;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: h  reason: collision with root package name */
    public AccessPackageResource f30899h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
