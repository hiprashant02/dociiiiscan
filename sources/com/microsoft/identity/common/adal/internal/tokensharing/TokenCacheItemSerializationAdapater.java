package com.microsoft.identity.common.adal.internal.tokensharing;

import com.google.gson.JsonParseException;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.k;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.o;
import com.microsoft.identity.common.adal.internal.cache.ADALTokenCacheItem;
import java.lang.reflect.Type;
/* loaded from: classes4.dex */
public final class TokenCacheItemSerializationAdapater implements h<ADALTokenCacheItem>, o<ADALTokenCacheItem> {
    private static final String TAG = "TokenCacheItemSerializationAdapater";

    private void throwIfParameterMissing(k kVar, String str) {
        if (kVar.v(str)) {
            return;
        }
        throw new JsonParseException(TAG + "Attribute " + str + " is missing for deserialization.");
    }

    private void throwIfParameterNull(String str, String str2) {
        if (str != null) {
            return;
        }
        throw new JsonParseException(TAG + "Attribute " + str2 + " is null for serialization.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.h
    public ADALTokenCacheItem deserialize(i iVar, Type type, g gVar) {
        k g10 = iVar.g();
        throwIfParameterMissing(g10, "authority");
        throwIfParameterMissing(g10, "id_token");
        throwIfParameterMissing(g10, "foci");
        throwIfParameterMissing(g10, "refresh_token");
        String j10 = g10.s("id_token").j();
        ADALTokenCacheItem aDALTokenCacheItem = new ADALTokenCacheItem();
        aDALTokenCacheItem.setAuthority(g10.s("authority").j());
        aDALTokenCacheItem.setRawIdToken(j10);
        aDALTokenCacheItem.setFamilyClientId(g10.s("foci").j());
        aDALTokenCacheItem.setRefreshToken(g10.s("refresh_token").j());
        return aDALTokenCacheItem;
    }

    @Override // com.google.gson.o
    public i serialize(ADALTokenCacheItem aDALTokenCacheItem, Type type, n nVar) {
        throwIfParameterNull(aDALTokenCacheItem.getAuthority(), "authority");
        throwIfParameterNull(aDALTokenCacheItem.getRefreshToken(), "refresh_token");
        throwIfParameterNull(aDALTokenCacheItem.getRawIdToken(), "id_token");
        throwIfParameterNull(aDALTokenCacheItem.getFamilyClientId(), "foci");
        k kVar = new k();
        kVar.o("authority", new m(aDALTokenCacheItem.getAuthority()));
        kVar.o("refresh_token", new m(aDALTokenCacheItem.getRefreshToken()));
        kVar.o("id_token", new m(aDALTokenCacheItem.getRawIdToken()));
        kVar.o("foci", new m(aDALTokenCacheItem.getFamilyClientId()));
        return kVar;
    }
}
