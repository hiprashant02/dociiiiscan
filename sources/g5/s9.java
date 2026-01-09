package g5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.transition.Slide;
import android.transition.TransitionManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.YoutubeVideoKeyEnum;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.ComponentNamePlate;
import com.cv.lufick.editor.signature.SignatureView;
import com.cv.lufick.editor.signature.enums.ModelEnum;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import d8.b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
/* compiled from: SignatureComponentHelper.java */
/* loaded from: classes2.dex */
public class s9 {
    MaterialCardView A;
    MaterialCardView B;
    MaterialCardView C;
    d D;
    ImageView E;
    IconicsImageView F;
    boolean H;
    yg.a I;

    /* renamed from: a */
    Context f43424a;

    /* renamed from: b */
    View f43425b;

    /* renamed from: c */
    public SignatureView f43426c;

    /* renamed from: d */
    private Button f43427d;

    /* renamed from: e */
    public RecyclerView f43428e;

    /* renamed from: f */
    public RecyclerView f43429f;

    /* renamed from: g */
    public RecyclerView f43430g;

    /* renamed from: h */
    public EditText f43431h;

    /* renamed from: i */
    private LinearLayout f43432i;

    /* renamed from: j */
    private SeekBar f43433j;

    /* renamed from: k */
    ug.a<d8.a> f43434k;

    /* renamed from: n */
    RelativeLayout f43437n;

    /* renamed from: o */
    RelativeLayout f43438o;

    /* renamed from: p */
    ug.a f43439p;

    /* renamed from: s */
    public d8.a f43442s;

    /* renamed from: v */
    RelativeLayout f43445v;

    /* renamed from: w */
    ComponentNamePlate f43446w;

    /* renamed from: x */
    RelativeLayout f43447x;

    /* renamed from: y */
    LinearLayout f43448y;

    /* renamed from: z */
    LinearLayout f43449z;

    /* renamed from: l */
    private String f43435l = com.cv.lufick.common.helper.q3.e(R.string.signature);

    /* renamed from: m */
    ArrayList<d8.c> f43436m = new ArrayList<>();

    /* renamed from: q */
    ug.a<d8.c> f43440q = new ug.a<>();

    /* renamed from: r */
    ArrayList<d8.a> f43441r = new ArrayList<>();

    /* renamed from: t */
    int f43443t = 15;

    /* renamed from: u */
    public int f43444u = 0;
    boolean G = false;

    /* compiled from: SignatureComponentHelper.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a(File file);
    }

    public s9(Context context, View view, boolean z10, d dVar) {
        this.f43424a = context;
        this.f43425b = view;
        this.H = z10;
        this.D = dVar;
        u();
        P();
        R();
        N();
        bb.g((Activity) context, YoutubeVideoKeyEnum.SIGNATURE_SCREEN.getKey(), this.E, this.C, this.F);
    }

    public /* synthetic */ void A(View view) {
        Intent intent = new Intent(this.f43424a, NewGalleryActivity.class);
        intent.putExtra("MAX_IMAGE_SELECTION", 1);
        ((Activity) this.f43424a).startActivityForResult(intent, 4);
    }

    public /* synthetic */ void B(File file, Bitmap bitmap, MaterialDialog materialDialog) {
        d dVar = this.D;
        if (dVar != null) {
            dVar.a(file);
        }
        com.cv.lufick.common.helper.e0.T(bitmap);
        materialDialog.dismiss();
    }

    public /* synthetic */ void C(MaterialDialog materialDialog) {
        Bitmap signatureBitmap = this.f43426c.getSignatureBitmap();
        ((Activity) this.f43424a).runOnUiThread(new h9(this, L(signatureBitmap, false), signatureBitmap, materialDialog));
    }

    public /* synthetic */ void D(File file, MaterialDialog materialDialog) {
        d dVar = this.D;
        if (dVar != null) {
            dVar.a(file);
        }
        materialDialog.dismiss();
    }

    public /* synthetic */ void E(MaterialDialog materialDialog, d8.c cVar) {
        if (d8.c.f41407b.isEmpty()) {
            materialDialog.dismiss();
            return;
        }
        ((Activity) this.f43424a).runOnUiThread(new g9(this, V(cVar), materialDialog));
    }

    public /* synthetic */ boolean F(View view, sg.c cVar, d8.a aVar, int i10) {
        if (i10 != this.f43444u) {
            this.f43444u = i10;
            S(aVar);
            return false;
        }
        return false;
    }

