package com.cv.docscanner.collage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.docscanner.collage.Views.CollageView;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.a1;
import com.cv.lufick.common.helper.d4;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.common.misc.i0;
import com.cv.lufick.common.misc.n0;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.misc.u0;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.common.model.o;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.dropbox.core.util.IOUtil;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.p6;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import o2.b;
import org.greenrobot.eventbus.ThreadMode;
import to.l;
/* loaded from: classes2.dex */
public class CollageActivity extends com.cv.lufick.common.activity.b implements b.h {

    /* renamed from: a  reason: collision with root package name */
    CollageView f11819a;

    /* renamed from: b  reason: collision with root package name */
    int f11820b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<p> f11821c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView f11822d;

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f11823e;

    /* renamed from: g  reason: collision with root package name */
    long f11825g;

    /* renamed from: h  reason: collision with root package name */
    tg.a f11826h;

    /* renamed from: i  reason: collision with root package name */
    sg.b f11827i;

    /* renamed from: j  reason: collision with root package name */
    ImageView f11828j;

    /* renamed from: k  reason: collision with root package name */
    ImageView f11829k;

    /* renamed from: m  reason: collision with root package name */
    public sg.b f11831m;

    /* renamed from: n  reason: collision with root package name */
    ArrayList<w4.a> f11832n;

    /* renamed from: o  reason: collision with root package name */
    ArrayList<w4.a> f11833o;

    /* renamed from: p  reason: collision with root package name */
    ArrayList<w4.b> f11834p;

    /* renamed from: q  reason: collision with root package name */
    Activity f11835q;

    /* renamed from: r  reason: collision with root package name */
    public yg.a f11836r;

    /* renamed from: f  reason: collision with root package name */
    public boolean f11824f = false;

    /* renamed from: l  reason: collision with root package name */
    public SheetEnum f11830l = SheetEnum.A4;

    /* renamed from: s  reason: collision with root package name */
    private boolean f11837s = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SheetEnum f11838a;

        a(SheetEnum sheetEnum) {
            this.f11838a = sheetEnum;
        }

