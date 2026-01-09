package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.AppRoleAssignmentCollectionPage;
import com.microsoft.graph.requests.ConversationCollectionPage;
import com.microsoft.graph.requests.ConversationThreadCollectionPage;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.DriveCollectionPage;
import com.microsoft.graph.requests.EventCollectionPage;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.requests.GroupLifecyclePolicyCollectionPage;
import com.microsoft.graph.requests.GroupSettingCollectionPage;
import com.microsoft.graph.requests.ProfilePhotoCollectionPage;
import com.microsoft.graph.requests.ResourceSpecificPermissionGrantCollectionPage;
import com.microsoft.graph.requests.SiteCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Group extends DirectoryObject {
    @a
    @c(alternate = {"OnPremisesSyncEnabled"}, value = "onPremisesSyncEnabled")
    public Boolean A;
    @a
    @c(alternate = {"PreferredDataLocation"}, value = "preferredDataLocation")
    public String B;
    @a
    @c(alternate = {"PreferredLanguage"}, value = "preferredLanguage")
    public String C;
    @a
    @c(alternate = {"ProxyAddresses"}, value = "proxyAddresses")
    public java.util.List<String> D;
    @a
    @c(alternate = {"RenewedDateTime"}, value = "renewedDateTime")
    public OffsetDateTime E;
    @a
    @c(alternate = {"SecurityEnabled"}, value = "securityEnabled")
    public Boolean F;
    @a
    @c(alternate = {"SecurityIdentifier"}, value = "securityIdentifier")
    public String G;
    @a
    @c(alternate = {"ServiceProvisioningErrors"}, value = "serviceProvisioningErrors")
    public java.util.List<ServiceProvisioningError> H;
    @a
    @c(alternate = {"Theme"}, value = "theme")
    public String I;
    @a
    @c(alternate = {"Visibility"}, value = "visibility")
    public String J;
    @a
    @c(alternate = {"AllowExternalSenders"}, value = "allowExternalSenders")
    public Boolean K;
    @a
    @c(alternate = {"AutoSubscribeNewMembers"}, value = "autoSubscribeNewMembers")
    public Boolean L;
    @a
    @c(alternate = {"HideFromAddressLists"}, value = "hideFromAddressLists")
    public Boolean M;
    @a
    @c(alternate = {"HideFromOutlookClients"}, value = "hideFromOutlookClients")
    public Boolean N;
    @a
    @c(alternate = {"IsSubscribedByMail"}, value = "isSubscribedByMail")
    public Boolean O;
    @a
    @c(alternate = {"UnseenCount"}, value = "unseenCount")
    public Integer P;
    @a
    @c(alternate = {"IsArchived"}, value = "isArchived")
    public Boolean Q;
    @a
    @c(alternate = {"AppRoleAssignments"}, value = "appRoleAssignments")
    public AppRoleAssignmentCollectionPage R;
    @a
    @c(alternate = {"CreatedOnBehalfOf"}, value = "createdOnBehalfOf")
    public DirectoryObject S;
    public DirectoryObjectCollectionPage T;
    public DirectoryObjectCollectionPage U;
    public DirectoryObjectCollectionPage V;
    public DirectoryObjectCollectionPage W;
    @a
    @c(alternate = {"PermissionGrants"}, value = "permissionGrants")
    public ResourceSpecificPermissionGrantCollectionPage X;
    @a
    @c(alternate = {"Settings"}, value = "settings")
    public GroupSettingCollectionPage Y;
    public DirectoryObjectCollectionPage Z;

    /* renamed from: a0  reason: collision with root package name */
    public DirectoryObjectCollectionPage f33874a0;

    /* renamed from: b0  reason: collision with root package name */
    public DirectoryObjectCollectionPage f33875b0;
    @a
    @c(alternate = {"Calendar"}, value = "calendar")

    /* renamed from: c0  reason: collision with root package name */
    public Calendar f33876c0;
    @a
    @c(alternate = {"CalendarView"}, value = "calendarView")

    /* renamed from: d0  reason: collision with root package name */
    public EventCollectionPage f33877d0;
    @a
    @c(alternate = {"AssignedLabels"}, value = "assignedLabels")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AssignedLabel> f33878e;
    @a
    @c(alternate = {"Conversations"}, value = "conversations")

    /* renamed from: e0  reason: collision with root package name */
    public ConversationCollectionPage f33879e0;
    @a
    @c(alternate = {"AssignedLicenses"}, value = "assignedLicenses")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AssignedLicense> f33880f;
    @a
    @c(alternate = {"Events"}, value = "events")

    /* renamed from: f0  reason: collision with root package name */
    public EventCollectionPage f33881f0;
    @a
    @c(alternate = {"Classification"}, value = "classification")

    /* renamed from: g  reason: collision with root package name */
    public String f33882g;

    /* renamed from: g0  reason: collision with root package name */
    public DirectoryObjectCollectionPage f33883g0;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f33884h;
    @a
    @c(alternate = {"Threads"}, value = "threads")

    /* renamed from: h0  reason: collision with root package name */
    public ConversationThreadCollectionPage f33885h0;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: i  reason: collision with root package name */
    public String f33886i;
    @a
    @c(alternate = {"Drive"}, value = "drive")

    /* renamed from: i0  reason: collision with root package name */
    public Drive f33887i0;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: j  reason: collision with root package name */
    public String f33888j;
    @a
    @c(alternate = {"Drives"}, value = "drives")

    /* renamed from: j0  reason: collision with root package name */
    public DriveCollectionPage f33889j0;
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f33890k;
    @a
    @c(alternate = {"Sites"}, value = "sites")

    /* renamed from: k0  reason: collision with root package name */
    public SiteCollectionPage f33891k0;
    @a
    @c(alternate = {"GroupTypes"}, value = "groupTypes")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<String> f33892l;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")

    /* renamed from: l0  reason: collision with root package name */
    public ExtensionCollectionPage f33893l0;
    @a
    @c(alternate = {"HasMembersWithLicenseErrors"}, value = "hasMembersWithLicenseErrors")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f33894m;
    @a
    @c(alternate = {"GroupLifecyclePolicies"}, value = "groupLifecyclePolicies")

    /* renamed from: m0  reason: collision with root package name */
    public GroupLifecyclePolicyCollectionPage f33895m0;
    @a
    @c(alternate = {"IsAssignableToRole"}, value = "isAssignableToRole")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f33896n;
    @a
    @c(alternate = {"Planner"}, value = "planner")

    /* renamed from: n0  reason: collision with root package name */
    public PlannerGroup f33897n0;
    @a
    @c(alternate = {"LicenseProcessingState"}, value = "licenseProcessingState")

    /* renamed from: o  reason: collision with root package name */
    public LicenseProcessingState f33898o;
    @a
    @c(alternate = {"Onenote"}, value = "onenote")

    /* renamed from: o0  reason: collision with root package name */
    public Onenote f33899o0;
    @a
    @c(alternate = {"Mail"}, value = "mail")

    /* renamed from: p  reason: collision with root package name */
    public String f33900p;
    @a
    @c(alternate = {"Photo"}, value = "photo")

    /* renamed from: p0  reason: collision with root package name */
    public ProfilePhoto f33901p0;
    @a
    @c(alternate = {"MailEnabled"}, value = "mailEnabled")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f33902q;
    @a
    @c(alternate = {"Photos"}, value = "photos")

    /* renamed from: q0  reason: collision with root package name */
    public ProfilePhotoCollectionPage f33903q0;
    @a
    @c(alternate = {"MailNickname"}, value = "mailNickname")

    /* renamed from: r  reason: collision with root package name */
    public String f33904r;
    @a
    @c(alternate = {"Team"}, value = "team")

    /* renamed from: r0  reason: collision with root package name */
    public Team f33905r0;
    @a
    @c(alternate = {"MembershipRule"}, value = "membershipRule")

    /* renamed from: s  reason: collision with root package name */
    public String f33906s;
    @a
    @c(alternate = {"MembershipRuleProcessingState"}, value = "membershipRuleProcessingState")

    /* renamed from: t  reason: collision with root package name */
    public String f33907t;
    @a
    @c(alternate = {"OnPremisesDomainName"}, value = "onPremisesDomainName")

    /* renamed from: u  reason: collision with root package name */
    public String f33908u;
    @a
    @c(alternate = {"OnPremisesLastSyncDateTime"}, value = "onPremisesLastSyncDateTime")

    /* renamed from: v  reason: collision with root package name */
    public OffsetDateTime f33909v;
    @a
    @c(alternate = {"OnPremisesNetBiosName"}, value = "onPremisesNetBiosName")

    /* renamed from: w  reason: collision with root package name */
    public String f33910w;
    @a
    @c(alternate = {"OnPremisesProvisioningErrors"}, value = "onPremisesProvisioningErrors")

    /* renamed from: x  reason: collision with root package name */
    public java.util.List<OnPremisesProvisioningError> f33911x;
    @a
    @c(alternate = {"OnPremisesSamAccountName"}, value = "onPremisesSamAccountName")

    /* renamed from: y  reason: collision with root package name */
    public String f33912y;
    @a
    @c(alternate = {"OnPremisesSecurityIdentifier"}, value = "onPremisesSecurityIdentifier")

    /* renamed from: z  reason: collision with root package name */
    public String f33913z;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appRoleAssignments")) {
            this.R = (AppRoleAssignmentCollectionPage) g0Var.b(kVar.s("appRoleAssignments"), AppRoleAssignmentCollectionPage.class);
        }
        if (kVar.v("memberOf")) {
            this.T = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("memberOf"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("members")) {
            this.U = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("members"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("membersWithLicenseErrors")) {
            this.V = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("membersWithLicenseErrors"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("owners")) {
            this.W = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("owners"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("permissionGrants")) {
            this.X = (ResourceSpecificPermissionGrantCollectionPage) g0Var.b(kVar.s("permissionGrants"), ResourceSpecificPermissionGrantCollectionPage.class);
        }
        if (kVar.v("settings")) {
            this.Y = (GroupSettingCollectionPage) g0Var.b(kVar.s("settings"), GroupSettingCollectionPage.class);
        }
        if (kVar.v("transitiveMemberOf")) {
            this.Z = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("transitiveMemberOf"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("transitiveMembers")) {
            this.f33874a0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("transitiveMembers"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("acceptedSenders")) {
            this.f33875b0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("acceptedSenders"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("calendarView")) {
            this.f33877d0 = (EventCollectionPage) g0Var.b(kVar.s("calendarView"), EventCollectionPage.class);
        }
        if (kVar.v("conversations")) {
            this.f33879e0 = (ConversationCollectionPage) g0Var.b(kVar.s("conversations"), ConversationCollectionPage.class);
        }
        if (kVar.v("events")) {
            this.f33881f0 = (EventCollectionPage) g0Var.b(kVar.s("events"), EventCollectionPage.class);
        }
        if (kVar.v("rejectedSenders")) {
            this.f33883g0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("rejectedSenders"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("threads")) {
            this.f33885h0 = (ConversationThreadCollectionPage) g0Var.b(kVar.s("threads"), ConversationThreadCollectionPage.class);
        }
        if (kVar.v("drives")) {
            this.f33889j0 = (DriveCollectionPage) g0Var.b(kVar.s("drives"), DriveCollectionPage.class);
        }
        if (kVar.v("sites")) {
            this.f33891k0 = (SiteCollectionPage) g0Var.b(kVar.s("sites"), SiteCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.f33893l0 = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
        if (kVar.v("groupLifecyclePolicies")) {
            this.f33895m0 = (GroupLifecyclePolicyCollectionPage) g0Var.b(kVar.s("groupLifecyclePolicies"), GroupLifecyclePolicyCollectionPage.class);
        }
        if (kVar.v("photos")) {
            this.f33903q0 = (ProfilePhotoCollectionPage) g0Var.b(kVar.s("photos"), ProfilePhotoCollectionPage.class);
        }
    }
}
