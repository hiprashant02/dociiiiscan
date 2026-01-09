package com.cv.docscanner.cameraX;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: QRCodeModel.java */
/* loaded from: classes2.dex */
public class j2 extends l6.a {

    /* renamed from: a  reason: collision with root package name */
    Activity f11623a;

    /* renamed from: b  reason: collision with root package name */
    String f11624b;

    public j2(Activity activity, String str) {
        this.f11623a = activity;
        this.f11624b = str;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // l6.a
    public l6.c getBSDataModel() {
        return null;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheet_qr_code_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    /* compiled from: QRCodeModel.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<j2> {

        /* renamed from: b  reason: collision with root package name */
        TextView f11625b;

        a(View view) {
            super(view);
            this.f11625b = (TextView) view.findViewById(R.id.qr_txt);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(j2 j2Var, List<Object> list) {
            if (!TextUtils.isEmpty(j2Var.f11624b)) {
                this.f11625b.setText(j2Var.f11624b);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(j2 j2Var) {
        }
    }
}
