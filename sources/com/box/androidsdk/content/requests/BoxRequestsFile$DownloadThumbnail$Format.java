package com.box.androidsdk.content.requests;
/* loaded from: classes.dex */
public enum BoxRequestsFile$DownloadThumbnail$Format {
    JPG(".jpg"),
    PNG(".png");
    
    private final String mExt;

    BoxRequestsFile$DownloadThumbnail$Format(String str) {
        this.mExt = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mExt;
    }
}
