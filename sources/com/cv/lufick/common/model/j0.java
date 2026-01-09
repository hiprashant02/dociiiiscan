package com.cv.lufick.common.model;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.common.model.j0;
import com.cv.lufick.pdfpreviewcompress.helper.WatermarkUIHandler;
import java.util.List;
import sg.b;
/* compiled from: WaterMarkSwitchModel.java */
/* loaded from: classes2.dex */
public class j0 extends com.mikepenz.fastadapter.items.a<j0, a> {

    /* renamed from: a  reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f13891a;

    /* renamed from: b  reason: collision with root package name */
    WatermarkUIHandler f13892b;

    /* compiled from: WaterMarkSwitchModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<j0> {

        /* renamed from: b  reason: collision with root package name */
        TextView f13893b;

        /* renamed from: c  reason: collision with root package name */
        public Switch f13894c;

        public a(View view) {
            super(view);
            this.f13893b = (TextView) view.findViewById(R.id.label);
            this.f13894c = (Switch) view.findViewById(R.id.button);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(j0 j0Var, CompoundButton compoundButton, boolean z10) {
            androidx.appcompat.app.d dVar = j0Var.f13892b.f15116a;
            if ((dVar instanceof AdvancePDFActivity) && ((AdvancePDFActivity) dVar).f12632d.E) {
                Toast.makeText(dVar, (int) R.string.please_wait_processing, 1).show();
                this.f13894c.setChecked(true ^ z10);
                return;
            }
            j0Var.f13891a.onCheckedChanged(compoundButton, z10);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void bindView(final j0 j0Var, List<Object> list) {
            this.f13893b.setText(R.string.watermark);
            this.f13894c.setOnCheckedChangeListener(null);
            this.f13894c.setChecked(j0Var.f13892b.f15127l.a());
            this.f13894c.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.cv.lufick.common.model.i0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    j0.a.this.e(j0Var, compoundButton, z10);
                }
            });
        }

        @Override // sg.b.f
        /* renamed from: f */
        public void unbindView(j0 j0Var) {
            this.f13893b.setText("");
        }
    }

    public j0(WatermarkUIHandler watermarkUIHandler) {
        this.f13892b = watermarkUIHandler;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pdf_watermark_switch;
    }

    @Override // sg.l
    public int getType() {
        return R.id.watermark_switch_layout;
    }
}
