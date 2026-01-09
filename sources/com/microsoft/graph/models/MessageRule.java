package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MessageRule extends Entity {
    @a
    @c(alternate = {"Actions"}, value = "actions")

    /* renamed from: d  reason: collision with root package name */
    public MessageRuleActions f34983d;
    @a
    @c(alternate = {"Conditions"}, value = "conditions")

    /* renamed from: e  reason: collision with root package name */
    public MessageRulePredicates f34984e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f34985f;
    @a
    @c(alternate = {"Exceptions"}, value = "exceptions")

    /* renamed from: g  reason: collision with root package name */
    public MessageRulePredicates f34986g;
    @a
    @c(alternate = {"HasError"}, value = "hasError")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f34987h;
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f34988i;
    @a
    @c(alternate = {"IsReadOnly"}, value = "isReadOnly")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f34989j;
    @a
    @c(alternate = {"Sequence"}, value = "sequence")

    /* renamed from: k  reason: collision with root package name */
    public Integer f34990k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
