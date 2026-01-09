package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.extensions.IdentitySet;
import com.onedrive.sdk.extensions.Item;
import com.onedrive.sdk.extensions.ItemCollectionPage;
import com.onedrive.sdk.extensions.Quota;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.Arrays;
import md.c;
/* loaded from: classes3.dex */
public class BaseDrive implements IJsonBackedObject {
    @c("driveType")
    public String driveType;
    @c("id")

    /* renamed from: id  reason: collision with root package name */
    public String f40397id;
    public transient ItemCollectionPage items;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("owner")
    public IdentitySet owner;
    @c("quota")
    public Quota quota;
    public transient ItemCollectionPage shared;
    public transient ItemCollectionPage special;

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
        if (kVar.v("shared")) {
            BaseItemCollectionResponse baseItemCollectionResponse2 = new BaseItemCollectionResponse();
            if (kVar.v("shared@odata.nextLink")) {
                baseItemCollectionResponse2.nextLink = kVar.s("shared@odata.nextLink").j();
            }
            k[] kVarArr2 = (k[]) iSerializer.deserializeObject(kVar.s("shared").toString(), k[].class);
            Item[] itemArr2 = new Item[kVarArr2.length];
            for (int i11 = 0; i11 < kVarArr2.length; i11++) {
                Item item2 = (Item) iSerializer.deserializeObject(kVarArr2[i11].toString(), Item.class);
                itemArr2[i11] = item2;
                item2.setRawObject(iSerializer, kVarArr2[i11]);
            }
            baseItemCollectionResponse2.value = Arrays.asList(itemArr2);
            this.shared = new ItemCollectionPage(baseItemCollectionResponse2, null);
        }
        if (kVar.v("special")) {
            BaseItemCollectionResponse baseItemCollectionResponse3 = new BaseItemCollectionResponse();
            if (kVar.v("special@odata.nextLink")) {
                baseItemCollectionResponse3.nextLink = kVar.s("special@odata.nextLink").j();
            }
            k[] kVarArr3 = (k[]) iSerializer.deserializeObject(kVar.s("special").toString(), k[].class);
            Item[] itemArr3 = new Item[kVarArr3.length];
            for (int i12 = 0; i12 < kVarArr3.length; i12++) {
                Item item3 = (Item) iSerializer.deserializeObject(kVarArr3[i12].toString(), Item.class);
                itemArr3[i12] = item3;
                item3.setRawObject(iSerializer, kVarArr3[i12]);
            }
            baseItemCollectionResponse3.value = Arrays.asList(itemArr3);
            this.special = new ItemCollectionPage(baseItemCollectionResponse3, null);
        }
    }
}
