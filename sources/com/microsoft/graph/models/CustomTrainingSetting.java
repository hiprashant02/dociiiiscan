package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomTrainingSetting extends TrainingSetting {
    @a
    @c(alternate = {"AssignedTo"}, value = "assignedTo")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<TrainingAssignedTo> f32705d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f32706e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f32707f;
    @a
    @c(alternate = {"DurationInMinutes"}, value = "durationInMinutes")

    /* renamed from: g  reason: collision with root package name */
    public Integer f32708g;
    @a
    @c(alternate = {"Url"}, value = "url")

    /* renamed from: h  reason: collision with root package name */
    public String f32709h;

    @Override // com.microsoft.graph.models.TrainingSetting, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
