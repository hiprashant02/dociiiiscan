package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageResourceRole extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f30900d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f30901e;
    @a
    @c(alternate = {"OriginId"}, value = "originId")

    /* renamed from: f  reason: collision with root package name */
    public String f30902f;
    @a
    @c(alternate = {"OriginSystem"}, value = "originSystem")

    /* renamed from: g  reason: collision with root package name */
    public String f30903g;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: h  reason: collision with root package name */
    public AccessPackageResource f30904h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
