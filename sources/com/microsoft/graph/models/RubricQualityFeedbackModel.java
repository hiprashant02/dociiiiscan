package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RubricQualityFeedbackModel implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36611a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36612b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Feedback"}, value = "feedback")

    /* renamed from: c  reason: collision with root package name */
    public EducationItemBody f36613c;
    @a
    @c(alternate = {"QualityId"}, value = "qualityId")

    /* renamed from: d  reason: collision with root package name */
    public String f36614d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36612b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
