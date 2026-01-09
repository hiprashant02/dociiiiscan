package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxComment;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BrowserSiteHistory implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31939a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31940b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowRedirect"}, value = "allowRedirect")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f31941c;
    @a
    @c(alternate = {"Comment"}, value = BoxComment.TYPE)

    /* renamed from: d  reason: collision with root package name */
    public String f31942d;
    @a
    @c(alternate = {"CompatibilityMode"}, value = "compatibilityMode")

    /* renamed from: e  reason: collision with root package name */
    public BrowserSiteCompatibilityMode f31943e;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: f  reason: collision with root package name */
    public IdentitySet f31944f;
    @a
    @c(alternate = {"MergeType"}, value = "mergeType")

    /* renamed from: g  reason: collision with root package name */
    public BrowserSiteMergeType f31945g;
    @a
    @c(alternate = {"PublishedDateTime"}, value = "publishedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f31946h;
    @a
    @c(alternate = {"TargetEnvironment"}, value = "targetEnvironment")

    /* renamed from: i  reason: collision with root package name */
    public BrowserSiteTargetEnvironment f31947i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31940b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
