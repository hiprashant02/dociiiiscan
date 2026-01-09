package i7;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.DocColorState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.concurrent.Callable;
import sg.b;
/* compiled from: ColorModesModel.java */
/* loaded from: classes2.dex */
public class e extends com.mikepenz.fastadapter.items.a<e, b> implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public ColorOptionEnum f44917a;

    /* renamed from: b  reason: collision with root package name */
    public float f44918b;

    /* renamed from: c  reason: collision with root package name */
    public float f44919c;

    /* renamed from: d  reason: collision with root package name */
    public float f44920d;

    /* renamed from: e  reason: collision with root package name */
    public float f44921e;

    /* renamed from: f  reason: collision with root package name */
    public float f44922f;

    /* renamed from: g  reason: collision with root package name */
    public float f44923g;

    /* compiled from: ColorModesModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: ColorModesModel.java */
    /* loaded from: classes2.dex */
    public class b extends b.f<e> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44924b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44925c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ColorModesModel.java */
        /* loaded from: classes2.dex */
        public class a implements m2.d<Bitmap, Object> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ e f44927a;

            a(e eVar) {
                this.f44927a = eVar;
            }

            @Override // m2.d
            public Object a(m2.e<Bitmap> eVar) {
                if (!eVar.m() && eVar.j() != null && b.this.f44924b.getTag() != null && b.this.f44924b.getTag() == this.f44927a.f44917a) {
                    b.this.f44925c.setImageBitmap(eVar.j());
                    return null;
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ColorModesModel.java */
        /* renamed from: i7.e$b$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class CallableC0571b implements Callable<Bitmap> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ e f44929a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bitmap f44930b;

            CallableC0571b(e eVar, Bitmap bitmap) {
                this.f44929a = eVar;
                this.f44930b = bitmap;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: a */
            public Bitmap call() {
                try {
                    DocColorState docColorState = new DocColorState();
                    docColorState.setCurrentMode(this.f44929a.f44917a);
                    docColorState.setIntensity(this.f44929a.f44917a.getDefaultIntensity());
                    docColorState.setIntensity2(this.f44929a.f44917a.getDefaultIntensity2());
                    docColorState.setIntensity3(this.f44929a.f44917a.getDefaultIntensity3());
                    docColorState.glslIntensity1 = this.f44929a.f44917a.getGlslIntensity1();
                    docColorState.glslIntensity2 = this.f44929a.f44917a.getGlslIntensity2();
                    docColorState.glslIntensity3 = this.f44929a.f44917a.getGlslIntensity3();
                    Bitmap a10 = z7.f.a(this.f44930b, docColorState, false);
                    e.this.z(a10, this.f44929a);
                    return a10;
                } catch (Throwable th2) {
                    o6.a.h(th2);
                    return null;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ColorModesModel.java */
        /* loaded from: classes2.dex */
        public class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d f44932a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bitmap f44933b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ e f44934c;

            c(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d dVar, Bitmap bitmap, e eVar) {
                this.f44932a = dVar;
                this.f44933b = bitmap;
                this.f44934c = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                x6.a aVar;
                try {
                    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d dVar = this.f44932a;
                    if (dVar.f14800t == null) {
                        dVar.f14800t = new s7.d(b.this.f44924b.getContext(), this.f44933b.getWidth(), this.f44933b.getHeight());
                        this.f44932a.f14800t.k(r7.a.class);
                    }
                    r7.a aVar2 = (r7.a) this.f44932a.f14800t.f52304a.e(0);
                    aVar2.K = true;
                    aVar2.h();
                    DocColorState docColorState = new DocColorState();
                    docColorState.setCurrentMode(this.f44934c.f44917a);
                    docColorState.setIntensity(this.f44934c.f44917a.getDefaultIntensity());
                    docColorState.setIntensity2(this.f44934c.f44917a.getDefaultIntensity2());
                    docColorState.setIntensity3(this.f44934c.f44917a.getDefaultIntensity3());
                    docColorState.glslIntensity1 = this.f44934c.f44917a.getGlslIntensity1();
                    docColorState.glslIntensity2 = this.f44934c.f44917a.getGlslIntensity2();
                    docColorState.glslIntensity3 = this.f44934c.f44917a.getGlslIntensity3();
                    aVar2.W(docColorState);
                    x6.a f10 = this.f44932a.f14800t.f(null, false, true);
                    if (f10 != null) {
                        try {
                            if (f10 instanceof y6.b) {
                                Bitmap D = ((y6.b) f10).D(0);
                                e.this.z(D, this.f44934c);
                                b.this.d(D, this.f44934c);
                            }
                        } catch (Throwable th2) {
                            aVar = f10;
                            th = th2;
                            try {
                                o6.a.h(th);
                                b.this.d(null, this.f44934c);
                                Log.e("TAG", "Stoping " + this.f44934c.f44917a.name() + "|" + Thread.currentThread().getName());
                            } finally {
                                if (aVar != null) {
                                    aVar.d();
                                }
                            }
                        }
                    }
                    if (f10 != null) {
                        f10.d();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    aVar = null;
                }
                Log.e("TAG", "Stoping " + this.f44934c.f44917a.name() + "|" + Thread.currentThread().getName());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ColorModesModel.java */
        /* loaded from: classes2.dex */
        public class d implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ e f44936a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Bitmap f44937b;

            d(e eVar, Bitmap bitmap) {
                this.f44936a = eVar;
                this.f44937b = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    TextView textView = b.this.f44924b;
                    if (textView != null && textView.getTag() != null && b.this.f44924b.getTag() == this.f44936a.f44917a) {
                        Bitmap bitmap = this.f44937b;
                        if (bitmap != null) {
                            b.this.f44925c.setImageBitmap(bitmap);
                        }
                    } else {
                        b.this.f44925c.setImageDrawable(k2.i(this.f44936a.f44917a.getIcon()));
                    }
                } catch (Exception e10) {
                    o6.a.h(e10);
                }
            }
        }

        public b(View view) {
            super(view);
            this.f44924b = (TextView) view.findViewById(R.id.label_effect);
            this.f44925c = (ImageView) view.findViewById(R.id.view_coler_effect);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(e eVar, List<Object> list) {
            this.f44924b.setText(eVar.f44917a.getName());
            this.f44924b.setTag(eVar.f44917a);
            File l10 = e.this.l(eVar);
            if (l10 != null && l10.exists()) {
                this.f44925c.setImageURI(Uri.fromFile(l10));
                return;
            }
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b b10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(this.f44924b.getContext());
            if (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.p() != null) {
                this.f44925c.setImageBitmap(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.p());
            } else {
                this.f44925c.setImageDrawable(k2.i(eVar.f44917a.getIcon()));
            }
            Bitmap p10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.p();
            if (p10 == null) {
                return;
            }
            if (eVar.f44917a.isBitmapFilter()) {
                m2.e.d(new CallableC0571b(eVar, p10)).g(new a(eVar), m2.e.f48664k);
                return;
            }
            try {
                com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d o10 = ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m) b10.g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.class)).o();
                o10.a(new c(o10, p10, eVar));
            } catch (Throwable th2) {
                o6.a.h(th2);
            }
        }

        public void d(Bitmap bitmap, e eVar) {
            try {
                this.f44925c.post(new d(eVar, bitmap));
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void unbindView(e eVar) {
            this.f44924b.setText((CharSequence) null);
        }
    }

    public e(ColorOptionEnum colorOptionEnum) {
        this.f44917a = colorOptionEnum;
        this.f44918b = colorOptionEnum.getDefaultIntensity();
        this.f44919c = this.f44917a.getDefaultIntensity2();
        this.f44920d = this.f44917a.getDefaultIntensity3();
        this.f44921e = this.f44917a.getGlslIntensity1();
        this.f44922f = this.f44917a.getGlslIntensity2();
        this.f44923g = this.f44917a.getGlslIntensity3();
    }

    public static void g() {
        File[] listFiles;
        try {
            File file = new File(x3.j(com.cv.lufick.common.helper.c.d()), "doc_thumb");
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    if (file2.exists() && x1.e(file2)) {
                        file2.delete();
                    }
                }
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(Bitmap bitmap, e eVar) {
        FileOutputStream fileOutputStream;
        File l10 = l(eVar);
        if (l10 == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(l10);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, com.cv.lufick.common.misc.i.i(), fileOutputStream);
            fileOutputStream.flush();
            w4.q(fileOutputStream);
        } catch (Exception e11) {
            e = e11;
            fileOutputStream2 = fileOutputStream;
            o6.a.h(e);
            w4.q(fileOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            w4.q(fileOutputStream2);
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.color_models_models;
    }

    @Override // sg.l
    public int getType() {
        return R.id.reletive_color_model;
    }

    public float h() {
        return this.f44918b;
    }

    public float i() {
        return this.f44919c;
    }

    public float j() {
        return this.f44920d;
    }

    public File l(e eVar) {
        try {
            String name = new File(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l.m()).getName();
            File file = new File(x3.j(com.cv.lufick.common.helper.c.d()), "doc_thumb");
            if (!file.exists()) {
                file.mkdir();
            }
            return new File(file, eVar.f44917a.name() + "_" + name);
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: m */
    public b getViewHolder(View view) {
        return new b(view);
    }

    public void n(float f10) {
        this.f44918b = f10;
    }

    public void o(float f10) {
        this.f44919c = f10;
    }

    public void p(float f10) {
        this.f44920d = f10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        ColorOptionEnum colorOptionEnum = this.f44917a;
        if (colorOptionEnum == null) {
            ordinal = -1;
        } else {
            ordinal = colorOptionEnum.ordinal();
        }
        parcel.writeInt(ordinal);
        parcel.writeFloat(this.f44918b);
        parcel.writeFloat(this.f44919c);
        parcel.writeFloat(this.f44920d);
        parcel.writeFloat(this.f44921e);
        parcel.writeFloat(this.f44922f);
        parcel.writeFloat(this.f44923g);
    }

    protected e(Parcel parcel) {
        int readInt = parcel.readInt();
        this.f44917a = readInt == -1 ? null : ColorOptionEnum.values()[readInt];
        this.f44918b = parcel.readFloat();
        this.f44919c = parcel.readFloat();
        this.f44920d = parcel.readFloat();
        this.f44921e = parcel.readFloat();
        this.f44922f = parcel.readFloat();
        this.f44923g = parcel.readFloat();
    }
}
