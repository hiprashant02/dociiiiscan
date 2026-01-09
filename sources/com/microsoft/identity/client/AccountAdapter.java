package com.microsoft.identity.client;

import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class AccountAdapter {
    private static final String TAG = "AccountAdapter";
    private static final CacheRecordFilter guestAccountsWithNoHomeTenantAccountFilter = new AnonymousClass1();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.AccountAdapter$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements CacheRecordFilter {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.microsoft.identity.client.AccountAdapter$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C04321 extends ArrayList<String> {
            final /* synthetic */ List val$homeRecords;

            C04321(List list) {
                this.val$homeRecords = list;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    add(((ICacheRecord) it2.next()).getAccount().getHomeAccountId());
                }
            }
        }

        AnonymousClass1() {
        }

        private boolean hasNoCorrespondingHomeAccount(ICacheRecord iCacheRecord, List<ICacheRecord> list) {
            return !new C04321(list).contains(iCacheRecord.getAccount().getHomeAccountId());
        }

        @Override // com.microsoft.identity.client.AccountAdapter.CacheRecordFilter
        public List<ICacheRecord> filter(List<ICacheRecord> list) {
            ArrayList arrayList = new ArrayList();
            List<ICacheRecord> filterCacheRecords = AccountAdapter.filterCacheRecords(list, new HomeAccountFilter(null));
            for (ICacheRecord iCacheRecord : AccountAdapter.filterCacheRecords(list, new GuestAccountFilter(null))) {
                if (hasNoCorrespondingHomeAccount(iCacheRecord, filterCacheRecords)) {
                    arrayList.add(iCacheRecord);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public interface CacheRecordFilter {
        List<ICacheRecord> filter(List<ICacheRecord> list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class GuestAccountFilter implements CacheRecordFilter {
        private GuestAccountFilter() {
        }

        /* synthetic */ GuestAccountFilter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.microsoft.identity.client.AccountAdapter.CacheRecordFilter
        public List<ICacheRecord> filter(List<ICacheRecord> list) {
            ArrayList arrayList = new ArrayList();
            for (ICacheRecord iCacheRecord : list) {
                if (!iCacheRecord.getAccount().getHomeAccountId().contains(iCacheRecord.getAccount().getLocalAccountId())) {
                    arrayList.add(iCacheRecord);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class HomeAccountFilter implements CacheRecordFilter {
        private HomeAccountFilter() {
        }

        /* synthetic */ HomeAccountFilter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.microsoft.identity.client.AccountAdapter.CacheRecordFilter
        public List<ICacheRecord> filter(List<ICacheRecord> list) {
            ArrayList arrayList = new ArrayList();
            for (ICacheRecord iCacheRecord : list) {
                if (iCacheRecord.getAccount().getHomeAccountId().contains(iCacheRecord.getAccount().getLocalAccountId())) {
                    arrayList.add(iCacheRecord);
                }
            }
            return arrayList;
        }
    }

    AccountAdapter() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<IAccount> adapt(List<ICacheRecord> list) {
        List<ICacheRecord> filterCacheRecords = filterCacheRecords(list, new HomeAccountFilter(null));
        List<ICacheRecord> filterCacheRecords2 = filterCacheRecords(list, new GuestAccountFilter(null));
        List<ICacheRecord> filterCacheRecords3 = filterCacheRecords(list, guestAccountsWithNoHomeTenantAccountFilter);
        filterCacheRecords2.removeAll(filterCacheRecords3);
        List<IAccount> createRootAccounts = createRootAccounts(filterCacheRecords);
        appendChildren(createRootAccounts, filterCacheRecords2);
        createRootAccounts.addAll(createIAccountsForGuestsNotSignedIntoHomeTenant(filterCacheRecords3));
        return createRootAccounts;
    }

    private static void appendChildren(List<IAccount> list, List<ICacheRecord> list2) {
        for (IAccount iAccount : list) {
            HashMap hashMap = new HashMap();
            for (ICacheRecord iCacheRecord : list2) {
                if (iCacheRecord.getAccount().getHomeAccountId().contains(iAccount.getId())) {
                    TenantProfile tenantProfile = new TenantProfile(null, getIdToken(iCacheRecord));
                    tenantProfile.setEnvironment(iCacheRecord.getAccount().getEnvironment());
                    hashMap.put(iCacheRecord.getAccount().getRealm(), tenantProfile);
                }
            }
            ((MultiTenantAccount) iAccount).setTenantProfiles(hashMap);
        }
    }

    private static List<IAccount> createIAccountsForGuestsNotSignedIntoHomeTenant(List<ICacheRecord> list) {
        HashMap hashMap = new HashMap();
        for (ICacheRecord iCacheRecord : list) {
            String homeAccountId = iCacheRecord.getAccount().getHomeAccountId();
            if (hashMap.get(homeAccountId) == null) {
                hashMap.put(homeAccountId, new ArrayList());
            }
            ((List) hashMap.get(homeAccountId)).add(iCacheRecord);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            MultiTenantAccount multiTenantAccount = new MultiTenantAccount(null, null);
            multiTenantAccount.setId(StringUtil.getTenantInfo((String) entry.getKey()).getKey());
            multiTenantAccount.setTenantId(StringUtil.getTenantInfo((String) entry.getKey()).getValue());
            multiTenantAccount.setEnvironment(((ICacheRecord) ((List) entry.getValue()).get(0)).getAccount().getEnvironment());
            HashMap hashMap2 = new HashMap();
            for (ICacheRecord iCacheRecord2 : (List) entry.getValue()) {
                hashMap2.put(iCacheRecord2.getAccount().getRealm(), new TenantProfile(null, getIdToken(iCacheRecord2)));
            }
            multiTenantAccount.setTenantProfiles(hashMap2);
            arrayList.add(multiTenantAccount);
        }
        return arrayList;
    }

    private static List<IAccount> createRootAccounts(List<ICacheRecord> list) {
        ArrayList arrayList = new ArrayList();
        for (ICacheRecord iCacheRecord : list) {
            MultiTenantAccount multiTenantAccount = new MultiTenantAccount(iCacheRecord.getAccount().getClientInfo(), getIdToken(iCacheRecord));
            multiTenantAccount.setHomeAccountId(iCacheRecord.getAccount().getHomeAccountId());
            multiTenantAccount.setTenantId(StringUtil.getTenantInfo(iCacheRecord.getAccount().getHomeAccountId()).getValue());
            multiTenantAccount.setEnvironment(iCacheRecord.getAccount().getEnvironment());
            arrayList.add(multiTenantAccount);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<ICacheRecord> filterCacheRecords(List<ICacheRecord> list, CacheRecordFilter cacheRecordFilter) {
        return cacheRecordFilter.filter(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AccountRecord getAccountInternal(String str, OAuth2TokenCache oAuth2TokenCache, String str2, String str3) {
        String str4 = TAG + ":getAccountInternal";
        if (!StringUtil.isNullOrEmpty(str2)) {
            return oAuth2TokenCache.getAccount(null, str, str2, str3);
        }
        com.microsoft.identity.common.logging.Logger.warn(str4, "homeAccountIdentifier was null or empty -- invalid criteria");
        return null;
    }

    private static IDToken getIdToken(ICacheRecord iCacheRecord) {
        String secret;
        if (iCacheRecord.getIdToken() != null) {
            secret = iCacheRecord.getIdToken().getSecret();
        } else if (iCacheRecord.getV1IdToken() != null) {
            secret = iCacheRecord.getV1IdToken().getSecret();
        } else {
            return null;
        }
        try {
            return new IDToken(secret);
        } catch (ServiceException unused) {
            throw new IllegalStateException("Failed to restore IdToken");
        }
    }
}
