package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.AuthenticationMethodCollectionPage;
import com.microsoft.graph.requests.EmailAuthenticationMethodCollectionPage;
import com.microsoft.graph.requests.Fido2AuthenticationMethodCollectionPage;
import com.microsoft.graph.requests.LongRunningOperationCollectionPage;
import com.microsoft.graph.requests.MicrosoftAuthenticatorAuthenticationMethodCollectionPage;
import com.microsoft.graph.requests.PasswordAuthenticationMethodCollectionPage;
import com.microsoft.graph.requests.PhoneAuthenticationMethodCollectionPage;
import com.microsoft.graph.requests.SoftwareOathAuthenticationMethodCollectionPage;
import com.microsoft.graph.requests.TemporaryAccessPassAuthenticationMethodCollectionPage;
import com.microsoft.graph.requests.WindowsHelloForBusinessAuthenticationMethodCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Authentication extends Entity {
    @a
    @c(alternate = {"EmailMethods"}, value = "emailMethods")

    /* renamed from: d  reason: collision with root package name */
    public EmailAuthenticationMethodCollectionPage f31631d;
    @a
    @c(alternate = {"Fido2Methods"}, value = "fido2Methods")

    /* renamed from: e  reason: collision with root package name */
    public Fido2AuthenticationMethodCollectionPage f31632e;
    @a
    @c(alternate = {"Methods"}, value = "methods")

    /* renamed from: f  reason: collision with root package name */
    public AuthenticationMethodCollectionPage f31633f;
    @a
    @c(alternate = {"MicrosoftAuthenticatorMethods"}, value = "microsoftAuthenticatorMethods")

    /* renamed from: g  reason: collision with root package name */
    public MicrosoftAuthenticatorAuthenticationMethodCollectionPage f31634g;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: h  reason: collision with root package name */
    public LongRunningOperationCollectionPage f31635h;
    @a
    @c(alternate = {"PasswordMethods"}, value = "passwordMethods")

    /* renamed from: i  reason: collision with root package name */
    public PasswordAuthenticationMethodCollectionPage f31636i;
    @a
    @c(alternate = {"PhoneMethods"}, value = "phoneMethods")

    /* renamed from: j  reason: collision with root package name */
    public PhoneAuthenticationMethodCollectionPage f31637j;
    @a
    @c(alternate = {"SoftwareOathMethods"}, value = "softwareOathMethods")

    /* renamed from: k  reason: collision with root package name */
    public SoftwareOathAuthenticationMethodCollectionPage f31638k;
    @a
    @c(alternate = {"TemporaryAccessPassMethods"}, value = "temporaryAccessPassMethods")

    /* renamed from: l  reason: collision with root package name */
    public TemporaryAccessPassAuthenticationMethodCollectionPage f31639l;
    @a
    @c(alternate = {"WindowsHelloForBusinessMethods"}, value = "windowsHelloForBusinessMethods")

    /* renamed from: m  reason: collision with root package name */
    public WindowsHelloForBusinessAuthenticationMethodCollectionPage f31640m;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("emailMethods")) {
            this.f31631d = (EmailAuthenticationMethodCollectionPage) g0Var.b(kVar.s("emailMethods"), EmailAuthenticationMethodCollectionPage.class);
        }
        if (kVar.v("fido2Methods")) {
            this.f31632e = (Fido2AuthenticationMethodCollectionPage) g0Var.b(kVar.s("fido2Methods"), Fido2AuthenticationMethodCollectionPage.class);
        }
        if (kVar.v("methods")) {
            this.f31633f = (AuthenticationMethodCollectionPage) g0Var.b(kVar.s("methods"), AuthenticationMethodCollectionPage.class);
        }
        if (kVar.v("microsoftAuthenticatorMethods")) {
            this.f31634g = (MicrosoftAuthenticatorAuthenticationMethodCollectionPage) g0Var.b(kVar.s("microsoftAuthenticatorMethods"), MicrosoftAuthenticatorAuthenticationMethodCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f31635h = (LongRunningOperationCollectionPage) g0Var.b(kVar.s("operations"), LongRunningOperationCollectionPage.class);
        }
        if (kVar.v("passwordMethods")) {
            this.f31636i = (PasswordAuthenticationMethodCollectionPage) g0Var.b(kVar.s("passwordMethods"), PasswordAuthenticationMethodCollectionPage.class);
        }
        if (kVar.v("phoneMethods")) {
            this.f31637j = (PhoneAuthenticationMethodCollectionPage) g0Var.b(kVar.s("phoneMethods"), PhoneAuthenticationMethodCollectionPage.class);
        }
        if (kVar.v("softwareOathMethods")) {
            this.f31638k = (SoftwareOathAuthenticationMethodCollectionPage) g0Var.b(kVar.s("softwareOathMethods"), SoftwareOathAuthenticationMethodCollectionPage.class);
        }
        if (kVar.v("temporaryAccessPassMethods")) {
            this.f31639l = (TemporaryAccessPassAuthenticationMethodCollectionPage) g0Var.b(kVar.s("temporaryAccessPassMethods"), TemporaryAccessPassAuthenticationMethodCollectionPage.class);
        }
        if (kVar.v("windowsHelloForBusinessMethods")) {
            this.f31640m = (WindowsHelloForBusinessAuthenticationMethodCollectionPage) g0Var.b(kVar.s("windowsHelloForBusinessMethods"), WindowsHelloForBusinessAuthenticationMethodCollectionPage.class);
        }
    }
}
