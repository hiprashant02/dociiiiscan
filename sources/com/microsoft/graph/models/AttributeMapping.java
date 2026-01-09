package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxEvent;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AttributeMapping implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31537a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31538b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DefaultValue"}, value = "defaultValue")

    /* renamed from: c  reason: collision with root package name */
    public String f31539c;
    @a
    @c(alternate = {"ExportMissingReferences"}, value = "exportMissingReferences")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f31540d;
    @a
    @c(alternate = {"FlowBehavior"}, value = "flowBehavior")

    /* renamed from: e  reason: collision with root package name */
    public AttributeFlowBehavior f31541e;
    @a
    @c(alternate = {"FlowType"}, value = "flowType")

    /* renamed from: f  reason: collision with root package name */
    public AttributeFlowType f31542f;
    @a
    @c(alternate = {"MatchingPriority"}, value = "matchingPriority")

    /* renamed from: g  reason: collision with root package name */
    public Integer f31543g;
    @a
    @c(alternate = {"Source"}, value = BoxEvent.FIELD_SOURCE)

    /* renamed from: h  reason: collision with root package name */
    public AttributeMappingSource f31544h;
    @a
    @c(alternate = {"TargetAttributeName"}, value = "targetAttributeName")

    /* renamed from: i  reason: collision with root package name */
    public String f31545i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31538b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
