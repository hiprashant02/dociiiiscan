package com.microsoft.graph.identitygovernance.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.models.Entity;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TaskDefinition extends Entity {
    @a
    @c(alternate = {"Category"}, value = "category")

    /* renamed from: d  reason: collision with root package name */
    public EnumSet<LifecycleTaskCategory> f30626d;
    @a
    @c(alternate = {"ContinueOnError"}, value = "continueOnError")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f30627e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f30628f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f30629g;
    @a
    @c(alternate = {"Parameters"}, value = "parameters")

    /* renamed from: h  reason: collision with root package name */
    public List<Parameter> f30630h;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: i  reason: collision with root package name */
    public Integer f30631i;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