        @Override // java.lang.Runnable
        public void run() {
            CollageView collageView = CollageActivity.this.f11819a;
            if (collageView.f11864f == 0 && collageView.f11865g == 0) {
                return;
            }
            int sheetWidth = this.f11838a.getSheetWidth();
            int sheetHeight = this.f11838a.getSheetHeight();
            CollageView collageView2 = CollageActivity.this.f11819a;
            int[] b02 = CollageActivity.b0(sheetWidth, sheetHeight, collageView2.f11864f, collageView2.f11865g);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(b02[0], b02[1]);
            layoutParams.addRule(13, -1);
            CollageActivity.this.f11819a.setLayoutParams(layoutParams);
        }
    }

    /* loaded from: classes2.dex */
    class b implements xg.h<w4.b> {
        b() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<w4.b> cVar, w4.b bVar, int i10) {
            if (bVar.f54116b.equals(ModelEnum.ADD)) {
                if (CollageActivity.this.f11821c.size() < 9) {
                    Intent intent = new Intent(CollageActivity.this, DocImages.class);
                    intent.putExtra("Current_image_size", CollageActivity.this.f11821c.size());
                    CollageActivity.this.startActivityForResult(intent, 101);
                    CollageActivity.this.f11836r.o();
                    CollageActivity.this.f11823e.setVisibility(8);
                } else {
                    Toast.makeText(CollageActivity.this.f11835q, q3.e(R.string.maximum_collage_item), 0).show();
                }
            } else if (bVar.f54116b.equals(ModelEnum.SHEET)) {
                if (bVar.isSelected()) {
                    CollageActivity.this.f11823e.setVisibility(0);
                    CollageActivity.this.e0();
                    CollageActivity collageActivity = CollageActivity.this;
                    collageActivity.f11827i.i0(collageActivity.V());
                } else {
                    CollageActivity.this.f11823e.setVisibility(8);
                }
            } else if (bVar.f54116b.equals(ModelEnum.TEMPLETE)) {
                if (bVar.isSelected()) {
                    CollageActivity.this.f11823e.setVisibility(0);
                    CollageActivity.this.k0();
                    CollageActivity collageActivity2 = CollageActivity.this;
                    collageActivity2.f11827i.i0(collageActivity2.W());
                } else {
                    CollageActivity.this.f11823e.setVisibility(8);
                }
            } else if (bVar.f54116b.equals(ModelEnum.COLOR)) {
                if (bVar.isSelected()) {
                    CollageActivity.this.f11823e.setVisibility(0);
                    CollageActivity.this.g0();
                } else {
                    CollageActivity.this.f11823e.setVisibility(8);
                }
            } else if (bVar.f54116b.equals(ModelEnum.EDIT)) {
                x4.a selectedView = CollageActivity.this.f11819a.getSelectedView();
                if (selectedView != null && selectedView.getFileDataModel() != null) {
                    p fileDataModel = selectedView.getFileDataModel();
                    if (fileDataModel != null) {
                        CollageActivity.this.f11836r.o();
                        CollageActivity.this.f11823e.setVisibility(8);
                        CollageActivity.this.Z(fileDataModel);
                    }
                } else {
                    Toast.makeText(CollageActivity.this, q3.e(R.string.please_select_any_image), 0).show();
                }
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CollageActivity collageActivity = CollageActivity.this;
            if (collageActivity.f11824f) {
                collageActivity.j0();
            } else {
                collageActivity.finish();
            }
        }
    }

    /* loaded from: classes2.dex */
    class d implements View.OnClickListener {

        /* loaded from: classes2.dex */
        class a implements x0.c {
            a() {
            }

            @Override // com.cv.lufick.common.helper.x0.c
            public void a() {
                CollageActivity.this.c0();
            }
        }

        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (w4.V0()) {
                CollageActivity.this.c0();
            } else {
                x0.q(CollageActivity.this, new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f implements MaterialDialog.k {
        f() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            CollageActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class g implements xg.h<w4.a> {
        g() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<w4.a> cVar, w4.a aVar, int i10) {
            CollageActivity.this.f11819a.m(aVar.f54106b, aVar.f54107c);
            CollageActivity.this.a0();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class h implements xg.h<w4.a> {
        h() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<w4.a> cVar, w4.a aVar, int i10) {
            if (aVar.f54110f.equals("custom")) {
                CollageActivity.this.i0();
                return false;
            }
            CollageActivity.this.f11819a.setBackgroundColor(aVar.f54109e);
            CollageActivity collageActivity = CollageActivity.this;
            collageActivity.f11820b = aVar.f54109e;
            collageActivity.f11819a.invalidate();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class i implements xg.h<w4.a> {
        i() {
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<w4.a> cVar, w4.a aVar, int i10) {
            CollageActivity.this.f0(aVar.f54108d);
            CollageActivity.this.a0();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CollageActivity collageActivity = CollageActivity.this;
            Toast.makeText(collageActivity, collageActivity.getString(R.string.fail), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(MaterialDialog materialDialog, p pVar) {
        w4.k(materialDialog);
        if (this.f11837s) {
            q p10 = q.p(this, pVar.z());
            com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
            cVar.i(p10);
            cVar.j(pVar);
            cVar.f13797i = U(pVar.z());
            cVar.f13799k = "CollageActivity";
            p6.a(this, cVar);
        } else {
            to.c.d().p(new u0(pVar.B()));
        }
        a1.c(e0.y(pVar), this);
        Toast.makeText(this, getString(R.string.save_successfully), 0).show();
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(final MaterialDialog materialDialog) {
        FileOutputStream fileOutputStream;
        Bitmap bitmap = null;
        try {
            float max = 3000.0f / Math.max(this.f11819a.getWidth(), this.f11819a.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap((int) (this.f11819a.getWidth() * max), (int) (this.f11819a.getHeight() * max), Bitmap.Config.RGB_565);
            try {
                Canvas canvas = new Canvas(createBitmap);
                int i10 = this.f11820b;
                if (i10 == 0) {
                    canvas.drawColor(-1);
                } else {
                    canvas.drawColor(i10);
                }
                for (int i11 = 0; i11 < this.f11819a.getChildCount(); i11++) {
                    if (!(this.f11819a.getChildAt(i11) instanceof x4.a)) {
                        if (createBitmap != null) {
                            createBitmap.recycle();
                        }
                        IOUtil.b(null);
                        return;
                    }
                    x4.a aVar = (x4.a) this.f11819a.getChildAt(i11);
                    Matrix matrix = new Matrix(aVar.getMatrix());
                    float[] fArr = new float[9];
                    aVar.getMatrix().getValues(fArr);
                    float f10 = fArr[2];
                    float f11 = fArr[5];
                    float f12 = (f10 * max) - f10;
                    float f13 = (f11 * max) - f11;
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setFilterBitmap(true);
                    paint.setDither(true);
                    matrix.postTranslate(f12, f13);
                    Bitmap q12 = w4.q1(aVar.getImagePath(), (int) (aVar.getWidth() * max), (int) (aVar.getHeight() * max));
                    if (q12 != null) {
                        canvas.drawBitmap(q12, matrix, paint);
                    } else {
                        throw new DSException(q3.e(R.string.unable_to_decode_image_file), true);
                    }
                }
                long T = T();
                fileOutputStream = new FileOutputStream(e0.F(T(), this.f11825g));
                try {
                    createBitmap.compress(Bitmap.CompressFormat.JPEG, com.cv.lufick.common.misc.i.i(), fileOutputStream);
                    IOUtil.b(fileOutputStream);
                    createBitmap.recycle();
                    final p R = R(this.f11825g, T);
                    CVDatabaseHandler.c2().b3(T);
                    to.c.d().p(new y0());
                    to.c.d().p(new r0());
                    to.c.d().p(new n0());
                    runOnUiThread(new Runnable() { // from class: com.cv.docscanner.collage.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            CollageActivity.this.X(materialDialog, R);
                        }
                    });
                    w4.j1("Collage Saved");
                    createBitmap.recycle();
                } catch (Throwable th2) {
                    th = th2;
                    bitmap = createBitmap;
                    try {
                        o6.a.h(o6.a.l(th));
                        runOnUiThread(new j());
                    } finally {
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        IOUtil.b(fileOutputStream);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(p pVar) {
        if (pVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(pVar);
        o oVar = new o();
        oVar.f(p.o(arrayList));
        oVar.f13913e = EDITING_MODE.DEFAULT_PHOTO_EDITING;
        oVar.f13917i = true;
        p6.c(this, oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int[] b0(int i10, int i11, int i12, int i13) {
        if (i13 <= 0 || i12 <= 0) {
            return new int[]{i10, i11};
        }
        float f10 = i10 / i11;
        float f11 = i12;
        float f12 = i13;
        if (f11 / f12 > f10) {
            i12 = (int) (f12 * f10);
        } else {
            i13 = (int) (f11 / f10);
        }
        return new int[]{i12, i13};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        new MaterialDialog.e(this).S(R.string.exit).m(getString(R.string.are_you_sure_you_want_quit)).M(getString(R.string.yes_quit_now)).K(new f()).F(getString(R.string.f11023no)).I(new e()).P();
    }

    public p R(long j10, long j11) {
        p d10 = h6.a.d();
        d10.j0(j10);
        d10.v0("");
        d10.b0(w4.T());
        d10.g0(j11);
        d10.n0(0);
        d10.m0(CaptureTypeMenuEnum.ID.name());
        d10.Y(0);
        CVDatabaseHandler.c2().d(d10, 1);
        return d10;
    }

    public void S() {
        Iterator<w4.b> it2 = this.f11834p.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (it2.next().isSelected()) {
                this.f11836r.p(i10);
            }
            i10++;
        }
    }

    public long T() {
        long j10;
        if (getIntent() != null && getIntent().getExtras() != null) {
            j10 = getIntent().getExtras().getLong(w4.f13626b);
        } else {
            j10 = 0;
        }
        if (j10 != 0) {
            if (-1 == j10) {
                return com.cv.lufick.common.helper.j.h(0L, 0L, 0, null).A();
            }
            return j10;
        }
        throw new DSException(q3.e(R.string.unable_to_create_image_file), true);
    }

    int U(long j10) {
        Iterator<p> it2 = CVDatabaseHandler.c2().s1(j10).iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (it2.next().B() == this.f11825g) {
                return i10;
            }
            i10++;
        }
        return 0;
    }

    int V() {
        Iterator<w4.a> it2 = this.f11832n.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (this.f11830l.equals(it2.next().f54108d)) {
                return i10;
            }
            i10++;
        }
        return 0;
    }

    int W() {
        Iterator<w4.a> it2 = this.f11833o.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            w4.a next = it2.next();
            CollageView collageView = this.f11819a;
            if (collageView.f11859a == next.f54107c && collageView.f11860b == next.f54106b) {
                return i10;
            }
            i10++;
        }
        return 0;
    }

    public void a0() {
        this.f11819a.removeAllViews();
        CollageView collageView = this.f11819a;
        collageView.A = false;
        collageView.l();
    }

    public void c0() {
        if (this.f11825g != 0) {
            try {
                d0();
                return;
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        Toast.makeText(this, getResources().getText(R.string.error), 0).show();
    }

    void d0() {
        final MaterialDialog B1 = w4.B1(this);
        if (B1 != null) {
            B1.show();
        }
        new Thread(new Runnable() { // from class: com.cv.docscanner.collage.a
            @Override // java.lang.Runnable
            public final void run() {
                CollageActivity.this.Y(B1);
            }
        }).start();
    }

    @Override // o2.b.h
    public void e(o2.b bVar, int i10) {
        this.f11819a.setBackgroundColor(i10);
        this.f11819a.invalidate();
        this.f11820b = i10;
    }

    void e0() {
        LinearLayoutManager linearLayoutManager;
        ArrayList<w4.a> arrayList = new ArrayList<>();
        this.f11832n = arrayList;
        arrayList.add(new w4.a(SheetEnum.A3));
        this.f11832n.add(new w4.a(SheetEnum.A4));
        this.f11832n.add(new w4.a(SheetEnum.A5));
        this.f11832n.add(new w4.a(SheetEnum.B4));
        this.f11832n.add(new w4.a(SheetEnum.B5));
        if (e0.P()) {
            linearLayoutManager = new LinearLayoutManager(this, 1, false);
        } else {
            linearLayoutManager = new LinearLayoutManager(this, 0, false);
        }
        tg.a aVar = new tg.a();
        this.f11826h = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f11827i = l02;
        this.f11823e.setAdapter(l02);
        this.f11823e.setLayoutManager(linearLayoutManager);
        this.f11826h.r(this.f11832n);
        this.f11827i.y0(true);
        this.f11827i.z0(true);
        this.f11827i.q0(new i());
    }

    public void f0(SheetEnum sheetEnum) {
        this.f11830l = sheetEnum;
        this.f11819a.post(new a(sheetEnum));
    }

    void g0() {
        LinearLayoutManager linearLayoutManager;
        ArrayList<w4.a> arrayList = new ArrayList<>();
        this.f11832n = arrayList;
        arrayList.add(new w4.a(-1, ""));
        this.f11832n.add(new w4.a(-3355444, ""));
        this.f11832n.add(new w4.a(-7829368, ""));
        this.f11832n.add(new w4.a(-12303292, ""));
        this.f11832n.add(new w4.a(androidx.core.content.b.getColor(this, R.color.primary_dark), ""));
        this.f11832n.add(new w4.a(-65536, "custom"));
        if (e0.P()) {
            linearLayoutManager = new LinearLayoutManager(this, 1, false);
        } else {
            linearLayoutManager = new LinearLayoutManager(this, 0, false);
        }
        tg.a aVar = new tg.a();
        this.f11826h = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f11827i = l02;
        this.f11823e.setAdapter(l02);
        this.f11823e.setLayoutManager(linearLayoutManager);
        this.f11826h.r(this.f11832n);
        this.f11827i.y0(true);
        this.f11827i.z0(true);
        this.f11827i.q0(new h());
    }

    void h0() {
        if (this.f11821c.size() <= 1) {
            this.f11819a.m(1, 1);
        } else if (this.f11821c.size() == 2) {
            this.f11819a.m(1, 2);
        } else if (this.f11821c.size() == 3) {
            this.f11819a.m(1, 3);
        } else if (this.f11821c.size() == 4) {
            this.f11819a.m(2, 2);
        } else {
            this.f11819a.m(3, 3);
        }
    }

    public void i0() {
        new b.g(this, R.string.select_color).f(R.string.done_button).d(R.string.cancel).b(R.string.back).g(true).h(this);
    }

    void k0() {
        LinearLayoutManager linearLayoutManager;
        ArrayList<w4.a> arrayList = new ArrayList<>();
        this.f11833o = arrayList;
        arrayList.add(new w4.a("1x1", 1, 1));
        this.f11833o.add(new w4.a("2x1", 2, 1));
        this.f11833o.add(new w4.a("1x2", 1, 2));
        this.f11833o.add(new w4.a("1x3", 1, 3));
        this.f11833o.add(new w4.a("2x2", 2, 2));
        this.f11833o.add(new w4.a("2x3", 2, 3));
        this.f11833o.add(new w4.a("3x2", 3, 2));
        this.f11833o.add(new w4.a("3x3", 3, 3));
        if (e0.P()) {
            linearLayoutManager = new LinearLayoutManager(this, 1, false);
        } else {
            linearLayoutManager = new LinearLayoutManager(this, 0, false);
        }
        tg.a aVar = new tg.a();
        this.f11826h = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f11827i = l02;
        this.f11823e.setAdapter(l02);
        this.f11823e.setLayoutManager(linearLayoutManager);
        this.f11826h.r(this.f11833o);
        this.f11827i.y0(true);
        this.f11827i.z0(true);
        this.f11827i.q0(new g());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1 && i10 == 101 && intent != null) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(DocImages.f11850i);
            if (parcelableArrayListExtra != null) {
                Iterator it2 = parcelableArrayListExtra.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    p pVar = (p) it2.next();
                    if (this.f11821c.size() < 9) {
                        this.f11821c.add(pVar);
                    } else {
                        Toast.makeText(this.f11835q, q3.e(R.string.maximum_collage_item), 0).show();
                        break;
                    }
                }
            }
            h0();
            a0();
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Toast.makeText(this, q3.e(R.string.change_orientation_info), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        GridLayoutManager gridLayoutManager;
        super.onCreate(bundle);
        d4.b(this);
        w4.i1();
        setContentView(R.layout.activity_collage);
        this.f11835q = this;
        this.f11822d = (RecyclerView) findViewById(R.id.bottom_list);
        this.f11828j = (ImageView) findViewById(R.id.close_collage);
        this.f11829k = (ImageView) findViewById(R.id.save_collage);
        this.f11823e = (RecyclerView) findViewById(R.id.bottom_list_recycl);
        this.f11819a = (CollageView) findViewById(R.id.collage);
        this.f11828j.setBackground(new dh.c(this, CommunityMaterial.Icon.cmd_close).k(com.lufick.globalappsmodule.theme.b.f30222f).L(32).D(8));
        this.f11829k.setBackground(new dh.c(this, CommunityMaterial.Icon.cmd_check).k(com.lufick.globalappsmodule.theme.b.f30222f).L(32).D(4));
        this.f11821c = new ArrayList<>();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f11837s = extras.getBoolean(w4.f13627c, false);
        }
        Iterator<String> it2 = extras.getStringArrayList(w4.f13625a).iterator();
        while (it2.hasNext()) {
            p O1 = CVDatabaseHandler.c2().O1(Long.parseLong(it2.next()), false);
            if (O1 != null) {
                this.f11821c.add(O1);
            }
        }
        this.f11825g = w4.L0();
        ArrayList<w4.b> arrayList = new ArrayList<>();
        this.f11834p = arrayList;
        arrayList.add(new w4.b(CommunityMaterial.Icon3.cmd_plus_circle_outline, ModelEnum.ADD).withSelectable(false));
        this.f11834p.add(new w4.b(CommunityMaterial.Icon2.cmd_format_page_break, ModelEnum.SHEET));
        this.f11834p.add(new w4.b(CommunityMaterial.Icon2.cmd_grid_large, ModelEnum.TEMPLETE));
        this.f11834p.add(new w4.b(CommunityMaterial.Icon2.cmd_format_color_fill, ModelEnum.COLOR));
        this.f11834p.add(new w4.b(CommunityMaterial.Icon3.cmd_pencil, ModelEnum.EDIT).withSelectable(false));
        if (e0.P()) {
            gridLayoutManager = new GridLayoutManager((Context) this, this.f11834p.size(), 0, false);
        } else {
            gridLayoutManager = new GridLayoutManager(this, this.f11834p.size());
        }
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f11831m = l02;
        this.f11822d.setAdapter(l02);
        this.f11822d.setLayoutManager(gridLayoutManager);
        aVar.r(this.f11834p);
        this.f11831m.y0(true);
        this.f11831m.z0(true);
        this.f11836r = (yg.a) this.f11831m.A(yg.a.class);
        this.f11831m.q0(new b());
        this.f11828j.setOnClickListener(new c());
        this.f11829k.setOnClickListener(new d());
        View findViewById = findViewById(R.id.premium_icon);
        if (findViewById != null && w4.V0()) {
            findViewById.setVisibility(8);
        } else if (findViewById != null) {
            findViewById.setVisibility(0);
        }
        h0();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(i0 i0Var) {
        to.c.d().u(i0Var);
        a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
        setTheme(R.style.DarkStatusBarStyle);
    }

    @Override // o2.b.h
    public void z(o2.b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e implements MaterialDialog.k {
        e() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
        }
    }
}
