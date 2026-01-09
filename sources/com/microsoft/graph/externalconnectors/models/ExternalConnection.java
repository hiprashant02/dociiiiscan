package com.microsoft.graph.externalconnectors.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.externalconnectors.requests.ConnectionOperationCollectionPage;
import com.microsoft.graph.externalconnectors.requests.ExternalGroupCollectionPage;
import com.microsoft.graph.externalconnectors.requests.ExternalItemCollectionPage;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ExternalConnection extends Entity {
    @a
    @c(alternate = {"ActivitySettings"}, value = "activitySettings")

    /* renamed from: d  reason: collision with root package name */
    public ActivitySettings f30495d;
    @a
    @c(alternate = {"Configuration"}, value = "configuration")

    /* renamed from: e  reason: collision with root package name */
    public Configuration f30496e;
    @a
    @c(alternate = {"ConnectorId"}, value = "connectorId")

    /* renamed from: f  reason: collision with root package name */
    public String f30497f;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: g  reason: collision with root package name */
    public String f30498g;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: h  reason: collision with root package name */
    public String f30499h;
    @a
    @c(alternate = {"SearchSettings"}, value = "searchSettings")

    /* renamed from: i  reason: collision with root package name */
    public SearchSettings f30500i;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: j  reason: collision with root package name */
    public ConnectionState f30501j;
    @a
    @c(alternate = {"Groups"}, value = "groups")

    /* renamed from: k  reason: collision with root package name */
    public ExternalGroupCollectionPage f30502k;
    @a
    @c(alternate = {"Items"}, value = "items")

    /* renamed from: l  reason: collision with root package name */
    public ExternalItemCollectionPage f30503l;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: m  reason: collision with root package name */
    public ConnectionOperationCollectionPage f30504m;
    @a
    @c(alternate = {"Schema"}, value = "schema")

    /* renamed from: n  reason: collision with root package name */
    public Schema f30505n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("groups")) {
            this.f30502k = (ExternalGroupCollectionPage) g0Var.b(kVar.s("groups"), ExternalGroupCollectionPage.class);
        }
        if (kVar.v("items")) {
            this.f30503l = (ExternalItemCollectionPage) g0Var.b(kVar.s("items"), ExternalItemCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f30504m = (ConnectionOperationCollectionPage) g0Var.b(kVar.s("operations"), ConnectionOperationCollectionPage.class);
        }
    }
}
