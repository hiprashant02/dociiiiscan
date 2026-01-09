package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentRequestCallbackData extends CustomExtensionData {
    @a
    @c(alternate = {"CustomExtensionStageInstanceDetail"}, value = "customExtensionStageInstanceDetail")

    /* renamed from: c  reason: collision with root package name */
    public String f30796c;
    @a
    @c(alternate = {"CustomExtensionStageInstanceId"}, value = "customExtensionStageInstanceId")

    /* renamed from: d  reason: collision with root package name */
    public String f30797d;
    @a
    @c(alternate = {"Stage"}, value = b9.h.f23640q)

    /* renamed from: e  reason: collision with root package name */
    public AccessPackageCustomExtensionStage f30798e;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: f  reason: collision with root package name */
    public String f30799f;

    @Override // com.microsoft.graph.models.CustomExtensionData, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
