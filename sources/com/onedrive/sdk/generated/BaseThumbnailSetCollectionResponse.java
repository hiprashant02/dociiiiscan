package com.onedrive.sdk.generated;

import com.google.gson.f;
import com.google.gson.k;
import com.onedrive.sdk.extensions.ThumbnailSet;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.List;
import md.c;
/* loaded from: classes3.dex */
public class BaseThumbnailSetCollectionResponse implements IJsonBackedObject {
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("@odata.nextLink")
    public String nextLink;
    @c("value")
    public List<ThumbnailSet> value;

    public k getRawObject() {
        return this.mRawObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ISerializer getSerializer() {
        return this.mSerializer;
    }

    @Override // com.onedrive.sdk.serializer.IJsonBackedObject
    public void setRawObject(ISerializer iSerializer, k kVar) {
        this.mSerializer = iSerializer;
        this.mRawObject = kVar;
        if (kVar.v("value")) {
            f t10 = kVar.t("value");
            for (int i10 = 0; i10 < t10.size(); i10++) {
                this.value.get(i10).setRawObject(this.mSerializer, (k) t10.q(i10));
            }
        }
    }
}
