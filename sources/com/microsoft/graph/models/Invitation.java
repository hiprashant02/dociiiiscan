package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Invitation extends Entity {
    @a
    @c(alternate = {"InvitedUserDisplayName"}, value = "invitedUserDisplayName")

    /* renamed from: d  reason: collision with root package name */
    public String f34117d;
    @a
    @c(alternate = {"InvitedUserEmailAddress"}, value = "invitedUserEmailAddress")

    /* renamed from: e  reason: collision with root package name */
    public String f34118e;
    @a
    @c(alternate = {"InvitedUserMessageInfo"}, value = "invitedUserMessageInfo")

    /* renamed from: f  reason: collision with root package name */
    public InvitedUserMessageInfo f34119f;
    @a
    @c(alternate = {"InvitedUserType"}, value = "invitedUserType")

    /* renamed from: g  reason: collision with root package name */
    public String f34120g;
    @a
    @c(alternate = {"InviteRedeemUrl"}, value = "inviteRedeemUrl")

    /* renamed from: h  reason: collision with root package name */
    public String f34121h;
    @a
    @c(alternate = {"InviteRedirectUrl"}, value = "inviteRedirectUrl")

    /* renamed from: i  reason: collision with root package name */
    public String f34122i;
    @a
    @c(alternate = {"ResetRedemption"}, value = "resetRedemption")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f34123j;
    @a
    @c(alternate = {"SendInvitationMessage"}, value = "sendInvitationMessage")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f34124k;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: l  reason: collision with root package name */
    public String f34125l;
    @a
    @c(alternate = {"InvitedUser"}, value = "invitedUser")

    /* renamed from: m  reason: collision with root package name */
    public User f34126m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
