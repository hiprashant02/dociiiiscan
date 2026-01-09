package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import jg.b;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationStudent implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33544a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33545b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BirthDate"}, value = "birthDate")

    /* renamed from: c  reason: collision with root package name */
    public b f33546c;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: d  reason: collision with root package name */
    public String f33547d;
    @a
    @c(alternate = {"Gender"}, value = IDToken.GENDER)

    /* renamed from: e  reason: collision with root package name */
    public EducationGender f33548e;
    @a
    @c(alternate = {"Grade"}, value = "grade")

    /* renamed from: f  reason: collision with root package name */
    public String f33549f;
    @a
    @c(alternate = {"GraduationYear"}, value = "graduationYear")

    /* renamed from: g  reason: collision with root package name */
    public String f33550g;
    @a
    @c(alternate = {"StudentNumber"}, value = "studentNumber")

    /* renamed from: h  reason: collision with root package name */
    public String f33551h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33545b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
