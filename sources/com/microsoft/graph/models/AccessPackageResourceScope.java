package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageResourceScope extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f30908d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f30909e;
    @a
    @c(alternate = {"IsRootScope"}, value = "isRootScope")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f30910f;
    @a
    @c(alternate = {"OriginId"}, value = "originId")

    /* renamed from: g  reason: collision with root package name */
    public String f30911g;
    @a
    @c(alternate = {"OriginSystem"}, value = "originSystem")

    /* renamed from: h  reason: collision with root package name */
    public String f30912h;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: i  reason: collision with root package name */
    public AccessPackageResource f30913i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
