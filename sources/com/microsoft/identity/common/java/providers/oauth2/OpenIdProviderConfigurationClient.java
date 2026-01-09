package com.microsoft.identity.common.java.providers.oauth2;

import com.google.gson.Gson;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.net.HttpClient;
import com.microsoft.identity.common.java.net.HttpResponse;
import com.microsoft.identity.common.java.net.UrlConnectionHttpClient;
import com.microsoft.identity.common.java.util.CommonURIBuilder;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class OpenIdProviderConfigurationClient {
    private static final String HTTPS_SCHEME = "https";
    private static final String TAG = "OpenIdProviderConfigurationClient";
    private static final String WELL_KNOWN_CONFIG_HOST = "login.microsoftonline.com";
    private static final String WELL_KNOWN_CONFIG_PATH = "/.well-known/openid-configuration";
    private static final ExecutorService sBackgroundExecutor = Executors.newCachedThreadPool();
    private static final Map<URI, OpenIdProviderConfiguration> sConfigCache = new HashMap();
    private static final HttpClient httpClient = UrlConnectionHttpClient.getDefaultInstance();
    private static final Gson GSON = new Gson();

    /* renamed from: com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfigurationClient$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$authority;
        final /* synthetic */ OpenIdProviderConfigurationCallback val$callback;

        AnonymousClass1(OpenIdProviderConfigurationCallback openIdProviderConfigurationCallback, String str) {
            this.val$callback = openIdProviderConfigurationCallback;
            this.val$authority = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.val$callback.onTaskCompleted(OpenIdProviderConfigurationClient.this.loadOpenIdProviderConfigurationFromAuthority(this.val$authority));
            } catch (ServiceException e10) {
                this.val$callback.onError(e10);
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface OpenIdProviderConfigurationCallback extends TaskCompletedCallbackWithError<OpenIdProviderConfiguration, Exception> {
    }

    private void cacheConfiguration(@NonNull URI uri, @NonNull OpenIdProviderConfiguration openIdProviderConfiguration) {
        if (uri != null) {
            if (openIdProviderConfiguration != null) {
                sConfigCache.put(uri, openIdProviderConfiguration);
                return;
            }
            throw new NullPointerException("parsedConfig is marked non-null but is null");
        }
        throw new NullPointerException("configUrl is marked non-null but is null");
    }

    private synchronized OpenIdProviderConfiguration loadOpenIdProviderConfigurationInternal(@NonNull String str, String str2) {
        String str3;
        if (str != null) {
            try {
                if (str2 != null) {
                    str3 = sanitize(str) + WELL_KNOWN_CONFIG_PATH + str2;
                } else {
                    str3 = sanitize(str) + WELL_KNOWN_CONFIG_PATH;
                }
                URI uri = new URI(str3);
                OpenIdProviderConfiguration openIdProviderConfiguration = sConfigCache.get(uri);
                if (openIdProviderConfiguration != null) {
                    Logger.info(TAG + ":loadOpenIdProviderConfiguration", "Using cached metadata result.");
                    return openIdProviderConfiguration;
                }
                StringBuilder sb2 = new StringBuilder();
                String str4 = TAG;
                sb2.append(str4);
                sb2.append(":loadOpenIdProviderConfiguration");
                Logger.verbose(sb2.toString(), "Config URL is valid.");
                Logger.verbosePII(str4 + ":loadOpenIdProviderConfiguration", "Using request URL: " + uri);
                HttpResponse httpResponse = httpClient.get(uri.toURL(), new HashMap());
                int statusCode = httpResponse.getStatusCode();
                if (200 == statusCode && !StringUtil.isNullOrEmpty(httpResponse.getBody())) {
                    OpenIdProviderConfiguration parseMetadata = parseMetadata(httpResponse.getBody());
                    cacheConfiguration(uri, parseMetadata);
                    return parseMetadata;
                }
                throw new ServiceException(ServiceException.OPENID_PROVIDER_CONFIGURATION_FAILED_TO_LOAD, "OpenId Provider Configuration metadata failed to load with status: " + statusCode, null);
            } catch (IOException | URISyntaxException e10) {
                throw new ServiceException(ServiceException.OPENID_PROVIDER_CONFIGURATION_FAILED_TO_LOAD, "IOException while requesting metadata", e10);
            }
        }
        throw new NullPointerException("tenantedAuthorityString is marked non-null but is null");
    }

    private OpenIdProviderConfiguration parseMetadata(@NonNull String str) {
        if (str != null) {
            return (OpenIdProviderConfiguration) GSON.o(str, OpenIdProviderConfiguration.class);
        }
        throw new NullPointerException("body is marked non-null but is null");
    }

    private String sanitize(@NonNull String str) {
        if (str != null) {
            String trim = str.trim();
            if (str.endsWith("/")) {
                return str.substring(0, trim.length() - 1);
            }
            return trim;
        }
        throw new NullPointerException("issuer is marked non-null but is null");
    }

    public void loadOpenIdProviderConfiguration(@NonNull OpenIdProviderConfigurationCallback openIdProviderConfigurationCallback, @NonNull String str) {
        if (openIdProviderConfigurationCallback != null) {
            if (str != null) {
                sBackgroundExecutor.submit(new AnonymousClass1(openIdProviderConfigurationCallback, str));
                return;
            }
            throw new NullPointerException("authority is marked non-null but is null");
        }
        throw new NullPointerException("callback is marked non-null but is null");
    }

    public synchronized OpenIdProviderConfiguration loadOpenIdProviderConfigurationFromAuthority(@NonNull String str) {
        if (str != null) {
        } else {
            throw new NullPointerException("authorityUrl is marked non-null but is null");
        }
        return loadOpenIdProviderConfigurationInternal(str, null);
    }

    public synchronized OpenIdProviderConfiguration loadOpenIdProviderConfigurationFromAuthorityWithExtraParams(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
            } else {
                throw new NullPointerException("extraParams is marked non-null but is null");
            }
        } else {
            throw new NullPointerException("authorityUrl is marked non-null but is null");
        }
        return loadOpenIdProviderConfigurationInternal(str, str2);
    }

    public synchronized OpenIdProviderConfiguration loadOpenIdProviderConfigurationFromTenant(@NonNull String str) {
        if (str != null) {
            try {
            } catch (URISyntaxException e10) {
                throw new ServiceException(ServiceException.OPENID_PROVIDER_CONFIGURATION_FAILED_TO_LOAD, "IOException while requesting metadata", e10);
            }
        } else {
            throw new NullPointerException("tenantIdentifier is marked non-null but is null");
        }
        return loadOpenIdProviderConfigurationInternal(new CommonURIBuilder().setScheme("https").setHost(WELL_KNOWN_CONFIG_HOST).setPathSegments(str).build().toString(), null);
    }
}
