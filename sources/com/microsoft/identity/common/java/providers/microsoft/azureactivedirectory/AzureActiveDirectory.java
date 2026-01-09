package com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory;

import com.google.gson.Gson;
import com.google.gson.reflect.a;
import com.microsoft.identity.common.java.authorities.Environment;
import com.microsoft.identity.common.java.cache.HttpCache;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.net.HttpClient;
import com.microsoft.identity.common.java.net.HttpResponse;
import com.microsoft.identity.common.java.net.UrlConnectionHttpClient;
import com.microsoft.identity.common.java.providers.IdentityProvider;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2StrategyParameters;
import com.microsoft.identity.common.java.util.CommonURIBuilder;
import com.microsoft.identity.common.java.util.ObjectMapper;
import com.microsoft.identity.common.java.util.StringUtil;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AzureActiveDirectory extends IdentityProvider<AzureActiveDirectoryOAuth2Strategy, AzureActiveDirectoryOAuth2Configuration> {
    private static final String AAD_INSTANCE_DISCOVERY_ENDPOINT = "/common/discovery/instance";
    private static final String API_VERSION = "api-version";
    private static final String API_VERSION_VALUE = "1.1";
    private static final String AUTHORIZATION_ENDPOINT = "authorization_endpoint";
    private static final String AUTHORIZATION_ENDPOINT_VALUE = "https://login.microsoftonline.com/common/oauth2/v2.0/authorize";
    private static final String METADATA = "metadata";
    private static final String TAG = "AzureActiveDirectory";
    private static final String TENANT_DISCOVERY_ENDPOINT = "tenant_discovery_endpoint";
    private static ConcurrentMap<String, AzureActiveDirectoryCloud> sAadClouds = new ConcurrentHashMap();
    private static boolean sIsInitialized = false;
    private static Environment sEnvironment = Environment.Production;
    private static final HttpClient httpClient = UrlConnectionHttpClient.getDefaultInstance();

    private static List<AzureActiveDirectoryCloud> deserializeClouds(String str) {
        return (List) new Gson().p(str, a.getParameterized(List.class, AzureActiveDirectoryCloud.class).getType());
    }

    public static synchronized AzureActiveDirectoryCloud getAzureActiveDirectoryCloud(@NonNull URL url) {
        AzureActiveDirectoryCloud azureActiveDirectoryCloud;
        synchronized (AzureActiveDirectory.class) {
            if (url != null) {
                azureActiveDirectoryCloud = sAadClouds.get(url.getHost().toLowerCase(Locale.US));
            } else {
                throw new NullPointerException("authorityUrl is marked non-null but is null");
            }
        }
        return azureActiveDirectoryCloud;
    }

    public static synchronized AzureActiveDirectoryCloud getAzureActiveDirectoryCloudFromHostName(@NonNull String str) {
        AzureActiveDirectoryCloud azureActiveDirectoryCloud;
        synchronized (AzureActiveDirectory.class) {
            if (str != null) {
                azureActiveDirectoryCloud = sAadClouds.get(str.toLowerCase(Locale.US));
            } else {
                throw new NullPointerException("preferredCacheHostName is marked non-null but is null");
            }
        }
        return azureActiveDirectoryCloud;
    }

    public static synchronized List<AzureActiveDirectoryCloud> getClouds() {
        synchronized (AzureActiveDirectory.class) {
            if (sAadClouds != null) {
                return new ArrayList(sAadClouds.values());
            }
            return new ArrayList();
        }
    }

    public static synchronized String getDefaultCloudUrl() {
        synchronized (AzureActiveDirectory.class) {
            if (sEnvironment == Environment.PreProduction) {
                return AzureActiveDirectoryEnvironment.PREPRODUCTION_CLOUD_URL;
            }
            return AzureActiveDirectoryEnvironment.PRODUCTION_CLOUD_URL;
        }
    }

    public static synchronized Environment getEnvironment() {
        Environment environment;
        synchronized (AzureActiveDirectory.class) {
            environment = sEnvironment;
        }
        return environment;
    }

    public static synchronized Set<String> getHosts() {
        synchronized (AzureActiveDirectory.class) {
            ConcurrentMap<String, AzureActiveDirectoryCloud> concurrentMap = sAadClouds;
            if (concurrentMap != null) {
                return concurrentMap.keySet();
            }
            return null;
        }
    }

    public static synchronized boolean hasCloudHost(@NonNull URL url) {
        boolean containsKey;
        synchronized (AzureActiveDirectory.class) {
            if (url != null) {
                containsKey = sAadClouds.containsKey(url.getHost().toLowerCase(Locale.US));
            } else {
                throw new NullPointerException("authorityUrl is marked non-null but is null");
            }
        }
        return containsKey;
    }

    public static synchronized void initializeCloudMetadata(@NonNull String str, @NonNull Map<String, String> map) {
        synchronized (AzureActiveDirectory.class) {
            if (str != null) {
                if (map != null) {
                    boolean containsKey = map.containsKey(TENANT_DISCOVERY_ENDPOINT);
                    String str2 = map.get(METADATA);
                    if (!containsKey) {
                        sAadClouds.put(str, new AzureActiveDirectoryCloud(false));
                        return;
                    } else if (StringUtil.isNullOrEmpty(str2)) {
                        sAadClouds.put(str, new AzureActiveDirectoryCloud(str, str));
                        return;
                    } else {
                        for (AzureActiveDirectoryCloud azureActiveDirectoryCloud : deserializeClouds(str2)) {
                            azureActiveDirectoryCloud.setIsValidated(true);
                            for (String str3 : azureActiveDirectoryCloud.getHostAliases()) {
                                sAadClouds.put(str3.toLowerCase(Locale.US), azureActiveDirectoryCloud);
                            }
                        }
                        sIsInitialized = true;
                        return;
                    }
                }
                throw new NullPointerException("discoveryResponse is marked non-null but is null");
            }
            throw new NullPointerException("authorityHost is marked non-null but is null");
        }
    }

    public static synchronized boolean isInitialized() {
        boolean z10;
        synchronized (AzureActiveDirectory.class) {
            z10 = sIsInitialized;
        }
        return z10;
    }

    static synchronized boolean isValidCloudHost(@NonNull URL url) {
        boolean z10;
        synchronized (AzureActiveDirectory.class) {
            if (url != null) {
                if (hasCloudHost(url) && getAzureActiveDirectoryCloud(url).isValidated()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                throw new NullPointerException("authorityUrl is marked non-null but is null");
            }
        }
        return z10;
    }

    public static synchronized void performCloudDiscovery() {
        synchronized (AzureActiveDirectory.class) {
            HttpResponse httpResponse = httpClient.get(new URL(new CommonURIBuilder(getDefaultCloudUrl() + AAD_INSTANCE_DISCOVERY_ENDPOINT).setParameter(API_VERSION, API_VERSION_VALUE).setParameter("authorization_endpoint", AUTHORIZATION_ENDPOINT_VALUE).build().toString()), new HashMap());
            if (httpResponse.getStatusCode() >= 400) {
                Logger.warn(TAG + ":performCloudDiscovery", "Error getting cloud information");
            } else {
                HttpCache.flush();
                StringBuilder sb2 = new StringBuilder();
                String str = TAG;
                sb2.append(str);
                sb2.append(":performCloudDiscovery");
                Logger.info(sb2.toString(), "Parsing response.");
                AzureActiveDirectoryInstanceResponse azureActiveDirectoryInstanceResponse = (AzureActiveDirectoryInstanceResponse) ObjectMapper.deserializeJsonStringToObject(httpResponse.getBody(), AzureActiveDirectoryInstanceResponse.class);
                Logger.info(str + ":performCloudDiscovery", "Discovered [" + azureActiveDirectoryInstanceResponse.getClouds().size() + "] clouds.");
                Iterator<AzureActiveDirectoryCloud> it2 = azureActiveDirectoryInstanceResponse.getClouds().iterator();
                while (it2.hasNext()) {
                    AzureActiveDirectoryCloud next = it2.next();
                    next.setIsValidated(true);
                    for (String str2 : next.getHostAliases()) {
                        sAadClouds.put(str2.toLowerCase(Locale.US), next);
                    }
                }
                sIsInitialized = true;
            }
        }
    }

    public static synchronized void putCloud(@NonNull String str, AzureActiveDirectoryCloud azureActiveDirectoryCloud) {
        synchronized (AzureActiveDirectory.class) {
            if (str != null) {
                sAadClouds.put(str.toLowerCase(Locale.US), azureActiveDirectoryCloud);
            } else {
                throw new NullPointerException("host is marked non-null but is null");
            }
        }
    }

    public static synchronized void setEnvironment(@NonNull Environment environment) {
        synchronized (AzureActiveDirectory.class) {
            if (environment != null) {
                if (environment != sEnvironment) {
                    sIsInitialized = false;
                    sEnvironment = environment;
                }
            } else {
                throw new NullPointerException("environment is marked non-null but is null");
            }
        }
    }

    @Override // com.microsoft.identity.common.java.providers.IdentityProvider
    public AzureActiveDirectoryOAuth2Strategy createOAuth2Strategy(@NonNull AzureActiveDirectoryOAuth2Configuration azureActiveDirectoryOAuth2Configuration, @NonNull IPlatformComponents iPlatformComponents) {
        if (azureActiveDirectoryOAuth2Configuration != null) {
            if (iPlatformComponents != null) {
                return new AzureActiveDirectoryOAuth2Strategy(azureActiveDirectoryOAuth2Configuration, OAuth2StrategyParameters.builder().platformComponents(iPlatformComponents).build());
            }
            throw new NullPointerException("commonComponents is marked non-null but is null");
        }
        throw new NullPointerException("config is marked non-null but is null");
    }
}
