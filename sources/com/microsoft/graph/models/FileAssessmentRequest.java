package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.uc;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FileAssessmentRequest extends ThreatAssessmentRequest {
    @a
    @c(alternate = {"ContentData"}, value = "contentData")

    /* renamed from: l  reason: collision with root package name */
    public String f33794l;
    @a
    @c(alternate = {"FileName"}, value = uc.c.f27944b)

    /* renamed from: m  reason: collision with root package name */
    public String f33795m;

    @Override // com.microsoft.graph.models.ThreatAssessmentRequest, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
