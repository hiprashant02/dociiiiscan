package com.bytedance.sdk.openadsdk.core.yN.LbE;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.core.AC.KN;
import com.bytedance.sdk.openadsdk.core.QM;
import com.bytedance.sdk.openadsdk.core.model.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.yN.LbE.zJ;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.yN.fzd;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.Objects;
import v3.a;
import x3.e;
import y3.b;
import y3.c;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.openadsdk.core.yN.Ry.Ry {
    private boolean MC;
    final zJ.tU MSB;
    private long NpP;
    private InterfaceC0251Ry cD;

    /* renamed from: cm  reason: collision with root package name */
    private final int f10936cm;
    protected long kV;

    /* renamed from: qi  reason: collision with root package name */
    protected boolean f10937qi;
    private long uV;

    /* renamed from: wb  reason: collision with root package name */
    private final Runnable f10938wb;
    private final ISU xD;

    /* renamed from: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements zJ.tU {
        private boolean tU = true;

        AnonymousClass1() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void LbE(a aVar) {
            com.bytedance.sdk.openadsdk.core.AC.Ry Sp = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC.Sp();
            if (Sp != null && Sp.Ry() != null) {
                Sp.Ry().tU(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).QM);
            }
            QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC, 3);
            if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi != null) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi.Ry(0);
            }
            if (Ry.this.cD != null) {
                Ry.this.cD.Ry(2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void QlQ(a aVar) {
            QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC, 0);
            if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi != null) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi.Ry(1);
            }
            if (Ry.this.cD != null) {
                Ry.this.cD.Ry(1);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void Ry(a aVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi != null) {
                        try {
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi.Ry(9);
                        } catch (Exception unused2) {
                        }
                    }
                    Ry.this.wb();
                }
            });
            com.bytedance.sdk.openadsdk.core.AC.Ry Sp = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC.Sp();
            if (Sp != null && Sp.Ry() != null) {
                long QlQ = Ry.this.QlQ();
                Sp.Ry().LbE(QlQ);
                Sp.Ry().QlQ(QlQ);
            }
            QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC, 5);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC, 5);
            if (Ry.this.cD != null) {
                Ry.this.cD.Ry(3);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void tU(a aVar, int i10) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void zJ(a aVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void tU(a aVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.removeCallbacks(Ry.this.f10938wb);
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU != null) {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.tU();
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void Ry(a aVar, long j10) {
            String unused = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).qv = false;
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.removeCallbacks(Ry.this.f10938wb);
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU != null) {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.tU();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10943ri.get()) {
                Ry ry = Ry.this;
                ry.kV = j10;
                ry.Ry(ry.xD);
                Ry.this.kV();
            }
            if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi != null) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi.zJ();
            }
            QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC, 0);
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void Ry(a aVar, c4.a aVar2) {
            String str = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
            AC.Ry(str, "onError: " + aVar2.a() + SchemaConstants.SEPARATOR_COMMA + aVar2.c() + SchemaConstants.SEPARATOR_COMMA + aVar2.d());
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.removeCallbacks(Ry.this.f10938wb);
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU != null) {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.tU();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).VgX != null) {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).VgX.tU(Ry.this.NpP, e4.a.a(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).QM, ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).iy));
                    }
                }
            });
            Ry.this.Ry(aVar2);
            QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC, 6);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.tU(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC);
            if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi != null) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi.Ry(14);
            }
            if (Ry.this.cD != null) {
                Ry.this.cD.Ry(4);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void Ry(a aVar, boolean z10) {
            String unused = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.removeCallbacks(Ry.this.f10938wb);
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU != null) {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.tU();
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void Ry(a aVar, int i10, int i11) {
            String unused = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
            com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).KN == null) {
                        return;
                    }
                    try {
                        final float LbE = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).KN.LbE();
                        final float QlQ = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).KN.QlQ();
                        if (LbE != 0.0f && QlQ != 0.0f) {
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (!Ry.this.cD()) {
                                        Ry.this.Ry(LbE, QlQ);
                                    } else if (!FtF.tU(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC) && ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).pIU.QlQ != 4) {
                                        if (FtF.zJ(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC)) {
                                            Ry.this.Ry(true, LbE, QlQ);
                                        } else if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC.gM() == 3) {
                                            Ry.this.Ry(true, LbE, QlQ);
                                        } else if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC.gM() != 0) {
                                            Ry.this.tU(LbE, QlQ);
                                        } else {
                                            Ry.this.zJ(LbE, QlQ);
                                        }
                                    } else {
                                        Ry.this.Ry(true, LbE, QlQ);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th2) {
                        AC.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry, th2.getMessage());
                    }
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void Ry(a aVar, int i10, int i11, int i12) {
            String unused = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).qv = true;
            Ry.this.cm();
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU != null) {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.FtF();
                    }
                }
            });
            QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC, 3);
            if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi != null) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi.Ry(4);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void Ry(a aVar, int i10) {
            String unused = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry;
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).qv = false;
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.removeCallbacks(Ry.this.f10938wb);
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU != null) {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.tU();
                    }
                }
            });
            QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC, 0);
            if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi != null) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi.Ry(5);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU, v3.a.InterfaceC0725a
        public void Ry(a aVar, long j10, long j11) {
            if (Math.abs(j10 - ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).QM) < 50) {
                return;
            }
            Ry ry = Ry.this;
            ry.Ry(ry.xD);
            Ry.this.Ry(j10, j11);
            Ry.this.tU(j10, j11);
            com.bytedance.sdk.openadsdk.core.AC.Ry Sp = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).jC.Sp();
            if (Sp != null && Sp.Ry() != null) {
                Sp.Ry().Ry(j10, j11, ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10939bi);
            }
            if (!this.tU || j11 - j10 >= 500) {
                return;
            }
            this.tU = false;
            Ry(aVar);
        }

        @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.zJ.tU
        public void Ry(int i10, int i11) {
            Ry ry = Ry.this;
            ry.tU(ry.xD);
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).pIU.LbE = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).KN.ri();
            Ry.this.iy();
            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).f10943ri.set(false);
            Ry ry2 = Ry.this;
            ry2.Ry(ry2.xD);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0251Ry {
        void Ry(int i10);
    }

    public Ry(Context context, ViewGroup viewGroup, vv vvVar, ISU isu) {
        super(context, vvVar, viewGroup);
        this.uV = 0L;
        this.NpP = 0L;
        this.MC = false;
        this.kV = 0L;
        this.f10937qi = false;
        this.MSB = new AnonymousClass1();
        this.f10938wb = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).VgX != null) {
                    Ry.this.ACI();
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).VgX.Ry();
                }
            }
        };
        this.xD = isu;
        this.f10936cm = vvVar.UMT();
        if (vvVar.OT() && vvVar.Sp() != null && this.Gn != null) {
            if (this.f10939bi == null) {
                this.f10939bi = KN.Ry();
            }
            this.f10939bi.Ry(this.Gn, vvVar.Sp().fzd());
        }
        com.bytedance.sdk.openadsdk.core.yN.tU.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.yN.tU.QlQ(context.getApplicationContext(), new fzd(context), true, 17, this.jC, this);
        this.ISU = qlQ;
        qlQ.Ry(this);
    }

    protected void ACI() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry
    public boolean qv() {
        return true;
    }

    private void MC() {
        this.KN.zJ(gM());
        this.KN.Ry(this.pIU);
        this.uV = System.currentTimeMillis();
        this.ISU.zJ(8);
        this.ISU.zJ(0);
        Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).KN == null) {
                    return;
                }
                Ry.this.uV = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.LbE(0);
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).KN.Ry(true, ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).QM, ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).pjf);
            }
        });
    }

    private boolean YrO() {
        return xD() == null || this.KN == null || (!com.bytedance.sdk.openadsdk.core.jOT.zJ.Ry(this.jC.VgX()) ? this.jC.cm() != null : this.jC.cD() != null) || this.jC.kV() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cD() {
        return this.jC.Kk() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cm() {
        int wb2;
        int i10 = this.pIU.QlQ;
        if (i10 != 2 && i10 != 1) {
            wb2 = i10 == 4 ? com.bytedance.sdk.openadsdk.core.FtF.LbE().QM(String.valueOf(this.f10936cm)) : 5000;
        } else {
            wb2 = com.bytedance.sdk.openadsdk.core.FtF.LbE().wb() * 1000;
        }
        this.zJ.removeCallbacks(this.f10938wb);
        this.zJ.postDelayed(this.f10938wb, wb2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wb() {
        if (this.ISU == null) {
            return;
        }
        this.zJ.removeCallbacks(this.f10938wb);
        this.ISU.tU();
        this.NpP = System.currentTimeMillis() - this.uV;
        if (!this.MC) {
            this.MC = true;
            long j10 = this.iy;
            tU(j10, j10);
            long j11 = this.iy;
            this.QM = j11;
            this.BOt = j11;
            tU(this.xD);
        }
        c.b bVar = this.VgX;
        if (bVar != null) {
            bVar.Ry(this.NpP, e4.a.a(this.QM, this.iy));
        }
        this.fzd = true;
    }

    public void MSB() {
        if (this.MC || !this.f10943ri.get()) {
            return;
        }
        VgX();
        com.bytedance.sdk.openadsdk.core.AC.Ry Sp = this.jC.Sp();
        if (Sp == null || Sp.Ry() == null) {
            return;
        }
        Sp.Ry().zJ(QlQ());
    }

    public void NpP() {
        KN kn2 = this.f10939bi;
        if (kn2 != null) {
            kn2.Ry(13);
        }
    }

    public void qi() {
        this.MSB.Ry((a) null, 0, 0);
    }

    public void uV() {
        KN kn2 = this.f10939bi;
        if (kn2 != null) {
            kn2.Ry(2);
        }
    }

    public e xD() {
        com.bytedance.sdk.openadsdk.core.yN.tU.QlQ qlQ = this.ISU;
        if (qlQ != null) {
            return qlQ.yN();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void LbE() {
        zJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void zJ() {
        zJ zJVar = this.KN;
        if (zJVar == null) {
            return;
        }
        zJVar.AC();
        this.KN = null;
        com.bytedance.sdk.openadsdk.core.yN.tU.QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.QM();
        }
        this.zJ.removeCallbacks(this.f10938wb);
        this.zJ.removeCallbacksAndMessages(null);
        KN kn2 = this.f10939bi;
        if (kn2 != null) {
            kn2.LbE();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void tU() {
        com.bytedance.sdk.openadsdk.core.yN.tU.QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.Ry();
            this.ISU.kj();
            this.ISU.ACI();
        }
        zJ zJVar = this.KN;
        if (zJVar != null) {
            if (zJVar.ISU()) {
                if (this.yN) {
                    if (QM.kp()) {
                        this.KN.tU(3);
                        zJ zJVar2 = this.KN;
                        zJVar2.Ry(false, zJVar2.FtF(), this.pjf);
                    } else {
                        eJ();
                    }
                } else {
                    tU(this.gM);
                }
            } else {
                this.KN.Ry(false, this.QM, this.pjf);
            }
        }
        if (this.MC || !this.f10943ri.get()) {
            return;
        }
        VgX();
        com.bytedance.sdk.openadsdk.core.AC.Ry Sp = this.jC.Sp();
        if (Sp == null || Sp.Ry() == null) {
            return;
        }
        Sp.Ry().zJ(QlQ());
    }

    protected void Ry(boolean z10, float f10, float f11) {
        try {
            Objects.toString(this.jC.MSB());
            if (!YrO() || z10) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f10, (int) f11);
                layoutParams.addRule(13);
                if (xD() != null) {
                    if (xD() instanceof TextureView) {
                        ((TextureView) xD()).setLayoutParams(layoutParams);
                    } else if (xD() instanceof SurfaceView) {
                        ((SurfaceView) xD()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.Gn.getLayoutParams();
                    if (this.Gn.getHeight() > 0) {
                        float min = Math.min(this.Gn.getWidth() / f10, this.Gn.getHeight() / f11);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f10 * min);
                            layoutParams.height = (int) (f11 * min);
                            if (xD() instanceof TextureView) {
                                ((TextureView) xD()).setLayoutParams(layoutParams);
                            } else if (xD() instanceof SurfaceView) {
                                ((SurfaceView) xD()).setLayoutParams(layoutParams);
                            }
                            if (this.pIU.QlQ == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.Gn.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            AC.Ry(this.Ry, "changeSize error", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ(float f10, float f11) {
        try {
            if (xD() != null && this.KN != null) {
                boolean z10 = this.jC.il() == 1;
                int[] tU = uV.tU(com.bytedance.sdk.openadsdk.core.FtF.Ry());
                Ry(tU[0], tU[1], f10, f11, z10);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(float f10, float f11) {
        try {
            Objects.toString(this.jC.MSB());
            if (YrO()) {
                return;
            }
            int[] tU = uV.tU(com.bytedance.sdk.openadsdk.core.FtF.Ry());
            boolean z10 = false;
            boolean z11 = this.jC.il() == 1;
            float f12 = tU[0];
            float f13 = tU[1];
            if (z11) {
                if (f10 > f11) {
                    Ry(f12, f13, f10, f11, true);
                    return;
                }
            } else if (f10 < f11) {
                Ry(f12, f13, f10, f11, false);
                return;
            }
            float f14 = f10 / f11;
            float f15 = f12 / f13;
            if (z11) {
                if (f15 < 0.5625f && f14 == 0.5625f) {
                    f10 = (9.0f * f13) / 16.0f;
                    z10 = true;
                    f11 = f13;
                }
            } else if (f15 > 1.7777778f && f14 == 1.7777778f) {
                f11 = (9.0f * f12) / 16.0f;
                z10 = true;
                f10 = f12;
            }
            if (z10) {
                f12 = f10;
                f13 = f11;
            }
            int i10 = (int) f12;
            int i11 = (int) f13;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i11);
            layoutParams.addRule(13);
            if (xD() != null) {
                if (xD() instanceof TextureView) {
                    ((TextureView) xD()).setLayoutParams(layoutParams);
                } else if (xD() instanceof SurfaceView) {
                    ((SurfaceView) xD()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.Gn.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i11;
                    layoutParams2.width = i10;
                    this.Gn.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th2) {
            AC.Ry(this.Ry, "changeSize error", th2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public boolean Ry(c4.c cVar) {
        int vv;
        View view;
        if (this.KN != null) {
            AC.Ry(this.Ry, "playVideoUrl: already invoked");
            return false;
        }
        cVar.yN();
        if (TextUtils.isEmpty(cVar.yN())) {
            AC.Ry(this.Ry, "No video info");
            return false;
        }
        tU(cVar);
        cVar.zJ(1);
        this.f10937qi = !cVar.yN().startsWith("http");
        if (this.f10939bi != null) {
            if (this.pIU.QlQ == 1) {
                vv = com.bytedance.sdk.openadsdk.core.FtF.LbE().BOt(String.valueOf(this.f10936cm));
            } else {
                vv = com.bytedance.sdk.openadsdk.core.FtF.LbE().vv(String.valueOf(this.f10936cm));
            }
            ViewGroup viewGroup = this.Gn;
            if (viewGroup != null && (view = (View) viewGroup.getParent()) != null) {
                try {
                    View findViewById = view.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.AC);
                    View findViewById2 = view.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.Vm);
                    KN kn2 = this.f10939bi;
                    FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                    kn2.Ry(findViewById2, friendlyObstructionPurpose);
                    this.f10939bi.Ry(findViewById, friendlyObstructionPurpose);
                } catch (Throwable unused) {
                }
            }
            this.f10939bi.Ry(vv > 0, vv / 1000.0f);
        }
        iy();
        if (cVar.ISU() > 0) {
            long ISU = cVar.ISU();
            this.QM = ISU;
            this.BOt = Math.max(this.BOt, ISU);
        }
        com.bytedance.sdk.openadsdk.core.yN.tU.QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.Ry();
            this.ISU.ISU();
            this.ISU.zJ(cVar.QlQ(), cVar.KN());
            this.ISU.zJ(this.Gn);
        }
        zJ zJVar = new zJ();
        this.KN = zJVar;
        zJVar.Ry(this.MSB);
        vv();
        this.NpP = 0L;
        MC();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(final long j10, final long j11) {
        this.jC.zJ(j10);
        this.QM = j10;
        this.iy = j11;
        final int a10 = e4.a.a(j10, j11);
        this.zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.LbE.Ry.4
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.Ry(j10, j11);
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).ISU.Ry(a10);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).VgX != null) {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).VgX.Ry(j10, j11);
                    }
                } catch (Throwable th2) {
                    AC.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) Ry.this).Ry, "onProgressUpdate error: ", th2);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void Ry(boolean z10, int i10) {
        zJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(float f10, float f11) {
        ViewGroup viewGroup;
        try {
            if (xD() != null && this.KN != null && (viewGroup = this.Gn) != null) {
                float width = viewGroup.getWidth();
                float height = this.Gn.getHeight();
                if (f10 / (width * 1.0f) <= f11 / (1.0f * height)) {
                    width = f10 * (height / f11);
                } else {
                    height = f11 * (width / f10);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (xD() instanceof TextureView) {
                    ((TextureView) xD()).setLayoutParams(layoutParams);
                } else if (xD() instanceof SurfaceView) {
                    ((SurfaceView) xD()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th2) {
            AC.Ry(this.Ry, "changeVideoSizeSupportInteraction error", th2);
        }
    }

    private void Ry(float f10, float f11, float f12, float f13, boolean z10) {
        RelativeLayout.LayoutParams layoutParams;
        if (f12 <= 0.0f || f13 <= 0.0f) {
            try {
                f12 = this.jC.Jl().L();
                f13 = this.jC.Jl().G();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f13 > 0.0f && f12 > 0.0f) {
            if (z10) {
                if (f12 < f13) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f10, (int) ((f13 * f10) / f12));
            } else if (f12 > f13) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f12 * f11) / f13), (int) f11);
            }
            layoutParams.addRule(13);
            if (xD() != null) {
                if (xD() instanceof TextureView) {
                    ((TextureView) xD()).setLayoutParams(layoutParams);
                } else if (xD() instanceof SurfaceView) {
                    ((SurfaceView) xD()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.Gn.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.LbE.tU.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()) || this.Gn.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.Gn.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public void Ry(b bVar, View view) {
        zJ zJVar = this.KN;
        if (zJVar == null) {
            return;
        }
        if (zJVar.KN()) {
            Ry();
            this.ISU.tU(true, false);
            this.ISU.KN();
        } else if (!this.KN.ISU()) {
            com.bytedance.sdk.openadsdk.core.yN.tU.QlQ qlQ = this.ISU;
            if (qlQ != null) {
                qlQ.zJ(this.Gn);
            }
            LbE(this.QM);
            com.bytedance.sdk.openadsdk.core.yN.tU.QlQ qlQ2 = this.ISU;
            if (qlQ2 != null) {
                qlQ2.tU(false, false);
            }
        } else {
            tU();
            com.bytedance.sdk.openadsdk.core.yN.tU.QlQ qlQ3 = this.ISU;
            if (qlQ3 != null) {
                qlQ3.tU(false, false);
            }
        }
    }

    public void Ry(InterfaceC0251Ry interfaceC0251Ry) {
        this.cD = interfaceC0251Ry;
    }
}
