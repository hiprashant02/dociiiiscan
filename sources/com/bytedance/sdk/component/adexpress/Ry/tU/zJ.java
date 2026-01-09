package com.bytedance.sdk.component.adexpress.Ry.tU;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.Ry.zJ.Ry;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.utO;
import com.ironsource.cc;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class zJ {
    public abstract File Ry();

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean Ry(Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        for (String str : map.keySet()) {
            com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry = map.get(str);
            if (ry != null && !Ry(ry.KN())) {
                return false;
            }
        }
        return true;
    }

    public List<Ry.C0204Ry> tU(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (ry2 != null && !ry2.KN().isEmpty()) {
            if (ry.KN().isEmpty()) {
                arrayList.addAll(ry2.KN());
            } else {
                for (Ry.C0204Ry c0204Ry : ry.KN()) {
                    if (!ry2.KN().contains(c0204Ry) && c0204Ry != null && c0204Ry.Ry() != null && c0204Ry.tU() != null) {
                        arrayList2.add(c0204Ry);
                    }
                }
                for (Ry.C0204Ry c0204Ry2 : ry2.KN()) {
                    if (!ry.KN().contains(c0204Ry2)) {
                        arrayList.add(c0204Ry2);
                    }
                }
            }
        } else {
            arrayList2.addAll(ry.KN());
        }
        if (Ry(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public void zJ(List<Ry.C0204Ry> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Ry.C0204Ry c0204Ry : list) {
            File file = new File(Ry(), com.bytedance.sdk.component.utils.QlQ.Ry(c0204Ry.Ry()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean Ry(java.util.List<com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.C0204Ry> r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L5b
            int r1 = r6.size()
            if (r1 <= 0) goto L5b
            java.io.File r1 = r5.Ry()
            if (r1 != 0) goto L10
            goto L5b
        L10:
            java.util.Iterator r6 = r6.iterator()
        L14:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L59
            java.lang.Object r1 = r6.next()
            com.bytedance.sdk.component.adexpress.Ry.zJ.Ry$Ry r1 = (com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.C0204Ry) r1
            java.lang.String r2 = r1.Ry()
            java.lang.String r2 = com.bytedance.sdk.component.utils.QlQ.Ry(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L2f
            return r0
        L2f:
            java.io.File r3 = new java.io.File
            java.io.File r4 = r5.Ry()
            r3.<init>(r4, r2)
            java.lang.String r2 = com.bytedance.sdk.component.utils.QlQ.Ry(r3)
            boolean r4 = r3.exists()
            if (r4 == 0) goto L58
            boolean r3 = r3.isFile()
            if (r3 == 0) goto L58
            java.lang.String r3 = r1.tU()
            if (r3 == 0) goto L58
            java.lang.String r1 = r1.tU()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L14
        L58:
            return r0
        L59:
            r6 = 1
            return r6
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Ry.tU.zJ.Ry(java.util.List):boolean");
    }

    public static boolean zJ(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry2) {
        if (ry != null) {
            try {
                if (!TextUtils.isEmpty(ry.zJ())) {
                    if (ry2 == null) {
                        return false;
                    }
                    if (Ry(ry.zJ(), ry2.zJ())) {
                        return true;
                    }
                    Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry = ry.Ry();
                    Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry2 = ry2.Ry();
                    if (Ry.isEmpty()) {
                        return !Ry2.isEmpty();
                    } else if (Ry2.isEmpty()) {
                        return false;
                    } else {
                        return Ry(Ry, Ry2);
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.tU r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L42
            java.io.File r1 = r4.Ry()
            if (r1 != 0) goto La
            goto L42
        La:
            java.util.List r5 = r5.tU()
            if (r5 == 0) goto L40
            int r1 = r5.size()
            if (r1 <= 0) goto L40
            java.util.Iterator r5 = r5.iterator()
        L1a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L40
            java.lang.Object r1 = r5.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.io.File r2 = new java.io.File
            java.io.File r3 = r4.Ry()
            java.lang.Object r1 = r1.first
            java.lang.String r1 = (java.lang.String) r1
            r2.<init>(r3, r1)
            boolean r1 = r2.exists()
            if (r1 == 0) goto L3f
            boolean r1 = r2.isFile()
            if (r1 != 0) goto L1a
        L3f:
            return r0
        L40:
            r5 = 1
            return r5
        L42:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Ry.tU.zJ.Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry$tU):boolean");
    }

    public void tU(List<Ry.C0204Ry> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Ry.C0204Ry c0204Ry : list) {
            File file = new File(Ry(), com.bytedance.sdk.component.utils.QlQ.Ry(c0204Ry.Ry()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public List<Ry.C0204Ry> Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry2) {
        Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry = ry.Ry();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (Ry.size() == 0) {
            if (ry2 != null && ry2.Ry().size() != 0) {
                Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry2 = ry2.Ry();
                for (String str : Ry2.keySet()) {
                    com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry3 = Ry2.get(str);
                    if (ry3 != null) {
                        arrayList.addAll(ry3.KN());
                    }
                }
            }
        } else if (ry2 != null && ry2.Ry().size() != 0) {
            Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> Ry3 = ry2.Ry();
            for (String str2 : Ry.keySet()) {
                com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry4 = Ry.get(str2);
                com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry5 = Ry3.get(str2);
                if (ry5 == null && ry4 != null) {
                    arrayList2.addAll(ry4.KN());
                } else if (ry4 == null && ry5 != null) {
                    arrayList.addAll(ry5.KN());
                } else if (ry4 != null) {
                    for (Ry.C0204Ry c0204Ry : ry4.KN()) {
                        if (c0204Ry != null && !ry5.KN().contains(c0204Ry) && c0204Ry.tU() != null && c0204Ry.Ry() != null) {
                            arrayList2.add(c0204Ry);
                        }
                    }
                    for (Ry.C0204Ry c0204Ry2 : ry5.KN()) {
                        if (c0204Ry2 != null && !ry4.KN().contains(c0204Ry2)) {
                            arrayList.add(c0204Ry2);
                        }
                    }
                }
            }
        } else if (Ry.size() != 0) {
            for (String str3 : Ry.keySet()) {
                com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry6 = Ry.get(str3);
                if (ry6 != null) {
                    arrayList2.addAll(ry6.KN());
                }
            }
        }
        if (Ry(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public static void tU(File file, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry, String str) {
        if (ry == null || file == null) {
            return;
        }
        try {
            new File(file, str).delete();
        } catch (Throwable unused) {
        }
        if (ry.KN() != null) {
            for (Ry.C0204Ry c0204Ry : ry.KN()) {
                try {
                    new File(file, com.bytedance.sdk.component.utils.QlQ.Ry(c0204Ry.Ry())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean Ry(java.util.List<com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.C0204Ry> r8, java.util.List<com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.C0204Ry> r9) {
        /*
            r7 = this;
            java.util.Iterator r8 = r8.iterator()
        L4:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r8.next()
            com.bytedance.sdk.component.adexpress.Ry.zJ.Ry$Ry r0 = (com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.C0204Ry) r0
            java.lang.String r1 = r0.Ry()
            java.lang.String r2 = com.bytedance.sdk.component.utils.QlQ.Ry(r1)
            java.io.File r3 = new java.io.File
            java.io.File r4 = r7.Ry()
            r3.<init>(r4, r2)
            java.io.File r4 = new java.io.File
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r6 = ".tmp"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            boolean r5 = r3.exists()
            if (r5 == 0) goto L40
            r3.delete()     // Catch: java.lang.Throwable -> L40
        L40:
            boolean r3 = r4.exists()
            if (r3 == 0) goto L49
            r4.delete()     // Catch: java.lang.Throwable -> L49
        L49:
            com.bytedance.sdk.component.adexpress.Ry.Ry.Ry r3 = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry()
            com.bytedance.sdk.component.adexpress.Ry.Ry.zJ r3 = r3.zJ()
            com.bytedance.sdk.component.ISU.tU.Ry r3 = r3.KN()
            r3.tU(r1)
            java.io.File r1 = r7.Ry()
            java.lang.String r1 = r1.getAbsolutePath()
            r3.Ry(r1, r2)
            com.bytedance.sdk.component.ISU.tU r1 = r3.Ry()
            r9.add(r0)
            if (r1 == 0) goto L82
            boolean r0 = r1.KN()
            if (r0 == 0) goto L82
            java.io.File r0 = r1.QlQ()
            if (r0 == 0) goto L82
            java.io.File r0 = r1.QlQ()
            boolean r0 = r0.exists()
            if (r0 != 0) goto L4
        L82:
            r7.zJ(r9)
            r8 = 0
            return r8
        L87:
            r8 = 1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Ry.tU.zJ.Ry(java.util.List, java.util.List):boolean");
    }

    public boolean Ry(String str) {
        String Ry = com.bytedance.sdk.component.utils.QlQ.Ry(str);
        File absoluteFile = Ry().getAbsoluteFile();
        File file = new File(absoluteFile, Ry + ".zip");
        com.bytedance.sdk.component.ISU.tU.Ry KN = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().KN();
        KN.tU(str);
        KN.Ry(file.getParent(), file.getName());
        com.bytedance.sdk.component.ISU.tU Ry2 = KN.Ry();
        if (Ry2.KN() && Ry2.QlQ() != null && Ry2.QlQ().exists()) {
            File QlQ = Ry2.QlQ();
            try {
                utO.Ry(QlQ.getAbsolutePath(), file.getParent());
                if (QlQ.exists()) {
                    QlQ.delete();
                    return true;
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void Ry(int i10) {
        if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().LbE() != null) {
            com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().LbE().Ry(i10);
        }
    }

    public static void Ry(File file, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry, String str) {
        if (ry == null) {
            return;
        }
        String QM = ry.QM();
        if (TextUtils.isEmpty(QM)) {
            return;
        }
        File file2 = new File(file, str);
        File file3 = new File(file2 + ".tmp");
        if (file3.exists()) {
            file3.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
            try {
                fileOutputStream2.write(QM.getBytes(cc.N));
                if (file2.exists()) {
                    file2.delete();
                }
                file3.renameTo(file2);
                try {
                    fileOutputStream2.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    AC.Ry("PlayComponentEngineCacheManager", "version save error3", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private static boolean Ry(Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> map, Map<String, com.bytedance.sdk.component.adexpress.Ry.zJ.Ry> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String str : map2.keySet()) {
            com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry = map.get(str);
            if (ry == null) {
                return true;
            }
            com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry2 = map2.get(str);
            if (ry2 == null) {
                return false;
            }
            if (Ry(ry.zJ(), ry2.zJ())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean Ry(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "\\."
            java.lang.String[] r7 = r7.split(r0)
            java.lang.String[] r6 = r6.split(r0)
            int r0 = r7.length
            int r1 = r6.length
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            r2 = r1
        L12:
            if (r2 >= r0) goto L42
            r3 = r7[r2]
            int r3 = r3.length()
            r4 = r6[r2]
            int r4 = r4.length()
            int r3 = r3 - r4
            r4 = 1
            if (r3 != 0) goto L3f
            r3 = r7[r2]
            r5 = r6[r2]
            int r3 = r3.compareTo(r5)
            if (r3 <= 0) goto L2f
            return r4
        L2f:
            if (r3 >= 0) goto L32
            return r1
        L32:
            int r3 = r0 + (-1)
            if (r2 != r3) goto L3c
            int r7 = r7.length
            int r6 = r6.length
            if (r7 <= r6) goto L3b
            return r4
        L3b:
            return r1
        L3c:
            int r2 = r2 + 1
            goto L12
        L3f:
            if (r3 <= 0) goto L42
            return r4
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Ry.tU.zJ.Ry(java.lang.String, java.lang.String):boolean");
    }

    @Deprecated
    public static boolean Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry, String str) {
        if (ry != null) {
            try {
                if (TextUtils.isEmpty(ry.zJ())) {
                    return true;
                }
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return Ry(ry.zJ(), str);
            } catch (Throwable unused) {
                return false;
            }
        }
        return true;
    }
}
