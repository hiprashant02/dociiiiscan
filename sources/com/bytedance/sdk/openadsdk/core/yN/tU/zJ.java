package com.bytedance.sdk.openadsdk.core.yN.tU;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.component.utils.kp;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.jC.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.yN.tU.KN;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.yN.fzd;
import com.bytedance.sdk.openadsdk.yN.yN;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import v3.a;
import x3.e;
import y3.b;
import y3.c;
/* loaded from: classes.dex */
public class zJ extends com.bytedance.sdk.openadsdk.core.yN.Ry.Ry {
    private int FBi;
    private final Runnable FQj;
    private tU Fyd;
    private final a.InterfaceC0725a HVo;
    private ISU Jl;
    private boolean MC;
    private final boolean MSB;
    private final boolean NpP;
    private int YrO;
    private int cD;

    /* renamed from: cm  reason: collision with root package name */
    private WeakReference<c.a> f10961cm;
    private long kV;
    private int nvZ;
    private boolean pNK;
    private final kp.Ry qH;

    /* renamed from: qi  reason: collision with root package name */
    private long f10962qi;
    private final boolean uV;

    /* renamed from: wb  reason: collision with root package name */
    private WeakReference<Ry> f10963wb;
    private final String xD;

    /* loaded from: classes.dex */
    public interface Ry {
        void KN();

        void Ry(int i10);
    }

