package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationTeacher implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33572a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33573b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: c  reason: collision with root package name */
    public String f33574c;
    @a
    @c(alternate = {"TeacherNumber"}, value = "teacherNumber")

    /* renamed from: d  reason: collision with root package name */
    public String f33575d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33573b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
