package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AppManagementPolicyCollectionPage;
import com.microsoft.graph.requests.AppRoleAssignmentCollectionPage;
import com.microsoft.graph.requests.ClaimsMappingPolicyCollectionPage;
import com.microsoft.graph.requests.DelegatedPermissionClassificationCollectionPage;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.EndpointCollectionPage;
import com.microsoft.graph.requests.FederatedIdentityCredentialCollectionPage;
import com.microsoft.graph.requests.HomeRealmDiscoveryPolicyCollectionPage;
import com.microsoft.graph.requests.OAuth2PermissionGrantCollectionPage;
import com.microsoft.graph.requests.TokenIssuancePolicyCollectionPage;
import com.microsoft.graph.requests.TokenLifetimePolicyCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServicePrincipal extends DirectoryObject {
    @a
    @c(alternate = {"PasswordCredentials"}, value = "passwordCredentials")
    public java.util.List<PasswordCredential> A;
    @a
    @c(alternate = {"PreferredSingleSignOnMode"}, value = "preferredSingleSignOnMode")
    public String B;
    @a
    @c(alternate = {"PreferredTokenSigningKeyThumbprint"}, value = "preferredTokenSigningKeyThumbprint")
    public String C;
    @a
    @c(alternate = {"ReplyUrls"}, value = "replyUrls")
    public java.util.List<String> D;
    @a
    @c(alternate = {"ResourceSpecificApplicationPermissions"}, value = "resourceSpecificApplicationPermissions")
    public java.util.List<ResourceSpecificPermission> E;
    @a
    @c(alternate = {"SamlSingleSignOnSettings"}, value = "samlSingleSignOnSettings")
    public SamlSingleSignOnSettings F;
    @a
    @c(alternate = {"ServicePrincipalNames"}, value = "servicePrincipalNames")
    public java.util.List<String> G;
    @a
    @c(alternate = {"ServicePrincipalType"}, value = "servicePrincipalType")
    public String H;
    @a
    @c(alternate = {"SignInAudience"}, value = "signInAudience")
    public String I;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)
    public java.util.List<String> J;
    @a
    @c(alternate = {"TokenEncryptionKeyId"}, value = "tokenEncryptionKeyId")
    public UUID K;
    @a
    @c(alternate = {"VerifiedPublisher"}, value = "verifiedPublisher")
    public VerifiedPublisher L;
    public AppManagementPolicyCollectionPage M;
    @a
    @c(alternate = {"AppRoleAssignedTo"}, value = "appRoleAssignedTo")
    public AppRoleAssignmentCollectionPage N;
    @a
    @c(alternate = {"AppRoleAssignments"}, value = "appRoleAssignments")
    public AppRoleAssignmentCollectionPage O;
    public ClaimsMappingPolicyCollectionPage P;
    public DirectoryObjectCollectionPage Q;
    @a
    @c(alternate = {"DelegatedPermissionClassifications"}, value = "delegatedPermissionClassifications")
    public DelegatedPermissionClassificationCollectionPage R;
    @a
    @c(alternate = {"Endpoints"}, value = "endpoints")
    public EndpointCollectionPage S;
    @a
    @c(alternate = {"FederatedIdentityCredentials"}, value = "federatedIdentityCredentials")
    public FederatedIdentityCredentialCollectionPage T;
    public HomeRealmDiscoveryPolicyCollectionPage U;
    public DirectoryObjectCollectionPage V;
    public OAuth2PermissionGrantCollectionPage W;
    public DirectoryObjectCollectionPage X;
    public DirectoryObjectCollectionPage Y;
    @a
    @c(alternate = {"RemoteDesktopSecurityConfiguration"}, value = "remoteDesktopSecurityConfiguration")
    public RemoteDesktopSecurityConfiguration Z;

    /* renamed from: a0  reason: collision with root package name */
    public TokenIssuancePolicyCollectionPage f36878a0;

    /* renamed from: b0  reason: collision with root package name */
    public TokenLifetimePolicyCollectionPage f36879b0;

    /* renamed from: c0  reason: collision with root package name */
    public DirectoryObjectCollectionPage f36880c0;
    @a
    @c(alternate = {"Synchronization"}, value = "synchronization")

    /* renamed from: d0  reason: collision with root package name */
    public Synchronization f36881d0;
    @a
    @c(alternate = {"AccountEnabled"}, value = "accountEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f36882e;
    @a
    @c(alternate = {"AddIns"}, value = "addIns")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AddIn> f36883f;
    @a
    @c(alternate = {"AlternativeNames"}, value = "alternativeNames")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f36884g;
    @a
    @c(alternate = {"AppDescription"}, value = "appDescription")

    /* renamed from: h  reason: collision with root package name */
    public String f36885h;
    @a
    @c(alternate = {"AppDisplayName"}, value = "appDisplayName")

    /* renamed from: i  reason: collision with root package name */
    public String f36886i;
    @a
    @c(alternate = {"AppId"}, value = "appId")

    /* renamed from: j  reason: collision with root package name */
    public String f36887j;
    @a
    @c(alternate = {"ApplicationTemplateId"}, value = "applicationTemplateId")

    /* renamed from: k  reason: collision with root package name */
    public String f36888k;
    @a
    @c(alternate = {"AppOwnerOrganizationId"}, value = "appOwnerOrganizationId")

    /* renamed from: l  reason: collision with root package name */
    public UUID f36889l;
    @a
    @c(alternate = {"AppRoleAssignmentRequired"}, value = "appRoleAssignmentRequired")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f36890m;
    @a
    @c(alternate = {"AppRoles"}, value = "appRoles")

    /* renamed from: n  reason: collision with root package name */
    public java.util.List<AppRole> f36891n;
    @a
    @c(alternate = {"CustomSecurityAttributes"}, value = "customSecurityAttributes")

    /* renamed from: o  reason: collision with root package name */
    public CustomSecurityAttributeValue f36892o;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: p  reason: collision with root package name */
    public String f36893p;
    @a
    @c(alternate = {"DisabledByMicrosoftStatus"}, value = "disabledByMicrosoftStatus")

    /* renamed from: q  reason: collision with root package name */
    public String f36894q;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: r  reason: collision with root package name */
    public String f36895r;
    @a
    @c(alternate = {"Homepage"}, value = "homepage")

    /* renamed from: s  reason: collision with root package name */
    public String f36896s;
    @a
    @c(alternate = {"Info"}, value = "info")

    /* renamed from: t  reason: collision with root package name */
    public InformationalUrl f36897t;
    @a
    @c(alternate = {"KeyCredentials"}, value = "keyCredentials")

    /* renamed from: u  reason: collision with root package name */
    public java.util.List<KeyCredential> f36898u;
    @a
    @c(alternate = {"LoginUrl"}, value = "loginUrl")

    /* renamed from: v  reason: collision with root package name */
    public String f36899v;
    @a
    @c(alternate = {"LogoutUrl"}, value = "logoutUrl")

    /* renamed from: w  reason: collision with root package name */
    public String f36900w;
    @a
    @c(alternate = {"Notes"}, value = "notes")

    /* renamed from: x  reason: collision with root package name */
    public String f36901x;
    @a
    @c(alternate = {"NotificationEmailAddresses"}, value = "notificationEmailAddresses")

    /* renamed from: y  reason: collision with root package name */
    public java.util.List<String> f36902y;
    @a
    @c(alternate = {"Oauth2PermissionScopes"}, value = "oauth2PermissionScopes")

    /* renamed from: z  reason: collision with root package name */
    public java.util.List<PermissionScope> f36903z;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appManagementPolicies")) {
            this.M = (AppManagementPolicyCollectionPage) g0Var.b(kVar.s("appManagementPolicies"), AppManagementPolicyCollectionPage.class);
        }
        if (kVar.v("appRoleAssignedTo")) {
            this.N = (AppRoleAssignmentCollectionPage) g0Var.b(kVar.s("appRoleAssignedTo"), AppRoleAssignmentCollectionPage.class);
        }
        if (kVar.v("appRoleAssignments")) {
            this.O = (AppRoleAssignmentCollectionPage) g0Var.b(kVar.s("appRoleAssignments"), AppRoleAssignmentCollectionPage.class);
        }
        if (kVar.v("claimsMappingPolicies")) {
            this.P = (ClaimsMappingPolicyCollectionPage) g0Var.b(kVar.s("claimsMappingPolicies"), ClaimsMappingPolicyCollectionPage.class);
        }
        if (kVar.v("createdObjects")) {
            this.Q = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("createdObjects"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("delegatedPermissionClassifications")) {
            this.R = (DelegatedPermissionClassificationCollectionPage) g0Var.b(kVar.s("delegatedPermissionClassifications"), DelegatedPermissionClassificationCollectionPage.class);
        }
        if (kVar.v("endpoints")) {
            this.S = (EndpointCollectionPage) g0Var.b(kVar.s("endpoints"), EndpointCollectionPage.class);
        }
        if (kVar.v("federatedIdentityCredentials")) {
            this.T = (FederatedIdentityCredentialCollectionPage) g0Var.b(kVar.s("federatedIdentityCredentials"), FederatedIdentityCredentialCollectionPage.class);
        }
        if (kVar.v("homeRealmDiscoveryPolicies")) {
            this.U = (HomeRealmDiscoveryPolicyCollectionPage) g0Var.b(kVar.s("homeRealmDiscoveryPolicies"), HomeRealmDiscoveryPolicyCollectionPage.class);
        }
        if (kVar.v("memberOf")) {
            this.V = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("memberOf"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("oauth2PermissionGrants")) {
            this.W = (OAuth2PermissionGrantCollectionPage) g0Var.b(kVar.s("oauth2PermissionGrants"), OAuth2PermissionGrantCollectionPage.class);
        }
        if (kVar.v("ownedObjects")) {
            this.X = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("ownedObjects"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("owners")) {
            this.Y = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("owners"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("tokenIssuancePolicies")) {
            this.f36878a0 = (TokenIssuancePolicyCollectionPage) g0Var.b(kVar.s("tokenIssuancePolicies"), TokenIssuancePolicyCollectionPage.class);
        }
        if (kVar.v("tokenLifetimePolicies")) {
            this.f36879b0 = (TokenLifetimePolicyCollectionPage) g0Var.b(kVar.s("tokenLifetimePolicies"), TokenLifetimePolicyCollectionPage.class);
        }
        if (kVar.v("transitiveMemberOf")) {
            this.f36880c0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("transitiveMemberOf"), DirectoryObjectCollectionPage.class);
        }
    }
}
