package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.BaseItemCollectionPage;
import com.microsoft.graph.requests.ColumnDefinitionCollectionPage;
import com.microsoft.graph.requests.ContentTypeCollectionPage;
import com.microsoft.graph.requests.DriveCollectionPage;
import com.microsoft.graph.requests.ListCollectionPage;
import com.microsoft.graph.requests.PermissionCollectionPage;
import com.microsoft.graph.requests.RichLongRunningOperationCollectionPage;
import com.microsoft.graph.requests.SiteCollectionPage;
import com.microsoft.graph.serializer.g0;
import com.microsoft.graph.termstore.models.Store;
import com.microsoft.graph.termstore.requests.StoreCollectionPage;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Site extends BaseItem {
    @a
    @c(alternate = {"Items"}, value = "items")
    public BaseItemCollectionPage A;
    @a
    @c(alternate = {"Lists"}, value = "lists")
    public ListCollectionPage B;
    @a
    @c(alternate = {"Operations"}, value = "operations")
    public RichLongRunningOperationCollectionPage C;
    @a
    @c(alternate = {"Permissions"}, value = "permissions")
    public PermissionCollectionPage D;
    @a
    @c(alternate = {"Sites"}, value = "sites")
    public SiteCollectionPage E;
    @a
    @c(alternate = {"TermStore"}, value = "termStore")
    public Store F;
    @a
    @c(alternate = {"TermStores"}, value = "termStores")
    public StoreCollectionPage G;
    @a
    @c(alternate = {"Onenote"}, value = "onenote")
    public Onenote H;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: o  reason: collision with root package name */
    public String f37211o;
    @a
    @c(alternate = {"Error"}, value = "error")

    /* renamed from: p  reason: collision with root package name */
    public PublicError f37212p;
    @a
    @c(alternate = {"IsPersonalSite"}, value = "isPersonalSite")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f37213q;
    @a
    @c(alternate = {"Root"}, value = "root")

    /* renamed from: r  reason: collision with root package name */
    public Root f37214r;
    @a
    @c(alternate = {"SharepointIds"}, value = "sharepointIds")

    /* renamed from: s  reason: collision with root package name */
    public SharepointIds f37215s;
    @a
    @c(alternate = {"SiteCollection"}, value = "siteCollection")

    /* renamed from: t  reason: collision with root package name */
    public SiteCollection f37216t;
    @a
    @c(alternate = {"Analytics"}, value = "analytics")

    /* renamed from: u  reason: collision with root package name */
    public ItemAnalytics f37217u;
    @a
    @c(alternate = {"Columns"}, value = "columns")

    /* renamed from: v  reason: collision with root package name */
    public ColumnDefinitionCollectionPage f37218v;
    @a
    @c(alternate = {"ContentTypes"}, value = "contentTypes")

    /* renamed from: w  reason: collision with root package name */
    public ContentTypeCollectionPage f37219w;
    @a
    @c(alternate = {"Drive"}, value = "drive")

    /* renamed from: x  reason: collision with root package name */
    public Drive f37220x;
    @a
    @c(alternate = {"Drives"}, value = "drives")

    /* renamed from: y  reason: collision with root package name */
    public DriveCollectionPage f37221y;

    /* renamed from: z  reason: collision with root package name */
    public ColumnDefinitionCollectionPage f37222z;

    @Override // com.microsoft.graph.models.BaseItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("columns")) {
            this.f37218v = (ColumnDefinitionCollectionPage) g0Var.b(kVar.s("columns"), ColumnDefinitionCollectionPage.class);
        }
        if (kVar.v("contentTypes")) {
            this.f37219w = (ContentTypeCollectionPage) g0Var.b(kVar.s("contentTypes"), ContentTypeCollectionPage.class);
        }
        if (kVar.v("drives")) {
            this.f37221y = (DriveCollectionPage) g0Var.b(kVar.s("drives"), DriveCollectionPage.class);
        }
        if (kVar.v("externalColumns")) {
            this.f37222z = (ColumnDefinitionCollectionPage) g0Var.b(kVar.s("externalColumns"), ColumnDefinitionCollectionPage.class);
        }
        if (kVar.v("items")) {
            this.A = (BaseItemCollectionPage) g0Var.b(kVar.s("items"), BaseItemCollectionPage.class);
        }
        if (kVar.v("lists")) {
            this.B = (ListCollectionPage) g0Var.b(kVar.s("lists"), ListCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.C = (RichLongRunningOperationCollectionPage) g0Var.b(kVar.s("operations"), RichLongRunningOperationCollectionPage.class);
        }
        if (kVar.v("permissions")) {
            this.D = (PermissionCollectionPage) g0Var.b(kVar.s("permissions"), PermissionCollectionPage.class);
        }
        if (kVar.v("sites")) {
            this.E = (SiteCollectionPage) g0Var.b(kVar.s("sites"), SiteCollectionPage.class);
        }
        if (kVar.v("termStores")) {
            this.G = (StoreCollectionPage) g0Var.b(kVar.s("termStores"), StoreCollectionPage.class);
        }
    }
}
