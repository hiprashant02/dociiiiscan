package com.microsoft.identity.common.internal.authorities;

import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.k;
import com.microsoft.identity.common.java.authorities.AccountsInOneOrganization;
import com.microsoft.identity.common.java.authorities.AllAccounts;
import com.microsoft.identity.common.java.authorities.AnyOrganizationalAccount;
import com.microsoft.identity.common.java.authorities.AnyPersonalAccount;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryAudience;
import com.microsoft.identity.common.logging.Logger;
import java.lang.reflect.Type;
/* loaded from: classes4.dex */
public class AzureActiveDirectoryAudienceDeserializer implements h<AzureActiveDirectoryAudience> {
    private static final String TAG = "AzureActiveDirectoryAudienceDeserializer";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.h
    public AzureActiveDirectoryAudience deserialize(i iVar, Type type, g gVar) {
        String str = TAG + ":deserialize";
        k g10 = iVar.g();
        i s10 = g10.s("type");
        if (s10 != null) {
            String j10 = s10.j();
            j10.hashCode();
            char c10 = 65535;
            switch (j10.hashCode()) {
                case -1852590113:
                    if (j10.equals("PersonalMicrosoftAccount")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 1997980721:
                    if (j10.equals("AzureADMultipleOrgs")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 2012013030:
                    if (j10.equals("AzureADMyOrg")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 2081443492:
                    if (j10.equals("AzureADandPersonalMicrosoftAccount")) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    Logger.verbose(str, "Type: PersonalMicrosoftAccount");
                    return (AzureActiveDirectoryAudience) gVar.b(g10, AnyPersonalAccount.class);
                case 1:
                    Logger.verbose(str, "Type: AzureADMultipleOrgs");
                    return (AzureActiveDirectoryAudience) gVar.b(g10, AnyOrganizationalAccount.class);
                case 2:
                    Logger.verbose(str, "Type: AzureADMyOrg");
                    return (AzureActiveDirectoryAudience) gVar.b(g10, AccountsInOneOrganization.class);
                case 3:
                    Logger.verbose(str, "Type: AzureADandPersonalMicrosoftAccount");
                    return (AzureActiveDirectoryAudience) gVar.b(g10, AllAccounts.class);
                default:
                    Logger.verbose(str, "Type: Unknown");
                    return (AzureActiveDirectoryAudience) gVar.b(g10, UnknownAudience.class);
            }
        }
        return null;
    }
}
