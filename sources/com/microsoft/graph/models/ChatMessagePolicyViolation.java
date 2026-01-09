package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ChatMessagePolicyViolation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32237a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32238b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DlpAction"}, value = "dlpAction")

    /* renamed from: c  reason: collision with root package name */
    public EnumSet<ChatMessagePolicyViolationDlpActionTypes> f32239c;
    @a
    @c(alternate = {"JustificationText"}, value = "justificationText")

    /* renamed from: d  reason: collision with root package name */
    public String f32240d;
    @a
    @c(alternate = {"PolicyTip"}, value = "policyTip")

    /* renamed from: e  reason: collision with root package name */
    public ChatMessagePolicyViolationPolicyTip f32241e;
    @a
    @c(alternate = {"UserAction"}, value = "userAction")

    /* renamed from: f  reason: collision with root package name */
    public EnumSet<ChatMessagePolicyViolationUserActionTypes> f32242f;
    @a
    @c(alternate = {"VerdictDetails"}, value = "verdictDetails")

    /* renamed from: g  reason: collision with root package name */
    public EnumSet<ChatMessagePolicyViolationVerdictDetailsTypes> f32243g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32238b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
