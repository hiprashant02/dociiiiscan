package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TextColumn implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37773a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37774b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowMultipleLines"}, value = "allowMultipleLines")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f37775c;
    @a
    @c(alternate = {"AppendChangesToExistingText"}, value = "appendChangesToExistingText")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f37776d;
    @a
    @c(alternate = {"LinesForEditing"}, value = "linesForEditing")

    /* renamed from: e  reason: collision with root package name */
    public Integer f37777e;
    @a
    @c(alternate = {"MaxLength"}, value = "maxLength")

    /* renamed from: f  reason: collision with root package name */
    public Integer f37778f;
    @a
    @c(alternate = {"TextType"}, value = "textType")

    /* renamed from: g  reason: collision with root package name */
    public String f37779g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37774b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
