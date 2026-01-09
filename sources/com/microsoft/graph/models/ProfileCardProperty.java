package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ProfileCardProperty extends Entity {
    @a
    @c(alternate = {"Annotations"}, value = "annotations")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<ProfileCardAnnotation> f36180d;
    @a
    @c(alternate = {"DirectoryPropertyName"}, value = "directoryPropertyName")

    /* renamed from: e  reason: collision with root package name */
    public String f36181e;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
