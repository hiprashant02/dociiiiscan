package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RubricQuality implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36604a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36605b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Criteria"}, value = "criteria")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<RubricCriterion> f36606c;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public EducationItemBody f36607d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f36608e;
    @a
    @c(alternate = {"QualityId"}, value = "qualityId")

    /* renamed from: f  reason: collision with root package name */
    public String f36609f;
    @a
    @c(alternate = {"Weight"}, value = "weight")

    /* renamed from: g  reason: collision with root package name */
    public Float f36610g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36605b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