    public zJ(Context context, ViewGroup viewGroup, vv vvVar, String str, boolean z10, boolean z11, boolean z12, ISU isu) {
        super(context, vvVar, viewGroup);
        this.kV = 0L;
        this.f10962qi = 0L;
        this.MC = true;
        this.cD = 0;
        this.YrO = 0;
        this.HVo = new a.InterfaceC0725a() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1
            @Override // v3.a.InterfaceC0725a
            public void LbE(a aVar) {
                com.bytedance.sdk.openadsdk.core.AC.Ry Sp = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC.Sp();
                if (Sp != null && Sp.Ry() != null) {
                    Sp.Ry().tU(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).QM);
                }
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, 3);
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi != null) {
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi.Ry(0);
                }
            }

            @Override // v3.a.InterfaceC0725a
            public void QlQ(a aVar) {
                com.bytedance.sdk.openadsdk.core.AC.Ry Sp = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC.Sp();
                if (Sp != null && Sp.Ry() != null) {
                    Sp.Ry().zJ(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).QM);
                }
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi != null) {
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi.Ry(1);
                }
            }

            @Override // v3.a.InterfaceC0725a
            public void Ry(a aVar) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, 5);
                            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, 5);
                            if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi != null) {
                                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi.Ry(9);
                            }
                        } catch (Exception unused) {
                        }
                        zJ.this.xD();
                    }
                });
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC.Sp() == null || ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC.Sp().Ry() == null) {
                    return;
                }
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC.Sp().Ry().LbE(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).QM);
            }

            @Override // v3.a.InterfaceC0725a
            public void tU(a aVar, int i10) {
            }

            @Override // v3.a.InterfaceC0725a
            public void tU(a aVar) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.removeCallbacks(zJ.this.FQj);
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (zJ.this.f10961cm != null && zJ.this.f10961cm.get() != null) {
                            zJ.this.f10961cm.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU != null) {
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.tU();
                        }
                    }
                });
                if (zJ.this.MSB) {
                    return;
                }
                zJ zJVar = zJ.this;
                zJVar.Ry(zJVar.Jl);
            }

            @Override // v3.a.InterfaceC0725a
            public void Ry(a aVar, long j10) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).qv = false;
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.removeCallbacks(zJ.this.FQj);
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU != null) {
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.tU();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10940kj && zJ.this.f10963wb != null && zJ.this.f10963wb.get() != null) {
                            ((Ry) zJ.this.f10963wb.get()).KN();
                        }
                    }
                });
                zJ.this.kV();
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, 0);
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi != null) {
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi.zJ();
                }
                zJ zJVar = zJ.this;
                zJVar.Ry(zJVar.Jl);
            }

            @Override // v3.a.InterfaceC0725a
            public void Ry(a aVar, final c4.a aVar2) {
                String str2 = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).Ry;
                AC.Ry(str2, "onError: " + aVar2.a() + ", " + aVar2.c() + ", " + aVar2.d());
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        int a10 = aVar2.a();
                        int c10 = aVar2.c();
                        if (zJ.this.utO() && c10 != -1004) {
                            return;
                        }
                        if (zJ.this.zJ(a10, c10)) {
                            AC.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).Ry, "Play video error，show result page、、、、、、、");
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, (WeakReference<Context>) null, false);
                            zJ.this.zJ(true);
                            zJ.this.LbE();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU != null) {
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.tU();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).VgX != null) {
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).VgX.tU(zJ.this.f10962qi, e4.a.a(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).QM, ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).iy));
                        }
                        if (zJ.this.f10961cm != null && zJ.this.f10961cm.get() != null && !zJ.this.utO()) {
                            ((c.a) zJ.this.f10961cm.get()).Ry(a10, c10);
                        }
                    }
                });
                zJ.this.Ry(aVar2);
                com.bytedance.sdk.openadsdk.core.AC.Ry Sp = ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC.Sp();
                if (Sp != null && Sp.Ry() != null) {
                    Sp.Ry().Ry(com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, 6);
                com.bytedance.sdk.openadsdk.pIU.Ry.zJ.tU(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC);
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi != null) {
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi.Ry(14);
                }
            }

            @Override // v3.a.InterfaceC0725a
            public void Ry(a aVar, boolean z13) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU != null) {
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.tU();
                        }
                    }
                });
            }

            @Override // v3.a.InterfaceC0725a
            public void Ry(a aVar, int i10, int i11) {
                com.bytedance.sdk.component.utils.ISU.Ry().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        zJ.this.NpP();
                    }
                });
            }

            @Override // v3.a.InterfaceC0725a
            public void zJ(a aVar) {
            }

            @Override // v3.a.InterfaceC0725a
            public void Ry(a aVar, int i10, int i11, int i12) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).qv = true;
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU != null) {
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.FtF();
                            ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.postDelayed(zJ.this.FQj, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, 2);
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi != null) {
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi.Ry(4);
                }
            }

            @Override // v3.a.InterfaceC0725a
            public void Ry(a aVar, int i10) {
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).qv = false;
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.removeCallbacks(zJ.this.FQj);
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.tU();
                    }
                });
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, 0);
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi != null) {
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).f10939bi.Ry(5);
                }
            }

            @Override // v3.a.InterfaceC0725a
            public void Ry(a aVar, final long j10, final long j11) {
                if (Math.abs(j10 - ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).QM) < 50) {
                    return;
                }
                zJ zJVar = zJ.this;
                zJVar.Ry(zJVar.Jl);
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).zJ.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        zJ.this.Ry(j10, j11);
                        zJ.this.tU(j10, j11);
                    }
                });
            }
        };
        this.nvZ = 0;
        this.FQj = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU != null) {
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).jC, (WeakReference<Context>) null, false);
                    ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.tU();
                    zJ.this.zJ(true);
                    AC.Ry(((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).Ry, "Show result page after error.......showAdCard");
                }
            }
        };
        this.qH = new kp.Ry() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.6
            @Override // com.bytedance.sdk.component.utils.kp.Ry
            public void Ry(Context context2, Intent intent, boolean z13, final int i10) {
                qi.Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zJ.this.QlQ(i10);
                    }
                });
            }
        };
        this.pNK = false;
        this.FBi = kj.zJ(context);
        Ry(z10);
        this.xD = str;
        try {
            this.cD = viewGroup.getWidth();
            this.YrO = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        Ry(context);
        this.MSB = true;
        this.uV = z11;
        this.NpP = z12;
        if (isu != null) {
            this.Jl = isu;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zJ(int i10, int i11) {
        boolean z10 = i10 == -1010 || i10 == -1007 || i10 == -1004 || i10 == -110 || i10 == 100 || i10 == 200;
        if (i11 == 1 || i11 == 700 || i11 == 800) {
            return true;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e MC() {
        QlQ qlQ;
        if (this.jOT.getResources().getConfiguration().orientation != 1 || (qlQ = this.ISU) == null) {
            return null;
        }
        return qlQ.yN();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
        if (r1 > 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
        r2 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void NpP() {
        /*
            r8 = this;
            x3.e r0 = r8.MC()     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L6b
            com.bytedance.sdk.openadsdk.core.yN.LbE.zJ r0 = r8.KN     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L6b
            android.view.ViewGroup r1 = r8.Gn     // Catch: java.lang.Throwable -> L78
            if (r1 != 0) goto L10
            goto L6b
        L10:
            int r0 = r0.LbE()     // Catch: java.lang.Throwable -> L78
            com.bytedance.sdk.openadsdk.core.yN.LbE.zJ r1 = r8.KN     // Catch: java.lang.Throwable -> L78
            int r1 = r1.QlQ()     // Catch: java.lang.Throwable -> L78
            android.view.ViewGroup r2 = r8.Gn     // Catch: java.lang.Throwable -> L78
            int r2 = r2.getWidth()     // Catch: java.lang.Throwable -> L78
            android.view.ViewGroup r3 = r8.Gn     // Catch: java.lang.Throwable -> L78
            int r3 = r3.getHeight()     // Catch: java.lang.Throwable -> L78
            if (r2 <= 0) goto L6a
            if (r3 <= 0) goto L6a
            if (r1 <= 0) goto L6a
            if (r0 > 0) goto L2f
            goto L6a
        L2f:
            if (r0 != r1) goto L38
            if (r2 <= r3) goto L35
            r0 = r3
            goto L36
        L35:
            r0 = r2
        L36:
            r1 = r0
            goto L54
        L38:
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r0 <= r1) goto L49
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L78
            float r0 = r0 * r6
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L78
            float r0 = r0 / r1
            double r6 = (double) r2     // Catch: java.lang.Throwable -> L78
            double r6 = r6 * r4
            double r0 = (double) r0     // Catch: java.lang.Throwable -> L78
            double r6 = r6 / r0
            int r0 = (int) r6     // Catch: java.lang.Throwable -> L78
            r1 = r2
            goto L54
        L49:
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L78
            float r1 = r1 * r6
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L78
            float r1 = r1 / r0
            double r6 = (double) r3     // Catch: java.lang.Throwable -> L78
            double r6 = r6 * r4
            double r0 = (double) r1     // Catch: java.lang.Throwable -> L78
            double r6 = r6 / r0
            int r0 = (int) r6     // Catch: java.lang.Throwable -> L78
            r1 = r0
            r0 = r3
        L54:
            if (r0 > r3) goto L5a
            if (r0 > 0) goto L59
            goto L5a
        L59:
            r3 = r0
        L5a:
            if (r1 > r2) goto L60
            if (r1 > 0) goto L5f
            goto L60
        L5f:
            r2 = r1
        L60:
            com.bytedance.sdk.component.utils.qv r0 = r8.zJ     // Catch: java.lang.Throwable -> L78
            com.bytedance.sdk.openadsdk.core.yN.tU.zJ$5 r1 = new com.bytedance.sdk.openadsdk.core.yN.tU.zJ$5     // Catch: java.lang.Throwable -> L78
            r1.<init>()     // Catch: java.lang.Throwable -> L78
            r0.post(r1)     // Catch: java.lang.Throwable -> L78
        L6a:
            return
        L6b:
            android.content.Context r0 = r8.jOT     // Catch: java.lang.Throwable -> L78
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L78
            x3.e r0 = r8.MC()     // Catch: java.lang.Throwable -> L78
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L78
            return
        L78:
            r0 = move-exception
            r0.toString()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.NpP():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void QlQ(int i10) {
        LbE(i10);
        if (i10 == 4) {
            this.FtF = false;
        }
    }

    private void uV() {
        com.bytedance.sdk.openadsdk.core.yN.LbE.zJ zJVar = this.KN;
        if (zJVar != null) {
            if (zJVar.ISU()) {
                if (this.yN) {
                    eJ();
                } else {
                    tU(this.gM);
                }
            } else {
                this.KN.Ry(false, this.QM, this.pjf);
            }
        }
        if (this.f10943ri.get()) {
            VgX();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xD() {
        this.nvZ++;
        QlQ qlQ = this.ISU;
        if (qlQ == null) {
            return;
        }
        qlQ.tU();
        c.b bVar = this.VgX;
        if (bVar != null) {
            bVar.Ry(this.f10962qi, e4.a.a(this.QM, this.iy));
        }
        this.f10962qi = System.currentTimeMillis() - this.kV;
        if (this.MC) {
            this.ISU.Ry(this.jC, (WeakReference<Context>) null, true);
        }
        if (!this.eJ) {
            this.eJ = true;
            long j10 = this.iy;
            tU(j10, j10);
            long j11 = this.iy;
            this.QM = j11;
            this.BOt = j11;
            tU(this.Jl);
        }
        if (!this.f10940kj && this.vv) {
            QlQ(this.ISU, null);
        }
        this.fzd = true;
    }

    public void ACI() {
        if (this.pNK || !this.f10941kp) {
            return;
        }
        Context applicationContext = FtF.Ry().getApplicationContext();
        this.pNK = true;
        kp.Ry(this.qH, applicationContext);
    }

    public void ISU(boolean z10) {
        this.MC = z10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void LbE() {
        com.bytedance.sdk.openadsdk.core.yN.LbE.zJ zJVar = this.KN;
        if (zJVar != null) {
            zJVar.AC();
            this.KN = null;
        }
        if (this.MC) {
            if (!"embeded_ad".equals(this.xD)) {
                this.ISU.Ry(this.jC, (WeakReference<Context>) null, true);
            } else {
                this.ISU.ri();
            }
            this.zJ.removeCallbacksAndMessages(null);
            this.AC.clear();
            if (this.f10940kj) {
                qi();
            }
        }
    }

    public void MSB() {
        com.bytedance.sdk.openadsdk.core.AC.KN kn2 = this.f10939bi;
        if (kn2 != null) {
            kn2.Ry(13);
        }
    }

    public void jC(boolean z10) {
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.Ry();
        }
        QlQ qlQ2 = this.ISU;
        if (qlQ2 != null && z10) {
            qlQ2.ACI();
        }
        uV();
    }

    public void qi() {
        if (this.pNK && this.f10941kp) {
            this.pNK = false;
            kp.Ry(this.qH);
        }
    }

    private void zJ(c4.c cVar) {
        cVar.zJ(0);
        this.KN.Ry(cVar);
        this.kV = System.currentTimeMillis();
        this.ISU.zJ(8);
        this.ISU.zJ(0);
        Ry(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).KN == null) {
                    return;
                }
                zJ.this.kV = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).ISU.LbE(0);
                ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).KN.Ry(true, ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).QM, ((com.bytedance.sdk.openadsdk.core.yN.Ry.Ry) zJ.this).pjf);
            }
        });
        if (this.f10940kj) {
            ACI();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void tU() {
        QlQ qlQ = this.ISU;
        if (qlQ != null) {
            qlQ.Ry();
        }
        QlQ qlQ2 = this.ISU;
        if (qlQ2 != null) {
            qlQ2.ACI();
        }
        uV();
    }

    public void Ry(final KN.Ry ry) {
        QlQ qlQ;
        if (!this.f10940kj || (qlQ = this.ISU) == null) {
            return;
        }
        qlQ.Ry(new KN.Ry() { // from class: com.bytedance.sdk.openadsdk.core.yN.tU.zJ.2
            @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN.Ry
            public void Ry(View view, int i10) {
                KN.Ry ry2 = ry;
                if (ry2 != null) {
                    ry2.Ry(view, i10);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(long j10, long j11) {
        this.jC.zJ(j10);
        this.QM = j10;
        this.iy = j11;
        this.ISU.Ry(j10, j11);
        this.ISU.Ry(e4.a.a(j10, j11));
        try {
            c.b bVar = this.VgX;
            if (bVar != null) {
                bVar.Ry(j10, j11);
            }
        } catch (Throwable th2) {
            AC.Ry(this.Ry, "onProgressUpdate error: ", th2);
        }
        com.bytedance.sdk.openadsdk.core.AC.Ry Sp = this.jC.Sp();
        if (Sp == null || Sp.Ry() == null) {
            return;
        }
        Sp.Ry().Ry(j10, j11, this.f10939bi);
    }

    public void Ry(PAGNativeAd pAGNativeAd) {
        QlQ qlQ;
        if (!this.f10940kj || (qlQ = this.ISU) == null) {
            return;
        }
        qlQ.Ry(pAGNativeAd);
    }

    private void LbE(int i10) {
        if (this.FBi == i10) {
            return;
        }
        this.FBi = i10;
        if (i10 != 4 && i10 != 0) {
            this.ACI = false;
        }
        if (!this.ACI && !kj() && this.uV) {
            tU(2, i10);
        }
        WeakReference<Ry> weakReference = this.f10963wb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f10963wb.get().Ry(this.FBi);
    }

    public void Ry(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return;
        }
        this.cD = i10;
        this.YrO = i11;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void zJ() {
        Ry(true, 3);
    }

    public void zJ(int i10) {
        LbE(i10);
        if (i10 == 4) {
            this.FtF = false;
            tU();
        }
    }

    public void Ry(tU tUVar) {
        this.Fyd = tUVar;
    }

    private void Ry(Context context) {
        ViewGroup yNVar;
        if (this.f10940kj) {
            yNVar = new fzd(context);
        } else {
            yNVar = new yN(context);
        }
        ViewGroup viewGroup = yNVar;
        if (this.f10940kj) {
            this.ISU = new QlQ(context, viewGroup, true, 17, this.jC, this, pIU());
        } else {
            this.ISU = new LbE(context, viewGroup, true, 17, this.jC, this, false);
        }
        this.ISU.Ry(this);
    }

    private boolean tU(int i10, int i11) {
        if (i11 == 0) {
            Ry();
            this.FtF = true;
            QlQ qlQ = this.ISU;
            if (qlQ != null) {
                qlQ.Ry(this.jC, (WeakReference<Context>) null, false);
            }
        }
        if (i11 != 4 && i11 != 0) {
            QlQ qlQ2 = this.ISU;
            if (qlQ2 != null) {
                qlQ2.Ry();
            }
            Ry();
            this.FtF = true;
            this.ACI = false;
            QlQ qlQ3 = this.ISU;
            if (qlQ3 != null) {
                return qlQ3.Ry(i10, this.jC.Jl(), this.NpP);
            }
        } else if (i11 == 4) {
            this.FtF = false;
            QlQ qlQ4 = this.ISU;
            if (qlQ4 != null) {
                qlQ4.kj();
            }
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.core.AC.KN Ry(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (this.jC.OT()) {
            if (this.f10939bi == null) {
                this.f10939bi = com.bytedance.sdk.openadsdk.core.AC.KN.Ry();
            }
            this.f10939bi.Ry(view, this.jC.Sp().fzd());
            if (list != null && list.size() > 0) {
                for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                    if (pair != null) {
                        Object obj = pair.second;
                        this.f10939bi.Ry((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                    }
                }
            }
            return this.f10939bi;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void Ry(c.a aVar) {
        this.f10961cm = new WeakReference<>(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public boolean Ry(c4.c cVar) {
        if (this.KN != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        } else if (TextUtils.isEmpty(cVar.yN())) {
            AC.Ry(this.Ry, "[video] play video stop , because no video info");
            return false;
        } else {
            zJ(false);
            cVar.yN();
            tU(cVar);
            iy();
            com.bytedance.sdk.openadsdk.core.AC.KN kn2 = this.f10939bi;
            if (kn2 != null) {
                kn2.Ry(false, 0.0f);
            }
            if (!pIU.tU(this.xD) || this.QM <= 0) {
                this.QM = cVar.ISU();
            }
            if (cVar.ISU() <= 0) {
                this.eJ = false;
                this.f10943ri.set(false);
            } else {
                long ISU = cVar.ISU();
                this.QM = ISU;
                this.BOt = Math.max(this.BOt, ISU);
            }
            QlQ qlQ = this.ISU;
            if (qlQ != null) {
                qlQ.Ry();
                if (this.nvZ == 0) {
                    this.ISU.ISU();
                }
                this.ISU.zJ(cVar.QlQ(), cVar.KN());
                this.ISU.zJ(this.Gn);
                this.ISU.Ry(cVar.QlQ(), cVar.KN());
            }
            if (this.KN == null) {
                com.bytedance.sdk.openadsdk.core.yN.LbE.zJ zJVar = new com.bytedance.sdk.openadsdk.core.yN.LbE.zJ();
                this.KN = zJVar;
                zJVar.Ry(this.HVo);
            }
            vv();
            this.f10962qi = 0L;
            try {
                zJ(cVar);
                return true;
            } catch (Exception e10) {
                Ry(new c4.a(-10, 0, e10.getMessage()));
                AC.Ry(this.Ry, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e10)));
                return false;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, y3.c
    public void Ry(boolean z10, int i10) {
        if (!this.eJ && this.f10943ri.get()) {
            if (z10) {
                kj.Ry ry = new kj.Ry();
                ry.Ry(QlQ());
                ry.zJ(jC());
                ry.tU(KN());
                ry.zJ(i10);
                ry.LbE(ISU());
                com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(this.ISU, ry, this.Jl);
                this.eJ = false;
            } else {
                bi();
            }
        }
        LbE();
        com.bytedance.sdk.openadsdk.core.AC.KN kn2 = this.f10939bi;
        if (kn2 != null) {
            kn2.LbE();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry, com.bytedance.sdk.openadsdk.core.yN.tU.Ry
    public void Ry(b bVar, View view) {
        com.bytedance.sdk.openadsdk.core.yN.LbE.zJ zJVar = this.KN;
        if (zJVar == null) {
            return;
        }
        if (zJVar.KN()) {
            Ry();
            this.ISU.tU(true, false);
            this.ISU.KN();
        } else if (!this.KN.ISU()) {
            QlQ qlQ = this.ISU;
            if (qlQ != null) {
                qlQ.zJ(this.Gn);
            }
            LbE(this.QM);
            QlQ qlQ2 = this.ISU;
            if (qlQ2 != null) {
                qlQ2.tU(false, false);
            }
        } else {
            jC(false);
            QlQ qlQ3 = this.ISU;
            if (qlQ3 != null) {
                qlQ3.tU(false, false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.Ry.Ry
    public void Ry(b bVar, View view, boolean z10) {
        KN(!this.vv);
        if (this.jOT instanceof Activity) {
            QlQ qlQ = this.ISU;
            if (qlQ != null) {
                qlQ.tU(this.Gn);
                this.ISU.zJ(false);
            }
            Ry(1);
            WeakReference<c.InterfaceC0750c> weakReference = this.utO;
            c.InterfaceC0750c interfaceC0750c = weakReference != null ? weakReference.get() : null;
            if (interfaceC0750c != null) {
                interfaceC0750c.Ry(this.vv);
            }
        }
    }

    public void Ry(Ry ry) {
        this.f10963wb = new WeakReference<>(ry);
    }
}