    public static /* synthetic */ boolean G(int[] iArr, View view, sg.c cVar, d8.c cVar2, int i10) {
        iArr[0] = i10;
        return true;
    }

    public /* synthetic */ void H(int[] iArr) {
        this.f43430g.t1(iArr[0]);
    }

    public /* synthetic */ void I(int[] iArr, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (i13 < i17) {
            this.f43430g.postDelayed(new i9(this, iArr), 100L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0067, code lost:
        if (r6 == null) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0074  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File K(android.content.Context r5, android.graphics.Bitmap r6, boolean r7) {
        /*
            java.io.File r0 = com.cv.lufick.common.helper.w4.E0(r5)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            long r2 = java.lang.System.currentTimeMillis()
            r1.append(r2)
            java.lang.String r2 = ".png"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            if (r7 == 0) goto L2c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r2 = "pr_sticker"
            r7.append(r2)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
        L2c:
            java.io.File r7 = new java.io.File
            r7.<init>(r0, r1)
            r0 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            if (r6 == 0) goto L44
            android.graphics.Bitmap$CompressFormat r0 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L6d
            r2 = 85
            r6.compress(r0, r2, r1)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L6d
            com.cv.lufick.common.helper.w4.q(r1)
            goto L69
        L44:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L6d
            r0.<init>()     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L6d
            throw r0     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L6d
        L4a:
            r0 = move-exception
            goto L52
        L4c:
            r5 = move-exception
            goto L6f
        L4e:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L52:
            o6.a.h(r0)     // Catch: java.lang.Throwable -> L6d
            r0 = 2131954334(0x7f130a9e, float:1.9545164E38)
            java.lang.String r0 = com.cv.lufick.common.helper.q3.e(r0)     // Catch: java.lang.Throwable -> L6d
            r2 = 0
            android.widget.Toast r5 = android.widget.Toast.makeText(r5, r0, r2)     // Catch: java.lang.Throwable -> L6d
            r5.show()     // Catch: java.lang.Throwable -> L6d
            com.cv.lufick.common.helper.w4.q(r1)
            if (r6 == 0) goto L6c
        L69:
            r6.recycle()
        L6c:
            return r7
        L6d:
            r5 = move-exception
            r0 = r1
        L6f:
            com.cv.lufick.common.helper.w4.q(r0)
            if (r6 == 0) goto L77
            r6.recycle()
        L77:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.s9.K(android.content.Context, android.graphics.Bitmap, boolean):java.io.File");
    }

    private File L(Bitmap bitmap, boolean z10) {
        return K(this.f43424a, bitmap, z10);
    }

    private void N() {
        this.f43427d.setOnClickListener(new p9(this));
        this.f43433j.setOnSeekBarChangeListener(new a());
        this.f43431h.setOnFocusChangeListener(new q9(this));
        this.f43431h.setImeActionLabel("OK", 0);
        this.f43431h.addTextChangedListener(new b());
        this.A.setOnClickListener(new r9(this));
        this.B.setOnClickListener(new f9(this));
    }

    private void P() {
        Q();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f43424a, this.f43441r.size());
        ug.a<d8.a> aVar = new ug.a<>();
        this.f43434k = aVar;
        this.f43428e.setAdapter(aVar);
        this.f43428e.setLayoutManager(gridLayoutManager);
        this.f43434k.C0(this.f43441r);
        this.f43434k.y0(true);
        this.f43434k.z0(true);
        this.f43434k.m0(false);
        yg.a aVar2 = (yg.a) this.f43434k.A(yg.a.class);
        this.I = aVar2;
        aVar2.z(this.f43444u, true);
        this.f43434k.q0(new o9(this));
    }

    private void Q() {
        ArrayList<d8.a> arrayList = new ArrayList<>();
        this.f43441r = arrayList;
        arrayList.add(new d8.a(ModelEnum.CAPTURE));
        this.f43441r.add(new d8.a(ModelEnum.CREATE));
        this.f43441r.add(new d8.a(ModelEnum.FROMTEXT));
        if (this.H) {
            this.f43441r.add(new d8.a(ModelEnum.EXISTING));
        }
    }

    private void o(View view) {
        try {
            Slide slide = new Slide(3);
            slide.setDuration(300L);
            slide.addTarget(view);
            TransitionManager.beginDelayedTransition((ViewGroup) view.getRootView(), slide);
            view.setVisibility(0);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void p(View view) {
        try {
            Slide slide = new Slide(5);
            slide.setDuration(300L);
            slide.addTarget(view);
            TransitionManager.beginDelayedTransition((ViewGroup) view.getRootView(), slide);
            view.setVisibility(0);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void q() {
        if (s() == ModelEnum.FROMTEXT) {
            int i10 = 1;
            this.f43440q.G(0).withSetSelected(true);
            while (true) {
                if (i10 >= this.f43436m.size()) {
                    break;
                } else if (this.f43440q.G(i10).isSelected()) {
                    this.f43440q.G(i10).withSetSelected(false);
                    this.f43440q.T();
                    break;
                } else {
                    i10++;
                }
            }
        }
        if (this.f43431h.getText() != null && !this.f43431h.getText().toString().isEmpty()) {
            this.f43431h.setText("");
        }
        if (!this.f43426c.g()) {
            this.f43426c.a();
        }
    }

    private ArrayList<d8.c> r() {
        ArrayList<d8.c> arrayList = new ArrayList<>();
        try {
            String[] list = this.f43424a.getAssets().list("signature_fonts");
            if (list != null && list.length > 0) {
                for (String str : list) {
                    if (!com.cv.lufick.common.helper.w4.s(str, "Historia2")) {
                        com.cv.lufick.common.helper.r2.j("Signature font" + str, 3);
                        d8.c cVar = new d8.c();
                        d8.c.f41407b = this.f43435l;
                        cVar.h(com.cv.lufick.common.misc.k.a("signature_fonts/" + str));
                        arrayList.add(cVar);
                    }
                }
            }
        } catch (IOException e10) {
            o6.a.h(e10);
        }
        return arrayList;
    }

    private void u() {
        int i10;
        this.f43426c = (SignatureView) this.f43425b.findViewById(R.id.signature_view);
        this.f43437n = (RelativeLayout) this.f43425b.findViewById(R.id.signature_empty_view);
        this.f43428e = (RecyclerView) this.f43425b.findViewById(R.id.signature_list);
        this.f43431h = (EditText) this.f43425b.findViewById(R.id.text_to_sign_edittext);
        this.f43429f = (RecyclerView) this.f43425b.findViewById(R.id.existing_sign_rv);
        this.f43430g = (RecyclerView) this.f43425b.findViewById(R.id.sign_style_rec_view);
        this.f43432i = (LinearLayout) this.f43425b.findViewById(R.id.text_to_sign_layout);
        this.f43427d = (Button) this.f43425b.findViewById(R.id.clear_canvas_btn);
        this.f43448y = (LinearLayout) this.f43425b.findViewById(R.id.signature_view_layout);
        this.f43449z = (LinearLayout) this.f43425b.findViewById(R.id.canvas_option_layout);
        this.f43433j = (SeekBar) this.f43425b.findViewById(R.id.signature_seekbar);
        this.f43445v = (RelativeLayout) this.f43425b.findViewById(R.id.capture_view);
        this.A = (MaterialCardView) this.f43425b.findViewById(R.id.camera_layout);
        this.B = (MaterialCardView) this.f43425b.findViewById(R.id.gallery_layout);
        this.f43446w = (ComponentNamePlate) this.f43425b.findViewById(R.id.save_cancel_button_layout);
        this.f43447x = (RelativeLayout) this.f43425b.findViewById(R.id.mbutton_layout);
        this.C = (MaterialCardView) this.f43425b.findViewById(R.id.import_youtube_layout);
        this.E = (ImageView) this.f43425b.findViewById(R.id.import_thumbnail_iv);
        this.F = (IconicsImageView) this.f43425b.findViewById(R.id.import_youtube_play_icon);
        this.f43438o = (RelativeLayout) this.f43425b.findViewById(R.id.capture_layout);
        this.F.setIcon(com.cv.lufick.common.helper.k2.h(CommunityMaterial.Icon3.cmd_youtube).L(60).k(com.cv.lufick.common.helper.q3.b(R.color.red_500)));
        View findViewById = this.f43425b.findViewById(R.id.signature_pro_warning);
        this.f43426c.setPenColor(androidx.core.content.b.getColor(this.f43424a, R.color.penRoyalBlue));
        this.f43426c.setPenSize(this.f43443t);
        this.f43442s = new d8.a(ModelEnum.CAPTURE);
        this.f43433j.setProgress(this.f43443t);
        this.f43433j.setMax(30);
        if (findViewById != null) {
            if (com.cv.lufick.common.helper.w4.V0()) {
                i10 = 8;
            } else {
                i10 = 0;
            }
            findViewById.setVisibility(i10);
        }
    }

    public static /* synthetic */ int v(File file, File file2) {
        return Long.valueOf(file2.lastModified()).compareTo(Long.valueOf(file.lastModified()));
    }

    public /* synthetic */ void w(RelativeLayout relativeLayout) {
        Rect rect = new Rect();
        relativeLayout.getWindowVisibleDisplayFrame(rect);
        int height = relativeLayout.getRootView().getHeight();
        if (height - rect.bottom > height * 0.15d) {
            if (!this.G) {
                this.G = true;
                J(true);
            }
        } else if (this.G) {
            this.G = false;
            J(false);
        }
    }

    public /* synthetic */ void x(View view) {
        this.f43426c.a();
        Toast.makeText(this.f43427d.getContext(), com.cv.lufick.common.helper.q3.e(R.string.action_clear), 0).show();
    }

    public /* synthetic */ void y(View view, boolean z10) {
        if (this.f43424a.getResources().getConfiguration().orientation == 2) {
            ComponentNamePlate componentNamePlate = this.f43446w;
            if (componentNamePlate != null) {
                componentNamePlate.setVisibility(0);
                return;
            }
            this.f43447x.setVisibility(0);
            this.f43428e.setVisibility(0);
        } else if (z10) {
            ComponentNamePlate componentNamePlate2 = this.f43446w;
            if (componentNamePlate2 != null) {
                componentNamePlate2.setVisibility(8);
            } else {
                this.f43447x.setVisibility(8);
            }
            this.f43428e.setVisibility(8);
        } else {
            ComponentNamePlate componentNamePlate3 = this.f43446w;
            if (componentNamePlate3 != null) {
                componentNamePlate3.setVisibility(0);
            } else {
                this.f43447x.setVisibility(0);
            }
            this.f43428e.setVisibility(0);
        }
    }

    public /* synthetic */ void z(View view) {
        Intent intent = new Intent(this.f43424a, com.cv.lufick.common.helper.c.f13339p);
        intent.putExtra("CAPTURE_TYPE_ENUM_VALUE", CaptureTypeMenuEnum.SIGNATURE.name());
        intent.putExtra("onlySignatureMenu", true);
        ((Activity) this.f43424a).startActivityForResult(intent, 101);
    }

    void J(boolean z10) {
        if (!z10) {
            this.f43431h.clearFocus();
        }
    }

    public void M(RelativeLayout relativeLayout) {
        if (relativeLayout != null) {
            relativeLayout.getViewTreeObserver().addOnGlobalLayoutListener(new j9(this, relativeLayout));
        }
    }

    public void O() {
        if (s() == ModelEnum.CREATE) {
            if (this.f43426c.g()) {
                Toast.makeText(this.f43424a, com.cv.lufick.common.helper.q3.e(R.string.create_signature_first), 0).show();
                return;
            }
            MaterialDialog B1 = com.cv.lufick.common.helper.w4.B1((Activity) this.f43424a);
            B1.show();
            new Thread(new k9(this, B1)).start();
        } else if (s() == ModelEnum.CAPTURE) {
            Toast.makeText(this.f43424a, com.cv.lufick.common.helper.q3.e(R.string.import_or_scan_your_signature), 0).show();
        } else if (s() == ModelEnum.EXISTING) {
            Set v10 = ((yg.a) this.f43439p.A(yg.a.class)).v();
            if (v10.size() == 0) {
                Toast.makeText(this.f43424a, com.cv.lufick.common.helper.q3.e(R.string.please_select_one_signature), 0).show();
            }
            Iterator it2 = v10.iterator();
            if (it2.hasNext()) {
                d8.b bVar = (d8.b) it2.next();
                d dVar = this.D;
                if (dVar != null) {
                    dVar.a(new File(bVar.f()));
                }
            }
        } else if (s() == ModelEnum.FROMTEXT) {
            yg.a aVar = (yg.a) this.f43440q.A(yg.a.class);
            if (aVar.v().isEmpty()) {
                Toast.makeText(this.f43424a, com.cv.lufick.common.helper.q3.e(R.string.create_signature_first), 0).show();
            } else if (this.f43431h.getText().toString().trim().equals("")) {
                Toast.makeText(this.f43424a, com.cv.lufick.common.helper.q3.e(R.string.create_signature_first), 0).show();
            } else if (com.cv.lufick.common.helper.w4.L(d8.c.f41407b.trim().toLowerCase(), com.cv.lufick.common.helper.q3.e(R.string.signature).toLowerCase())) {
                Toast.makeText(this.f43424a, (int) R.string.signature_type_not_accepted, 0).show();
            } else {
                Iterator it3 = aVar.v().iterator();
                if (it3.hasNext()) {
                    MaterialDialog B12 = com.cv.lufick.common.helper.w4.B1((Activity) this.f43424a);
                    B12.show();
                    new Thread(new l9(this, B12, (d8.c) it3.next())).start();
                }
            }
        }
    }

    void R() {
        int[] iArr = new int[1];
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f43424a, 1, false);
        this.f43430g.setAdapter(this.f43440q);
        this.f43430g.setLayoutManager(linearLayoutManager);
        ArrayList<d8.c> r10 = r();
        this.f43436m = r10;
        r10.get(0).withSetSelected(true);
        this.f43440q.C0(this.f43436m);
        this.f43440q.y0(true);
        this.f43440q.z0(true);
        this.f43440q.m0(false);
        this.f43440q.q0(new m9(iArr));
        this.f43430g.addOnLayoutChangeListener(new n9(this, iArr));
    }

    public void S(d8.a aVar) {
        this.f43442s = aVar;
        aVar.withSetSelected(true);
        P();
        ModelEnum modelEnum = aVar.f41395b;
        if (modelEnum == ModelEnum.CREATE) {
            if (aVar.isSelected()) {
                com.cv.lufick.common.helper.w4.v("Click Signature's create option");
                q();
                if (this.f43444u > 1) {
                    o(this.f43448y);
                } else {
                    p(this.f43448y);
                }
                this.f43445v.setVisibility(8);
                this.f43429f.setVisibility(8);
                this.f43430g.setVisibility(8);
                this.f43432i.setVisibility(8);
                if (this.f43437n.getVisibility() == 0) {
                    this.f43437n.setVisibility(8);
                }
            }
        } else if (modelEnum == ModelEnum.CAPTURE) {
            if (aVar.isSelected()) {
                com.cv.lufick.common.helper.w4.v("Click Signature's from text option");
                q();
                o(this.f43445v);
                this.f43429f.setVisibility(8);
                this.f43430g.setVisibility(8);
                this.f43448y.setVisibility(8);
                this.f43432i.setVisibility(8);
                if (this.f43437n.getVisibility() == 0) {
                    this.f43437n.setVisibility(8);
                }
            }
        } else if (modelEnum == ModelEnum.EXISTING) {
            if (aVar.isSelected()) {
                com.cv.lufick.common.helper.w4.v("Click Signature's exiting option");
                q();
                p(this.f43429f);
                this.f43448y.setVisibility(8);
                this.f43432i.setVisibility(8);
                this.f43445v.setVisibility(8);
                this.f43430g.setVisibility(8);
                U();
            }
        } else if (modelEnum == ModelEnum.FROMTEXT && aVar.isSelected()) {
            com.cv.lufick.common.helper.w4.v("Click Signature's from text option");
            q();
            p(this.f43430g);
            this.f43430g.t1(0);
            this.f43448y.setVisibility(8);
            this.f43432i.setVisibility(0);
            this.f43445v.setVisibility(8);
            this.f43429f.setVisibility(8);
            com.cv.lufick.common.misc.r.o(this.f43431h, R.string.enter_sing, "SIGNATURE_TO_TEXT_HINT", false, true, 1, null);
            if (this.f43437n.getVisibility() == 0) {
                this.f43437n.setVisibility(8);
            }
        }
    }

    public void T(Configuration configuration) {
        if (configuration.orientation == 2) {
            this.f43448y.setOrientation(0);
            this.f43449z.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            return;
        }
        this.f43448y.setOrientation(1);
        this.f43449z.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 3.0f));
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [sg.l] */
    void U() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        com.cv.lufick.common.helper.w4.Q0().getDefaultDisplay().getMetrics(displayMetrics);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f43424a, (int) Math.max(1.0f, displayMetrics.widthPixels / (this.f43424a.getResources().getDisplayMetrics().density * 150.0f)));
        ug.a aVar = new ug.a();
        this.f43439p = aVar;
        this.f43429f.setAdapter(aVar);
        this.f43429f.setLayoutManager(gridLayoutManager);
        this.f43439p.C0(t());
        this.f43439p.y0(true);
        this.f43439p.z0(true);
        this.f43439p.p0(false);
        if (this.f43439p.I0().size() > 0) {
            this.f43439p.G(0).withSetSelected(true);
        }
        this.f43439p.n0(new c());
    }

