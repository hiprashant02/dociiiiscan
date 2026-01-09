package com.cv.docscanner.conversion;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import m6.e;
import sg.b;
/* compiled from: ConversionViewModal.java */
/* loaded from: classes2.dex */
public class b extends com.mikepenz.fastadapter.items.a<b, C0273b> {

    /* renamed from: a  reason: collision with root package name */
    public final a f12070a;

    /* renamed from: b  reason: collision with root package name */
    int f12071b;

    /* compiled from: ConversionViewModal.java */
    /* loaded from: classes2.dex */
    public interface a {
        hh.a getIcon();

        int getName();
    }

    public b(a aVar, int i10) {
        this.f12070a = aVar;
        this.f12071b = i10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0273b getViewHolder(View view) {
        return new C0273b(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_conversion_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    /* compiled from: ConversionViewModal.java */
    /* renamed from: com.cv.docscanner.conversion.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0273b extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        TextView f12072b;

        /* renamed from: c  reason: collision with root package name */
        IconicsImageView f12073c;

        public C0273b(View view) {
            super(view);
            this.f12072b = (TextView) view.findViewById(R.id.convert_txt);
            this.f12073c = (IconicsImageView) view.findViewById(R.id.icon_img);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            this.f12072b.setText(bVar.f12070a.getName());
            this.f12073c.setImageDrawable(e.j(bVar.f12070a.getIcon(), bVar.f12071b));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
        }
    }
}
