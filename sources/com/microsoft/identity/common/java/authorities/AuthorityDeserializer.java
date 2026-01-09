package com.microsoft.identity.common.java.authorities;

import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.k;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.CommonURIBuilder;
import ij.d;
import java.lang.reflect.Type;
import java.net.URI;
/* loaded from: classes4.dex */
public class AuthorityDeserializer implements h<Authority> {
    private static final String TAG = "AuthorityDeserializer";

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.h
    public Authority deserialize(i iVar, Type type, g gVar) {
        String str;
        k g10 = iVar.g();
        i s10 = g10.s("type");
        if (s10 != null) {
            String j10 = s10.j();
            j10.hashCode();
            char c10 = 65535;
            switch (j10.hashCode()) {
                case 64548:
                    if (j10.equals("AAD")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 65043:
                    if (j10.equals(Authority.B2C)) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 2004016:
                    if (j10.equals("ADFS")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 2068242:
                    if (j10.equals(Authority.CIAM)) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    Logger.verbose(TAG + ":deserialize", "Type: AAD");
                    AzureActiveDirectoryAuthority azureActiveDirectoryAuthority = (AzureActiveDirectoryAuthority) gVar.b(g10, AzureActiveDirectoryAuthority.class);
                    if (azureActiveDirectoryAuthority != null && (str = azureActiveDirectoryAuthority.mAuthorityUrlString) != null) {
                        try {
                            CommonURIBuilder commonURIBuilder = new CommonURIBuilder(URI.create(str));
                            String str2 = commonURIBuilder.getScheme() + "://" + commonURIBuilder.getHost();
                            String lastPathSegment = commonURIBuilder.getLastPathSegment();
                            if (!d.b(lastPathSegment)) {
                                azureActiveDirectoryAuthority.mAudience = AzureActiveDirectoryAudience.getAzureActiveDirectoryAudience(str2, lastPathSegment);
                            }
                        } catch (IllegalArgumentException e10) {
                            Logger.error(TAG + ":deserialize", e10.getMessage(), e10);
                        }
                    }
                    return azureActiveDirectoryAuthority;
                case 1:
                    Logger.verbose(TAG + ":deserialize", "Type: B2C");
                    return (Authority) gVar.b(g10, AzureActiveDirectoryB2CAuthority.class);
                case 2:
                    Logger.verbose(TAG + ":deserialize", "Type: ADFS");
                    return (Authority) gVar.b(g10, ActiveDirectoryFederationServicesAuthority.class);
                case 3:
                    Logger.verbose(TAG + ":deserialize", "Type: CIAM");
                    return (Authority) gVar.b(g10, CIAMAuthority.class);
                default:
                    Logger.verbose(TAG + ":deserialize", "Type: Unknown");
                    return (Authority) gVar.b(g10, UnknownAuthority.class);
            }
        }
        return null;
    }
}
