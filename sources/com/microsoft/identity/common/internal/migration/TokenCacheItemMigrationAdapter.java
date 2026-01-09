package com.microsoft.identity.common.internal.migration;

import com.ironsource.b9;
import com.microsoft.identity.common.adal.internal.cache.ADALTokenCacheItem;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.ITokenCacheItem;
import com.microsoft.identity.common.java.controllers.BaseController;
import com.microsoft.identity.common.java.foci.FociQueryUtilities;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftRefreshToken;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectory;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAccount;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsOAuth2Configuration;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsOAuth2Strategy;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsRefreshToken;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsTokenResponse;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2StrategyParameters;
import com.microsoft.identity.common.java.providers.oauth2.TokenErrorResponse;
import com.microsoft.identity.common.java.providers.oauth2.TokenResult;
import com.microsoft.identity.common.java.util.StringUtil;
import java.net.URL;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class TokenCacheItemMigrationAdapter {
    private static final String COMMON = "/common";
    private static final String TAG = "TokenCacheItemMigrationAdapter";
    public static final ExecutorService sBackgroundExecutor = Executors.newCachedThreadPool();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.migration.TokenCacheItemMigrationAdapter$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ List val$filteredTokens;
        final /* synthetic */ CountDownLatch val$latch;
        final /* synthetic */ Map val$redirects;
        final /* synthetic */ List val$result;
        final /* synthetic */ int val$subIndex;

        AnonymousClass1(List list, int i10, Map map, List list2, CountDownLatch countDownLatch) {
            this.val$filteredTokens = list;
            this.val$subIndex = i10;
            this.val$redirects = map;
            this.val$result = list2;
            this.val$latch = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            ADALTokenCacheItem aDALTokenCacheItem = (ADALTokenCacheItem) this.val$filteredTokens.get(this.val$subIndex);
            Map.Entry<MicrosoftAccount, MicrosoftRefreshToken> renewToken = TokenCacheItemMigrationAdapter.renewToken((String) this.val$redirects.get(aDALTokenCacheItem.getClientId()), aDALTokenCacheItem);
            if (renewToken != null) {
                this.val$result.add(renewToken);
            }
            this.val$latch.countDown();
        }
    }

    @NonNull
    public static List<ADALTokenCacheItem> filterDuplicateTokens(@NonNull Collection<ADALTokenCacheItem> collection) {
        if (collection != null) {
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            for (ADALTokenCacheItem aDALTokenCacheItem : collection) {
                if (aDALTokenCacheItem.getResource() == null) {
                    Logger.warn(TAG, "Skipping resourceless token.");
                } else {
                    if (hashMap.get(aDALTokenCacheItem.getRefreshToken()) == null) {
                        hashMap.put(aDALTokenCacheItem.getRefreshToken(), aDALTokenCacheItem);
                    }
                    if (hashMap.get(aDALTokenCacheItem.getRefreshToken()) != null && aDALTokenCacheItem.getAuthority().contains(COMMON)) {
                        hashMap.put(aDALTokenCacheItem.getRefreshToken(), aDALTokenCacheItem);
                    }
                }
            }
            arrayList.addAll(hashMap.values());
            return arrayList;
        }
        throw new NullPointerException("cacheItems is marked non-null but is null");
    }

    public static ADALTokenCacheItem findFrt(@NonNull List<ADALTokenCacheItem> list) {
        if (list != null) {
            String str = TAG + ":findFrt";
            for (ADALTokenCacheItem aDALTokenCacheItem : list) {
                if (!StringUtil.isNullOrEmpty(aDALTokenCacheItem.getRefreshToken()) && !StringUtil.isNullOrEmpty(aDALTokenCacheItem.getFamilyClientId())) {
                    Logger.verbose(str, "Frt found.");
                    return aDALTokenCacheItem;
                }
            }
            return null;
        }
        throw new NullPointerException("cacheItems is marked non-null but is null");
    }

    public static ADALTokenCacheItem findMrrt(@NonNull List<ADALTokenCacheItem> list) {
        if (list != null) {
            String str = TAG + ":findMrrt";
            for (ADALTokenCacheItem aDALTokenCacheItem : list) {
                if (!StringUtil.isNullOrEmpty(aDALTokenCacheItem.getRefreshToken()) && aDALTokenCacheItem.getIsMultiResourceRefreshToken()) {
                    Logger.verbose(str, "Mrrt found.");
                    return aDALTokenCacheItem;
                }
            }
            return null;
        }
        throw new NullPointerException("cacheItems is marked non-null but is null");
    }

    public static ADALTokenCacheItem findRt(@NonNull List<ADALTokenCacheItem> list) {
        if (list != null) {
            String str = TAG + ":findRt";
            for (ADALTokenCacheItem aDALTokenCacheItem : list) {
                if (!StringUtil.isNullOrEmpty(aDALTokenCacheItem.getRefreshToken())) {
                    Logger.verbose(str, "RT found.");
                    return aDALTokenCacheItem;
                }
            }
            return null;
        }
        throw new NullPointerException("cacheItems is marked non-null but is null");
    }

    @NonNull
    public static String getScopesForTokenRequest(@NonNull String str) {
        if (str != null) {
            String scopeFromResource = MicrosoftStsOAuth2Strategy.getScopeFromResource(str);
            return scopeFromResource + TokenAuthenticationScheme.SCHEME_DELIMITER + BaseController.getDelimitedDefaultScopeString();
        }
        throw new NullPointerException("v1Resource is marked non-null but is null");
    }

    public static void logTokenResultError(@NonNull UUID uuid, @NonNull TokenResult tokenResult) {
        if (uuid != null) {
            if (tokenResult != null) {
                TokenErrorResponse errorResponse = tokenResult.getErrorResponse();
                String str = TAG;
                String uuid2 = uuid.toString();
                Logger.warn(str, uuid2, "Status code: [" + errorResponse.getStatusCode() + b9.i.f23668e);
                String uuid3 = uuid.toString();
                Logger.warn(str, uuid3, "Error description: [" + errorResponse.getErrorDescription() + b9.i.f23668e);
                return;
            }
            throw new NullPointerException("tokenResult is marked non-null but is null");
        }
        throw new NullPointerException("correlationId is marked non-null but is null");
    }

    public static List<Map.Entry<MicrosoftAccount, MicrosoftRefreshToken>> migrateTokens(@NonNull Map<String, String> map, @NonNull Collection<ADALTokenCacheItem> collection) {
        if (map != null) {
            if (collection != null) {
                ArrayList arrayList = new ArrayList();
                if (AdalMigrationAdapter.loadCloudDiscoveryMetadata()) {
                    Map<String, List<ADALTokenCacheItem>> preferentiallySelectTokens = preferentiallySelectTokens(splitTokensByClientId(filterDuplicateTokens(collection)));
                    ArrayList arrayList2 = new ArrayList();
                    for (List<ADALTokenCacheItem> list : preferentiallySelectTokens.values()) {
                        arrayList2.addAll(list);
                    }
                    arrayList.addAll(renewTokens(map, arrayList2));
                }
                return arrayList;
            }
            throw new NullPointerException("cacheItems is marked non-null but is null");
        }
        throw new NullPointerException("redirects is marked non-null but is null");
    }

    public static Map<String, List<ADALTokenCacheItem>> preferentiallySelectTokens(@NonNull Map<String, List<ADALTokenCacheItem>> map) {
        if (map != null) {
            String str = TAG + ":preferentiallySelectTokens";
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, List<ADALTokenCacheItem>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<ADALTokenCacheItem> value = entry.getValue();
                ADALTokenCacheItem findFrt = findFrt(value);
                if (findFrt == null) {
                    Logger.verbose(str, "FRT was null. Try MRRT.");
                    findFrt = findMrrt(value);
                }
                if (findFrt == null) {
                    Logger.verbose(str, "MRRT was null. Try RT.");
                    findFrt = findRt(value);
                }
                if (findFrt != null) {
                    if (hashMap.get(key) == null) {
                        hashMap.put(key, new ArrayList());
                    }
                    ((List) hashMap.get(key)).add(findFrt);
                } else {
                    Logger.warn(str, "Refresh token could not be located.");
                }
            }
            return hashMap;
        }
        throw new NullPointerException("tokensByClientId is marked non-null but is null");
    }

    public static Map.Entry<MicrosoftAccount, MicrosoftRefreshToken> renewToken(String str, @NonNull ITokenCacheItem iTokenCacheItem) {
        String scopesForTokenRequest;
        if (iTokenCacheItem != null) {
            if (StringUtil.isNullOrEmpty(str)) {
                return null;
            }
            try {
                String authority = iTokenCacheItem.getAuthority();
                String clientId = iTokenCacheItem.getClientId();
                String refreshToken = iTokenCacheItem.getRefreshToken();
                MicrosoftStsOAuth2Configuration microsoftStsOAuth2Configuration = new MicrosoftStsOAuth2Configuration();
                microsoftStsOAuth2Configuration.setAuthorityUrl(new URL(authority));
                UUID randomUUID = UUID.randomUUID();
                if (StringUtil.isNullOrEmpty(iTokenCacheItem.getResource())) {
                    scopesForTokenRequest = BaseController.getDelimitedDefaultScopeString();
                } else {
                    scopesForTokenRequest = getScopesForTokenRequest(iTokenCacheItem.getResource());
                }
                String str2 = scopesForTokenRequest;
                MicrosoftStsOAuth2Strategy microsoftStsOAuth2Strategy = new MicrosoftStsOAuth2Strategy(microsoftStsOAuth2Configuration, OAuth2StrategyParameters.builder().build());
                TokenResult requestToken = microsoftStsOAuth2Strategy.requestToken(FociQueryUtilities.createTokenRequest(clientId, str2, refreshToken, str, microsoftStsOAuth2Strategy, randomUUID, "2"));
                if (requestToken.getSuccess()) {
                    MicrosoftStsTokenResponse microsoftStsTokenResponse = (MicrosoftStsTokenResponse) requestToken.getTokenResponse();
                    microsoftStsTokenResponse.setClientId(clientId);
                    MicrosoftStsAccount createAccount = microsoftStsOAuth2Strategy.createAccount(microsoftStsTokenResponse);
                    MicrosoftStsRefreshToken microsoftStsRefreshToken = new MicrosoftStsRefreshToken(microsoftStsTokenResponse);
                    microsoftStsRefreshToken.setEnvironment(AzureActiveDirectory.getAzureActiveDirectoryCloud(new URL(authority)).getPreferredCacheHostName());
                    return new AbstractMap.SimpleEntry(createAccount, microsoftStsRefreshToken);
                }
                Logger.warn(TAG, randomUUID.toString(), "TokenRequest was unsuccessful.");
                if (requestToken.getErrorResponse() == null) {
                    return null;
                }
                logTokenResultError(randomUUID, requestToken);
                return null;
            } catch (Exception e10) {
                Logger.errorPII(TAG, "Failed to request new refresh token...", e10);
                return null;
            }
        }
        throw new NullPointerException("targetCacheItemToRenew is marked non-null but is null");
    }

    private static List<Map.Entry<MicrosoftAccount, MicrosoftRefreshToken>> renewTokens(@NonNull Map<String, String> map, @NonNull List<ADALTokenCacheItem> list) {
        if (map != null) {
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                CountDownLatch countDownLatch = new CountDownLatch(size);
                for (int i10 = 0; i10 < size; i10++) {
                    sBackgroundExecutor.submit(new AnonymousClass1(list, i10, map, arrayList, countDownLatch));
                }
                try {
                    countDownLatch.await();
                } catch (InterruptedException e10) {
                    Logger.error(TAG, "Interrupted while requesting tokens...", e10);
                    Thread.currentThread().interrupt();
                }
                return arrayList;
            }
            throw new NullPointerException("filteredTokens is marked non-null but is null");
        }
        throw new NullPointerException("redirects is marked non-null but is null");
    }

    @NonNull
    public static Map<String, List<ADALTokenCacheItem>> splitTokensByClientId(@NonNull List<ADALTokenCacheItem> list) {
        if (list != null) {
            Logger.verbose(TAG + ":splitTokensByClientId", "Splitting [" + list.size() + "] cache items.");
            HashMap hashMap = new HashMap();
            for (ADALTokenCacheItem aDALTokenCacheItem : list) {
                if (hashMap.get(aDALTokenCacheItem.getClientId()) == null) {
                    hashMap.put(aDALTokenCacheItem.getClientId(), new ArrayList());
                }
                ((List) hashMap.get(aDALTokenCacheItem.getClientId())).add(aDALTokenCacheItem);
            }
            return hashMap;
        }
        throw new NullPointerException("cacheItemsIn is marked non-null but is null");
    }
}
