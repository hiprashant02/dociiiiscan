package com.microsoft.graph.identitygovernance.models;

import com.google.gson.k;
import com.microsoft.graph.models.CustomExtensionData;
import com.microsoft.graph.models.User;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CustomTaskExtensionCalloutData extends CustomExtensionData {
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: c  reason: collision with root package name */
    public User f30577c;
    @a
    @c(alternate = {"Task"}, value = "task")

    /* renamed from: d  reason: collision with root package name */
    public Task f30578d;
    @a
    @c(alternate = {"TaskProcessingresult"}, value = "taskProcessingresult")

    /* renamed from: e  reason: collision with root package name */
    public TaskProcessingResult f30579e;
    @a
    @c(alternate = {"Workflow"}, value = "workflow")

    /* renamed from: f  reason: collision with root package name */
    public Workflow f30580f;

    @Override // com.microsoft.graph.models.CustomExtensionData, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
