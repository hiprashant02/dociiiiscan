package com.cv.lufick.common.helper;

import com.cv.docscanner.R;
/* loaded from: classes2.dex */
public enum PageImportEnum {
    CAMERA(R.string.import_from_camera),
    GALLERY(R.string.gallery);
    
    private final int name;

    PageImportEnum(int i10) {
        this.name = i10;
    }

    public String getTitle() {
        return q3.e(this.name);
    }
}
