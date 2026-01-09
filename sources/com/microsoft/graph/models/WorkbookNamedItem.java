package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxComment;
import com.google.gson.i;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WorkbookNamedItem extends Entity {
    @a
    @c(alternate = {"Comment"}, value = BoxComment.TYPE)

    /* renamed from: d  reason: collision with root package name */
    public String f39197d;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: e  reason: collision with root package name */
    public String f39198e;
    @a
    @c(alternate = {"Scope"}, value = "scope")

    /* renamed from: f  reason: collision with root package name */
    public String f39199f;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: g  reason: collision with root package name */
    public String f39200g;
    @a
    @c(alternate = {"Value"}, value = "value")

    /* renamed from: h  reason: collision with root package name */
    public i f39201h;
    @a
    @c(alternate = {"Visible"}, value = "visible")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f39202i;
    @a
    @c(alternate = {"Worksheet"}, value = "worksheet")

    /* renamed from: j  reason: collision with root package name */
    public WorkbookWorksheet f39203j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
