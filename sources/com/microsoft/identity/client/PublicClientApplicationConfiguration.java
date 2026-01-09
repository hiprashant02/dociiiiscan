package com.microsoft.identity.client;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.microsoft.identity.client.configuration.AccountMode;
import com.microsoft.identity.client.configuration.HttpConfiguration;
import com.microsoft.identity.client.configuration.LoggerConfiguration;
import com.microsoft.identity.client.exception.MsalClientException;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.adal.internal.AuthenticationSettings;
import com.microsoft.identity.common.internal.authorities.UnknownAudience;
import com.microsoft.identity.common.internal.broker.PackageHelper;
import com.microsoft.identity.common.internal.telemetry.TelemetryConfiguration;
import com.microsoft.identity.common.java.authorities.Authority;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryAudience;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryAuthority;
import com.microsoft.identity.common.java.authorities.Environment;
import com.microsoft.identity.common.java.authorities.UnknownAuthority;
import com.microsoft.identity.common.java.configuration.LibraryConfiguration;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache;
import com.microsoft.identity.common.java.ui.AuthorizationAgent;
import com.microsoft.identity.common.java.ui.BrowserDescriptor;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import md.c;
/* loaded from: classes4.dex */
public class PublicClientApplicationConfiguration {
    private static final String BROKER_REDIRECT_URI_SCHEME_AND_SEPARATOR = "msauth://";
    public static final String INVALID_REDIRECT_MSG = "Invalid, null, or malformed redirect_uri supplied";
    private static final String TAG = "PublicClientApplicationConfiguration";
    @c("handle_null_taskaffinity")
    private Boolean handleNullTaskAffinity;
    @c("authorization_in_current_task")
    private Boolean isAuthorizationInCurrentTask;
    @c("account_mode")
    private AccountMode mAccountMode;
    private transient Context mAppContext;
    @c("authorities")
    private List<Authority> mAuthorities;
    @c("authorization_user_agent")
    private AuthorizationAgent mAuthorizationAgent;
    @c("browser_safelist")
    private List<BrowserDescriptor> mBrowserSafeList;
    @c("client_capabilities")
    private String mClientCapabilities;
    @c("client_id")
    private String mClientId;
    @c("environment")
    private Environment mEnvironment;
    @c("http")
    private HttpConfiguration mHttpConfiguration;
    private transient boolean mIsSharedDevice = false;
    @c("logging")
    private LoggerConfiguration mLoggerConfiguration;
    @c("multiple_clouds_supported")
    private Boolean mMultipleCloudsSupported;
    private transient OAuth2TokenCache mOAuth2TokenCache;
    @c("preferred_browser")
    private BrowserDescriptor mPreferredBrowser;
    @c("redirect_uri")
    private String mRedirectUri;
    @c("minimum_required_broker_protocol_version")
    private String mRequiredBrokerProtocolVersion;
    @c("telemetry")
    private TelemetryConfiguration mTelemetryConfiguration;
    @c("broker_redirect_uri_registered")
    private Boolean mUseBroker;
    @c("power_opt_check_for_network_req_enabled")
    private Boolean powerOptCheckEnabled;
    @c("web_view_zoom_controls_enabled")
    private Boolean webViewZoomControlsEnabled;
    @c("web_view_zoom_enabled")
    private Boolean webViewZoomEnabled;

