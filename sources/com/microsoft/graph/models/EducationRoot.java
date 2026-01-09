package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.EducationClassCollectionPage;
import com.microsoft.graph.requests.EducationSchoolCollectionPage;
import com.microsoft.graph.requests.EducationUserCollectionPage;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationRoot implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33511a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33512b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Classes"}, value = "classes")

    /* renamed from: c  reason: collision with root package name */
    public EducationClassCollectionPage f33513c;
    @a
    @c(alternate = {"Me"}, value = "me")

    /* renamed from: d  reason: collision with root package name */
    public EducationUser f33514d;
    @a
    @c(alternate = {"Schools"}, value = "schools")

    /* renamed from: e  reason: collision with root package name */
    public EducationSchoolCollectionPage f33515e;
    @a
    @c(alternate = {"Users"}, value = "users")

    /* renamed from: f  reason: collision with root package name */
    public EducationUserCollectionPage f33516f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33512b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("classes")) {
            this.f33513c = (EducationClassCollectionPage) g0Var.b(kVar.s("classes"), EducationClassCollectionPage.class);
        }
        if (kVar.v("schools")) {
            this.f33515e = (EducationSchoolCollectionPage) g0Var.b(kVar.s("schools"), EducationSchoolCollectionPage.class);
        }
        if (kVar.v("users")) {
            this.f33516f = (EducationUserCollectionPage) g0Var.b(kVar.s("users"), EducationUserCollectionPage.class);
        }
    }
}
