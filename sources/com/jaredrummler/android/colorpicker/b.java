package com.jaredrummler.android.colorpicker;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ColorPaletteAdapter.java */
/* loaded from: classes4.dex */
public class b extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    final a f28766a;

    /* renamed from: b  reason: collision with root package name */
    final int[] f28767b;

    /* renamed from: c  reason: collision with root package name */
    int f28768c;

    /* renamed from: d  reason: collision with root package name */
    int f28769d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ColorPaletteAdapter.java */
    /* loaded from: classes4.dex */
    public interface a {
        void a(int i10);
    }

    /* compiled from: ColorPaletteAdapter.java */
    /* renamed from: com.jaredrummler.android.colorpicker.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private final class C0425b {

        /* renamed from: a  reason: collision with root package name */
        View f28770a;

        /* renamed from: b  reason: collision with root package name */
        ColorPanelView f28771b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f28772c;

        /* renamed from: d  reason: collision with root package name */
        int f28773d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ColorPaletteAdapter.java */
        /* renamed from: com.jaredrummler.android.colorpicker.b$b$a */
        /* loaded from: classes4.dex */
        public class a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f28775a;

            a(int i10) {
                this.f28775a = i10;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = b.this;
                int i10 = bVar.f28768c;
                int i11 = this.f28775a;
                if (i10 != i11) {
                    bVar.f28768c = i11;
                    bVar.notifyDataSetChanged();
                }
                b bVar2 = b.this;
                bVar2.f28766a.a(bVar2.f28767b[this.f28775a]);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ColorPaletteAdapter.java */
        /* renamed from: com.jaredrummler.android.colorpicker.b$b$b  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class View$OnLongClickListenerC0426b implements View.OnLongClickListener {
            View$OnLongClickListenerC0426b() {
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                C0425b.this.f28771b.d();
                return true;
            }
        }

        C0425b(Context context) {
            int i10;
            if (b.this.f28769d == 0) {
                i10 = R$layout.cpv_color_item_square;
            } else {
                i10 = R$layout.cpv_color_item_circle;
            }
            View inflate = View.inflate(context, i10, null);
            this.f28770a = inflate;
            this.f28771b = (ColorPanelView) inflate.findViewById(R$id.cpv_color_panel_view);
            this.f28772c = (ImageView) this.f28770a.findViewById(R$id.cpv_color_image_view);
            this.f28773d = this.f28771b.getBorderColor();
            this.f28770a.setTag(this);
        }

        private void a(int i10) {
            b bVar = b.this;
            if (i10 == bVar.f28768c && androidx.core.graphics.a.d(bVar.f28767b[i10]) >= 0.65d) {
                this.f28772c.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
            } else {
                this.f28772c.setColorFilter((ColorFilter) null);
            }
        }

        private void b(int i10) {
            this.f28771b.setOnClickListener(new a(i10));
            this.f28771b.setOnLongClickListener(new View$OnLongClickListenerC0426b());
        }

        void c(int i10) {
            int i11;
            int i12 = b.this.f28767b[i10];
            int alpha = Color.alpha(i12);
            this.f28771b.setColor(i12);
            ImageView imageView = this.f28772c;
            if (b.this.f28768c == i10) {
                i11 = R$drawable.cpv_preset_checked;
            } else {
                i11 = 0;
            }
            imageView.setImageResource(i11);
            if (alpha != 255) {
                if (alpha <= 165) {
                    this.f28771b.setBorderColor(i12 | (-16777216));
                    this.f28772c.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                } else {
                    this.f28771b.setBorderColor(this.f28773d);
                    this.f28772c.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
                }
            } else {
                a(i10);
            }
            b(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, int[] iArr, int i10, int i11) {
        this.f28766a = aVar;
        this.f28767b = iArr;
        this.f28768c = i10;
        this.f28769d = i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f28768c = -1;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f28767b.length;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return Integer.valueOf(this.f28767b[i10]);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        View view2;
        C0425b c0425b;
        if (view == null) {
            c0425b = new C0425b(viewGroup.getContext());
            view2 = c0425b.f28770a;
        } else {
            view2 = view;
            c0425b = (C0425b) view.getTag();
        }
        c0425b.c(i10);
        return view2;
    }
}
