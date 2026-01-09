package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConnectedOrganization extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32475d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f32476e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f32477f;
    @a
    @c(alternate = {"IdentitySources"}, value = "identitySources")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<IdentitySource> f32478g;
    @a
    @c(alternate = {"ModifiedDateTime"}, value = "modifiedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f32479h;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: i  reason: collision with root package name */
    public ConnectedOrganizationState f32480i;

    /* renamed from: j  reason: collision with root package name */
    public DirectoryObjectCollectionPage f32481j;

    /* renamed from: k  reason: collision with root package name */
    public DirectoryObjectCollectionPage f32482k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("externalSponsors")) {
            this.f32481j = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("externalSponsors"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("internalSponsors")) {
            this.f32482k = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("internalSponsors"), DirectoryObjectCollectionPage.class);
        }
    }
}
