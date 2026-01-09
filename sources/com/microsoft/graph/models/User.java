package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.microsoft.graph.requests.AgreementAcceptanceCollectionPage;
import com.microsoft.graph.requests.AppRoleAssignmentCollectionPage;
import com.microsoft.graph.requests.CalendarCollectionPage;
import com.microsoft.graph.requests.CalendarGroupCollectionPage;
import com.microsoft.graph.requests.ChatCollectionPage;
import com.microsoft.graph.requests.ContactCollectionPage;
import com.microsoft.graph.requests.ContactFolderCollectionPage;
import com.microsoft.graph.requests.DeviceManagementTroubleshootingEventCollectionPage;
import com.microsoft.graph.requests.DirectoryObjectCollectionPage;
import com.microsoft.graph.requests.DriveCollectionPage;
import com.microsoft.graph.requests.EventCollectionPage;
import com.microsoft.graph.requests.ExtensionCollectionPage;
import com.microsoft.graph.requests.LicenseDetailsCollectionPage;
import com.microsoft.graph.requests.MailFolderCollectionPage;
import com.microsoft.graph.requests.ManagedAppRegistrationCollectionPage;
import com.microsoft.graph.requests.ManagedDeviceCollectionPage;
import com.microsoft.graph.requests.MessageCollectionPage;
import com.microsoft.graph.requests.OAuth2PermissionGrantCollectionPage;
import com.microsoft.graph.requests.OnlineMeetingCollectionPage;
import com.microsoft.graph.requests.PersonCollectionPage;
import com.microsoft.graph.requests.ProfilePhotoCollectionPage;
import com.microsoft.graph.requests.ResourceSpecificPermissionGrantCollectionPage;
import com.microsoft.graph.requests.ScopedRoleMembershipCollectionPage;
import com.microsoft.graph.requests.SiteCollectionPage;
import com.microsoft.graph.requests.TeamCollectionPage;
import com.microsoft.graph.requests.UserActivityCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class User extends DirectoryObject {
    @a
    @c(alternate = {"ExternalUserStateChangeDateTime"}, value = "externalUserStateChangeDateTime")
    public OffsetDateTime A;
    @a
    @c(alternate = {"Responsibilities"}, value = "responsibilities")
    public java.util.List<String> A0;
    @a
    @c(alternate = {"FaxNumber"}, value = "faxNumber")
    public String B;
    @a
    @c(alternate = {"Schools"}, value = "schools")
    public java.util.List<String> B0;
    @a
    @c(alternate = {"GivenName"}, value = "givenName")
    public String C;
    @a
    @c(alternate = {"Skills"}, value = "skills")
    public java.util.List<String> C0;
    @a
    @c(alternate = {"Identities"}, value = "identities")
    public java.util.List<ObjectIdentity> D;
    @a
    @c(alternate = {"AppRoleAssignments"}, value = "appRoleAssignments")
    public AppRoleAssignmentCollectionPage D0;
    @a
    @c(alternate = {"ImAddresses"}, value = "imAddresses")
    public java.util.List<String> E;
    public DirectoryObjectCollectionPage E0;
    @a
    @c(alternate = {"IsResourceAccount"}, value = "isResourceAccount")
    public Boolean F;
    public DirectoryObjectCollectionPage F0;
    @a
    @c(alternate = {"JobTitle"}, value = "jobTitle")
    public String G;
    @a
    @c(alternate = {"LicenseDetails"}, value = "licenseDetails")
    public LicenseDetailsCollectionPage G0;
    @a
    @c(alternate = {"LastPasswordChangeDateTime"}, value = "lastPasswordChangeDateTime")
    public OffsetDateTime H;
    @a
    @c(alternate = {"Manager"}, value = "manager")
    public DirectoryObject H0;
    @a
    @c(alternate = {"CalendarView"}, value = "calendarView")
    public EventCollectionPage H1;
    @a
    @c(alternate = {"Contacts"}, value = "contacts")
    public ContactCollectionPage H2;
    @a
    @c(alternate = {"LegalAgeGroupClassification"}, value = "legalAgeGroupClassification")
    public String I;
    public DirectoryObjectCollectionPage I0;
    @a
    @c(alternate = {"LicenseAssignmentStates"}, value = "licenseAssignmentStates")
    public java.util.List<LicenseAssignmentState> J;
    public OAuth2PermissionGrantCollectionPage J0;
    @a
    @c(alternate = {"Events"}, value = "events")
    public EventCollectionPage J2;
    @a
    @c(alternate = {"Mail"}, value = "mail")
    public String K;
    public DirectoryObjectCollectionPage K0;
    @a
    @c(alternate = {"InferenceClassification"}, value = "inferenceClassification")
    public InferenceClassification K2;
    @a
    @c(alternate = {"MailNickname"}, value = "mailNickname")
    public String L;
    public DirectoryObjectCollectionPage L0;
    @a
    @c(alternate = {"MailFolders"}, value = "mailFolders")
    public MailFolderCollectionPage L2;
    @a
    @c(alternate = {"MobilePhone"}, value = "mobilePhone")
    public String M;
    public DirectoryObjectCollectionPage M0;
    @a
    @c(alternate = {"Messages"}, value = "messages")
    public MessageCollectionPage M2;
    @a
    @c(alternate = {"OfficeLocation"}, value = "officeLocation")
    public String N;
    @a
    @c(alternate = {"ScopedRoleMemberOf"}, value = "scopedRoleMemberOf")
    public ScopedRoleMembershipCollectionPage N0;
    @a
    @c(alternate = {"Outlook"}, value = "outlook")
    public OutlookUser N2;
    @a
    @c(alternate = {"OnPremisesDistinguishedName"}, value = "onPremisesDistinguishedName")
    public String O;
    public DirectoryObjectCollectionPage O0;
    @a
    @c(alternate = {"People"}, value = "people")
    public PersonCollectionPage O2;
    @a
    @c(alternate = {"OnPremisesDomainName"}, value = "onPremisesDomainName")
    public String P;
    @a
    @c(alternate = {"Calendar"}, value = "calendar")
    public Calendar P0;
    @a
    @c(alternate = {"Drive"}, value = "drive")
    public Drive P2;
    @a
    @c(alternate = {"OnPremisesExtensionAttributes"}, value = "onPremisesExtensionAttributes")
    public OnPremisesExtensionAttributes Q;
    @a
    @c(alternate = {"CalendarGroups"}, value = "calendarGroups")
    public CalendarGroupCollectionPage Q0;
    @a
    @c(alternate = {"Drives"}, value = "drives")
    public DriveCollectionPage Q2;
    @a
    @c(alternate = {"OnPremisesImmutableId"}, value = "onPremisesImmutableId")
    public String R;
    @a
    @c(alternate = {"Calendars"}, value = "calendars")
    public CalendarCollectionPage R0;
    public SiteCollectionPage R2;
    @a
    @c(alternate = {"OnPremisesLastSyncDateTime"}, value = "onPremisesLastSyncDateTime")
    public OffsetDateTime S;
    @a
    @c(alternate = {"Extensions"}, value = "extensions")
    public ExtensionCollectionPage S2;
    @a
    @c(alternate = {"OnPremisesProvisioningErrors"}, value = "onPremisesProvisioningErrors")
    public java.util.List<OnPremisesProvisioningError> T;
    public AgreementAcceptanceCollectionPage T2;
    @a
    @c(alternate = {"OnPremisesSamAccountName"}, value = "onPremisesSamAccountName")
    public String U;
    @a
    @c(alternate = {"ManagedDevices"}, value = "managedDevices")
    public ManagedDeviceCollectionPage U2;
    @a
    @c(alternate = {"OnPremisesSecurityIdentifier"}, value = "onPremisesSecurityIdentifier")
    public String V;
    @a
    @c(alternate = {"ContactFolders"}, value = "contactFolders")
    public ContactFolderCollectionPage V1;
    public ManagedAppRegistrationCollectionPage V2;
    @a
    @c(alternate = {"OnPremisesSyncEnabled"}, value = "onPremisesSyncEnabled")
    public Boolean W;
    @a
    @c(alternate = {"DeviceManagementTroubleshootingEvents"}, value = "deviceManagementTroubleshootingEvents")
    public DeviceManagementTroubleshootingEventCollectionPage W2;
    @a
    @c(alternate = {"OnPremisesUserPrincipalName"}, value = "onPremisesUserPrincipalName")
    public String X;
    @a
    @c(alternate = {"Planner"}, value = "planner")
    public PlannerUser X2;
    @a
    @c(alternate = {"OtherMails"}, value = "otherMails")
    public java.util.List<String> Y;
    @a
    @c(alternate = {"Insights"}, value = "insights")
    public OfficeGraphInsights Y2;
    @a
    @c(alternate = {"PasswordPolicies"}, value = "passwordPolicies")
    public String Z;
    @a
    @c(alternate = {"Settings"}, value = "settings")
    public UserSettings Z2;
    @a
    @c(alternate = {"PasswordProfile"}, value = "passwordProfile")

    /* renamed from: a0  reason: collision with root package name */
    public PasswordProfile f38085a0;
    @a
    @c(alternate = {"Onenote"}, value = "onenote")

    /* renamed from: a3  reason: collision with root package name */
    public Onenote f38086a3;
    @a
    @c(alternate = {"PostalCode"}, value = "postalCode")

    /* renamed from: b0  reason: collision with root package name */
    public String f38087b0;
    @a
    @c(alternate = {"Photo"}, value = "photo")

    /* renamed from: b3  reason: collision with root package name */
    public ProfilePhoto f38088b3;
    @a
    @c(alternate = {"PreferredDataLocation"}, value = "preferredDataLocation")

    /* renamed from: c0  reason: collision with root package name */
    public String f38089c0;
    @a
    @c(alternate = {"Photos"}, value = "photos")

    /* renamed from: c3  reason: collision with root package name */
    public ProfilePhotoCollectionPage f38090c3;
    @a
    @c(alternate = {"PreferredLanguage"}, value = "preferredLanguage")

    /* renamed from: d0  reason: collision with root package name */
    public String f38091d0;
    @a
    @c(alternate = {"Activities"}, value = "activities")

    /* renamed from: d3  reason: collision with root package name */
    public UserActivityCollectionPage f38092d3;
    @a
    @c(alternate = {"SignInActivity"}, value = "signInActivity")

    /* renamed from: e  reason: collision with root package name */
    public SignInActivity f38093e;
    @a
    @c(alternate = {"ProvisionedPlans"}, value = "provisionedPlans")

    /* renamed from: e0  reason: collision with root package name */
    public java.util.List<ProvisionedPlan> f38094e0;
    @a
    @c(alternate = {"OnlineMeetings"}, value = "onlineMeetings")

    /* renamed from: e3  reason: collision with root package name */
    public OnlineMeetingCollectionPage f38095e3;
    @a
    @c(alternate = {"AccountEnabled"}, value = "accountEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f38096f;
    @a
    @c(alternate = {"ProxyAddresses"}, value = "proxyAddresses")

    /* renamed from: f0  reason: collision with root package name */
    public java.util.List<String> f38097f0;
    @a
    @c(alternate = {"Presence"}, value = "presence")

    /* renamed from: f3  reason: collision with root package name */
    public Presence f38098f3;
    @a
    @c(alternate = {"AgeGroup"}, value = "ageGroup")

    /* renamed from: g  reason: collision with root package name */
    public String f38099g;
    @a
    @c(alternate = {"SecurityIdentifier"}, value = "securityIdentifier")

    /* renamed from: g0  reason: collision with root package name */
    public String f38100g0;
    @a
    @c(alternate = {"Authentication"}, value = "authentication")

    /* renamed from: g3  reason: collision with root package name */
    public Authentication f38101g3;
    @a
    @c(alternate = {"AssignedLicenses"}, value = "assignedLicenses")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<AssignedLicense> f38102h;
    @a
    @c(alternate = {"ServiceProvisioningErrors"}, value = "serviceProvisioningErrors")

    /* renamed from: h0  reason: collision with root package name */
    public java.util.List<ServiceProvisioningError> f38103h0;
    @a
    @c(alternate = {"Chats"}, value = "chats")

    /* renamed from: h3  reason: collision with root package name */
    public ChatCollectionPage f38104h3;
    @a
    @c(alternate = {"AssignedPlans"}, value = "assignedPlans")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<AssignedPlan> f38105i;
    @a
    @c(alternate = {"ShowInAddressList"}, value = "showInAddressList")

    /* renamed from: i0  reason: collision with root package name */
    public Boolean f38106i0;
    @a
    @c(alternate = {"JoinedTeams"}, value = "joinedTeams")

    /* renamed from: i3  reason: collision with root package name */
    public TeamCollectionPage f38107i3;
    @a
    @c(alternate = {"AuthorizationInfo"}, value = "authorizationInfo")

    /* renamed from: j  reason: collision with root package name */
    public AuthorizationInfo f38108j;
    @a
    @c(alternate = {"SignInSessionsValidFromDateTime"}, value = "signInSessionsValidFromDateTime")

    /* renamed from: j0  reason: collision with root package name */
    public OffsetDateTime f38109j0;
    @a
    @c(alternate = {"PermissionGrants"}, value = "permissionGrants")

    /* renamed from: j3  reason: collision with root package name */
    public ResourceSpecificPermissionGrantCollectionPage f38110j3;
    @a
    @c(alternate = {"BusinessPhones"}, value = "businessPhones")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<String> f38111k;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: k0  reason: collision with root package name */
    public String f38112k0;
    @a
    @c(alternate = {"Teamwork"}, value = "teamwork")

    /* renamed from: k3  reason: collision with root package name */
    public UserTeamwork f38113k3;
    @a
    @c(alternate = {"City"}, value = "city")

    /* renamed from: l  reason: collision with root package name */
    public String f38114l;
    @a
    @c(alternate = {"StreetAddress"}, value = "streetAddress")

    /* renamed from: l0  reason: collision with root package name */
    public String f38115l0;
    @a
    @c(alternate = {"Todo"}, value = "todo")

    /* renamed from: l3  reason: collision with root package name */
    public Todo f38116l3;
    @a
    @c(alternate = {"CompanyName"}, value = "companyName")

    /* renamed from: m  reason: collision with root package name */
    public String f38117m;
    @a
    @c(alternate = {"Surname"}, value = "surname")

    /* renamed from: m0  reason: collision with root package name */
    public String f38118m0;
    @a
    @c(alternate = {"EmployeeExperience"}, value = "employeeExperience")

    /* renamed from: m3  reason: collision with root package name */
    public EmployeeExperienceUser f38119m3;
    @a
    @c(alternate = {"ConsentProvidedForMinor"}, value = "consentProvidedForMinor")

    /* renamed from: n  reason: collision with root package name */
    public String f38120n;
    @a
    @c(alternate = {"UsageLocation"}, value = "usageLocation")

    /* renamed from: n0  reason: collision with root package name */
    public String f38121n0;
    @a
    @c(alternate = {"Country"}, value = ImpressionData.IMPRESSION_DATA_KEY_COUNTRY)

    /* renamed from: o  reason: collision with root package name */
    public String f38122o;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: o0  reason: collision with root package name */
    public String f38123o0;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f38124p;
    @a
    @c(alternate = {"UserType"}, value = "userType")

    /* renamed from: p0  reason: collision with root package name */
    public String f38125p0;
    @a
    @c(alternate = {"CreationType"}, value = "creationType")

    /* renamed from: q  reason: collision with root package name */
    public String f38126q;
    @a
    @c(alternate = {"MailboxSettings"}, value = "mailboxSettings")

    /* renamed from: q0  reason: collision with root package name */
    public MailboxSettings f38127q0;
    @a
    @c(alternate = {"CustomSecurityAttributes"}, value = "customSecurityAttributes")

    /* renamed from: r  reason: collision with root package name */
    public CustomSecurityAttributeValue f38128r;
    @a
    @c(alternate = {"DeviceEnrollmentLimit"}, value = "deviceEnrollmentLimit")

    /* renamed from: r0  reason: collision with root package name */
    public Integer f38129r0;
    @a
    @c(alternate = {"Department"}, value = "department")

    /* renamed from: s  reason: collision with root package name */
    public String f38130s;
    @a
    @c(alternate = {"Print"}, value = "print")

    /* renamed from: s0  reason: collision with root package name */
    public UserPrint f38131s0;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: t  reason: collision with root package name */
    public String f38132t;
    @a
    @c(alternate = {"AboutMe"}, value = "aboutMe")

    /* renamed from: t0  reason: collision with root package name */
    public String f38133t0;
    @a
    @c(alternate = {"EmployeeHireDate"}, value = "employeeHireDate")

    /* renamed from: u  reason: collision with root package name */
    public OffsetDateTime f38134u;
    @a
    @c(alternate = {"Birthday"}, value = "birthday")

    /* renamed from: u0  reason: collision with root package name */
    public OffsetDateTime f38135u0;
    @a
    @c(alternate = {"EmployeeId"}, value = "employeeId")

    /* renamed from: v  reason: collision with root package name */
    public String f38136v;
    @a
    @c(alternate = {"HireDate"}, value = "hireDate")

    /* renamed from: v0  reason: collision with root package name */
    public OffsetDateTime f38137v0;
    @a
    @c(alternate = {"EmployeeLeaveDateTime"}, value = "employeeLeaveDateTime")

    /* renamed from: w  reason: collision with root package name */
    public OffsetDateTime f38138w;
    @a
    @c(alternate = {"Interests"}, value = "interests")

    /* renamed from: w0  reason: collision with root package name */
    public java.util.List<String> f38139w0;
    @a
    @c(alternate = {"EmployeeOrgData"}, value = "employeeOrgData")

    /* renamed from: x  reason: collision with root package name */
    public EmployeeOrgData f38140x;
    @a
    @c(alternate = {"MySite"}, value = "mySite")

    /* renamed from: x0  reason: collision with root package name */
    public String f38141x0;
    @a
    @c(alternate = {"EmployeeType"}, value = "employeeType")

    /* renamed from: y  reason: collision with root package name */
    public String f38142y;
    @a
    @c(alternate = {"PastProjects"}, value = "pastProjects")

    /* renamed from: y0  reason: collision with root package name */
    public java.util.List<String> f38143y0;
    @a
    @c(alternate = {"ExternalUserState"}, value = "externalUserState")

    /* renamed from: z  reason: collision with root package name */
    public String f38144z;
    @a
    @c(alternate = {"PreferredName"}, value = "preferredName")

    /* renamed from: z0  reason: collision with root package name */
    public String f38145z0;

    @Override // com.microsoft.graph.models.DirectoryObject, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appRoleAssignments")) {
            this.D0 = (AppRoleAssignmentCollectionPage) g0Var.b(kVar.s("appRoleAssignments"), AppRoleAssignmentCollectionPage.class);
        }
        if (kVar.v("createdObjects")) {
            this.E0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("createdObjects"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("directReports")) {
            this.F0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("directReports"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("licenseDetails")) {
            this.G0 = (LicenseDetailsCollectionPage) g0Var.b(kVar.s("licenseDetails"), LicenseDetailsCollectionPage.class);
        }
        if (kVar.v("memberOf")) {
            this.I0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("memberOf"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("oauth2PermissionGrants")) {
            this.J0 = (OAuth2PermissionGrantCollectionPage) g0Var.b(kVar.s("oauth2PermissionGrants"), OAuth2PermissionGrantCollectionPage.class);
        }
        if (kVar.v("ownedDevices")) {
            this.K0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("ownedDevices"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("ownedObjects")) {
            this.L0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("ownedObjects"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("registeredDevices")) {
            this.M0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("registeredDevices"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("scopedRoleMemberOf")) {
            this.N0 = (ScopedRoleMembershipCollectionPage) g0Var.b(kVar.s("scopedRoleMemberOf"), ScopedRoleMembershipCollectionPage.class);
        }
        if (kVar.v("transitiveMemberOf")) {
            this.O0 = (DirectoryObjectCollectionPage) g0Var.b(kVar.s("transitiveMemberOf"), DirectoryObjectCollectionPage.class);
        }
        if (kVar.v("calendarGroups")) {
            this.Q0 = (CalendarGroupCollectionPage) g0Var.b(kVar.s("calendarGroups"), CalendarGroupCollectionPage.class);
        }
        if (kVar.v("calendars")) {
            this.R0 = (CalendarCollectionPage) g0Var.b(kVar.s("calendars"), CalendarCollectionPage.class);
        }
        if (kVar.v("calendarView")) {
            this.H1 = (EventCollectionPage) g0Var.b(kVar.s("calendarView"), EventCollectionPage.class);
        }
        if (kVar.v("contactFolders")) {
            this.V1 = (ContactFolderCollectionPage) g0Var.b(kVar.s("contactFolders"), ContactFolderCollectionPage.class);
        }
        if (kVar.v("contacts")) {
            this.H2 = (ContactCollectionPage) g0Var.b(kVar.s("contacts"), ContactCollectionPage.class);
        }
        if (kVar.v("events")) {
            this.J2 = (EventCollectionPage) g0Var.b(kVar.s("events"), EventCollectionPage.class);
        }
        if (kVar.v("mailFolders")) {
            this.L2 = (MailFolderCollectionPage) g0Var.b(kVar.s("mailFolders"), MailFolderCollectionPage.class);
        }
        if (kVar.v("messages")) {
            this.M2 = (MessageCollectionPage) g0Var.b(kVar.s("messages"), MessageCollectionPage.class);
        }
        if (kVar.v("people")) {
            this.O2 = (PersonCollectionPage) g0Var.b(kVar.s("people"), PersonCollectionPage.class);
        }
        if (kVar.v("drives")) {
            this.Q2 = (DriveCollectionPage) g0Var.b(kVar.s("drives"), DriveCollectionPage.class);
        }
        if (kVar.v("followedSites")) {
            this.R2 = (SiteCollectionPage) g0Var.b(kVar.s("followedSites"), SiteCollectionPage.class);
        }
        if (kVar.v("extensions")) {
            this.S2 = (ExtensionCollectionPage) g0Var.b(kVar.s("extensions"), ExtensionCollectionPage.class);
        }
        if (kVar.v("agreementAcceptances")) {
            this.T2 = (AgreementAcceptanceCollectionPage) g0Var.b(kVar.s("agreementAcceptances"), AgreementAcceptanceCollectionPage.class);
        }
        if (kVar.v("managedDevices")) {
            this.U2 = (ManagedDeviceCollectionPage) g0Var.b(kVar.s("managedDevices"), ManagedDeviceCollectionPage.class);
        }
        if (kVar.v("managedAppRegistrations")) {
            this.V2 = (ManagedAppRegistrationCollectionPage) g0Var.b(kVar.s("managedAppRegistrations"), ManagedAppRegistrationCollectionPage.class);
        }
        if (kVar.v("deviceManagementTroubleshootingEvents")) {
            this.W2 = (DeviceManagementTroubleshootingEventCollectionPage) g0Var.b(kVar.s("deviceManagementTroubleshootingEvents"), DeviceManagementTroubleshootingEventCollectionPage.class);
        }
        if (kVar.v("photos")) {
            this.f38090c3 = (ProfilePhotoCollectionPage) g0Var.b(kVar.s("photos"), ProfilePhotoCollectionPage.class);
        }
        if (kVar.v("activities")) {
            this.f38092d3 = (UserActivityCollectionPage) g0Var.b(kVar.s("activities"), UserActivityCollectionPage.class);
        }
        if (kVar.v("onlineMeetings")) {
            this.f38095e3 = (OnlineMeetingCollectionPage) g0Var.b(kVar.s("onlineMeetings"), OnlineMeetingCollectionPage.class);
        }
        if (kVar.v("chats")) {
            this.f38104h3 = (ChatCollectionPage) g0Var.b(kVar.s("chats"), ChatCollectionPage.class);
        }
        if (kVar.v("joinedTeams")) {
            this.f38107i3 = (TeamCollectionPage) g0Var.b(kVar.s("joinedTeams"), TeamCollectionPage.class);
        }
        if (kVar.v("permissionGrants")) {
            this.f38110j3 = (ResourceSpecificPermissionGrantCollectionPage) g0Var.b(kVar.s("permissionGrants"), ResourceSpecificPermissionGrantCollectionPage.class);
        }
    }
}
