package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ControlScore implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32549a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32550b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ControlCategory"}, value = "controlCategory")

    /* renamed from: c  reason: collision with root package name */
    public String f32551c;
    @a
    @c(alternate = {"ControlName"}, value = "controlName")

    /* renamed from: d  reason: collision with root package name */
    public String f32552d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f32553e;
    @a
    @c(alternate = {"Score"}, value = "score")

    /* renamed from: f  reason: collision with root package name */
    public Double f32554f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32550b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