    /* loaded from: classes4.dex */
    public static final class SerializedNames {
        static final String ACCOUNT_MODE = "account_mode";
        static final String AUTHORITIES = "authorities";
        static final String AUTHORIZATION_IN_CURRENT_TASK = "authorization_in_current_task";
        static final String AUTHORIZATION_USER_AGENT = "authorization_user_agent";
        static final String BROWSER_SAFE_LIST = "browser_safelist";
        static final String CLIENT_CAPABILITIES = "client_capabilities";
        static final String CLIENT_ID = "client_id";
        static final String ENVIRONMENT = "environment";
        static final String HANDLE_TASKS_WITH_NULL_TASKAFFINITY = "handle_null_taskaffinity";
        static final String HTTP = "http";
        static final String LOGGING = "logging";
        static final String MULTIPLE_CLOUDS_SUPPORTED = "multiple_clouds_supported";
        static final String POWER_OPT_CHECK_FOR_NETWORK_REQUEST_ENABLED = "power_opt_check_for_network_req_enabled";
        static final String PREFERRED_BROWSER = "preferred_browser";
        static final String REDIRECT_URI = "redirect_uri";
        static final String REQUIRED_BROKER_PROTOCOL_VERSION = "minimum_required_broker_protocol_version";
        static final String TELEMETRY = "telemetry";
        static final String USE_BROKER = "broker_redirect_uri_registered";
        static final String WEB_VIEW_ZOOM_CONTROLS_ENABLED = "web_view_zoom_controls_enabled";
        static final String WEB_VIEW_ZOOM_ENABLED = "web_view_zoom_enabled";
    }

    private void checkDefaultAuthoritySpecified() {
        List<Authority> list = this.mAuthorities;
        if (list != null && list.size() > 1) {
            int i10 = 0;
            for (Authority authority : this.mAuthorities) {
                if (authority.getDefault()) {
                    i10++;
                }
            }
            if (i10 != 0) {
                if (i10 > 1) {
                    throw new IllegalArgumentException("More than one authority in your configuration is marked as default.  Only one authority may be default.");
                }
                return;
            }
            throw new IllegalArgumentException("One authority in your configuration must be marked as default.");
        }
    }

    private void checkManifestPermissions() {
        Boolean bool = this.handleNullTaskAffinity;
        if (bool != null && bool.booleanValue() && this.mAppContext.getPackageManager().checkPermission("android.permission.REORDER_TASKS", this.mAppContext.getPackageName()) != 0) {
            throw new IllegalStateException("You requested that we handle null taskAffinity but your manifest does not include the REORDER_TASKS permission");
        }
    }

    private boolean hasSchemeAndAuthority(String str) {
        boolean z10;
        String str2 = TAG + ":hasSchemeAndAuthority";
        try {
            Uri parse = Uri.parse(str);
            if (!TextUtils.isEmpty(parse.getScheme())) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z11 = !TextUtils.isEmpty(parse.getAuthority());
            if (!z10 || !z11) {
                return false;
            }
            return true;
        } catch (NullPointerException e10) {
            com.microsoft.identity.common.internal.logging.Logger.errorPII(str2, INVALID_REDIRECT_MSG, e10);
            return false;
        }
    }

    public static boolean isBrokerRedirectUri(String str, String str2) {
        String str3 = "msauth://" + str2 + "/";
        if (str != null && str.startsWith(str3)) {
            return true;
        }
        return false;
    }

