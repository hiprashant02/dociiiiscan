package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.CalendarCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CalendarGroup extends Entity {
    @a
    @c(alternate = {"ChangeKey"}, value = "changeKey")

    /* renamed from: d  reason: collision with root package name */
    public String f31997d;
    @a
    @c(alternate = {"ClassId"}, value = "classId")

    /* renamed from: e  reason: collision with root package name */
    public UUID f31998e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f31999f;
    @a
    @c(alternate = {"Calendars"}, value = "calendars")

    /* renamed from: g  reason: collision with root package name */
    public CalendarCollectionPage f32000g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("calendars")) {
            this.f32000g = (CalendarCollectionPage) g0Var.b(kVar.s("calendars"), CalendarCollectionPage.class);
        }
    }
}
