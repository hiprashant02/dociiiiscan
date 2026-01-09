package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SharepointSettings extends Entity {
    @a
    @c(alternate = {"SharingBlockedDomainList"}, value = "sharingBlockedDomainList")
    public java.util.List<String> A;
    @a
    @c(alternate = {"SharingCapability"}, value = "sharingCapability")
    public SharingCapabilities B;
    @a
    @c(alternate = {"SharingDomainRestrictionMode"}, value = "sharingDomainRestrictionMode")
    public SharingDomainRestrictionMode C;
    @a
    @c(alternate = {"SiteCreationDefaultManagedPath"}, value = "siteCreationDefaultManagedPath")
    public String D;
    @a
    @c(alternate = {"SiteCreationDefaultStorageLimitInMB"}, value = "siteCreationDefaultStorageLimitInMB")
    public Integer E;
    @a
    @c(alternate = {"TenantDefaultTimezone"}, value = "tenantDefaultTimezone")
    public String F;
    @a
    @c(alternate = {"AllowedDomainGuidsForSyncApp"}, value = "allowedDomainGuidsForSyncApp")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<UUID> f37037d;
    @a
    @c(alternate = {"AvailableManagedPathsForSiteCreation"}, value = "availableManagedPathsForSiteCreation")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f37038e;
    @a
    @c(alternate = {"DeletedUserPersonalSiteRetentionPeriodInDays"}, value = "deletedUserPersonalSiteRetentionPeriodInDays")

    /* renamed from: f  reason: collision with root package name */
    public Integer f37039f;
    @a
    @c(alternate = {"ExcludedFileExtensionsForSyncApp"}, value = "excludedFileExtensionsForSyncApp")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<String> f37040g;
    @a
    @c(alternate = {"IdleSessionSignOut"}, value = "idleSessionSignOut")

    /* renamed from: h  reason: collision with root package name */
    public IdleSessionSignOut f37041h;
    @a
    @c(alternate = {"ImageTaggingOption"}, value = "imageTaggingOption")

    /* renamed from: i  reason: collision with root package name */
    public ImageTaggingChoice f37042i;
    @a
    @c(alternate = {"IsCommentingOnSitePagesEnabled"}, value = "isCommentingOnSitePagesEnabled")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f37043j;
    @a
    @c(alternate = {"IsFileActivityNotificationEnabled"}, value = "isFileActivityNotificationEnabled")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f37044k;
    @a
    @c(alternate = {"IsLegacyAuthProtocolsEnabled"}, value = "isLegacyAuthProtocolsEnabled")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f37045l;
    @a
    @c(alternate = {"IsLoopEnabled"}, value = "isLoopEnabled")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f37046m;
    @a
    @c(alternate = {"IsMacSyncAppEnabled"}, value = "isMacSyncAppEnabled")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f37047n;
    @a
    @c(alternate = {"IsRequireAcceptingUserToMatchInvitedUserEnabled"}, value = "isRequireAcceptingUserToMatchInvitedUserEnabled")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f37048o;
    @a
    @c(alternate = {"IsResharingByExternalUsersEnabled"}, value = "isResharingByExternalUsersEnabled")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f37049p;
    @a
    @c(alternate = {"IsSharePointMobileNotificationEnabled"}, value = "isSharePointMobileNotificationEnabled")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f37050q;
    @a
    @c(alternate = {"IsSharePointNewsfeedEnabled"}, value = "isSharePointNewsfeedEnabled")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f37051r;
    @a
    @c(alternate = {"IsSiteCreationEnabled"}, value = "isSiteCreationEnabled")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f37052s;
    @a
    @c(alternate = {"IsSiteCreationUIEnabled"}, value = "isSiteCreationUIEnabled")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f37053t;
    @a
    @c(alternate = {"IsSitePagesCreationEnabled"}, value = "isSitePagesCreationEnabled")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f37054u;
    @a
    @c(alternate = {"IsSitesStorageLimitAutomatic"}, value = "isSitesStorageLimitAutomatic")

    /* renamed from: v  reason: collision with root package name */
    public Boolean f37055v;
    @a
    @c(alternate = {"IsSyncButtonHiddenOnPersonalSite"}, value = "isSyncButtonHiddenOnPersonalSite")

    /* renamed from: w  reason: collision with root package name */
    public Boolean f37056w;
    @a
    @c(alternate = {"IsUnmanagedSyncAppForTenantRestricted"}, value = "isUnmanagedSyncAppForTenantRestricted")

    /* renamed from: x  reason: collision with root package name */
    public Boolean f37057x;
    @a
    @c(alternate = {"PersonalSiteDefaultStorageLimitInMB"}, value = "personalSiteDefaultStorageLimitInMB")

    /* renamed from: y  reason: collision with root package name */
    public Long f37058y;
    @a
    @c(alternate = {"SharingAllowedDomainList"}, value = "sharingAllowedDomainList")

    /* renamed from: z  reason: collision with root package name */
    public java.util.List<String> f37059z;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
