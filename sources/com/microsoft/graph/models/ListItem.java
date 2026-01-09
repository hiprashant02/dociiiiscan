package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DocumentSetVersionCollectionPage;
import com.microsoft.graph.requests.ListItemVersionCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ListItem extends BaseItem {
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: o  reason: collision with root package name */
    public ContentTypeInfo f34493o;
    @a
    @c(alternate = {"SharepointIds"}, value = "sharepointIds")

    /* renamed from: p  reason: collision with root package name */
    public SharepointIds f34494p;
    @a
    @c(alternate = {"Analytics"}, value = "analytics")

    /* renamed from: q  reason: collision with root package name */
    public ItemAnalytics f34495q;
    @a
    @c(alternate = {"DocumentSetVersions"}, value = "documentSetVersions")

    /* renamed from: r  reason: collision with root package name */
    public DocumentSetVersionCollectionPage f34496r;
    @a
    @c(alternate = {"DriveItem"}, value = "driveItem")

    /* renamed from: s  reason: collision with root package name */
    public DriveItem f34497s;
    @a
    @c(alternate = {"Fields"}, value = "fields")

    /* renamed from: t  reason: collision with root package name */
    public FieldValueSet f34498t;
    @a
    @c(alternate = {"Versions"}, value = "versions")

    /* renamed from: u  reason: collision with root package name */
    public ListItemVersionCollectionPage f34499u;

    @Override // com.microsoft.graph.models.BaseItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("documentSetVersions")) {
            this.f34496r = (DocumentSetVersionCollectionPage) g0Var.b(kVar.s("documentSetVersions"), DocumentSetVersionCollectionPage.class);
        }
        if (kVar.v("versions")) {
            this.f34499u = (ListItemVersionCollectionPage) g0Var.b(kVar.s("versions"), ListItemVersionCollectionPage.class);
        }
    }
}
