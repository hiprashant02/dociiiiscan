package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRbacResourceAction extends Entity {
    @a
    @c(alternate = {"ActionVerb"}, value = "actionVerb")

    /* renamed from: d  reason: collision with root package name */
    public String f37914d;
    @a
    @c(alternate = {"AuthenticationContextId"}, value = "authenticationContextId")

    /* renamed from: e  reason: collision with root package name */
    public String f37915e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f37916f;
    @a
    @c(alternate = {"IsAuthenticationContextSettable"}, value = "isAuthenticationContextSettable")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f37917g;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: h  reason: collision with root package name */
    public String f37918h;
    @a
    @c(alternate = {"ResourceScopeId"}, value = "resourceScopeId")

    /* renamed from: i  reason: collision with root package name */
    public String f37919i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
