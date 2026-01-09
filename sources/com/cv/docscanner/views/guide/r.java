package com.cv.docscanner.views.guide;

import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import at.grabner.circleprogress.CircleProgressView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
/* compiled from: OcrMessageLayout.java */
/* loaded from: classes2.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    androidx.appcompat.app.d f12545a;

    /* renamed from: b  reason: collision with root package name */
    MaterialCardView f12546b;

    /* renamed from: c  reason: collision with root package name */
    IconicsImageView f12547c;

    /* renamed from: d  reason: collision with root package name */
    CircleProgressView f12548d;

    public r(androidx.appcompat.app.d dVar) {
        try {
            this.f12545a = dVar;
            this.f12546b = (MaterialCardView) dVar.findViewById(R.id.ocr_message_template);
            CircleProgressView circleProgressView = (CircleProgressView) this.f12545a.findViewById(R.id.progress_view);
            this.f12548d = circleProgressView;
            k3.g(circleProgressView);
            this.f12547c = (IconicsImageView) this.f12545a.findViewById(R.id.ocr_setting_icon);
            this.f12546b.setVisibility(8);
            this.f12547c.setIcon(k2.q(CommunityMaterial.Icon2.cmd_information).k(com.lufick.globalappsmodule.theme.b.f30222f));
            this.f12547c.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.guide.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    r.this.e(view);
                }
            });
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(List list) {
        if (this.f12546b == null) {
            return;
        }
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (((WorkInfo) list.get(0)).b() == WorkInfo.State.RUNNING) {
                        androidx.work.f a10 = ((WorkInfo) list.get(0)).a();
                        int h10 = a10.h("OCR_PROGRESS_MAX", 0);
                        int h11 = a10.h("OCR_PROGRES", 0);
                        if (h10 < 5) {
                            return;
                        }
                        if (h10 > 0 && h11 > 0) {
                            this.f12548d.setMaxValue(h10);
                            this.f12548d.t(h11, 300L);
                        }
                        this.f12546b.setVisibility(0);
                        return;
                    }
                    this.f12546b.setVisibility(8);
                    return;
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        this.f12546b.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Switch r22, DialogInterface dialogInterface, int i10) {
        com.cv.lufick.common.helper.c.d().f().k("fast_ocr_key", r22.isChecked());
        MaterialCardView materialCardView = this.f12546b;
        if (materialCardView != null) {
            materialCardView.setVisibility(8);
        }
        dialogInterface.dismiss();
    }

    private void j() {
        View inflate = LayoutInflater.from(com.cv.lufick.common.helper.c.d()).inflate(R.layout.inflate_switch_layout, (ViewGroup) null);
        final Switch r12 = (Switch) inflate.findViewById(R.id.switch_btn);
        r12.setText(q3.e(R.string.auto_recognizing_text_desc));
        r12.setChecked(com.cv.lufick.common.helper.h.b());
        new bb.b(this.f12545a).u(q3.e(R.string.auto_recognize)).v(inflate).d(false).q(q3.e(R.string.f11025ok), new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.views.guide.p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                r.this.g(r12, dialogInterface, i10);
            }
        }).L(q3.e(R.string.cancel), new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.views.guide.q
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).w();
    }

    public void i() {
        try {
            WorkManager.h(com.cv.lufick.common.helper.c.d()).i("AUTO_OCR_WORKER_ID").i(this.f12545a, new androidx.lifecycle.u() { // from class: com.cv.docscanner.views.guide.o
                @Override // androidx.lifecycle.u
                public final void a(Object obj) {
                    r.this.f((List) obj);
                }
            });
        } catch (Throwable th2) {
            String h10 = o6.a.h(th2);
            w4.v("OcrMessageLayout setOcrProgressUi = " + h10);
        }
    }
}
