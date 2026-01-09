package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class ISU extends Button {
    public ISU(Context context) {
        super(context);
        Ry();
    }

    private void Ry() {
        setId(com.bytedance.sdk.openadsdk.utils.fzd.Kuk);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, uV.zJ(context, 48.0f)));
        setBackground(com.bytedance.sdk.openadsdk.utils.QM.Ry(context, "tt_browser_download_selector"));
        setText(vv.Ry(context, "tt_video_download_apk"));
        setTextColor(-1);
        setTextSize(2, 16.0f);
    }
}
