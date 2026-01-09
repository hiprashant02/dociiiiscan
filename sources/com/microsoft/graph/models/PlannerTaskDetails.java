package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PlannerTaskDetails extends Entity {
    @a
    @c(alternate = {"Checklist"}, value = "checklist")

    /* renamed from: d  reason: collision with root package name */
    public PlannerChecklistItems f35829d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f35830e;
    @a
    @c(alternate = {"PreviewType"}, value = "previewType")

    /* renamed from: f  reason: collision with root package name */
    public PlannerPreviewType f35831f;
    @a
    @c(alternate = {"References"}, value = "references")

    /* renamed from: g  reason: collision with root package name */
    public PlannerExternalReferences f35832g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
