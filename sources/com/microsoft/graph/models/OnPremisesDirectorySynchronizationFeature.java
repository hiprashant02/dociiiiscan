package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnPremisesDirectorySynchronizationFeature implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35267a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35268b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BlockCloudObjectTakeoverThroughHardMatchEnabled"}, value = "blockCloudObjectTakeoverThroughHardMatchEnabled")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f35269c;
    @a
    @c(alternate = {"BlockSoftMatchEnabled"}, value = "blockSoftMatchEnabled")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f35270d;
    @a
    @c(alternate = {"BypassDirSyncOverridesEnabled"}, value = "bypassDirSyncOverridesEnabled")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f35271e;
    @a
    @c(alternate = {"CloudPasswordPolicyForPasswordSyncedUsersEnabled"}, value = "cloudPasswordPolicyForPasswordSyncedUsersEnabled")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f35272f;
    @a
    @c(alternate = {"ConcurrentCredentialUpdateEnabled"}, value = "concurrentCredentialUpdateEnabled")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f35273g;
    @a
    @c(alternate = {"ConcurrentOrgIdProvisioningEnabled"}, value = "concurrentOrgIdProvisioningEnabled")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f35274h;
    @a
    @c(alternate = {"DeviceWritebackEnabled"}, value = "deviceWritebackEnabled")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f35275i;
    @a
    @c(alternate = {"DirectoryExtensionsEnabled"}, value = "directoryExtensionsEnabled")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f35276j;
    @a
    @c(alternate = {"FopeConflictResolutionEnabled"}, value = "fopeConflictResolutionEnabled")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f35277k;
    @a
    @c(alternate = {"GroupWriteBackEnabled"}, value = "groupWriteBackEnabled")

    /* renamed from: l  reason: collision with root package name */
    public Boolean f35278l;
    @a
    @c(alternate = {"PasswordSyncEnabled"}, value = "passwordSyncEnabled")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f35279m;
    @a
    @c(alternate = {"PasswordWritebackEnabled"}, value = "passwordWritebackEnabled")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f35280n;
    @a
    @c(alternate = {"QuarantineUponProxyAddressesConflictEnabled"}, value = "quarantineUponProxyAddressesConflictEnabled")

    /* renamed from: o  reason: collision with root package name */
    public Boolean f35281o;
    @a
    @c(alternate = {"QuarantineUponUpnConflictEnabled"}, value = "quarantineUponUpnConflictEnabled")

    /* renamed from: p  reason: collision with root package name */
    public Boolean f35282p;
    @a
    @c(alternate = {"SoftMatchOnUpnEnabled"}, value = "softMatchOnUpnEnabled")

    /* renamed from: q  reason: collision with root package name */
    public Boolean f35283q;
    @a
    @c(alternate = {"SynchronizeUpnForManagedUsersEnabled"}, value = "synchronizeUpnForManagedUsersEnabled")

    /* renamed from: r  reason: collision with root package name */
    public Boolean f35284r;
    @a
    @c(alternate = {"UnifiedGroupWritebackEnabled"}, value = "unifiedGroupWritebackEnabled")

    /* renamed from: s  reason: collision with root package name */
    public Boolean f35285s;
    @a
    @c(alternate = {"UserForcePasswordChangeOnLogonEnabled"}, value = "userForcePasswordChangeOnLogonEnabled")

    /* renamed from: t  reason: collision with root package name */
    public Boolean f35286t;
    @a
    @c(alternate = {"UserWritebackEnabled"}, value = "userWritebackEnabled")

    /* renamed from: u  reason: collision with root package name */
    public Boolean f35287u;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35268b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