    File V(d8.c cVar) {
        String str = d8.c.f41407b;
        Paint paint = new Paint();
        paint.setTextSize(300.0f);
        paint.setColor(com.cv.lufick.common.helper.q3.b(R.color.penRoyalBlue));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setAntiAlias(true);
        paint.setTypeface(cVar.f());
        paint.setStyle(Paint.Style.FILL);
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        int width = rect.width() * 2;
        int height = rect.height() * 2;
        Bitmap createBitmap = Bitmap.createBitmap(width + 80, height + 80, Bitmap.Config.ARGB_8888);
        float f10 = 80 / 2.0f;
        new Canvas(createBitmap).drawText(str, (width / 2.0f) + f10, f10 + ((height / 2.0f) - ((paint.descent() + paint.ascent()) / 2.0f)), paint);
        return L(createBitmap, false);
    }

    public ModelEnum s() {
        Iterator<d8.a> it2 = this.f43441r.iterator();
        while (it2.hasNext()) {
            d8.a next = it2.next();
            if (next.isSelected()) {
                return next.f41395b;
            }
        }
        return null;
    }

    ArrayList<d8.b> t() {
        File[] fileArr;
        ArrayList<d8.b> arrayList = new ArrayList<>();
        File E0 = com.cv.lufick.common.helper.w4.E0(this.f43424a);
        if (E0 != null) {
            fileArr = E0.listFiles();
        } else {
            fileArr = null;
        }
        if (fileArr != null) {
            if (fileArr.length == 0) {
                this.f43437n.setVisibility(0);
            } else {
                this.f43437n.setVisibility(8);
            }
            Arrays.sort(fileArr, new e9());
            if (fileArr.length > 0) {
                for (File file : fileArr) {
                    d8.b bVar = new d8.b();
                    bVar.i(file.getPath());
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    /* compiled from: SignatureComponentHelper.java */
    /* loaded from: classes2.dex */
    public class a implements SeekBar.OnSeekBarChangeListener {
        a() {
            s9.this = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            float f10 = i10;
            s9.this.f43426c.setPenSize(f10);
            s9.this.f43426c.f(f10);
            s9.this.f43426c.postInvalidate();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: SignatureComponentHelper.java */
    /* loaded from: classes2.dex */
    public class b implements TextWatcher {
        b() {
            s9.this = r1;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (s9.this.f43431h.getText().toString().isEmpty()) {
                d8.c.f41407b = com.cv.lufick.common.helper.q3.e(R.string.signature);
            } else {
                d8.c.f41407b = s9.this.f43431h.getText().toString();
            }
            s9.this.f43440q.T();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* compiled from: SignatureComponentHelper.java */
    /* loaded from: classes2.dex */
    public class c extends xg.a<d8.b> {
        c() {
            s9.this = r1;
        }

        /* JADX WARN: Type inference failed for: r1v12, types: [sg.l] */
        public /* synthetic */ void f(d8.b bVar, int i10, MaterialDialog materialDialog, DialogAction dialogAction) {
            new File(bVar.f()).delete();
            s9.this.f43439p.M0(i10);
            if (s9.this.f43439p.I0().size() > 0) {
                s9.this.f43439p.G(0).withSetSelected(true);
                s9.this.f43439p.U(0);
                return;
            }
            s9.this.f43437n.setVisibility(0);
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof b.a) {
                return ((b.a) e0Var).f41402c;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: h */
        public void c(View view, int i10, sg.b<d8.b> bVar, d8.b bVar2) {
            new MaterialDialog.e(s9.this.f43424a).S(R.string.delete).m(com.cv.lufick.common.helper.q3.e(R.string.delete_confirm)).M(com.cv.lufick.common.helper.q3.e(R.string.delete)).K(new t9(this, bVar2, i10)).F(com.cv.lufick.common.helper.q3.e(R.string.f11023no)).I(new u9()).P();
        }

        public static /* synthetic */ void g(MaterialDialog materialDialog, DialogAction dialogAction) {
        }
    }
}
