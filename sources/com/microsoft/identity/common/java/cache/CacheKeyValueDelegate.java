package com.microsoft.identity.common.java.cache;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.k;
import com.google.gson.l;
import com.microsoft.identity.common.java.dto.AccountCredentialBase;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.Credential;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import md.c;
/* loaded from: classes4.dex */
public class CacheKeyValueDelegate implements ICacheKeyValueDelegate {
    public static final String CACHE_VALUE_SEPARATOR = "-";
    private static final String FOCI_PREFIX = "foci-";
    private static final String TAG = "CacheKeyValueDelegate";
    private final Gson mGson = new Gson();

    /* loaded from: classes4.dex */
    static class CacheKeyReplacements {
        static final String APPLICATION_IDENTIFIER = "<application_identifier>";
        static final String AUTH_SCHEME = "<auth_scheme>";
        static final String CLIENT_ID = "<client_id>";
        static final String CREDENTIAL_TYPE = "<credential_type>";
        static final String ENVIRONMENT = "<environment>";
        static final String HOME_ACCOUNT_ID = "<home_account_id>";
        static final String MAM_ENROLLMENT_IDENTIFIER = "<mam_enrollment_identifier>";
        static final String REALM = "<realm>";
        static final String REQUESTED_CLAIMS = "<requested_claims>";
        static final String TARGET = "<target>";

        CacheKeyReplacements() {
        }
    }

    public CacheKeyValueDelegate() {
        String str = TAG;
        Logger.verbose(str, "Init: " + str);
    }

    private String generateCacheValueInternal(Object obj) {
        k g10 = this.mGson.E(obj).g();
        if (obj instanceof AccountCredentialBase) {
            AccountCredentialBase accountCredentialBase = (AccountCredentialBase) obj;
            for (String str : accountCredentialBase.getAdditionalFields().keySet()) {
                g10.o(str, accountCredentialBase.getAdditionalFields().get(str));
            }
        }
        return this.mGson.w(g10);
    }

    private static Set<String> getExpectedJsonFields(Class<? extends AccountCredentialBase> cls) {
        HashSet hashSet = new HashSet();
        for (Field field : getSerializedNameAnnotatedFields(getFieldsUpTo(cls, AccountCredentialBase.class))) {
            hashSet.add(((c) field.getAnnotation(c.class)).value());
        }
        return hashSet;
    }

    private static List<Field> getFieldsUpTo(Class<?> cls, Class<?> cls2) {
        ArrayList arrayList = new ArrayList(Arrays.asList(cls.getDeclaredFields()));
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && (cls2 == null || !superclass.equals(cls2))) {
            arrayList.addAll(getFieldsUpTo(superclass, cls2));
        }
        return arrayList;
    }

    private static List<Field> getSerializedNameAnnotatedFields(List<Field> list) {
        ArrayList arrayList = new ArrayList();
        for (Field field : list) {
            if (((c) field.getAnnotation(c.class)) != null) {
                arrayList.add(field);
            }
        }
        return arrayList;
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheKeyValueDelegate
    public <T extends AccountCredentialBase> T fromCacheValue(String str, Class<? extends AccountCredentialBase> cls) {
        try {
            T t10 = (T) this.mGson.o(str, cls);
            if (!StringUtil.isNullOrEmpty(str)) {
                k g10 = new l().a(str).g();
                for (String str2 : getExpectedJsonFields(cls)) {
                    g10.x(str2);
                }
                HashMap hashMap = new HashMap();
                for (String str3 : g10.w()) {
                    hashMap.put(str3, g10.s(str3));
                }
                t10.setAdditionalFields(hashMap);
            }
            return t10;
        } catch (JsonSyntaxException unused) {
            Logger.error(TAG + ":fromCacheValue", "Failed to parse cache value.", null);
            return null;
        }
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheKeyValueDelegate
    public String generateCacheKey(AccountRecord accountRecord) {
        return "<home_account_id>-<environment>-<realm>".replace("<home_account_id>", StringUtil.sanitizeNullAndLowercaseAndTrim(accountRecord.getHomeAccountId())).replace("<environment>", StringUtil.sanitizeNullAndLowercaseAndTrim(accountRecord.getEnvironment())).replace("<realm>", StringUtil.sanitizeNullAndLowercaseAndTrim(accountRecord.getRealm()));
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheKeyValueDelegate
    public String generateCacheValue(AccountRecord accountRecord) {
        return generateCacheValueInternal(accountRecord);
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheKeyValueDelegate
    public String generateCacheValue(Credential credential) {
        return generateCacheValueInternal(credential);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0138  */
    @Override // com.microsoft.identity.common.java.cache.ICacheKeyValueDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String generateCacheKey(com.microsoft.identity.common.java.dto.Credential r8) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.identity.common.java.cache.CacheKeyValueDelegate.generateCacheKey(com.microsoft.identity.common.java.dto.Credential):java.lang.String");
    }
}
