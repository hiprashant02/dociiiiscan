package com.cv.lufick.common.enums;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* loaded from: classes2.dex */
public enum TimeFormatEnum {
    DEFAULT(R.string.default_time),
    HH_MM_SS(R.string.hh_mm_ss),
    MM_HH_SS(R.string.mm_hh_ss);
    
    private int name;

    TimeFormatEnum(int i10) {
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
