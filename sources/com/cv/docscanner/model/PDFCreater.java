package com.cv.docscanner.model;

import android.app.ProgressDialog;
import android.content.Context;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* loaded from: classes2.dex */
public class PDFCreater {
    private static ProgressDialog getProgress(Context context) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setTitle(q3.e(R.string.loading));
        progressDialog.setMessage(q3.e(R.string.pdf_creating_msg));
        return progressDialog;
    }
}
