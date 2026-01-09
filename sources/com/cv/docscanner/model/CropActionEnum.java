package com.cv.docscanner.model;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* loaded from: classes2.dex */
public enum CropActionEnum {
    CANCEL(q3.e(R.string.cancel)),
    LEFT(q3.e(R.string.left)),
    RIGHT(q3.e(R.string.right)),
    RETAKE(q3.e(R.string.retake)),
    FLIP(q3.e(R.string.flip)),
    NEXT(q3.e(R.string.next));
    
    private final String actionName;

    CropActionEnum(String str) {
        this.actionName = str;
    }

    public String getText() {
        return this.actionName;
    }
}
