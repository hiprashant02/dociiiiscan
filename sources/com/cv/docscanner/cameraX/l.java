package com.cv.docscanner.cameraX;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import java.util.List;
import sg.b;
/* compiled from: CameraSettingModel.java */
/* loaded from: classes2.dex */
public class l extends com.mikepenz.fastadapter.items.a<l, a> {

    /* renamed from: a  reason: collision with root package name */
    public String f11641a;

    /* renamed from: b  reason: collision with root package name */
    public CameraSettingEnum f11642b;

    /* renamed from: c  reason: collision with root package name */
    public hh.a f11643c;

    public l(hh.a aVar, CameraSettingEnum cameraSettingEnum) {
        this.f11642b = cameraSettingEnum;
        this.f11641a = cameraSettingEnum.name();
        this.f11643c = aVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_camera_setting_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    /* compiled from: CameraSettingModel.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<l> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f11644b;

        /* renamed from: c  reason: collision with root package name */
        TextView f11645c;

        public a(View view) {
            super(view);
            this.f11644b = (ImageView) view.findViewById(R.id.img_view);
            this.f11645c = (TextView) view.findViewById(R.id.title);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(l lVar, List<Object> list) {
            this.f11645c.setText(lVar.f11642b.getName());
            this.f11644b.setImageDrawable(new dh.c(this.f11644b.getContext(), lVar.f11643c));
            try {
                CameraSettingEnum cameraSettingEnum = lVar.f11642b;
                if (cameraSettingEnum == CameraSettingEnum.CROPDIALOG) {
                    if (j.k() == CameraCropOptionItems.DISPLAY_DIALOG) {
                        this.f11644b.setImageDrawable(new dh.c(this.f11644b.getContext(), lVar.f11643c).k(com.lufick.globalappsmodule.theme.b.f30219c));
                        this.f11645c.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                    } else {
                        this.f11644b.setImageDrawable(new dh.c(this.f11644b.getContext(), lVar.f11643c).k(q3.b(R.color.white)));
                        this.f11645c.setTextColor(q3.b(R.color.white));
                    }
                } else if (cameraSettingEnum == CameraSettingEnum.DEFAULT_ROTATION) {
                    if (k0.k()) {
                        this.f11644b.setImageDrawable(new dh.c(this.f11644b.getContext(), lVar.f11643c).k(com.lufick.globalappsmodule.theme.b.f30219c));
                        this.f11645c.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                    } else {
                        this.f11644b.setImageDrawable(new dh.c(this.f11644b.getContext(), lVar.f11643c).k(q3.b(R.color.white)));
                        this.f11645c.setTextColor(q3.b(R.color.white));
                    }
                } else if (k0.r(lVar)) {
                    this.f11644b.setImageDrawable(new dh.c(this.f11644b.getContext(), lVar.f11643c).k(com.lufick.globalappsmodule.theme.b.f30219c));
                    this.f11645c.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                } else {
                    this.f11644b.setImageDrawable(new dh.c(this.f11644b.getContext(), lVar.f11643c).k(q3.b(R.color.white)));
                    this.f11645c.setTextColor(q3.b(R.color.white));
                }
                if (lVar.f11642b == CameraSettingEnum.CAPTURESOUND) {
                    com.cv.lufick.common.helper.c.d().f().k("camera_sound", k0.n());
                }
                if (lVar.f11642b == CameraSettingEnum.HOMESCREEN) {
                    com.cv.lufick.common.helper.c.d().f().k("start_screen", k0.D());
                }
            } catch (Exception e10) {
                String h10 = o6.a.h(e10);
                w4.v("CameraSettingEnum onbindView Error = " + h10);
                Toast.makeText(com.cv.lufick.common.helper.c.d(), h10, 0).show();
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(l lVar) {
        }
    }
}
