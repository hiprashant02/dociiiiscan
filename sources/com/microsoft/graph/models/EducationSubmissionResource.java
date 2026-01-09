package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationSubmissionResource extends Entity {
    @a
    @c(alternate = {"AssignmentResourceUrl"}, value = "assignmentResourceUrl")

    /* renamed from: d  reason: collision with root package name */
    public String f33570d;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: e  reason: collision with root package name */
    public EducationResource f33571e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
