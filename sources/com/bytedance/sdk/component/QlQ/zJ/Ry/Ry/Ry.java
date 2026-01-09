package com.bytedance.sdk.component.QlQ.zJ.Ry.Ry;

import android.util.Log;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public final class Ry implements Closeable {
    static final Pattern Ry = Pattern.compile("[a-z0-9_-]{1,120}");
    public static final OutputStream zJ = new OutputStream() { // from class: com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.Ry.2
        @Override // java.io.OutputStream
        public void write(int i10) {
        }
    };
    private Writer AC;
    private final int BOt;
    private final File ISU;
    private final File KN;
    private final File LbE;
    private long QM;
    private final File QlQ;
    private int fzd;
    private final int jC;
    final ExecutorService tU;
    private long jOT = 0;
    private final LinkedHashMap<String, tU> yN = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: kj  reason: collision with root package name */
    private long f10682kj = -1;
    private long pjf = 0;
    private final Callable<Void> FtF = new Callable<Void>() { // from class: com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.Ry.1
        @Override // java.util.concurrent.Callable
        /* renamed from: Ry */
        public Void call() {
            synchronized (Ry.this) {
                if (Ry.this.AC != null) {
                    Ry.this.jC();
                    if (Ry.this.KN()) {
                        Ry.this.QlQ();
                        Ry.this.fzd = 0;
                    }
                    return null;
                }
                return null;
            }
        }
    };

    /* renamed from: com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0196Ry {
        private boolean LbE;
        private boolean QlQ;
        private final tU tU;
        private final boolean[] zJ;

        /* renamed from: com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.Ry$Ry$Ry  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private class C0197Ry extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    C0196Ry.this.LbE = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    C0196Ry.this.LbE = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i10) {
                try {
                    ((FilterOutputStream) this).out.write(i10);
                } catch (IOException unused) {
                    C0196Ry.this.LbE = true;
                }
            }

            private C0197Ry(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i10, int i11) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i10, i11);
                } catch (IOException unused) {
                    C0196Ry.this.LbE = true;
                }
            }
        }

        private C0196Ry(tU tUVar) {
            this.tU = tUVar;
            this.zJ = tUVar.LbE ? null : new boolean[Ry.this.BOt];
        }

        public void tU() {
            Ry.this.Ry(this, false);
        }

        public OutputStream Ry(int i10) {
            FileOutputStream fileOutputStream;
            C0197Ry c0197Ry;
            if (i10 < 0 || i10 >= Ry.this.BOt) {
                throw new IllegalArgumentException("Expected index " + i10 + " to be greater than 0 and less than the maximum value count of " + Ry.this.BOt);
            }
            synchronized (Ry.this) {
                if (this.tU.QlQ == this) {
                    if (!this.tU.LbE) {
                        this.zJ[i10] = true;
                    }
                    File tU = this.tU.tU(i10);
                    try {
                        fileOutputStream = new FileOutputStream(tU);
                    } catch (FileNotFoundException unused) {
                        Ry.this.LbE.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(tU);
                        } catch (FileNotFoundException unused2) {
                            return Ry.zJ;
                        }
                    }
                    c0197Ry = new C0197Ry(fileOutputStream);
                } else {
                    throw new IllegalStateException();
                }
            }
            return c0197Ry;
        }

        public void Ry() {
            if (this.LbE) {
                Ry.this.Ry(this, false);
                Ry.this.zJ(this.tU.tU);
            } else {
                Ry.this.Ry(this, true);
            }
            this.QlQ = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class tU {
        private long KN;
        private boolean LbE;
        private C0196Ry QlQ;
        private final String tU;
        private final long[] zJ;

        private tU(String str) {
            this.tU = str;
            this.zJ = new long[Ry.this.BOt];
        }

        private IOException tU(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public File tU(int i10) {
            File file = Ry.this.LbE;
            return new File(file, this.tU + "." + i10 + ".tmp");
        }

        public String Ry() {
            long[] jArr;
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.zJ) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Ry(String[] strArr) {
            if (strArr.length == Ry.this.BOt) {
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    try {
                        this.zJ[i10] = Long.parseLong(strArr[i10]);
                    } catch (NumberFormatException unused) {
                        throw tU(strArr);
                    }
                }
                return;
            }
            throw tU(strArr);
        }

        public File Ry(int i10) {
            File file = Ry.this.LbE;
            return new File(file, this.tU + "." + i10);
        }
    }

    /* loaded from: classes.dex */
    public final class zJ implements Closeable {
        private final InputStream[] LbE;
        private final long[] QlQ;
        private final String tU;
        private final long zJ;

        public InputStream Ry(int i10) {
            return this.LbE[i10];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.LbE) {
                com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(inputStream);
            }
        }

        private zJ(String str, long j10, InputStream[] inputStreamArr, long[] jArr) {
            this.tU = str;
            this.zJ = j10;
            this.LbE = inputStreamArr;
            this.QlQ = jArr;
        }
    }

    private Ry(File file, int i10, int i11, long j10, ExecutorService executorService) {
        this.LbE = file;
        this.jC = i10;
        this.QlQ = new File(file, "journal");
        this.KN = new File(file, "journal.tmp");
        this.ISU = new File(file, "journal.bkp");
        this.BOt = i11;
        this.QM = j10;
        this.tU = executorService;
    }

    private void ISU() {
        if (this.AC != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jC() {
        long j10 = this.QM;
        long j11 = this.f10682kj;
        if (j11 >= 0) {
            j10 = j11;
        }
        while (this.jOT > j10) {
            zJ(this.yN.entrySet().iterator().next().getKey());
        }
        this.f10682kj = -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.AC == null) {
            return;
        }
        Iterator it2 = new ArrayList(this.yN.values()).iterator();
        while (it2.hasNext()) {
            tU tUVar = (tU) it2.next();
            if (tUVar.QlQ != null) {
                tUVar.QlQ.tU();
            }
        }
        jC();
        this.AC.close();
        this.AC = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean KN() {
        int i10 = this.fzd;
        return i10 >= 2000 && i10 >= this.yN.size();
    }

    private void LbE(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i10);
            if (indexOf2 == -1) {
                substring = str.substring(i10);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.yN.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i10, indexOf2);
            }
            tU tUVar = this.yN.get(substring);
            if (tUVar == null) {
                tUVar = new tU(substring);
                this.yN.put(substring, tUVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(TokenAuthenticationScheme.SCHEME_DELIMITER);
                tUVar.LbE = true;
                tUVar.QlQ = null;
                tUVar.Ry(split);
                return;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                tUVar.QlQ = new C0196Ry(tUVar);
                return;
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            } else {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void QlQ() {
        Writer writer = this.AC;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.KN), LbE.Ry));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.jC));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.BOt));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (tU tUVar : this.yN.values()) {
            if (tUVar.QlQ != null) {
                bufferedWriter.write("DIRTY " + tUVar.tU + '\n');
            } else {
                bufferedWriter.write("CLEAN " + tUVar.tU + tUVar.Ry() + '\n');
            }
        }
        bufferedWriter.close();
        if (this.QlQ.exists()) {
            Ry(this.QlQ, this.ISU, true);
        }
        Ry(this.KN, this.QlQ, false);
        this.ISU.delete();
        this.AC = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.QlQ, true), LbE.Ry));
    }

    private void zJ() {
        com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.zJ zJVar = new com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.zJ(new FileInputStream(this.QlQ), LbE.Ry);
        try {
            String Ry2 = zJVar.Ry();
            String Ry3 = zJVar.Ry();
            String Ry4 = zJVar.Ry();
            String Ry5 = zJVar.Ry();
            String Ry6 = zJVar.Ry();
            if (!"libcore.io.DiskLruCache".equals(Ry2) || !"1".equals(Ry3) || !Integer.toString(this.jC).equals(Ry4) || !Integer.toString(this.BOt).equals(Ry5) || !"".equals(Ry6)) {
                throw new IOException("unexpected journal header: [" + Ry2 + ", " + Ry3 + ", " + Ry5 + ", " + Ry6 + b9.i.f23668e);
            }
            int i10 = 0;
            while (true) {
                try {
                    LbE(zJVar.Ry());
                    i10++;
                } catch (EOFException unused) {
                    this.fzd = i10 - this.yN.size();
                    if (zJVar.tU()) {
                        QlQ();
                    } else {
                        this.AC = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.QlQ, true), LbE.Ry));
                    }
                    com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(zJVar);
                    return;
                }
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(zJVar);
            throw th2;
        }
    }

    public C0196Ry tU(String str) {
        return Ry(str, -1L);
    }

    public void tU() {
        close();
        LbE.Ry(this.LbE);
    }

    public static Ry Ry(File file, int i10, int i11, long j10, ExecutorService executorService) {
        if (j10 > 0) {
            if (i11 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        file2.delete();
                    } else {
                        Ry(file2, file3, false);
                    }
                }
                Ry ry = new Ry(file, i10, i11, j10, executorService);
                if (ry.QlQ.exists()) {
                    try {
                        ry.zJ();
                        ry.LbE();
                        return ry;
                    } catch (IOException e10) {
                        Log.w("DiskLruCache ", file + " is corrupt: " + e10.getMessage() + ", removing");
                        ry.tU();
                    }
                }
                file.mkdirs();
                Ry ry2 = new Ry(file, i10, i11, j10, executorService);
                ry2.QlQ();
                return ry2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private void LbE() {
        Ry(this.KN);
        Iterator<tU> it2 = this.yN.values().iterator();
        while (it2.hasNext()) {
            tU next = it2.next();
            int i10 = 0;
            if (next.QlQ != null) {
                next.QlQ = null;
                while (i10 < this.BOt) {
                    Ry(next.Ry(i10));
                    Ry(next.tU(i10));
                    i10++;
                }
                it2.remove();
            } else {
                while (i10 < this.BOt) {
                    this.jOT += next.zJ[i10];
                    i10++;
                }
            }
        }
    }

    public synchronized boolean zJ(String str) {
        ISU();
        QlQ(str);
        tU tUVar = this.yN.get(str);
        if (tUVar != null && tUVar.QlQ == null) {
            for (int i10 = 0; i10 < this.BOt; i10++) {
                File Ry2 = tUVar.Ry(i10);
                if (Ry2.exists() && !Ry2.delete()) {
                    throw new IOException("failed to delete ".concat(String.valueOf(Ry2)));
                }
                this.jOT -= tUVar.zJ[i10];
                tUVar.zJ[i10] = 0;
            }
            this.fzd++;
            this.AC.append((CharSequence) ("REMOVE " + str + '\n'));
            this.yN.remove(str);
            if (KN()) {
                this.tU.submit(this.FtF);
            }
            return true;
        }
        return false;
    }

    private static void Ry(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private static void Ry(File file, File file2, boolean z10) {
        if (z10) {
            Ry(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    private void QlQ(String str) {
        if (Ry.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    public synchronized zJ Ry(String str) {
        InputStream inputStream;
        ISU();
        QlQ(str);
        tU tUVar = this.yN.get(str);
        if (tUVar == null) {
            return null;
        }
        if (tUVar.LbE) {
            InputStream[] inputStreamArr = new InputStream[this.BOt];
            for (int i10 = 0; i10 < this.BOt; i10++) {
                try {
                    inputStreamArr[i10] = new FileInputStream(tUVar.Ry(i10));
                } catch (FileNotFoundException unused) {
                    for (int i11 = 0; i11 < this.BOt && (inputStream = inputStreamArr[i11]) != null; i11++) {
                        com.bytedance.sdk.component.QlQ.zJ.zJ.tU.Ry(inputStream);
                    }
                    return null;
                }
            }
            this.fzd++;
            this.AC.append((CharSequence) ("READ " + str + '\n'));
            if (KN()) {
                this.tU.submit(this.FtF);
            }
            return new zJ(str, tUVar.KN, inputStreamArr, tUVar.zJ);
        }
        return null;
    }

    private synchronized C0196Ry Ry(String str, long j10) {
        ISU();
        QlQ(str);
        tU tUVar = this.yN.get(str);
        if (j10 == -1 || (tUVar != null && tUVar.KN == j10)) {
            if (tUVar != null) {
                if (tUVar.QlQ != null) {
                    return null;
                }
            } else {
                tUVar = new tU(str);
                this.yN.put(str, tUVar);
            }
            C0196Ry c0196Ry = new C0196Ry(tUVar);
            tUVar.QlQ = c0196Ry;
            Writer writer = this.AC;
            writer.write("DIRTY " + str + '\n');
            this.AC.flush();
            return c0196Ry;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Ry(C0196Ry c0196Ry, boolean z10) {
        tU tUVar = c0196Ry.tU;
        if (tUVar.QlQ == c0196Ry) {
            if (z10 && !tUVar.LbE) {
                for (int i10 = 0; i10 < this.BOt; i10++) {
                    if (c0196Ry.zJ[i10]) {
                        if (!tUVar.tU(i10).exists()) {
                            c0196Ry.tU();
                            return;
                        }
                    } else {
                        c0196Ry.tU();
                        throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i10)));
                    }
                }
            }
            for (int i11 = 0; i11 < this.BOt; i11++) {
                File tU2 = tUVar.tU(i11);
                if (z10) {
                    if (tU2.exists()) {
                        File Ry2 = tUVar.Ry(i11);
                        tU2.renameTo(Ry2);
                        long j10 = tUVar.zJ[i11];
                        long length = Ry2.length();
                        tUVar.zJ[i11] = length;
                        this.jOT = (this.jOT - j10) + length;
                    }
                } else {
                    Ry(tU2);
                }
            }
            this.fzd++;
            tUVar.QlQ = null;
            if (!(tUVar.LbE | z10)) {
                this.yN.remove(tUVar.tU);
                this.AC.write("REMOVE " + tUVar.tU + '\n');
            } else {
                tUVar.LbE = true;
                this.AC.write("CLEAN " + tUVar.tU + tUVar.Ry() + '\n');
                if (z10) {
                    long j11 = this.pjf;
                    this.pjf = 1 + j11;
                    tUVar.KN = j11;
                }
            }
            this.AC.flush();
            if (this.jOT > this.QM || KN()) {
                this.tU.submit(this.FtF);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public synchronized void Ry() {
        ISU();
        jC();
        this.AC.flush();
    }
}