    private boolean isValidAuthenticatorRedirectUri() {
        Signature[] signatureArr;
        String str = TAG + ":isValidAuthenticatorRedirectUri";
        try {
            PackageInfo packageInfo = this.mAppContext.getPackageManager().getPackageInfo(AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME, 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0) {
                Signature signature = signatureArr[0];
                MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                messageDigest.update(signature.toByteArray());
                String encodeToString = Base64.encodeToString(messageDigest.digest(), 2);
                if (AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_RELEASE_SIGNATURE.equalsIgnoreCase(encodeToString) || AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_DEBUG_SIGNATURE.equalsIgnoreCase(encodeToString)) {
                    if (!this.mRedirectUri.equalsIgnoreCase(new Uri.Builder().scheme("msauth").authority(this.mAppContext.getPackageName()).appendPath(encodeToString).build().toString())) {
                        if (this.mRedirectUri.equalsIgnoreCase("urn:ietf:wg:oauth:2.0:oob")) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException e10) {
            com.microsoft.identity.common.internal.logging.Logger.error(str, "Unexpected error in getting package info/signature for Authenticator", e10);
        }
        return false;
    }

    private static void nullConfigurationCheck(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be null.  Invalid configuration.");
    }

    private void validateAzureActiveDirectoryAuthority(AzureActiveDirectoryAuthority azureActiveDirectoryAuthority) {
        AzureActiveDirectoryAudience azureActiveDirectoryAudience = azureActiveDirectoryAuthority.mAudience;
        if (azureActiveDirectoryAudience != null && (azureActiveDirectoryAudience instanceof UnknownAudience)) {
            throw new IllegalArgumentException("Unrecognized audience type for AzureActiveDirectoryAuthority -- null, invalid, or unknown type specified");
        }
    }

    private static boolean validateCustomTabRedirectActivity(Context context, String str) {
        String str2 = TAG + ":validateCustomTabRedirectActivity";
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setDataAndNormalize(Uri.parse(str));
        boolean z10 = false;
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 64)) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            String name = BrowserTabActivity.class.getName();
            if (LibraryConfiguration.getInstance().isAuthorizationInCurrentTask()) {
                name = CurrentTaskBrowserTabActivity.class.getName();
            }
            if (activityInfo.name.equals(name) && activityInfo.packageName.equals(context.getPackageName())) {
                z10 = true;
            } else {
                com.microsoft.identity.common.logging.Logger.warn(str2, String.format("Another application %s is listening for the URL scheme %s", activityInfo.packageName, str));
                throw new MsalClientException(MsalClientException.MULTIPLE_APPS_LISTENING_CUSTOM_URL_SCHEME, "More than one app is listening for the URL scheme defined for BrowserTabActivity in the AndroidManifest. The package name of this other app is: " + activityInfo.packageName);
            }
        }
        return z10;
    }

    private void validateRedirectUri(String str) {
        boolean z10;
        Context context = this.mAppContext;
        boolean z11 = true;
        if (context != null && AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME.equalsIgnoreCase(context.getPackageName())) {
            z10 = !isValidAuthenticatorRedirectUri();
        } else {
            if (!TextUtils.isEmpty(str) && hasSchemeAndAuthority(str)) {
                z11 = false;
            }
            z10 = z11;
        }
        if (!z10) {
            return;
        }
        throw new IllegalArgumentException(INVALID_REDIRECT_MSG);
    }

    private void verifyRedirectUriWithAppSignature() {
        Uri build;
        String str = TAG + ":verifyRedirectUriWithAppSignature";
        String packageName = this.mAppContext.getPackageName();
        try {
            Signature[] signatures = PackageHelper.getSignatures(PackageHelper.getPackageInfo(this.mAppContext.getPackageManager(), packageName));
            if (signatures.length > 0) {
                Signature signature = signatures[0];
                MessageDigest messageDigest = MessageDigest.getInstance("SHA");
                messageDigest.update(signature.toByteArray());
                if (this.mRedirectUri.equalsIgnoreCase(new Uri.Builder().scheme("msauth").authority(packageName).appendPath(Base64.encodeToString(messageDigest.digest(), 2)).build().toString())) {
                    return;
                }
                throw new MsalClientException(MsalClientException.REDIRECT_URI_VALIDATION_ERROR, "The redirect URI in the configuration file doesn't match with the one generated with package name and signature hash. Please verify the uri in the config file and your app registration in Azure portal.We expected '" + build.toString() + "' and we received '" + this.mRedirectUri + "'.");
            }
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException e10) {
            com.microsoft.identity.common.internal.logging.Logger.error(str, "Unexpected error in verifyRedirectUriWithAppSignature()", e10);
            throw new MsalClientException("unknown_error", "Unexpected error in verifyRedirectUriWithAppSignature()", e10);
        }
    }

    public Boolean authorizationInCurrentTask() {
        return this.isAuthorizationInCurrentTask;
    }

