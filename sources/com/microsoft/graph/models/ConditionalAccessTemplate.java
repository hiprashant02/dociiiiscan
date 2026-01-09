package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ConditionalAccessTemplate extends Entity {
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: d  reason: collision with root package name */
    public String f32452d;
    @a
    @c(alternate = {"Details"}, value = "details")

    /* renamed from: e  reason: collision with root package name */
    public ConditionalAccessPolicyDetail f32453e;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: f  reason: collision with root package name */
    public String f32454f;
    @a
    @c(alternate = {"Scenarios"}, value = "scenarios")

    /* renamed from: g  reason: collision with root package name */
    public EnumSet<TemplateScenarios> f32455g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
