package com.cv.lufick.cloudsystem;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.m;
import com.cv.docscanner.R;
/* loaded from: classes2.dex */
public class CloudSyncProgress extends Preference {
    ProgressBar P;
    TextView Q;

    public CloudSyncProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void K0(int i10, int i11, String str) {
        ProgressBar progressBar = this.P;
        if (progressBar != null) {
            if (i10 > 0 && i11 > 0) {
                progressBar.setIndeterminate(false);
                this.P.setMax(i10);
                this.P.setProgress(i11);
            } else {
                progressBar.setIndeterminate(true);
            }
            if (!TextUtils.isEmpty(str)) {
                this.Q.setText(str);
            }
        }
    }

    @Override // androidx.preference.Preference
    public void S(m mVar) {
        super.S(mVar);
        this.P = (ProgressBar) mVar.c(R.id.progress_infinite);
        this.Q = (TextView) mVar.c(R.id.sync_txt);
        this.P.setIndeterminate(true);
    }

    public CloudSyncProgress(Context context) {
        super(context);
    }
}
