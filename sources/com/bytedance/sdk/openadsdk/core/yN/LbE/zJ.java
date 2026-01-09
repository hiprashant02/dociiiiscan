package com.bytedance.sdk.openadsdk.core.yN.LbE;

import com.bykv.vk.openvk.Ry.Ry.tU.LbE.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v3.a;
/* loaded from: classes.dex */
public class zJ extends a {
    private final Ry LbE;
    private final List<tU> Ry = Collections.synchronizedList(new ArrayList());
    private int tU = 1;
    private int zJ = 1;

    /* loaded from: classes.dex */
    public interface tU extends a.InterfaceC0725a {
        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void LbE(v3.a aVar);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void QlQ(v3.a aVar);

        void Ry(int i10, int i11);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void Ry(v3.a aVar);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void Ry(v3.a aVar, int i10);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void Ry(v3.a aVar, int i10, int i11);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void Ry(v3.a aVar, int i10, int i11, int i12);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void Ry(v3.a aVar, long j10);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void Ry(v3.a aVar, long j10, long j11);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void Ry(v3.a aVar, c4.a aVar2);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void Ry(v3.a aVar, boolean z10);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void tU(v3.a aVar);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void tU(v3.a aVar, int i10);

        @Override // v3.a.InterfaceC0725a
        /* synthetic */ void zJ(v3.a aVar);
    }

    public zJ() {
        Ry ry = new Ry();
        this.LbE = ry;
        super.Ry(ry);
        Ry(500);
    }

    static /* synthetic */ int Ry(zJ zJVar) {
        int i10 = zJVar.zJ;
        zJVar.zJ = i10 + 1;
        return i10;
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.a
    public long FtF() {
        return super.FtF() + ((this.zJ - 1) * super.pjf());
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.a
    public long pjf() {
        return super.pjf() * this.tU;
    }

    public int ri() {
        return this.zJ;
    }

    /* loaded from: classes.dex */
    private class Ry implements a.InterfaceC0725a {
        private Ry() {
        }

        @Override // v3.a.InterfaceC0725a
        public void LbE(v3.a aVar) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.LbE(aVar);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void QlQ(v3.a aVar) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.QlQ(aVar);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void Ry(v3.a aVar) {
            zJ.Ry(zJ.this);
            if (zJ.this.zJ <= zJ.this.tU) {
                for (tU tUVar : zJ.this.Ry) {
                    tUVar.Ry(zJ.this.zJ, zJ.this.tU);
                }
                zJ.this.QM();
                return;
            }
            for (tU tUVar2 : zJ.this.Ry) {
                tUVar2.Ry(aVar);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void tU(v3.a aVar) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.tU(aVar);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void zJ(v3.a aVar) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.zJ(aVar);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void tU(v3.a aVar, int i10) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.tU(aVar, i10);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void Ry(v3.a aVar, long j10) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.Ry(aVar, j10);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void Ry(v3.a aVar, c4.a aVar2) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.Ry(aVar, aVar2);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void Ry(v3.a aVar, boolean z10) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.Ry(aVar, z10);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void Ry(v3.a aVar, int i10, int i11) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.Ry(aVar, i10, i11);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void Ry(v3.a aVar, int i10, int i11, int i12) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.Ry(aVar, i10, i11, i12);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void Ry(v3.a aVar, int i10) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.Ry(aVar, i10);
            }
        }

        @Override // v3.a.InterfaceC0725a
        public void Ry(v3.a aVar, long j10, long j11) {
            for (tU tUVar : zJ.this.Ry) {
                tUVar.Ry(aVar, j10, j11);
            }
        }
    }

    @Override // com.bykv.vk.openvk.Ry.Ry.tU.LbE.a
    public void Ry(a.InterfaceC0725a interfaceC0725a) {
        if (interfaceC0725a instanceof tU) {
            if (this.Ry.contains(interfaceC0725a)) {
                return;
            }
            this.Ry.add((tU) interfaceC0725a);
            return;
        }
        super.Ry(interfaceC0725a);
    }

    public void zJ(int i10) {
        this.tU = Math.max(1, i10);
    }
}