    public void checkIntentFilterAddedToAppManifestForBrokerFlow() {
        String str = TAG + ":checkIntentFilterAddedToAppManifestForBrokerFlow";
        if ((getAuthorizationAgent() == AuthorizationAgent.DEFAULT || getAuthorizationAgent() == AuthorizationAgent.BROWSER) && !validateCustomTabRedirectActivity(this.mAppContext, this.mRedirectUri)) {
            String simpleName = BrowserTabActivity.class.getSimpleName();
            if (LibraryConfiguration.getInstance().isAuthorizationInCurrentTask()) {
                simpleName = CurrentTaskBrowserTabActivity.class.getSimpleName();
            }
            Uri parse = Uri.parse(this.mRedirectUri);
            throw new MsalClientException(MsalClientException.APP_MANIFEST_VALIDATION_ERROR, "Intent filter for: " + simpleName + " is missing.  Please make sure you have the following activity in your AndroidManifest.xml \n\n<activity android:name=\"com.microsoft.identity.client." + simpleName + "\">\n\t<intent-filter>\n\t\t<action android:name=\"android.intent.action.VIEW\" />\n\t\t<category android:name=\"android.intent.category.DEFAULT\" />\n\t\t<category android:name=\"android.intent.category.BROWSABLE\" />\n\t\t<data\n\t\t\tandroid:host=\"" + parse.getHost() + "\"\n\t\t\tandroid:path=\"" + parse.getPath() + "\"\n\t\t\tandroid:scheme=\"" + parse.getScheme() + "\" />\n\t</intent-filter>\n</activity>\n");
        } else if (!this.mUseBroker.booleanValue()) {
        } else {
            Context context = this.mAppContext;
            if (context != null && AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME.equalsIgnoreCase(context.getPackageName()) && isValidAuthenticatorRedirectUri()) {
                return;
            }
            Context context2 = this.mAppContext;
            if (context2 != null && !isBrokerRedirectUri(this.mRedirectUri, context2.getPackageName())) {
                com.microsoft.identity.common.internal.logging.Logger.warn(str, "The app is still using legacy MSAL redirect uri. Switch to MSAL local auth.  For brokered auth, the redirect URI is expected to conform to 'msauth://<authority>/.*' where the authority in that uri is the package name of the app. This package name is listed as 'applicationId' in the build.gradle file.");
                this.mUseBroker = Boolean.FALSE;
                return;
            }
            verifyRedirectUriWithAppSignature();
        }
    }

    public AccountMode getAccountMode() {
        return this.mAccountMode;
    }

    public Context getAppContext() {
        return this.mAppContext;
    }

    public List<Authority> getAuthorities() {
        return this.mAuthorities;
    }

    public AuthorizationAgent getAuthorizationAgent() {
        return this.mAuthorizationAgent;
    }

    public List<BrowserDescriptor> getBrowserSafeList() {
        return this.mBrowserSafeList;
    }

    public String getClientCapabilities() {
        return this.mClientCapabilities;
    }

    public String getClientId() {
        return this.mClientId;
    }

    public Authority getDefaultAuthority() {
        List<Authority> list = this.mAuthorities;
        if (list == null) {
            return null;
        }
        if (list.size() > 1) {
            for (Authority authority : this.mAuthorities) {
                if (authority.getDefault()) {
                    return authority;
                }
            }
            return null;
        }
        return this.mAuthorities.get(0);
    }

    public Environment getEnvironment() {
        return this.mEnvironment;
    }

    public HttpConfiguration getHttpConfiguration() {
        return this.mHttpConfiguration;
    }

    public boolean getIsSharedDevice() {
        return this.mIsSharedDevice;
    }

    public LoggerConfiguration getLoggerConfiguration() {
        return this.mLoggerConfiguration;
    }

