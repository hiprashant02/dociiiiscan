package com.microsoft.graph.externalconnectors.models;

import com.google.gson.i;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DisplayTemplate implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30482a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30483b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: c  reason: collision with root package name */
    public String f30484c;
    @a
    @c(alternate = {"Layout"}, value = "layout")

    /* renamed from: d  reason: collision with root package name */
    public i f30485d;
    @a
    @c(alternate = {"Priority"}, value = "priority")

    /* renamed from: e  reason: collision with root package name */
    public Integer f30486e;
    @a
    @c(alternate = {"Rules"}, value = "rules")

    /* renamed from: f  reason: collision with root package name */
    public List<PropertyRule> f30487f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30483b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
