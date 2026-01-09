package com.cv.docscanner.helper;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.m;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import g5.ja;
/* loaded from: classes2.dex */
public class VersionNameLayout extends Preference {
    public a P;
    TextView Q;

    /* loaded from: classes2.dex */
    public interface a {
        void a();
    }

    public VersionNameLayout(Context context) {
        super(context);
    }

    public /* synthetic */ void L0(View view) {
        a aVar = this.P;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // androidx.preference.Preference
    public void S(m mVar) {
        super.S(mVar);
        TextView textView = (TextView) mVar.c(R.id.hiddenPreference);
        this.Q = textView;
        textView.setText(q3.e(R.string.version) + " : 6.8.18");
        this.Q.setOnClickListener(new ja(this));
    }

    public VersionNameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
