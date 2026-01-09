package com.onedrive.sdk.generated;

import com.google.gson.k;
import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.onedrive.sdk.serializer.IJsonBackedObject;
import com.onedrive.sdk.serializer.ISerializer;
import md.c;
/* loaded from: classes3.dex */
public class BaseAudio implements IJsonBackedObject {
    @c("album")
    public String album;
    @c("albumArtist")
    public String albumArtist;
    @c("artist")
    public String artist;
    @c("bitrate")
    public Long bitrate;
    @c("composers")
    public String composers;
    @c("copyright")
    public String copyright;
    @c("disc")
    public Short disc;
    @c("discCount")
    public Short discCount;
    @c(IronSourceConstants.EVENTS_DURATION)
    public Long duration;
    @c("genre")
    public String genre;
    @c("hasDrm")
    public Boolean hasDrm;
    @c("isVariableBitrate")
    public Boolean isVariableBitrate;
    private transient k mRawObject;
    private transient ISerializer mSerializer;
    @c(b9.h.D0)
    public String title;
    @c("track")
    public Integer track;
    @c("trackCount")
    public Integer trackCount;
    @c("year")
    public Integer year;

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
