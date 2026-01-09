package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationAssignmentGrade implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33429a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33430b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"GradedBy"}, value = "gradedBy")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f33431c;
    @a
    @c(alternate = {"GradedDateTime"}, value = "gradedDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f33432d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33430b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
