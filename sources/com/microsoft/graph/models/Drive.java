package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.DriveItemCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Drive extends BaseItem {
    @a
    @c(alternate = {"DriveType"}, value = "driveType")

    /* renamed from: o  reason: collision with root package name */
    public String f33350o;
    @a
    @c(alternate = {"Owner"}, value = "owner")

    /* renamed from: p  reason: collision with root package name */
    public IdentitySet f33351p;
    @a
    @c(alternate = {"Quota"}, value = "quota")

    /* renamed from: q  reason: collision with root package name */
    public Quota f33352q;
    @a
    @c(alternate = {"SharePointIds"}, value = "sharePointIds")

    /* renamed from: r  reason: collision with root package name */
    public SharepointIds f33353r;
    @a
    @c(alternate = {"System"}, value = "system")

    /* renamed from: s  reason: collision with root package name */
    public SystemFacet f33354s;
    @a
    @c(alternate = {"Bundles"}, value = "bundles")

    /* renamed from: t  reason: collision with root package name */
    public DriveItemCollectionPage f33355t;
    @a
    @c(alternate = {"Following"}, value = "following")

    /* renamed from: u  reason: collision with root package name */
    public DriveItemCollectionPage f33356u;
    @a
    @c(alternate = {"Items"}, value = "items")

    /* renamed from: v  reason: collision with root package name */
    public DriveItemCollectionPage f33357v;
    @a
    @c(alternate = {"List"}, value = "list")

    /* renamed from: w  reason: collision with root package name */
    public List f33358w;
    @a
    @c(alternate = {"Root"}, value = "root")

    /* renamed from: x  reason: collision with root package name */
    public DriveItem f33359x;
    @a
    @c(alternate = {"Special"}, value = "special")

    /* renamed from: y  reason: collision with root package name */
    public DriveItemCollectionPage f33360y;

    @Override // com.microsoft.graph.models.BaseItem, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("bundles")) {
            this.f33355t = (DriveItemCollectionPage) g0Var.b(kVar.s("bundles"), DriveItemCollectionPage.class);
        }
        if (kVar.v("following")) {
            this.f33356u = (DriveItemCollectionPage) g0Var.b(kVar.s("following"), DriveItemCollectionPage.class);
        }
        if (kVar.v("items")) {
            this.f33357v = (DriveItemCollectionPage) g0Var.b(kVar.s("items"), DriveItemCollectionPage.class);
        }
        if (kVar.v("special")) {
            this.f33360y = (DriveItemCollectionPage) g0Var.b(kVar.s("special"), DriveItemCollectionPage.class);
        }
    }
}
