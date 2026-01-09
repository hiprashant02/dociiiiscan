package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.Calendar;
import md.c;
/* loaded from: classes3.dex */
public class BasePhoto implements IJsonBackedObject {
    @c("cameraMake")
    public String cameraMake;
    @c("cameraModel")
    public String cameraModel;
    @c("exposureDenominator")
    public Double exposureDenominator;
    @c("exposureNumerator")
    public Double exposureNumerator;
    @c("fNumber")
    public Double fNumber;
    @c("focalLength")
    public Double focalLength;
    @c("iso")
    public Integer iso;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c("takenDateTime")
    public Calendar takenDateTime;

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
    }
}
