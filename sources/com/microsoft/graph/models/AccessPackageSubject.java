package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageSubject extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f30914d;
    @a
    @c(alternate = {"Email"}, value = "email")

    /* renamed from: e  reason: collision with root package name */
    public String f30915e;
    @a
    @c(alternate = {"ObjectId"}, value = IronSourceConstants.EVENTS_OBJECT_ID)

    /* renamed from: f  reason: collision with root package name */
    public String f30916f;
    @a
    @c(alternate = {"OnPremisesSecurityIdentifier"}, value = "onPremisesSecurityIdentifier")

    /* renamed from: g  reason: collision with root package name */
    public String f30917g;
    @a
    @c(alternate = {"PrincipalName"}, value = "principalName")

    /* renamed from: h  reason: collision with root package name */
    public String f30918h;
    @a
    @c(alternate = {"SubjectType"}, value = "subjectType")

    /* renamed from: i  reason: collision with root package name */
    public AccessPackageSubjectType f30919i;
    @a
    @c(alternate = {"ConnectedOrganization"}, value = "connectedOrganization")

    /* renamed from: j  reason: collision with root package name */
    public ConnectedOrganization f30920j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
