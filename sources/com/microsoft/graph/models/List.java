package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ColumnDefinitionCollectionPage;
import com.microsoft.graph.requests.ContentTypeCollectionPage;
import com.microsoft.graph.requests.ListItemCollectionPage;
import com.microsoft.graph.requests.RichLongRunningOperationCollectionPage;
import com.microsoft.graph.requests.SubscriptionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class List extends BaseItem {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: o  reason: collision with root package name */
    public String f34478o;
    @a
    @c(alternate = {"List"}, value = "list")

    /* renamed from: p  reason: collision with root package name */
    public ListInfo f34479p;
    @a
    @c(alternate = {"SharepointIds"}, value = "sharepointIds")

    /* renamed from: q  reason: collision with root package name */
    public SharepointIds f34480q;
    @a
    @c(alternate = {"System"}, value = "system")

    /* renamed from: r  reason: collision with root package name */
    public SystemFacet f34481r;
    @a
    @c(alternate = {"Columns"}, value = "columns")

    /* renamed from: s  reason: collision with root package name */
    public ColumnDefinitionCollectionPage f34482s;
    @a
    @c(alternate = {"ContentTypes"}, value = "contentTypes")

    /* renamed from: t  reason: collision with root package name */
    public ContentTypeCollectionPage f34483t;
    @a
    @c(alternate = {"Drive"}, value = "drive")

    /* renamed from: u  reason: collision with root package name */
    public Drive f34484u;
    @a
    @c(alternate = {"Items"}, value = "items")

    /* renamed from: v  reason: collision with root package name */
    public ListItemCollectionPage f34485v;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: w  reason: collision with root package name */
    public RichLongRunningOperationCollectionPage f34486w;
    @a
    @c(alternate = {"Subscriptions"}, value = "subscriptions")

    /* renamed from: x  reason: collision with root package name */
    public SubscriptionCollectionPage f34487x;

    @Override // com.microsoft.graph.models.BaseItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("columns")) {
            this.f34482s = (ColumnDefinitionCollectionPage) g0Var.b(kVar.s("columns"), ColumnDefinitionCollectionPage.class);
        }
        if (kVar.v("contentTypes")) {
            this.f34483t = (ContentTypeCollectionPage) g0Var.b(kVar.s("contentTypes"), ContentTypeCollectionPage.class);
        }
        if (kVar.v("items")) {
            this.f34485v = (ListItemCollectionPage) g0Var.b(kVar.s("items"), ListItemCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f34486w = (RichLongRunningOperationCollectionPage) g0Var.b(kVar.s("operations"), RichLongRunningOperationCollectionPage.class);
        }
        if (kVar.v("subscriptions")) {
            this.f34487x = (SubscriptionCollectionPage) g0Var.b(kVar.s("subscriptions"), SubscriptionCollectionPage.class);
        }
    }
}
