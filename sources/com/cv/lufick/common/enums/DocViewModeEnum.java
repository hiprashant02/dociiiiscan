package com.cv.lufick.common.enums;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* loaded from: classes2.dex */
public enum DocViewModeEnum {
    LIST(R.string.list),
    GRID(R.string.grid);
    
    private final int name;

    DocViewModeEnum(int i10) {
        this.name = i10;
    }

    public String getTitle() {
        return q3.e(this.name);
    }

    @Override // java.lang.Enum
    public String toString() {
        return getTitle();
    }
}
