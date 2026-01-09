package com.bytedance.adsdk.ugeno.tU;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.ISU.Ry;
import com.bytedance.adsdk.ugeno.Ry;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.ISU;
import com.bytedance.adsdk.ugeno.core.KN;
import com.bytedance.adsdk.ugeno.core.QlQ;
import com.bytedance.adsdk.ugeno.core.jC;
import com.bytedance.adsdk.ugeno.core.jOT;
import com.bytedance.adsdk.ugeno.core.kj;
import com.bytedance.adsdk.ugeno.core.tU.LbE;
import com.bytedance.adsdk.ugeno.core.tU.QlQ;
import com.bytedance.adsdk.ugeno.core.tU.zJ;
import com.bytedance.adsdk.ugeno.core.yN;
import com.bytedance.adsdk.ugeno.tU.Ry;
import com.ironsource.b9;
import com.ironsource.cc;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class zJ<T extends View> implements View.OnTouchListener, AC.Ry, AC.tU, com.bytedance.adsdk.ugeno.zJ {
    protected jC AC;
    protected float ACI;
    private com.bytedance.adsdk.ugeno.core.Ry AH;
    private boolean ANN;
    @Deprecated
    private LbE APM;
    protected Ry<ViewGroup> BOt;
    protected float CD;
    protected float Cn;
    protected float Cps;
    private String DL;
    private ISU Dct;
    protected float FBi;
    protected boolean FGr;
    protected boolean FKK;
    protected float FQj;
    protected float FtF;
    protected boolean Fyd;
    protected boolean Gn;
    protected AC GzA;
    protected boolean HVo;
    protected JSONObject ISU;
    @Deprecated
    private zJ.Ry IYK;
    private boolean JjF;
    protected float Jl;
    protected JSONObject KN;
    protected float Kk;
    protected float Kuk;
    protected float LM;
    private boolean LbE;
    private float LqB;
    protected boolean MC;
    protected float MSB;
    protected boolean NpP;
    private boolean OT;
    protected int OgT;
    private boolean PH;
    protected Ry<ViewGroup> QM;
    protected yN Qd;
    protected Context QlQ;
    private boolean RBl;
    private boolean Ry;
    protected float SaP;
    private boolean Sp;
    @Deprecated
    private QlQ TD;
    protected float Un;
    protected boolean VgX;
    protected boolean WI;
    private boolean XJ;
    protected com.bytedance.adsdk.ugeno.Ry.Ry XXD;
    @Deprecated
    private com.bytedance.adsdk.ugeno.core.tU.Ry XqX;
    private boolean YHl;
    protected Map<Integer, BOt> YUj;
    private com.bytedance.adsdk.ugeno.LbE.QlQ Ya;
    protected ImageView.ScaleType YrO;
    protected int ZRY;
    protected float akK;
    protected boolean bB;

    /* renamed from: bi  reason: collision with root package name */
    protected boolean f10638bi;
    protected String cD;

    /* renamed from: cm  reason: collision with root package name */
    protected boolean f10639cm;
    protected float eJ;
    protected boolean fEc;
    protected float fS;
    protected String fzd;
    protected float gM;
    private boolean him;

    /* renamed from: ib  reason: collision with root package name */
    private boolean f10640ib;

    /* renamed from: il  reason: collision with root package name */
    protected float f10641il;
    protected float iy;
    protected T jC;
    protected ViewGroup.LayoutParams jM;
    protected QlQ.Ry jOT;
    protected float kV;

    /* renamed from: ka  reason: collision with root package name */
    protected String f10642ka;

    /* renamed from: kf  reason: collision with root package name */
    private boolean f10643kf;

    /* renamed from: kj  reason: collision with root package name */
    protected String f10644kj;

    /* renamed from: kp  reason: collision with root package name */
    protected float f10645kp;
    private boolean mKs;
    private JSONObject mPR;

    /* renamed from: mn  reason: collision with root package name */
    private boolean f10646mn;
    protected KN muP;
    private com.bytedance.adsdk.ugeno.LbE.Ry.Ry nDo;

    /* renamed from: nd  reason: collision with root package name */
    private kj f10647nd;
    protected Ry.C0172Ry np;
    protected float nvZ;
    protected float pIU;
    protected float pNK;
    protected float pjf;
    private boolean poV;
    protected float qH;

    /* renamed from: qi  reason: collision with root package name */
    protected float f10648qi;
    protected float qv;

    /* renamed from: ri  reason: collision with root package name */
    protected float f10649ri;

    /* renamed from: rn  reason: collision with root package name */
    protected boolean f10650rn;
    protected float sI;
    private boolean tI;
    private boolean tU;
    protected boolean uV;
    protected boolean utO;
    private GradientDrawable vIB;
    protected float vv;
    protected float wJ;

    /* renamed from: wb  reason: collision with root package name */
    protected int f10651wb;
    @Deprecated
    private com.bytedance.adsdk.ugeno.core.tU.tU wz;
    protected boolean xD;
    private String xcC;
    protected boolean yN;
    private boolean zJ;

    public zJ(Context context) {
        this(context, null);
    }

    private void FBi() {
        float f10;
        float f11;
        float f12;
        float f13;
        if (this.f10650rn) {
            f10 = this.FQj;
        } else {
            f10 = this.nvZ;
        }
        if (this.fEc) {
            f11 = this.FBi;
        } else {
            f11 = this.nvZ;
        }
        if (this.FGr) {
            f12 = this.qH;
        } else {
            f12 = this.nvZ;
        }
        if (this.WI) {
            f13 = this.pNK;
        } else {
            f13 = this.nvZ;
        }
        this.vIB.setCornerRadii(new float[]{f10, f10, f11, f11, f13, f13, f12, f12});
    }

    private void FQj() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.fzd);
        this.jC.setContentDescription(sb2);
    }

    private void nvZ() {
        BOt bOt;
        if (this.GzA == null || !tU(18) || (bOt = this.YUj.get(18)) == null) {
            return;
        }
        JSONObject zJ = bOt.zJ();
        if (zJ != null) {
            try {
                zJ.put("rotateZ", com.bytedance.adsdk.ugeno.zJ.tU.Ry(zJ.optString("rotateZ"), this.ISU));
            } catch (JSONException unused) {
            }
        }
        this.GzA.Ry(bOt, this, this);
    }

    private void qH() {
        if (TextUtils.equals("dashed", this.f10642ka)) {
            GradientDrawable gradientDrawable = this.vIB;
            float f10 = this.Un;
            gradientDrawable.setStroke((int) f10, this.ZRY, 3.0f * f10, f10);
        } else if (TextUtils.equals("dotted", this.f10642ka)) {
            GradientDrawable gradientDrawable2 = this.vIB;
            float f11 = this.Un;
            gradientDrawable2.setStroke((int) f11, this.ZRY, f11 / 2.0f, f11);
        } else {
            this.vIB.setStroke((int) this.Un, this.ZRY);
        }
    }

    public float AC() {
        return this.Cn;
    }

    public float ACI() {
        return this.f10641il;
    }

    public JSONObject BOt() {
        return this.ISU;
    }

    public float FtF() {
        return this.CD;
    }

    public float Fyd() {
        T t10 = this.jC;
        if (t10 instanceof com.bytedance.adsdk.ugeno.Ry.QlQ) {
            return ((com.bytedance.adsdk.ugeno.Ry.QlQ) t10).getRubIn();
        }
        return 0.0f;
    }

    public ViewGroup.LayoutParams Gn() {
        return this.jM;
    }

    public boolean HVo() {
        return this.JjF;
    }

    public void ISU() {
        com.bytedance.adsdk.ugeno.core.Ry ry = this.AH;
        if (ry != null) {
            ISU isu = new ISU(this.jC, ry);
            this.Dct = isu;
            isu.Ry();
        }
        com.bytedance.adsdk.ugeno.Ry.Ry ry2 = this.XXD;
        if (ry2 != null) {
            ry2.Ry();
        }
        com.bytedance.adsdk.ugeno.LbE.QlQ qlQ = this.Ya;
        if (qlQ != null) {
            qlQ.LbE();
        }
        if (this.XqX != null && tU(10)) {
            this.XqX.Ry();
        }
        if (this.TD == null || !tU(9)) {
            return;
        }
        this.TD.Ry();
    }

    public float Jl() {
        T t10 = this.jC;
        if (t10 instanceof com.bytedance.adsdk.ugeno.Ry.QlQ) {
            return ((com.bytedance.adsdk.ugeno.Ry.QlQ) t10).getStretch();
        }
        return 0.0f;
    }

    public void KN(String str) {
        this.f10644kj = str;
    }

    public T LbE() {
        return null;
    }

    public int MSB() {
        return (int) this.FtF;
    }

    public com.bytedance.adsdk.ugeno.LbE.Ry.Ry NpP() {
        return this.nDo;
    }

    public T QM() {
        return this.jC;
    }

    public void QlQ(String str) {
        this.fzd = str;
    }

    public void Ry(JSONObject jSONObject) {
        this.ISU = jSONObject;
        JSONObject jSONObject2 = this.KN;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> keys = jSONObject2.keys();
        Ry<ViewGroup> ry = this.QM;
        Ry.C0183Ry zJ = ry instanceof Ry ? ry.zJ() : null;
        while (keys.hasNext()) {
            String next = keys.next();
            String Ry = com.bytedance.adsdk.ugeno.zJ.tU.Ry(this.KN.optString(next), jSONObject);
            Ry(next, Ry);
            if (zJ != null) {
                zJ.Ry(this.QlQ, next, Ry);
            }
        }
        if (zJ != null) {
            Ry(zJ.Ry());
        }
        if (this.mPR == null || this.ISU == null) {
            return;
        }
        try {
            if (bi()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("i18n", this.mPR);
                this.ISU.put("xNode", jSONObject3);
                return;
            }
            this.ISU.put("i18n", this.mPR);
        } catch (JSONException unused) {
        }
    }

    public QlQ.Ry VgX() {
        return this.jOT;
    }

    public float YrO() {
        T t10 = this.jC;
        if (t10 instanceof com.bytedance.adsdk.ugeno.Ry.QlQ) {
            return ((com.bytedance.adsdk.ugeno.Ry.QlQ) t10).getShine();
        }
        return 0.0f;
    }

    public boolean bi() {
        return this.yN;
    }

    public float cD() {
        T t10 = this.jC;
        if (t10 instanceof com.bytedance.adsdk.ugeno.Ry.QlQ) {
            return ((com.bytedance.adsdk.ugeno.Ry.QlQ) t10).getRipple();
        }
        return 0.0f;
    }

    public AC eJ() {
        return this.GzA;
    }

    public float fzd() {
        return this.LM;
    }

    public String gM() {
        return this.fzd;
    }

    public Ry iy() {
        return this.QM;
    }

    public void jC() {
        ISU isu = this.Dct;
        if (isu != null) {
            isu.tU();
        }
        com.bytedance.adsdk.ugeno.Ry.Ry ry = this.XXD;
        if (ry != null) {
            ry.tU();
        }
    }

    protected void jOT() {
        float f10;
        float f11;
        float f12;
        float f13;
        if (this.uV) {
            f10 = this.gM;
        } else {
            f10 = this.iy;
        }
        if (this.NpP) {
            f11 = this.kV;
        } else {
            f11 = this.iy;
        }
        if (this.MC) {
            f12 = this.f10648qi;
        } else {
            f12 = this.iy;
        }
        if (this.f10639cm) {
            f13 = this.MSB;
        } else {
            f13 = this.iy;
        }
        this.jC.setPadding((int) f10, (int) f12, (int) f11, (int) f13);
    }

    public String kV() {
        return this.f10644kj;
    }

    public float kj() {
        return this.Kuk;
    }

    public JSONObject kp() {
        return this.KN;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        LbE lbE;
        AC ac2;
        com.bytedance.adsdk.ugeno.core.tU.tU tUVar;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                cm();
            }
        } else {
            MC();
        }
        yN yNVar = this.Qd;
        if (yNVar != null) {
            yNVar.Ry(this, motionEvent);
        }
        if (tU(17) && motionEvent.getAction() == 0) {
            this.GzA.Ry(this.YUj.get(17), this, this);
        }
        if (tU(1) && this.f10643kf && (ac2 = this.GzA) != null && (tUVar = this.wz) != null) {
            return tUVar.Ry(ac2, this, motionEvent);
        }
        AC ac3 = this.GzA;
        if (ac3 != null && (lbE = this.APM) != null) {
            return lbE.Ry(ac3, this, motionEvent);
        }
        com.bytedance.adsdk.ugeno.LbE.QlQ qlQ = this.Ya;
        if (qlQ != null) {
            return qlQ.Ry(motionEvent);
        }
        return false;
    }

    protected void pIU() {
        Bitmap.Config config;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        if (TextUtils.isEmpty(this.cD)) {
            if (this.bB) {
                Ry(this.np);
                return;
            }
            this.vIB.setColor(this.f10651wb);
            LbE(this.f10651wb);
        } else if (this.cD.startsWith("local://")) {
            String replace = this.cD.replace("local://", "");
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (this.Fyd) {
                    config = Bitmap.Config.ARGB_4444;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                options.inPreferredConfig = config;
                options.inPurgeable = true;
                options.inInputShareable = true;
                Bitmap decodeStream = BitmapFactory.decodeStream(this.QlQ.getResources().openRawResource(com.bytedance.adsdk.ugeno.ISU.LbE.Ry(this.QlQ, replace)), null, options);
                if (this.Fyd) {
                    Bitmap Ry = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, decodeStream, (int) this.Jl);
                    if (Ry != null) {
                        bitmapDrawable2 = new BitmapDrawable(this.QlQ.getResources(), Ry);
                        Ry(bitmapDrawable2);
                    }
                    bitmapDrawable = new BitmapDrawable(this.QlQ.getResources(), decodeStream);
                } else {
                    bitmapDrawable = new BitmapDrawable(this.QlQ.getResources(), decodeStream);
                }
                bitmapDrawable2 = bitmapDrawable;
                Ry(bitmapDrawable2);
            } catch (Throwable unused) {
            }
        } else {
            qv();
        }
    }

    public float pjf() {
        return this.Cps;
    }

    public int qi() {
        return (int) this.pjf;
    }

    protected void qv() {
        com.bytedance.adsdk.ugeno.LbE.Ry().tU().Ry(this.AC, this.cD, new Ry.InterfaceC0178Ry() { // from class: com.bytedance.adsdk.ugeno.tU.zJ.4
            @Override // com.bytedance.adsdk.ugeno.Ry.InterfaceC0178Ry
            public void Ry(final Bitmap bitmap) {
                if (bitmap != null) {
                    zJ zJVar = zJ.this;
                    if (zJVar.Fyd) {
                        final Bitmap Ry = com.bytedance.adsdk.ugeno.ISU.jC.Ry(zJVar.QlQ, bitmap, (int) zJVar.Jl);
                        if (Ry != null) {
                            com.bytedance.adsdk.ugeno.ISU.jC.Ry(new Runnable() { // from class: com.bytedance.adsdk.ugeno.tU.zJ.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    zJ.this.Ry(new BitmapDrawable(Ry));
                                }
                            });
                            return;
                        }
                        return;
                    }
                    com.bytedance.adsdk.ugeno.ISU.jC.Ry(new Runnable() { // from class: com.bytedance.adsdk.ugeno.tU.zJ.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            zJ.this.Ry(new BitmapDrawable(bitmap));
                        }
                    });
                }
            }
        });
    }

    public float ri() {
        return this.nvZ;
    }

    public void tU() {
        pIU();
        jOT();
        zJ(this.OgT);
        Ry();
        zJ();
        com.bytedance.adsdk.ugeno.LbE.QlQ qlQ = this.Ya;
        if (qlQ != null) {
            qlQ.Ry();
            this.Ya.tU();
            this.Ya.zJ();
        }
        this.jC.setOnTouchListener(this);
        FQj();
        ViewGroup viewGroup = (ViewGroup) this.jC.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.Sp);
        }
        com.bytedance.adsdk.ugeno.Ry.Ry ry = this.XXD;
        if (ry != null) {
            ry.zJ();
        }
        if (this.GzA == null || !tU(22)) {
            return;
        }
        this.GzA.Ry(this.YUj.get(22), this, this);
    }

    public int uV() {
        return this.f10651wb;
    }

    public void utO() {
        if (this.jC != null) {
            Ry(this.jM);
            QlQ((int) this.pjf);
            KN((int) this.FtF);
        }
    }

    public float vv() {
        return this.Kk;
    }

    public boolean wb() {
        if (this.sI > 0.0f) {
            return true;
        }
        return false;
    }

    public boolean xD() {
        return this.FKK;
    }

    public float yN() {
        return this.wJ;
    }

    public zJ(Context context, Ry<ViewGroup> ry) {
        this.pjf = -2.0f;
        this.FtF = -2.0f;
        this.f10642ka = "solid";
        this.OgT = 0;
        this.FKK = true;
        this.akK = 0.0f;
        this.Cn = 0.0f;
        this.wJ = 0.0f;
        this.SaP = 1.0f;
        this.LM = 1.0f;
        this.Kuk = 1.0f;
        this.fS = 0.0f;
        this.Cps = 0.0f;
        this.CD = 0.0f;
        this.f10641il = 0.0f;
        this.Kk = 1.0f;
        this.Sp = true;
        this.poV = true;
        this.mKs = false;
        this.him = false;
        this.LqB = 12.0f;
        this.QlQ = context;
        this.QM = ry;
        this.YUj = new HashMap();
        this.vIB = new GradientDrawable();
        this.jC = LbE();
    }

    @Deprecated
    private void zJ() {
        com.bytedance.adsdk.ugeno.core.tU.zJ LbE;
        this.jC.setVisibility(this.OgT);
        float f10 = this.f10641il;
        if (f10 != 0.0f) {
            this.jC.setRotation(f10);
        }
        QlQ.Ry ry = this.jOT;
        if (ry != null && TextUtils.isEmpty(ry.tU())) {
            this.jC.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.tU.zJ.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    zJ zJVar = zJ.this;
                    if (zJVar.muP != null) {
                        boolean unused = zJVar.poV;
                    }
                }
            });
        } else if (tU(1) && !this.f10643kf) {
            this.jC.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.tU.zJ.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    zJ zJVar = zJ.this;
                    if (zJVar.GzA != null && zJVar.poV) {
                        zJ zJVar2 = zJ.this;
                        zJ zJVar3 = zJ.this;
                        zJVar2.GzA.Ry(zJVar2.YUj.get(1), zJVar3, zJVar3);
                    }
                }
            });
        }
        if (this.GzA != null && tU(4)) {
            if (tU(1)) {
                this.XJ = true;
                this.APM = new LbE(this.QlQ, this.YUj.get(4), this.YUj.get(1), this.XJ);
            } else {
                this.APM = new LbE(this.QlQ, this.YUj.get(4), this.XJ);
            }
        }
        if (this.GzA != null && tU(1) && this.f10643kf) {
            this.wz = new com.bytedance.adsdk.ugeno.core.tU.tU(this.QlQ, this.YUj.get(1));
        }
        nvZ();
        if (this.GzA != null && tU(3) && (LbE = com.bytedance.adsdk.ugeno.LbE.Ry().LbE()) != null) {
            this.IYK = LbE.Ry(this.QlQ);
            new Object() { // from class: com.bytedance.adsdk.ugeno.tU.zJ.3
            };
        }
        if (this.GzA != null && tU(9)) {
            com.bytedance.adsdk.ugeno.core.tU.QlQ qlQ = new com.bytedance.adsdk.ugeno.core.tU.QlQ(this.QlQ, this.YUj.get(9), this);
            this.TD = qlQ;
            qlQ.Ry(this.GzA);
        }
        if (tU(10)) {
            com.bytedance.adsdk.ugeno.core.tU.Ry ry2 = new com.bytedance.adsdk.ugeno.core.tU.Ry(this.QlQ, this.YUj.get(10), this);
            this.XqX = ry2;
            ry2.Ry(this.GzA);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zJ
    public void KN() {
        if (this.f10647nd == null || this.YHl) {
            return;
        }
        this.YHl = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void LbE(int i10) {
        this.vIB.setShape(0);
        this.vIB.setColor(i10);
        FBi();
        qH();
        this.jC.setBackground(this.vIB);
    }

    @Override // com.bytedance.adsdk.ugeno.zJ
    public void QlQ() {
        if (this.f10647nd == null || this.f10646mn) {
            return;
        }
        this.f10646mn = true;
    }

    private boolean jC(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, "hidden");
    }

    public void KN(int i10) {
        if (bi()) {
            T t10 = this.jC;
            if (t10 instanceof tU) {
                ((tU) t10).tU(i10);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) t10.getParent();
            if (viewGroup instanceof tU) {
                ((tU) viewGroup).tU(this.jC, i10);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.jC.getLayoutParams();
        layoutParams.height = i10;
        this.jC.setLayoutParams(layoutParams);
    }

    public void QlQ(int i10) {
        if (bi()) {
            T t10 = this.jC;
            if (t10 instanceof tU) {
                ((tU) t10).Ry(i10);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) t10.getParent();
            if (viewGroup instanceof tU) {
                ((tU) viewGroup).Ry(this.jC, i10);
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.jC.getLayoutParams();
        layoutParams.width = i10;
        this.jC.setLayoutParams(layoutParams);
    }

    public zJ<T> LbE(String str) {
        return tU(str);
    }

    private ImageView.ScaleType ISU(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 0;
                    break;
                }
                break;
            case 101393:
                if (str.equals("fit")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.YrO = ImageView.ScaleType.CENTER;
                break;
            case 1:
                this.YrO = ImageView.ScaleType.FIT_CENTER;
                break;
            case 2:
                this.YrO = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.YrO = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.YrO;
    }

    private void Ry() {
        if (this.Ry) {
            this.jC.setTranslationX(this.Cn);
        }
        if (this.tU) {
            this.jC.setTranslationY(this.wJ);
        }
        if (this.zJ) {
            this.jC.setScaleX(this.LM);
        }
        if (this.LbE) {
            this.jC.setScaleY(this.Kuk);
        }
        if (this.f10640ib) {
            this.jC.setRotation(this.fS);
        }
        if (this.PH) {
            this.jC.setRotationX(this.Cps);
        }
        if (this.RBl) {
            this.jC.setRotationY(this.CD);
        }
        if (this.OT) {
            this.jC.setAlpha(this.Kk);
        }
        float f10 = this.f10641il;
        if (f10 != 0.0f) {
            this.jC.setRotation(f10);
        }
    }

    public boolean tU(int i10) {
        Map<Integer, BOt> map = this.YUj;
        return map != null && map.containsKey(Integer.valueOf(i10));
    }

    public void tU(JSONObject jSONObject) {
        this.KN = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void MC() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void cm() {
    }

    protected zJ<T> tU(String str) {
        if (TextUtils.isEmpty(this.f10644kj) || !TextUtils.equals(this.f10644kj, str)) {
            return null;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void tU(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && this.YUj != null) {
            try {
                int Ry = jOT.Ry(str).Ry();
                BOt bOt = new BOt();
                bOt.Ry(Ry);
                bOt.Ry(this);
                JSONObject jSONObject = new JSONObject(str2);
                if (Ry == 3) {
                    try {
                        this.LqB = Float.parseFloat(com.bytedance.adsdk.ugeno.zJ.tU.Ry(jSONObject.optString("shakeAmplitude"), this.ISU));
                    } catch (NumberFormatException unused) {
                        this.LqB = 12.0f;
                    }
                }
                AC ac2 = this.GzA;
                if (!(ac2 instanceof com.bytedance.adsdk.ugeno.core.Ry.Ry)) {
                    Ry(Ry, jSONObject, bOt);
                } else if (!((com.bytedance.adsdk.ugeno.core.Ry.Ry) ac2).Ry()) {
                    Ry(Ry, jSONObject, bOt);
                } else {
                    bOt.Ry(jSONObject);
                    this.YUj.put(Integer.valueOf(Ry), bOt);
                }
            } catch (JSONException unused2) {
            }
        }
    }

    public void zJ(int i10) {
        ViewGroup viewGroup = (ViewGroup) this.jC.getParent();
        if (viewGroup instanceof tU) {
            ((tU) viewGroup).zJ(this.jC, i10);
        } else {
            this.jC.setVisibility(i10);
        }
    }

    public zJ<T> zJ(String str) {
        return Ry(str);
    }

    public void Ry(kj kjVar) {
        this.f10647nd = kjVar;
    }

    public void Ry(yN yNVar) {
        this.Qd = yNVar;
    }

    public void Ry(AC ac2) {
        this.GzA = ac2;
    }

    @Override // com.bytedance.adsdk.ugeno.zJ
    public void tU(int i10, int i11, int i12, int i13) {
        ISU isu = this.Dct;
        if (isu != null) {
            isu.Ry(i10, i11);
        }
        com.bytedance.adsdk.ugeno.Ry.Ry ry = this.XXD;
        if (ry != null) {
            ry.Ry(i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(Ry.C0172Ry c0172Ry) {
        if (c0172Ry == null) {
            return;
        }
        this.vIB.setShape(0);
        this.vIB.setOrientation(c0172Ry.Ry);
        if (Build.VERSION.SDK_INT >= 29) {
            this.vIB.setColors(c0172Ry.tU, c0172Ry.zJ);
        } else {
            this.vIB.setColors(c0172Ry.tU);
        }
        FBi();
        qH();
        this.jC.setBackground(this.vIB);
    }

    public zJ tU(zJ zJVar) {
        return (zJVar.iy() == null && (zJVar instanceof Ry)) ? zJVar : tU(zJVar.iy());
    }

    protected void Ry(Drawable drawable) {
        this.jC.setBackground(drawable);
    }

    public void Ry(ViewGroup.LayoutParams layoutParams) {
        T t10 = this.jC;
        if (t10 != null) {
            t10.setLayoutParams(layoutParams);
        }
        this.jM = layoutParams;
    }

    public void Ry(QlQ.Ry ry) {
        this.jOT = ry;
    }

    protected zJ<T> Ry(String str) {
        if (TextUtils.isEmpty(this.fzd) || !TextUtils.equals(this.fzd, str)) {
            return null;
        }
        return this;
    }

    public void Ry(boolean z10) {
        this.yN = z10;
    }

    public void Ry(Ry ry) {
        this.QM = ry;
    }

    public void Ry(jC jCVar) {
        this.AC = jCVar;
    }

    public void Ry(KN kn2) {
        this.muP = kn2;
    }

    public void Ry(String str, String str2) {
        Ry<ViewGroup> ry;
        Ry<ViewGroup> ry2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals("clickable")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1901681170:
                if (str.equals("onRenderSuccess")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1375815020:
                if (str.equals("minWidth")) {
                    c10 = 5;
                    break;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    c10 = 6;
                    break;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    c10 = 7;
                    break;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    c10 = '\b';
                    break;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    c10 = '\t';
                    break;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    c10 = '\n';
                    break;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    c10 = 11;
                    break;
                }
                break;
            case -1291329255:
                if (str.equals("events")) {
                    c10 = '\f';
                    break;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    c10 = '\r';
                    break;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    c10 = 14;
                    break;
                }
                break;
            case -1221029593:
                if (str.equals("height")) {
                    c10 = 15;
                    break;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    c10 = 16;
                    break;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    c10 = 17;
                    break;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    c10 = 18;
                    break;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    c10 = 19;
                    break;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    c10 = 20;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c10 = 21;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c10 = 22;
                    break;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    c10 = 23;
                    break;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    c10 = 24;
                    break;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    c10 = 25;
                    break;
                }
                break;
            case -133587431:
                if (str.equals("minHeight")) {
                    c10 = 26;
                    break;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    c10 = 27;
                    break;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    c10 = 28;
                    break;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    c10 = 29;
                    break;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    c10 = 30;
                    break;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    c10 = 31;
                    break;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    c10 = ' ';
                    break;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    c10 = '!';
                    break;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    c10 = '\"';
                    break;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    c10 = '#';
                    break;
                }
                break;
            case 113126854:
                if (str.equals("width")) {
                    c10 = '$';
                    break;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    c10 = '%';
                    break;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    c10 = '&';
                    break;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    c10 = '\'';
                    break;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    c10 = '(';
                    break;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    c10 = ')';
                    break;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    c10 = '*';
                    break;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    c10 = '+';
                    break;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    c10 = ',';
                    break;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    c10 = '-';
                    break;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    c10 = '.';
                    break;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    c10 = '/';
                    break;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    c10 = '0';
                    break;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    c10 = '1';
                    break;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    c10 = '2';
                    break;
                }
                break;
            case 1118509956:
                if (str.equals("animation")) {
                    c10 = '3';
                    break;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    c10 = '4';
                    break;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    c10 = '5';
                    break;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    c10 = '6';
                    break;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    c10 = '7';
                    break;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    c10 = '8';
                    break;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    c10 = '9';
                    break;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    c10 = ':';
                    break;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    c10 = ';';
                    break;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    c10 = '<';
                    break;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    c10 = cc.T;
                    break;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    c10 = '>';
                    break;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    c10 = '?';
                    break;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c10 = '@';
                    break;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    c10 = 'A';
                    break;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    c10 = 'B';
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.poV = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, true);
                return;
            case 1:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 18:
            case '!':
            case '&':
            case '/':
            case '2':
            case '5':
            case '=':
            case '?':
                tU(str, str2);
                return;
            case 2:
                this.Ry = true;
                this.Cn = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f));
                return;
            case 3:
                this.tU = true;
                this.wJ = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f));
                return;
            case 4:
                this.gM = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.uV = true;
                return;
            case 5:
                this.pIU = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 11:
            case '6':
                if (com.bytedance.adsdk.ugeno.ISU.Ry.zJ(str2)) {
                    this.bB = true;
                    this.np = com.bytedance.adsdk.ugeno.ISU.Ry.tU(str2);
                    return;
                }
                this.f10651wb = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2, 0);
                this.bB = false;
                return;
            case '\f':
                this.Ya = com.bytedance.adsdk.ugeno.LbE.QlQ.Ry(this, str2);
                return;
            case '\r':
                this.OT = true;
                this.Kk = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 1.0f);
                return;
            case 14:
                this.FQj = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.f10650rn = true;
                return;
            case 15:
                if (TextUtils.equals(str2, "match_parent")) {
                    if (bi() && (ry = this.QM) != null && ry.MSB() == -2) {
                        this.FtF = -2.0f;
                    } else {
                        this.FtF = -1.0f;
                    }
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.FtF = -2.0f;
                } else {
                    this.FtF = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                }
                this.him = true;
                return;
            case 16:
                this.ACI = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                return;
            case 17:
                this.eJ = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.VgX = true;
                return;
            case 19:
            case '7':
                this.cD = str2;
                return;
            case 20:
                this.f10640ib = true;
                this.fS = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 21:
                this.zJ = true;
                this.LM = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 22:
                this.LbE = true;
                this.Kuk = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 23:
                this.iy = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.xD = true;
                return;
            case 24:
                this.DL = str2;
                return;
            case 25:
                this.f10645kp = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.f10638bi = true;
                return;
            case 26:
                this.qv = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 27:
                this.fzd = str2;
                return;
            case 28:
                this.mPR = com.bytedance.adsdk.ugeno.ISU.tU.Ry(str2, (JSONObject) null);
                return;
            case 29:
                this.f10644kj = str2;
                return;
            case 30:
                float Ry = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                this.Jl = Ry;
                if (Ry > 0.0f) {
                    this.Fyd = true;
                    return;
                }
                return;
            case 31:
                this.f10648qi = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.MC = true;
                return;
            case ' ':
                this.xcC = str2;
                return;
            case '\"':
                this.sI = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case '#':
                this.zJ = true;
                this.LbE = true;
                float[] zJ = com.bytedance.adsdk.ugeno.Ry.zJ.zJ(str2);
                this.LM = zJ[0];
                this.Kuk = zJ[1];
                return;
            case '$':
                if (TextUtils.equals(str2, "match_parent")) {
                    if (bi() && (ry2 = this.QM) != null && ry2.qi() == -2) {
                        this.pjf = -2.0f;
                    } else {
                        this.pjf = -1.0f;
                    }
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.pjf = -2.0f;
                } else {
                    this.pjf = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                }
                this.mKs = true;
                return;
            case '%':
                this.MSB = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.f10639cm = true;
                return;
            case '\'':
                this.FBi = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.fEc = true;
                return;
            case '(':
                this.Sp = jC(str2);
                return;
            case ')':
                this.qH = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.FGr = true;
                return;
            case '*':
                this.pNK = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.WI = true;
                return;
            case '+':
                this.kV = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.NpP = true;
                return;
            case ',':
                this.ZRY = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                return;
            case '-':
                this.f10642ka = str2;
                return;
            case '.':
                this.Un = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                return;
            case '0':
                this.f10649ri = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.utO = true;
                return;
            case '1':
                this.Ry = true;
                this.tU = true;
                float[] zJ2 = com.bytedance.adsdk.ugeno.Ry.zJ.zJ(str2);
                this.Cn = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, zJ2[0]);
                this.wJ = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, zJ2[1]);
                return;
            case '3':
                try {
                    this.XXD = new com.bytedance.adsdk.ugeno.Ry.Ry(this.QlQ, this, com.bytedance.adsdk.ugeno.Ry.zJ.Ry(new JSONObject(str2)));
                    return;
                } catch (JSONException unused) {
                    return;
                }
            case '4':
                this.AH = com.bytedance.adsdk.ugeno.core.Ry.Ry(str2, this);
                return;
            case '8':
                this.HVo = true;
                this.YrO = ISU(str2);
                return;
            case '9':
                this.nvZ = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                return;
            case ':':
                this.PH = true;
                this.Cps = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case ';':
                this.RBl = true;
                this.CD = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case '<':
                this.f10641il = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case '>':
                this.JjF = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, false);
                return;
            case '@':
                if (TextUtils.equals("visible", str2)) {
                    this.OgT = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.OgT = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals("hidden", str2)) {
                    this.OgT = 8;
                }
                this.jC.setVisibility(this.OgT);
                return;
            case 'A':
                this.vv = com.bytedance.adsdk.ugeno.ISU.jC.Ry(this.QlQ, str2);
                this.Gn = true;
                return;
            case 'B':
                this.FKK = !TextUtils.equals(str2, "unavailable");
                return;
            default:
                return;
        }
    }

    @Deprecated
    protected void Ry(int i10, JSONObject jSONObject, BOt bOt) {
        JSONObject optJSONObject = jSONObject.optJSONObject("success");
        if (optJSONObject != null) {
            BOt bOt2 = new BOt();
            bOt2.Ry(optJSONObject);
            bOt2.Ry(this);
            bOt.Ry(bOt2);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject(b9.f.f23576e);
        if (optJSONObject2 != null) {
            BOt bOt3 = new BOt();
            bOt3.Ry(optJSONObject2);
            bOt3.Ry(this);
            bOt.tU(bOt3);
        }
        bOt.Ry(jSONObject);
        this.YUj.put(Integer.valueOf(i10), bOt);
    }

    @Override // com.bytedance.adsdk.ugeno.zJ
    public int[] Ry(int i10, int i11) {
        if (this.sI > 0.0f) {
            if (this.mKs) {
                int size = View.MeasureSpec.getSize(i10);
                float f10 = this.sI;
                if (f10 != 0.0f) {
                    i11 = View.MeasureSpec.makeMeasureSpec((int) (size / f10), 1073741824);
                }
            } else if (this.him) {
                int size2 = View.MeasureSpec.getSize(i11);
                float f11 = this.sI;
                if (f11 != 0.0f) {
                    i10 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f11), 1073741824);
                }
            }
        }
        if (this.f10647nd != null && !this.tI) {
            this.tI = true;
        }
        return new int[]{i10, i11};
    }

    @Override // com.bytedance.adsdk.ugeno.zJ
    public void Ry(int i10, int i11, int i12, int i13) {
        if (this.f10647nd == null || this.ANN) {
            return;
        }
        this.ANN = true;
    }

    @Override // com.bytedance.adsdk.ugeno.zJ
    public void Ry(Canvas canvas, IAnimation iAnimation) {
        ISU isu = this.Dct;
        if (isu != null) {
            isu.Ry(canvas, iAnimation);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zJ
    public void Ry(Canvas canvas) {
        com.bytedance.adsdk.ugeno.Ry.Ry ry = this.XXD;
        if (ry != null) {
            ry.Ry(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.AC.tU
    public void Ry(BOt bOt) {
        Ry<ViewGroup> ry;
        zJ<T> zJ;
        if (bOt == null || bOt.zJ() == null || !TextUtils.equals(bOt.zJ().optString("type"), "onDismiss")) {
            return;
        }
        String optString = bOt.zJ().optString("nodeId");
        zJ(8);
        this.BOt = (Ry) tU(this);
        if (TextUtils.isEmpty(optString) || (ry = this.BOt) == null || (zJ = ry.zJ(optString)) == null) {
            return;
        }
        zJ.zJ(8);
    }

    public void Ry(com.bytedance.adsdk.ugeno.LbE.Ry.Ry ry) {
        this.nDo = ry;
    }
}
