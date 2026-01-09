package com.cv.lufick.common.enums;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* loaded from: classes2.dex */
public enum PDFPageOrientationEnum {
    AUTO(R.string.auto_adjust_by_image_size),
    PORTRAIT(R.string.portrait),
    LANDSCAPE(R.string.landscape);
    
    private final int name;

    PDFPageOrientationEnum(int i10) {
        this.name = i10;
    }

    public String getName() {
        return q3.e(this.name);
    }
}
