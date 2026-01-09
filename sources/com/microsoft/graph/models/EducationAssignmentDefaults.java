package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import jg.d;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationAssignmentDefaults extends Entity {
    @a
    @c(alternate = {"AddedStudentAction"}, value = "addedStudentAction")

    /* renamed from: d  reason: collision with root package name */
    public EducationAddedStudentAction f33425d;
    @a
    @c(alternate = {"AddToCalendarAction"}, value = "addToCalendarAction")

    /* renamed from: e  reason: collision with root package name */
    public EducationAddToCalendarOptions f33426e;
    @a
    @c(alternate = {"DueTime"}, value = "dueTime")

    /* renamed from: f  reason: collision with root package name */
    public d f33427f;
    @a
    @c(alternate = {"NotificationChannelUrl"}, value = "notificationChannelUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f33428g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
