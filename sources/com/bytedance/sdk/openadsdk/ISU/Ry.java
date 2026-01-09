package com.bytedance.sdk.openadsdk.ISU;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.tU.Ry.KN;
import com.bytedance.sdk.component.tU.Ry.QM;
import com.bytedance.sdk.component.tU.Ry.QlQ;
import com.bytedance.sdk.component.tU.Ry.fzd;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.kj;
import com.bytedance.sdk.component.tU.Ry.yN;
import com.bytedance.sdk.component.tU.Ry.zJ;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class Ry implements INetWork {
    protected jOT Ry;
    protected jOT tU;

    public Ry() {
        jOT.Ry ry = new jOT.Ry();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.Ry = ry.Ry(10L, timeUnit).tU(10L, timeUnit).zJ(10L, timeUnit).Ry();
        this.tU = new jOT.Ry().Ry(10L, timeUnit).tU(30L, timeUnit).zJ(30L, timeUnit).Ry();
    }

    private Map<String, String> Ry(KN kn2) {
        if (kn2 == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < kn2.Ry(); i10++) {
            hashMap.put(kn2.Ry(i10), kn2.tU(i10));
        }
        return hashMap;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) {
        String str2;
        kj tU = this.Ry.Ry(new yN.Ry().Ry().tU(str).tU()).tU();
        Map<String, String> Ry = Ry(tU.ISU());
        if (tU.zJ() == 200) {
            str2 = tU.KN().tU();
        } else {
            str2 = null;
        }
        return new Response(Ry, str2, tU.zJ(), tU.QlQ());
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) {
        QlQ.Ry ry = new QlQ.Ry();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                ry.Ry((String) pair.first, (String) pair.second);
            }
        }
        kj tU = this.Ry.Ry(new yN.Ry().tU(str).Ry((fzd) ry.Ry()).tU()).tU();
        return new Response(Ry(tU.ISU()), tU.zJ() == 200 ? tU.KN().tU() : null, tU.zJ(), tU.QlQ());
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0076: MOVE  (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:25:0x0076 */
    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j10, BufferOutputStream bufferOutputStream) {
        Exception e10;
        Closeable closeable;
        int zJ;
        BufferedInputStream bufferedInputStream;
        Closeable closeable2 = null;
        int i10 = 0;
        try {
            try {
                try {
                    kj tU = this.tU.Ry(new yN.Ry().Ry().tU(str).tU()).tU();
                    zJ = tU.zJ();
                    try {
                        bufferedInputStream = new BufferedInputStream(tU.KN().zJ());
                    } catch (Exception e11) {
                        e10 = e11;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable2 = closeable;
                    CloseableUtils.close(closeable2);
                    throw th;
                }
            } catch (Exception e12) {
                e10 = e12;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = bufferedInputStream.read(bArr, 0, 2048);
                    if (read != -1) {
                        bufferOutputStream.write(bArr, 0, read);
                    } else {
                        CloseableUtils.close(bufferedInputStream);
                        return;
                    }
                }
            } catch (Exception e13) {
                e10 = e13;
                i10 = zJ;
                throw new RuntimeException("downloadFile failed, code: " + i10 + ", url:" + str + ", caused by:" + e10.getMessage(), e10);
            }
        } catch (Throwable th3) {
            th = th3;
            CloseableUtils.close(closeable2);
            throw th;
        }
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String str) {
        this.Ry.Ry(new yN.Ry().Ry().tU(str).tU()).Ry(new zJ() { // from class: com.bytedance.sdk.openadsdk.ISU.Ry.1
            @Override // com.bytedance.sdk.component.tU.Ry.zJ
            public void Ry(com.bytedance.sdk.component.tU.Ry.tU tUVar, kj kjVar) {
            }

            @Override // com.bytedance.sdk.component.tU.Ry.zJ
            public void Ry(com.bytedance.sdk.component.tU.Ry.tU tUVar, IOException iOException) {
            }
        });
    }

    @Override // com.bykv.vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) {
        kj tU = this.Ry.Ry(new yN.Ry().tU(str).Ry(fzd.Ry(QM.Ry("application/json; charset=utf-8"), str2)).tU()).tU();
        return new Response(Ry(tU.ISU()), tU.zJ() == 200 ? tU.KN().tU() : null, tU.zJ(), tU.QlQ());
    }
}
