package com.cv.docscanner.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* loaded from: classes2.dex */
public class VersionNameLayout extends Preference {
    TextView P;

    public VersionNameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.preference.Preference
    public void S(androidx.preference.m mVar) {
        super.S(mVar);
        TextView textView = (TextView) mVar.c(R.id.hiddenPreference);
        this.P = textView;
        textView.setText(q3.e(R.string.version) + " : 6.8.18");
        this.P.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VersionNameLayout.this.L0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(View view) {
    }
}
