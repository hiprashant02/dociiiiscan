package com.cv.docscanner.cameraX;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* loaded from: classes2.dex */
public enum CameraFlashModeEnum {
    ON(R.string.flash_on),
    OFF(R.string.flash_off),
    AUTO(R.string.flash_auto),
    FLASHLIGHT(R.string.flashlight);
    
    int name;

    CameraFlashModeEnum(int i10) {
        this.name = i10;
    }

    public int getName() {
        return this.name;
    }

    @Override // java.lang.Enum
    public String toString() {
        return q3.e(getName());
    }
}
