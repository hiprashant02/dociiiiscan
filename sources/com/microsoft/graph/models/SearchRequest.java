package com.microsoft.graph.models;

import com.google.android.gms.actions.SearchIntents;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SearchRequest implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36729a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36730b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AggregationFilters"}, value = "aggregationFilters")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f36731c;
    @a
    @c(alternate = {"Aggregations"}, value = "aggregations")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<AggregationOption> f36732d;
    @a
    @c(alternate = {"CollapseProperties"}, value = "collapseProperties")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<CollapseProperty> f36733e;
    @a
    @c(alternate = {"ContentSources"}, value = "contentSources")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f36734f;
    @a
    @c(alternate = {"EnableTopResults"}, value = "enableTopResults")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f36735g;
    @a
    @c(alternate = {"EntityTypes"}, value = "entityTypes")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<EntityType> f36736h;
    @a
    @c(alternate = {"Fields"}, value = "fields")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<String> f36737i;
    @a
    @c(alternate = {"From"}, value = "from")

    /* renamed from: j  reason: collision with root package name */
    public Integer f36738j;
    @a
    @c(alternate = {"Query"}, value = SearchIntents.EXTRA_QUERY)

    /* renamed from: k  reason: collision with root package name */
    public SearchQuery f36739k;
    @a
    @c(alternate = {"QueryAlterationOptions"}, value = "queryAlterationOptions")

    /* renamed from: l  reason: collision with root package name */
    public SearchAlterationOptions f36740l;
    @a
    @c(alternate = {"Region"}, value = "region")

    /* renamed from: m  reason: collision with root package name */
    public String f36741m;
    @a
    @c(alternate = {"ResultTemplateOptions"}, value = "resultTemplateOptions")

    /* renamed from: n  reason: collision with root package name */
    public ResultTemplateOption f36742n;
    @a
    @c(alternate = {"SharePointOneDriveOptions"}, value = "sharePointOneDriveOptions")

    /* renamed from: o  reason: collision with root package name */
    public SharePointOneDriveOptions f36743o;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: p  reason: collision with root package name */
    public Integer f36744p;
    @a
    @c(alternate = {"SortProperties"}, value = "sortProperties")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<SortProperty> f36745q;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36730b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
