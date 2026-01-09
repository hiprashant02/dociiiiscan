package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LoginPageTextVisibilitySettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34550a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34551b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"HideAccountResetCredentials"}, value = "hideAccountResetCredentials")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34552c;
    @a
    @c(alternate = {"HideCannotAccessYourAccount"}, value = "hideCannotAccessYourAccount")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34553d;
    @a
    @c(alternate = {"HideForgotMyPassword"}, value = "hideForgotMyPassword")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f34554e;
    @a
    @c(alternate = {"HidePrivacyAndCookies"}, value = "hidePrivacyAndCookies")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f34555f;
    @a
    @c(alternate = {"HideResetItNow"}, value = "hideResetItNow")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f34556g;
    @a
    @c(alternate = {"HideTermsOfUse"}, value = "hideTermsOfUse")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f34557h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34551b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
