package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.BrowserSharedCookieCollectionPage;
import com.microsoft.graph.requests.BrowserSiteCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BrowserSiteList extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f31948d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f31949e;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f31950f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f31951g;
    @a
    @c(alternate = {"PublishedBy"}, value = "publishedBy")

    /* renamed from: h  reason: collision with root package name */
    public IdentitySet f31952h;
    @a
    @c(alternate = {"PublishedDateTime"}, value = "publishedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f31953i;
    @a
    @c(alternate = {"Revision"}, value = "revision")

    /* renamed from: j  reason: collision with root package name */
    public String f31954j;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: k  reason: collision with root package name */
    public BrowserSiteListStatus f31955k;
    @a
    @c(alternate = {"SharedCookies"}, value = "sharedCookies")

    /* renamed from: l  reason: collision with root package name */
    public BrowserSharedCookieCollectionPage f31956l;
    @a
    @c(alternate = {"Sites"}, value = "sites")

    /* renamed from: m  reason: collision with root package name */
    public BrowserSiteCollectionPage f31957m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("sharedCookies")) {
            this.f31956l = (BrowserSharedCookieCollectionPage) g0Var.b(kVar.s("sharedCookies"), BrowserSharedCookieCollectionPage.class);
        }
        if (kVar.v("sites")) {
            this.f31957m = (BrowserSiteCollectionPage) g0Var.b(kVar.s("sites"), BrowserSiteCollectionPage.class);
        }
    }
}
