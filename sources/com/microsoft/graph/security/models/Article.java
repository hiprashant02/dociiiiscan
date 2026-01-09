package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.security.requests.ArticleIndicatorCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Article extends Entity {
    @a
    @c(alternate = {"Body"}, value = b9.h.E0)

    /* renamed from: d  reason: collision with root package name */
    public FormattedContent f39418d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f39419e;
    @a
    @c(alternate = {"ImageUrl"}, value = "imageUrl")

    /* renamed from: f  reason: collision with root package name */
    public String f39420f;
    @a
    @c(alternate = {"IsFeatured"}, value = "isFeatured")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f39421g;
    @a
    @c(alternate = {"LastUpdatedDateTime"}, value = "lastUpdatedDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f39422h;
    @a
    @c(alternate = {"Summary"}, value = "summary")

    /* renamed from: i  reason: collision with root package name */
    public FormattedContent f39423i;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)

    /* renamed from: j  reason: collision with root package name */
    public List<String> f39424j;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: k  reason: collision with root package name */
    public String f39425k;

    /* renamed from: l  reason: collision with root package name */
    public ArticleIndicatorCollectionPage f39426l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("indicators")) {
            this.f39426l = (ArticleIndicatorCollectionPage) g0Var.b(kVar.s("indicators"), ArticleIndicatorCollectionPage.class);
        }
    }
}
