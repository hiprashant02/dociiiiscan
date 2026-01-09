package com.cv.lufick.common.ViewTypeModels;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* loaded from: classes2.dex */
public enum ViewLayout {
    LIST_VIEW_COMPACT(R.string.list_compact),
    GRID_VIEW_COMPAT(R.string.grid_compact),
    GRID_VIEW_3X3(R.string.grid_3x3),
    GRID_VIEW_4X4(R.string.grid_4x4),
    GRID_VIEW(R.string.grid),
    LIST_VIEW(R.string.list),
    FULL_PAGE(R.string.full_page);
    
    private final int name;

    ViewLayout(int i10) {
        this.name = i10;
    }

    public static ViewLayout toEnum(String str) {
        try {
            return valueOf(str);
        } catch (Exception unused) {
            return LIST_VIEW_COMPACT;
        }
    }

    public String getTitle() {
        return q3.e(this.name);
    }
}
