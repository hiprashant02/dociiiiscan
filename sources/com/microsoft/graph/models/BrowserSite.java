package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxComment;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BrowserSite extends Entity {
    @a
    @c(alternate = {"AllowRedirect"}, value = "allowRedirect")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f31927d;
    @a
    @c(alternate = {"Comment"}, value = BoxComment.TYPE)

    /* renamed from: e  reason: collision with root package name */
    public String f31928e;
    @a
    @c(alternate = {"CompatibilityMode"}, value = "compatibilityMode")

    /* renamed from: f  reason: collision with root package name */
    public BrowserSiteCompatibilityMode f31929f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f31930g;
    @a
    @c(alternate = {"DeletedDateTime"}, value = "deletedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f31931h;
    @a
    @c(alternate = {"History"}, value = "history")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<BrowserSiteHistory> f31932i;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: j  reason: collision with root package name */
    public IdentitySet f31933j;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f31934k;
    @a
    @c(alternate = {"MergeType"}, value = "mergeType")

    /* renamed from: l  reason: collision with root package name */
    public BrowserSiteMergeType f31935l;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: m  reason: collision with root package name */
    public BrowserSiteStatus f31936m;
    @a
    @c(alternate = {"TargetEnvironment"}, value = "targetEnvironment")

    /* renamed from: n  reason: collision with root package name */
    public BrowserSiteTargetEnvironment f31937n;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: o  reason: collision with root package name */
    public String f31938o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
