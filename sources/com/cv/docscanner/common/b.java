package com.cv.docscanner.common;

import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.q3;
import java.util.List;
/* compiled from: AppMainToolUI.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public AppMainActivity f11994a;

    /* renamed from: b  reason: collision with root package name */
    p4.i f11995b;

    public b(AppMainActivity appMainActivity) {
        this.f11994a = appMainActivity;
    }

    public void a(List<com.mikepenz.fastadapter.items.a> list) {
        if (com.cv.lufick.common.helper.c.d().f().d("tool_shortcut_key", q3.a(R.bool.tool_shortcut_visibility_dv).booleanValue())) {
            if (this.f11995b == null) {
                this.f11995b = new p4.i(this.f11994a);
            }
            list.add(this.f11995b);
        }
    }
}
