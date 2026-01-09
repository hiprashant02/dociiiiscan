package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationCourse implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33465a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33466b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CourseNumber"}, value = "courseNumber")

    /* renamed from: c  reason: collision with root package name */
    public String f33467c;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f33468d;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: e  reason: collision with root package name */
    public String f33469e;
    @a
    @c(alternate = {"ExternalId"}, value = "externalId")

    /* renamed from: f  reason: collision with root package name */
    public String f33470f;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: g  reason: collision with root package name */
    public String f33471g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33466b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
