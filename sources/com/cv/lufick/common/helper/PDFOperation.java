package com.cv.lufick.common.helper;

import com.cv.docscanner.R;
/* loaded from: classes2.dex */
public enum PDFOperation {
    COMPRESS(R.string.compress),
    SHARE(R.string.share),
    SAVE_AS_PDF(R.string.save_as_pdf),
    PDF_TOOLKIT(R.string.pdf_tool_kit),
    MERGE_AND_SHARE(R.string.merge_and_share);
    
    int name;

    PDFOperation(int i10) {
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
