package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationRubric extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f33517d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f33518e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public EducationItemBody f33519f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f33520g;
    @a
    @c(alternate = {"Grading"}, value = "grading")

    /* renamed from: h  reason: collision with root package name */
    public EducationAssignmentGradeType f33521h;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: i  reason: collision with root package name */
    public IdentitySet f33522i;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f33523j;
    @a
    @c(alternate = {"Levels"}, value = "levels")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<RubricLevel> f33524k;
    @a
    @c(alternate = {"Qualities"}, value = "qualities")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<RubricQuality> f33525l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
