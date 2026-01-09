package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.IdentitySet;
import com.onedrive.sdk.extensions.Item;
import com.onedrive.sdk.extensions.ItemCollectionPage;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.Arrays;
import md.c;
/* loaded from: classes3.dex */
public class BaseShare implements IJsonBackedObject {
    @c("id")

    /* renamed from: id  reason: collision with root package name */
    public String f40402id;
    public transient ItemCollectionPage items;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("name")
    public String name;
    @c("owner")
    public IdentitySet owner;

    public k getRawObject() {
        return this.mRawObject;
    }

    protected ISerializer getSerializer() {
        return this.mSerializer;
    }

    @Override // com.onedrive.sdk.serializer.IJsonBackedObject
    public void setRawObject(ISerializer iSerializer, k kVar) {
        this.mSerializer = iSerializer;
        this.mRawObject = kVar;
        if (kVar.v("items")) {
            BaseItemCollectionResponse baseItemCollectionResponse = new BaseItemCollectionResponse();
            if (kVar.v("items@odata.nextLink")) {
                baseItemCollectionResponse.nextLink = kVar.s("items@odata.nextLink").j();
            }
            k[] kVarArr = (k[]) iSerializer.deserializeObject(kVar.s("items").toString(), k[].class);
            Item[] itemArr = new Item[kVarArr.length];
            for (int i10 = 0; i10 < kVarArr.length; i10++) {
                Item item = (Item) iSerializer.deserializeObject(kVarArr[i10].toString(), Item.class);
                itemArr[i10] = item;
                item.setRawObject(iSerializer, kVarArr[i10]);
            }
            baseItemCollectionResponse.value = Arrays.asList(itemArr);
            this.items = new ItemCollectionPage(baseItemCollectionResponse, null);
        }
    }
}