    public Boolean getMultipleCloudsSupported() {
        return this.mMultipleCloudsSupported;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OAuth2TokenCache getOAuth2TokenCache() {
        return this.mOAuth2TokenCache;
    }

    public BrowserDescriptor getPreferredBrowser() {
        return this.mPreferredBrowser;
    }

    public String getRedirectUri() {
        return this.mRedirectUri;
    }

    public String getRequiredBrokerProtocolVersion() {
        return this.mRequiredBrokerProtocolVersion;
    }

    public TelemetryConfiguration getTelemetryConfiguration() {
        return this.mTelemetryConfiguration;
    }

    public Boolean getUseBroker() {
        return this.mUseBroker;
    }

    public boolean isDefaultAuthorityConfigured() {
        if (getDefaultAuthority() != null) {
            return true;
        }
        return false;
    }

    public Boolean isHandleNullTaskAffinityEnabled() {
        return this.handleNullTaskAffinity;
    }

    public Boolean isPowerOptCheckForEnabled() {
        return this.powerOptCheckEnabled;
    }

    public boolean isWebViewZoomControlsEnabled() {
        return this.webViewZoomControlsEnabled.booleanValue();
    }

    public boolean isWebViewZoomEnabled() {
        return this.webViewZoomEnabled.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void mergeConfiguration(PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        String str = publicClientApplicationConfiguration.mClientId;
        if (str == null) {
            str = this.mClientId;
        }
        this.mClientId = str;
        String str2 = publicClientApplicationConfiguration.mRedirectUri;
        if (str2 == null) {
            str2 = this.mRedirectUri;
        }
        this.mRedirectUri = str2;
        List<Authority> list = publicClientApplicationConfiguration.mAuthorities;
        if (list == null) {
            list = this.mAuthorities;
        }
        this.mAuthorities = list;
        AuthorizationAgent authorizationAgent = publicClientApplicationConfiguration.mAuthorizationAgent;
        if (authorizationAgent == null) {
            authorizationAgent = this.mAuthorizationAgent;
        }
        this.mAuthorizationAgent = authorizationAgent;
        Environment environment = publicClientApplicationConfiguration.mEnvironment;
        if (environment == null) {
            environment = this.mEnvironment;
        }
        this.mEnvironment = environment;
        HttpConfiguration httpConfiguration = publicClientApplicationConfiguration.mHttpConfiguration;
        if (httpConfiguration == null) {
            httpConfiguration = this.mHttpConfiguration;
        }
        this.mHttpConfiguration = httpConfiguration;
        Boolean bool = publicClientApplicationConfiguration.mMultipleCloudsSupported;
        if (bool == null) {
            bool = this.mMultipleCloudsSupported;
        }
        this.mMultipleCloudsSupported = bool;
        Boolean bool2 = publicClientApplicationConfiguration.mUseBroker;
        if (bool2 == null) {
            bool2 = this.mUseBroker;
        }
        this.mUseBroker = bool2;
        TelemetryConfiguration telemetryConfiguration = publicClientApplicationConfiguration.mTelemetryConfiguration;
        if (telemetryConfiguration == null) {
            telemetryConfiguration = this.mTelemetryConfiguration;
        }
        this.mTelemetryConfiguration = telemetryConfiguration;
        String str3 = publicClientApplicationConfiguration.mRequiredBrokerProtocolVersion;
        if (str3 == null) {
            str3 = this.mRequiredBrokerProtocolVersion;
        }
        this.mRequiredBrokerProtocolVersion = str3;
        BrowserDescriptor browserDescriptor = publicClientApplicationConfiguration.mPreferredBrowser;
        if (browserDescriptor == null) {
            browserDescriptor = this.mPreferredBrowser;
        }
        this.mPreferredBrowser = browserDescriptor;
        List<BrowserDescriptor> list2 = this.mBrowserSafeList;
        if (list2 == null) {
            this.mBrowserSafeList = publicClientApplicationConfiguration.mBrowserSafeList;
        } else {
            List<BrowserDescriptor> list3 = publicClientApplicationConfiguration.mBrowserSafeList;
            if (list3 != null) {
                list2.addAll(list3);
            }
        }
        AccountMode accountMode = publicClientApplicationConfiguration.mAccountMode;
        if (accountMode == AccountMode.MULTIPLE) {
            accountMode = this.mAccountMode;
        }
        this.mAccountMode = accountMode;
        String str4 = publicClientApplicationConfiguration.mClientCapabilities;
        if (str4 == null) {
            str4 = this.mClientCapabilities;
        }
        this.mClientCapabilities = str4;
        boolean z10 = publicClientApplicationConfiguration.mIsSharedDevice;
        if (z10) {
            z10 = this.mIsSharedDevice;
        }
        this.mIsSharedDevice = z10;
        LoggerConfiguration loggerConfiguration = publicClientApplicationConfiguration.mLoggerConfiguration;
        if (loggerConfiguration == null) {
            loggerConfiguration = this.mLoggerConfiguration;
        }
        this.mLoggerConfiguration = loggerConfiguration;
        Boolean bool3 = publicClientApplicationConfiguration.webViewZoomControlsEnabled;
        if (bool3 == null) {
            bool3 = this.webViewZoomControlsEnabled;
        }
        this.webViewZoomControlsEnabled = bool3;
        Boolean bool4 = publicClientApplicationConfiguration.webViewZoomEnabled;
        if (bool4 == null) {
            bool4 = this.webViewZoomEnabled;
        }
        this.webViewZoomEnabled = bool4;
        Boolean bool5 = publicClientApplicationConfiguration.powerOptCheckEnabled;
        if (bool5 == null) {
            bool5 = this.powerOptCheckEnabled;
        }
        this.powerOptCheckEnabled = bool5;
        Boolean bool6 = publicClientApplicationConfiguration.handleNullTaskAffinity;
        if (bool6 == null) {
            bool6 = this.handleNullTaskAffinity;
        }
        this.handleNullTaskAffinity = bool6;
        Boolean bool7 = publicClientApplicationConfiguration.isAuthorizationInCurrentTask;
        if (bool7 == null) {
            bool7 = this.isAuthorizationInCurrentTask;
        }
        this.isAuthorizationInCurrentTask = bool7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setAppContext(Context context) {
        this.mAppContext = context;
    }

    public void setClientId(String str) {
        this.mClientId = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIsSharedDevice(boolean z10) {
        this.mIsSharedDevice = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOAuth2TokenCache(OAuth2TokenCache oAuth2TokenCache) {
        this.mOAuth2TokenCache = oAuth2TokenCache;
    }

    public void setPowerOptCheckEnabled(Boolean bool) {
        this.powerOptCheckEnabled = bool;
    }

    public void setRedirectUri(String str) {
        this.mRedirectUri = str;
    }

    public void setTokenCacheSecretKeys(byte[] bArr) {
        AuthenticationSettings.INSTANCE.setSecretKey(bArr);
    }

    public void setWebViewZoomControlsEnabled(boolean z10) {
        this.webViewZoomControlsEnabled = Boolean.valueOf(z10);
    }

    public void setWebViewZoomEnabled(boolean z10) {
        this.webViewZoomEnabled = Boolean.valueOf(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void validateConfiguration() {
        List<BrowserDescriptor> list;
        validateRedirectUri(this.mRedirectUri);
        nullConfigurationCheck("client_id", this.mClientId);
        checkDefaultAuthoritySpecified();
        checkManifestPermissions();
        if (!this.mAuthorizationAgent.equals(AuthorizationAgent.WEBVIEW) && ((list = this.mBrowserSafeList) == null || list.isEmpty())) {
            throw new IllegalArgumentException("Null browser safe list configured.");
        }
        for (Authority authority : this.mAuthorities) {
            if (!(authority instanceof UnknownAuthority)) {
                if (authority instanceof AzureActiveDirectoryAuthority) {
                    validateAzureActiveDirectoryAuthority((AzureActiveDirectoryAuthority) authority);
                }
            } else {
                throw new IllegalArgumentException("Unrecognized authority type -- null, invalid or unknown type specified.");
            }
        }
    }
}
