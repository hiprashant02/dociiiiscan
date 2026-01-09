package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class GroupSetting extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f33923d;
    @a
    @c(alternate = {"TemplateId"}, value = "templateId")

    /* renamed from: e  reason: collision with root package name */
    public String f33924e;
    @a
    @c(alternate = {"Values"}, value = "values")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<SettingValue> f33925f;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
