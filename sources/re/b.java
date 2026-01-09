package re;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.h;
import com.google.zxing.i;
import com.google.zxing.j;
import java.util.ArrayList;
import java.util.Map;
/* compiled from: PDF417Reader.java */
/* loaded from: classes2.dex */
public final class b implements h {
    private static i[] b(com.google.zxing.b bVar, Map<DecodeHintType, ?> map, boolean z10) {
        ArrayList arrayList = new ArrayList();
        te.b c10 = te.a.c(bVar, map, z10);
        for (j[] jVarArr : c10.b()) {
            he.d i10 = com.google.zxing.pdf417.decoder.i.i(c10.a(), jVarArr[4], jVarArr[5], jVarArr[6], jVarArr[7], e(jVarArr), c(jVarArr));
            i iVar = new i(i10.h(), i10.e(), jVarArr, BarcodeFormat.PDF_417);
            iVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, i10.b());
            c cVar = (c) i10.d();
            if (cVar != null) {
                iVar.h(ResultMetadataType.PDF417_EXTRA_METADATA, cVar);
            }
            arrayList.add(iVar);
        }
        return (i[]) arrayList.toArray(new i[arrayList.size()]);
    }

    private static int c(j[] jVarArr) {
        return Math.max(Math.max(d(jVarArr[0], jVarArr[4]), (d(jVarArr[6], jVarArr[2]) * 17) / 18), Math.max(d(jVarArr[1], jVarArr[5]), (d(jVarArr[7], jVarArr[3]) * 17) / 18));
    }

    private static int d(j jVar, j jVar2) {
        if (jVar != null && jVar2 != null) {
            return (int) Math.abs(jVar.c() - jVar2.c());
        }
        return 0;
    }

    private static int e(j[] jVarArr) {
        return Math.min(Math.min(f(jVarArr[0], jVarArr[4]), (f(jVarArr[6], jVarArr[2]) * 17) / 18), Math.min(f(jVarArr[1], jVarArr[5]), (f(jVarArr[7], jVarArr[3]) * 17) / 18));
    }

    private static int f(j jVar, j jVar2) {
        if (jVar != null && jVar2 != null) {
            return (int) Math.abs(jVar.c() - jVar2.c());
        }
        return Integer.MAX_VALUE;
    }

    @Override // com.google.zxing.h
    public i a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) {
        i iVar;
        i[] b10 = b(bVar, map, false);
        if (b10 != null && b10.length != 0 && (iVar = b10[0]) != null) {
            return iVar;
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.h
    public void reset() {
    }
}
