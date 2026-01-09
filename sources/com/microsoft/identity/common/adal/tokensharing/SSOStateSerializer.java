package com.microsoft.identity.common.adal.tokensharing;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.d;
import com.microsoft.identity.common.adal.internal.cache.ADALTokenCacheItem;
import com.microsoft.identity.common.adal.internal.tokensharing.TokenCacheItemSerializationAdapater;
import com.microsoft.identity.common.java.exception.ClientException;
import java.util.ArrayList;
import java.util.List;
import md.c;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class SSOStateSerializer {
    private static final Gson GSON = new d().e(ADALTokenCacheItem.class, new TokenCacheItemSerializationAdapater()).b();
    @c("tokenCacheItems")
    private final List<ADALTokenCacheItem> mTokenCacheItems;
    @c("version")
    private final int version;

    private SSOStateSerializer() {
        this.version = 1;
        this.mTokenCacheItems = new ArrayList();
    }

    public static ADALTokenCacheItem deserialize(String str) {
        return new SSOStateSerializer().internalDeserialize(str);
    }

    private ADALTokenCacheItem getTokenItem() {
        List<ADALTokenCacheItem> list = this.mTokenCacheItems;
        if (list != null && !list.isEmpty()) {
            return this.mTokenCacheItems.get(0);
        }
        throw new ClientException(ClientException.TOKEN_CACHE_ITEM_NOT_FOUND, "There is no token cache item in the SSOStateContainer.");
    }

    private int getVersion() {
        return 1;
    }

    private ADALTokenCacheItem internalDeserialize(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.getInt("version") == getVersion()) {
                return ((SSOStateSerializer) GSON.o(str, SSOStateSerializer.class)).getTokenItem();
            }
            throw new ClientException(ClientException.TOKEN_SHARING_DESERIALIZATION_ERROR, "Fail to deserialize because the blob version is incompatible. The version of the serializedBlob is " + jSONObject.getInt("version") + ". And the target class version is " + getVersion());
        } catch (JsonParseException | JSONException e10) {
            throw new ClientException(ClientException.TOKEN_SHARING_DESERIALIZATION_ERROR, e10.getMessage());
        }
    }

    private String internalSerialize() {
        return GSON.x(this);
    }

    public static String serialize(ADALTokenCacheItem aDALTokenCacheItem) {
        return new SSOStateSerializer(aDALTokenCacheItem).internalSerialize();
    }

    private SSOStateSerializer(ADALTokenCacheItem aDALTokenCacheItem) {
        this.version = 1;
        ArrayList arrayList = new ArrayList();
        this.mTokenCacheItems = arrayList;
        if (aDALTokenCacheItem != null) {
            arrayList.add(aDALTokenCacheItem);
            return;
        }
        throw new IllegalArgumentException("tokenItem is null");
    }
}
