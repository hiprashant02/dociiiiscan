package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AppManagementPolicyCollectionPage;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.ExtensionPropertyCollectionPage;
import com.microsoft.graph.requests.FederatedIdentityCredentialCollectionPage;
import com.microsoft.graph.requests.HomeRealmDiscoveryPolicyCollectionPage;
import com.microsoft.graph.requests.TokenIssuancePolicyCollectionPage;
import com.microsoft.graph.requests.TokenLifetimePolicyCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Application extends DirectoryObject {
    @a
    @c(alternate = {"PublicClient"}, value = "publicClient")
    public PublicClientApplication A;
    @a
    @c(alternate = {"PublisherDomain"}, value = "publisherDomain")
    public String B;
    @a
    @c(alternate = {"RequestSignatureVerification"}, value = "requestSignatureVerification")
    public RequestSignatureVerification C;
    @a
    @c(alternate = {"RequiredResourceAccess"}, value = "requiredResourceAccess")
    public java.util.List<RequiredResourceAccess> D;
    @a
    @c(alternate = {"SamlMetadataUrl"}, value = "samlMetadataUrl")
    public String E;
    @a
    @c(alternate = {"ServiceManagementReference"}, value = "serviceManagementReference")
    public String F;
    @a
    @c(alternate = {"ServicePrincipalLockConfiguration"}, value = "servicePrincipalLockConfiguration")
    public ServicePrincipalLockConfiguration G;
    @a
    @c(alternate = {"SignInAudience"}, value = "signInAudience")
    public String H;
    @a
    @c(alternate = {"Spa"}, value = "spa")
    public SpaApplication I;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)
    public java.util.List<String> J;
    @a
    @c(alternate = {"TokenEncryptionKeyId"}, value = "tokenEncryptionKeyId")
    public UUID K;
    @a
    @c(alternate = {"VerifiedPublisher"}, value = "verifiedPublisher")
    public VerifiedPublisher L;
    @a
    @c(alternate = {"Web"}, value = "web")
    public WebApplication M;
    public AppManagementPolicyCollectionPage N;
    @a
    @c(alternate = {"CreatedOnBehalfOf"}, value = "createdOnBehalfOf")
    public DirectoryObject O;
    @a
    @c(alternate = {"ExtensionProperties"}, value = "extensionProperties")
    public ExtensionPropertyCollectionPage P;
    @a
    @c(alternate = {"FederatedIdentityCredentials"}, value = "federatedIdentityCredentials")
    public FederatedIdentityCredentialCollectionPage Q;
    public HomeRealmDiscoveryPolicyCollectionPage R;
    public DirectoryObjectCollectionPage S;
    public TokenIssuancePolicyCollectionPage T;
    public TokenLifetimePolicyCollectionPage U;
    @a
    @c(alternate = {"Synchronization"}, value = "synchronization")
    public Synchronization V;
    @a
    @c(alternate = {"AddIns"}, value = "addIns")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AddIn> f31356e;
    @a
    @c(alternate = {"Api"}, value = "api")

    /* renamed from: f  reason: collision with root package name */
    public ApiApplication f31357f;
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: g  reason: collision with root package name */
    public String f31358g;
    @a
    @c(alternate = {"ApplicationTemplateId"}, value = "applicationTemplateId")

    /* renamed from: h  reason: collision with root package name */
    public String f31359h;
    @a
    @c(alternate = {"AppRoles"}, value = "appRoles")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<AppRole> f31360i;
    @a
    @c(alternate = {"Certification"}, value = "certification")

    /* renamed from: j  reason: collision with root package name */
    public Certification f31361j;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f31362k;
    @a
    @c(alternate = {"DefaultRedirectUri"}, value = "defaultRedirectUri")

    /* renamed from: l  reason: collision with root package name */
    public String f31363l;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: m  reason: collision with root package name */
    public String f31364m;
    @a
    @c(alternate = {"DisabledByMicrosoftStatus"}, value = "disabledByMicrosoftStatus")

    /* renamed from: n  reason: collision with root package name */
    public String f31365n;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: o  reason: collision with root package name */
    public String f31366o;
    @a
    @c(alternate = {"GroupMembershipClaims"}, value = "groupMembershipClaims")

    /* renamed from: p  reason: collision with root package name */
    public String f31367p;
    @a
    @c(alternate = {"IdentifierUris"}, value = "identifierUris")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<String> f31368q;
    @a
    @c(alternate = {"Info"}, value = "info")

    /* renamed from: r  reason: collision with root package name */
    public InformationalUrl f31369r;
    @a
    @c(alternate = {"IsDeviceOnlyAuthSupported"}, value = "isDeviceOnlyAuthSupported")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f31370s;
    @a
    @c(alternate = {"IsFallbackPublicClient"}, value = "isFallbackPublicClient")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f31371t;
    @a
    @c(alternate = {"KeyCredentials"}, value = "keyCredentials")

    /* renamed from: u  reason: collision with root package name */
    public java.util.List<KeyCredential> f31372u;
    @a
    @c(alternate = {"Notes"}, value = "notes")

    /* renamed from: v  reason: collision with root package name */
    public String f31373v;
    @a
    @c(alternate = {"Oauth2RequirePostResponse"}, value = "oauth2RequirePostResponse")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f31374w;
    @a
    @c(alternate = {"OptionalClaims"}, value = "optionalClaims")

    /* renamed from: x  reason: collision with root package name */
    public OptionalClaims f31375x;
    @a
    @c(alternate = {"ParentalControlSettings"}, value = "parentalControlSettings")

    /* renamed from: y  reason: collision with root package name */
    public ParentalControlSettings f31376y;
    @a
    @c(alternate = {"PasswordCredentials"}, value = "passwordCredentials")

    /* renamed from: z  reason: collision with root package name */
    public java.util.List<PasswordCredential> f31377z;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appManagementPolicies")) {
            this.N = (AppManagementPolicyCollectionPage) g0Var.b(kVar.s("appManagementPolicies"), AppManagementPolicyCollectionPage.class);
        }
        if (kVar.v("extensionProperties")) {
            this.P = (ExtensionPropertyCollectionPage) g0Var.b(kVar.s("extensionProperties"), ExtensionPropertyCollectionPage.class);
        }
        if (kVar.v("federatedIdentityCredentials")) {
            this.Q = (FederatedIdentityCredentialCollectionPage) g0Var.b(kVar.s("federatedIdentityCredentials"), FederatedIdentityCredentialCollectionPage.class);
        }
        if (kVar.v("homeRealmDiscoveryPolicies")) {
            this.R = (HomeRealmDiscoveryPolicyCollectionPage) g0Var.b(kVar.s("homeRealmDiscoveryPolicies"), HomeRealmDiscoveryPolicyCollectionPage.class);
        }
        if (kVar.v("owners")) {
            this.S = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("owners"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("tokenIssuancePolicies")) {
            this.T = (TokenIssuancePolicyCollectionPage) g0Var.b(kVar.s("tokenIssuancePolicies"), TokenIssuancePolicyCollectionPage.class);
        }
        if (kVar.v("tokenLifetimePolicies")) {
            this.U = (TokenLifetimePolicyCollectionPage) g0Var.b(kVar.s("tokenLifetimePolicies"), TokenLifetimePolicyCollectionPage.class);
        }
    }
}
