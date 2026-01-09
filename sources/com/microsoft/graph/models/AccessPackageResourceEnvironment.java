package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AccessPackageResourceCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageResourceEnvironment extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f30887d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f30888e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f30889f;
    @a
    @c(alternate = {"IsDefaultEnvironment"}, value = "isDefaultEnvironment")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f30890g;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f30891h;
    @a
    @c(alternate = {"OriginId"}, value = "originId")

    /* renamed from: i  reason: collision with root package name */
    public String f30892i;
    @a
    @c(alternate = {"OriginSystem"}, value = "originSystem")

    /* renamed from: j  reason: collision with root package name */
    public String f30893j;
    @a
    @c(alternate = {"Resources"}, value = "resources")

    /* renamed from: k  reason: collision with root package name */
    public AccessPackageResourceCollectionPage f30894k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("resources")) {
            this.f30894k = (AccessPackageResourceCollectionPage) g0Var.b(kVar.s("resources"), AccessPackageResourceCollectionPage.class);
        }
    }
}
