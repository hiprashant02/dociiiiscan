package com.cv.docscanner;

import com.cv.lufick.common.helper.q3;
/* loaded from: classes.dex */
public enum ViewerModeEnum {
    CONTINUOUS(q3.e(R.string.continuous_mode)),
    SINGLE(q3.e(R.string.single_page)),
    READING(q3.e(R.string.reading_mode)),
    SELECT(q3.e(R.string.select_all_text)),
    OCR(q3.e(R.string.perform_new_ocr)),
    OCR_SETTING(q3.e(R.string.ocr_setting));
    
    private final String mode;

    ViewerModeEnum(String str) {
        this.mode = str;
    }

    public String getModeText() {
        return this.mode;
    }
}
