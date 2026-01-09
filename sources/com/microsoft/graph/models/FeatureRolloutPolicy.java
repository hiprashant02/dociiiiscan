package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FeatureRolloutPolicy extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f33758d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f33759e;
    @a
    @c(alternate = {"Feature"}, value = "feature")

    /* renamed from: f  reason: collision with root package name */
    public StagedFeatureName f33760f;
    @a
    @c(alternate = {"IsAppliedToOrganization"}, value = "isAppliedToOrganization")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f33761g;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f33762h;
    @a
    @c(alternate = {"AppliesTo"}, value = "appliesTo")

    /* renamed from: i  reason: collision with root package name */
    public DirectoryObjectCollectionPage f33763i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appliesTo")) {
            this.f33763i = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("appliesTo"), DirectoryObjectCollectionPage.class);
        }
    }
}
