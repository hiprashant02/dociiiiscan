package com.microsoft.identity.common.java.authorities;

import com.ironsource.b9;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectory;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectorySlice;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2StrategyParameters;
import com.microsoft.identity.common.java.util.CommonURIBuilder;
import com.microsoft.identity.common.java.util.StringUtil;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public abstract class Authority {
    private static final String ADFS_PATH_SEGMENT = "adfs";
    public static final String B2C = "B2C";
    private static final String B2C_PATH_SEGMENT = "tfp";
    public static final String CIAM = "CIAM";
    private static final String TAG = "Authority";
    private static final List<Authority> knownAuthorities = new ArrayList();
    private static final Object sLock = new Object();
    @c("type")
    protected String mAuthorityTypeString;
    @c("authority_url")
    protected String mAuthorityUrlString;
    @c("default")
    protected boolean mIsDefault = false;
    @c(AzureActiveDirectorySlice.SLICE_PARAMETER)
    public AzureActiveDirectorySlice mSlice;

    /* loaded from: classes4.dex */
    public static class KnownAuthorityResult {
        private ClientException mClientException;
        private boolean mKnown;

        KnownAuthorityResult(boolean z10, ClientException clientException) {
            this.mKnown = z10;
            this.mClientException = clientException;
        }

        public ClientException getClientException() {
            return this.mClientException;
        }

        public boolean getKnown() {
            return this.mKnown;
        }
    }

    public Authority() {
        if (!StringUtil.isNullOrEmpty("") || !StringUtil.isNullOrEmpty("")) {
            AzureActiveDirectorySlice azureActiveDirectorySlice = new AzureActiveDirectorySlice();
            azureActiveDirectorySlice.setSlice("");
            azureActiveDirectorySlice.setDataCenter("");
            this.mSlice = azureActiveDirectorySlice;
        }
    }

    public static void addKnownAuthorities(List<Authority> list) {
        synchronized (sLock) {
            knownAuthorities.addAll(list);
        }
    }

    private static boolean authorityIsKnownFromConfiguration(@NonNull String str) {
        if (str != null) {
            if (getEquivalentConfiguredAuthority(str) != null) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("authorityStr is marked non-null but is null");
    }

    private static Authority createAadAuthority(@NonNull CommonURIBuilder commonURIBuilder, @NonNull List<String> list) {
        if (commonURIBuilder != null) {
            if (list != null) {
                return new AzureActiveDirectoryAuthority(AzureActiveDirectoryAudience.getAzureActiveDirectoryAudience(commonURIBuilder.getScheme() + "://" + commonURIBuilder.getHost(), list.get(0)));
            }
            throw new NullPointerException("pathSegments is marked non-null but is null");
        }
        throw new NullPointerException("authorityCommonUriBuilder is marked non-null but is null");
    }

    public static Authority getAuthorityFromAuthorityUrl(String str) {
        try {
            CommonURIBuilder commonURIBuilder = new CommonURIBuilder(str);
            List<String> pathSegments = commonURIBuilder.getPathSegments();
            if (pathSegments.size() != 0 && (pathSegments.size() != 1 || !pathSegments.get(0).equals(""))) {
                if (authorityIsKnownFromConfiguration(str)) {
                    String str2 = getEquivalentConfiguredAuthority(str).mAuthorityTypeString;
                    if (B2C.equalsIgnoreCase(str2)) {
                        return new AzureActiveDirectoryB2CAuthority(str);
                    }
                    if (CIAM.equalsIgnoreCase(str2)) {
                        return new CIAMAuthority(str);
                    }
                    return createAadAuthority(commonURIBuilder, pathSegments);
                }
                String lowerCase = pathSegments.get(0).toLowerCase(Locale.ROOT);
                if (lowerCase.equals("adfs")) {
                    Logger.verbose(TAG + ":getAuthorityFromAuthorityUrl", "Authority type is ADFS");
                    return new ActiveDirectoryFederationServicesAuthority(str);
                } else if (lowerCase.equals(B2C_PATH_SEGMENT)) {
                    Logger.verbose(TAG + ":getAuthorityFromAuthorityUrl", "Authority type is B2C");
                    return new AzureActiveDirectoryB2CAuthority(str);
                } else if (str.contains(CIAMAuthority.CIAM_LOGIN_URL_SEGMENT)) {
                    Logger.verbose(TAG + ":getAuthorityFromAuthorityUrl", "Authority type is CIAM");
                    return new CIAMAuthority(str);
                } else {
                    Logger.verbose(TAG + ":getAuthorityFromAuthorityUrl", "Authority type default: AAD");
                    return createAadAuthority(commonURIBuilder, pathSegments);
                }
            } else if (str.contains(CIAMAuthority.CIAM_LOGIN_URL_SEGMENT)) {
                return new CIAMAuthority(CIAMAuthority.getFullAuthorityUrlFromAuthorityWithoutPath(str));
            } else {
                return new UnknownAuthority();
            }
        } catch (URISyntaxException unused) {
            throw new IllegalArgumentException("Invalid authority URL");
        }
    }

    private static Authority getEquivalentConfiguredAuthority(@NonNull String str) {
        if (str != null) {
            try {
                String authority = new URL(str).getAuthority();
                for (Authority authority2 : knownAuthorities) {
                    if (!StringUtil.isNullOrEmpty(authority2.mAuthorityUrlString) && authority.equalsIgnoreCase(new URL(authority2.mAuthorityUrlString).getAuthority())) {
                        return authority2;
                    }
                }
                return null;
            } catch (MalformedURLException e10) {
                Logger.errorPII(TAG, "Error parsing authority", e10);
                return null;
            }
        }
        throw new NullPointerException("authorityStr is marked non-null but is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.microsoft.identity.common.java.authorities.Authority.KnownAuthorityResult getKnownAuthorityResult(com.microsoft.identity.common.java.authorities.Authority r5) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.microsoft.identity.common.java.authorities.Authority.TAG
            r0.append(r1)
            java.lang.String r2 = ":getKnownAuthorityResult"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "Getting known authority result..."
            com.microsoft.identity.common.java.logging.Logger.verbose(r0, r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.net.URISyntaxException -> L31 java.io.IOException -> L3c
            r0.<init>()     // Catch: java.net.URISyntaxException -> L31 java.io.IOException -> L3c
            r0.append(r1)     // Catch: java.net.URISyntaxException -> L31 java.io.IOException -> L3c
            r0.append(r2)     // Catch: java.net.URISyntaxException -> L31 java.io.IOException -> L3c
            java.lang.String r0 = r0.toString()     // Catch: java.net.URISyntaxException -> L31 java.io.IOException -> L3c
            java.lang.String r1 = "Performing cloud discovery"
            com.microsoft.identity.common.java.logging.Logger.info(r0, r1)     // Catch: java.net.URISyntaxException -> L31 java.io.IOException -> L3c
            performCloudDiscovery()     // Catch: java.net.URISyntaxException -> L31 java.io.IOException -> L3c
            r0 = 0
            goto L47
        L31:
            r0 = move-exception
            com.microsoft.identity.common.java.exception.ClientException r1 = new com.microsoft.identity.common.java.exception.ClientException
            java.lang.String r3 = "malformed_url"
            java.lang.String r4 = "Unable to construct cloud discovery URL"
            r1.<init>(r3, r4, r0)
            goto L46
        L3c:
            r0 = move-exception
            com.microsoft.identity.common.java.exception.ClientException r1 = new com.microsoft.identity.common.java.exception.ClientException
            java.lang.String r3 = "io_error"
            java.lang.String r4 = "Unable to perform cloud discovery"
            r1.<init>(r3, r4, r0)
        L46:
            r0 = r1
        L47:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = com.microsoft.identity.common.java.authorities.Authority.TAG
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "Cloud discovery complete."
            com.microsoft.identity.common.java.logging.Logger.info(r1, r4)
            r1 = 0
            if (r0 != 0) goto L86
            boolean r5 = isKnownAuthority(r5)
            if (r5 != 0) goto L71
            com.microsoft.identity.common.java.exception.ClientException r0 = new com.microsoft.identity.common.java.exception.ClientException
            java.lang.String r5 = "unknown_authority"
            java.lang.String r2 = "Provided authority is not known.  MSAL will only make requests to known authorities"
            r0.<init>(r5, r2)
            goto L86
        L71:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            java.lang.String r1 = "Cloud is known."
            com.microsoft.identity.common.java.logging.Logger.info(r5, r1)
            r1 = 1
        L86:
            com.microsoft.identity.common.java.authorities.Authority$KnownAuthorityResult r5 = new com.microsoft.identity.common.java.authorities.Authority$KnownAuthorityResult
            r5.<init>(r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.identity.common.java.authorities.Authority.getKnownAuthorityResult(com.microsoft.identity.common.java.authorities.Authority):com.microsoft.identity.common.java.authorities.Authority$KnownAuthorityResult");
    }

    public static boolean isKnownAuthority(Authority authority) {
        boolean z10;
        boolean z11 = false;
        if (authority == null) {
            Logger.warn(TAG + ":isKnownAuthority", "Authority is null");
            return false;
        }
        Iterator<Authority> it2 = knownAuthorities.iterator();
        while (true) {
            if (it2.hasNext()) {
                Authority next = it2.next();
                if (next.mAuthorityUrlString != null && authority.getAuthorityURL() != null && authority.getAuthorityURL().getAuthority() != null) {
                    String str = next.mAuthorityUrlString;
                    Locale locale = Locale.ROOT;
                    if (str.toLowerCase(locale).contains(authority.getAuthorityURL().getAuthority().toLowerCase(locale))) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
        }
        boolean hasCloudHost = AzureActiveDirectory.hasCloudHost(authority.getAuthorityURL());
        if (z10 || hasCloudHost) {
            z11 = true;
        }
        StringBuilder sb2 = new StringBuilder();
        String str2 = TAG;
        sb2.append(str2);
        sb2.append(":isKnownAuthority");
        Logger.verbose(sb2.toString(), "Authority is known to developer? [" + z10 + b9.i.f23668e);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str2);
        sb3.append(":isKnownAuthority");
        Logger.verbose(sb3.toString(), "Authority is known to Microsoft? [" + hasCloudHost + b9.i.f23668e);
        return z11;
    }

    private static void performCloudDiscovery() {
        StringBuilder sb2 = new StringBuilder();
        String str = TAG;
        sb2.append(str);
        sb2.append(":performCloudDiscovery");
        Logger.info(sb2.toString(), "Performing cloud discovery...");
        synchronized (sLock) {
            Logger.info(str + ":performCloudDiscovery", "Acquired lock.");
            if (!AzureActiveDirectory.isInitialized()) {
                Logger.info(str + ":performCloudDiscovery", "Not initialized. Starting request.");
                AzureActiveDirectory.performCloudDiscovery();
                Logger.info(str + ":performCloudDiscovery", "Loaded cloud metadata.");
            }
        }
    }

    public abstract OAuth2Strategy createOAuth2Strategy(@NonNull OAuth2StrategyParameters oAuth2StrategyParameters);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Authority)) {
            return false;
        }
        Authority authority = (Authority) obj;
        if (!this.mAuthorityTypeString.equals(authority.mAuthorityTypeString)) {
            return false;
        }
        return getAuthorityUri().equals(authority.getAuthorityUri());
    }

    public String getAuthorityTypeString() {
        return this.mAuthorityTypeString;
    }

    public URL getAuthorityURL() {
        try {
            return getAuthorityUri().toURL();
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Authority URI is not a URL.", e10);
        }
    }

    public URI getAuthorityUri() {
        try {
            return new URI(this.mAuthorityUrlString);
        } catch (URISyntaxException e10) {
            throw new IllegalArgumentException("Authority URL is not a URI.", e10);
        }
    }

    public boolean getDefault() {
        return this.mIsDefault;
    }

    public AzureActiveDirectorySlice getSlice() {
        return this.mSlice;
    }

    public int hashCode() {
        return (this.mAuthorityTypeString.hashCode() * 31) + getAuthorityUri().hashCode();
    }

    public void setDefault(Boolean bool) {
        this.mIsDefault = bool.booleanValue();
    }

    public void setSlice(AzureActiveDirectorySlice azureActiveDirectorySlice) {
        this.mSlice = azureActiveDirectorySlice;
    }
}
