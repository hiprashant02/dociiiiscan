package com.cv.docscanner.cameraX;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import java.util.List;
import sg.b;
/* compiled from: CameraFlashModel.java */
/* loaded from: classes2.dex */
public class k extends com.mikepenz.fastadapter.items.a<k, a> {

    /* renamed from: a  reason: collision with root package name */
    public String f11627a;

    /* renamed from: b  reason: collision with root package name */
    public CameraFlashModeEnum f11628b;

    /* renamed from: c  reason: collision with root package name */
    public hh.a f11629c;

    public k(hh.a aVar, CameraFlashModeEnum cameraFlashModeEnum) {
        this.f11628b = cameraFlashModeEnum;
        this.f11627a = cameraFlashModeEnum.name();
        this.f11629c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CameraFlashModeEnum g(String str) {
        return CameraFlashModeEnum.valueOf(str);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_camera_flash_custom_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public a getViewHolder(View view) {
        return new a(view);
    }

    /* compiled from: CameraFlashModel.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<k> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f11630b;

        /* renamed from: c  reason: collision with root package name */
        TextView f11631c;

        public a(View view) {
            super(view);
            this.f11630b = (ImageView) view.findViewById(R.id.img_view);
            this.f11631c = (TextView) view.findViewById(R.id.title);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(k kVar, List<Object> list) {
            this.f11630b.setImageDrawable(new dh.c(this.f11630b.getContext(), kVar.f11629c));
            this.f11631c.setText(kVar.f11628b.getName());
            if (k.this.g(com.cv.lufick.common.helper.c.d().f().j(l0.f11647a, CameraFlashModeEnum.AUTO.name())) == kVar.f11628b) {
                this.f11630b.setImageDrawable(new dh.c(this.f11630b.getContext(), kVar.f11629c).k(q3.b(R.color.colorAccent)));
                this.f11631c.setTextColor(q3.b(R.color.colorAccent));
                return;
            }
            this.f11630b.setImageDrawable(new dh.c(this.f11630b.getContext(), kVar.f11629c).k(q3.b(R.color.white)));
            this.f11631c.setTextColor(q3.b(R.color.white));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(k kVar) {
        }
    }
}
