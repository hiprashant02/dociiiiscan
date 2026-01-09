package q1;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
/* compiled from: SQLiteCopyOpenHelper.kt */
/* loaded from: classes.dex */
public final class z implements u1.j, g {

    /* renamed from: a  reason: collision with root package name */
    private final Context f50881a;

    /* renamed from: b  reason: collision with root package name */
    private final String f50882b;

    /* renamed from: c  reason: collision with root package name */
    private final File f50883c;

    /* renamed from: d  reason: collision with root package name */
    private final Callable<InputStream> f50884d;

    /* renamed from: e  reason: collision with root package name */
    private final int f50885e;

    /* renamed from: f  reason: collision with root package name */
    private final u1.j f50886f;

    /* renamed from: g  reason: collision with root package name */
    private f f50887g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f50888h;

    public z(Context context, String str, File file, Callable<InputStream> callable, int i10, u1.j delegate) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(delegate, "delegate");
        this.f50881a = context;
        this.f50882b = str;
        this.f50883c = file;
        this.f50884d = callable;
        this.f50885e = i10;
        this.f50886f = delegate;
    }

    private final void c(File file, boolean z10) {
        ReadableByteChannel newChannel;
        if (this.f50882b != null) {
            newChannel = Channels.newChannel(this.f50881a.getAssets().open(this.f50882b));
            kotlin.jvm.internal.r.f(newChannel, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.f50883c != null) {
            newChannel = new FileInputStream(this.f50883c).getChannel();
            kotlin.jvm.internal.r.f(newChannel, "FileInputStream(copyFromFile).channel");
        } else {
            Callable<InputStream> callable = this.f50884d;
            if (callable != null) {
                try {
                    newChannel = Channels.newChannel(callable.call());
                    kotlin.jvm.internal.r.f(newChannel, "newChannel(inputStream)");
                } catch (Exception e10) {
                    throw new IOException("inputStreamCallable exception on call", e10);
                }
            } else {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
        }
        File intermediateFile = File.createTempFile("room-copy-helper", ".tmp", this.f50881a.getCacheDir());
        intermediateFile.deleteOnExit();
        FileChannel output = new FileOutputStream(intermediateFile).getChannel();
        kotlin.jvm.internal.r.f(output, "output");
        s1.c.a(newChannel, output);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        kotlin.jvm.internal.r.f(intermediateFile, "intermediateFile");
        d(intermediateFile, z10);
        if (intermediateFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + intermediateFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final void d(File file, boolean z10) {
        f fVar = this.f50887g;
        if (fVar == null) {
            kotlin.jvm.internal.r.x("databaseConfiguration");
            fVar = null;
        }
        fVar.getClass();
    }

    private final void k(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName != null) {
            File databaseFile = this.f50881a.getDatabasePath(databaseName);
            f fVar = this.f50887g;
            f fVar2 = null;
            if (fVar == null) {
                kotlin.jvm.internal.r.x("databaseConfiguration");
                fVar = null;
            }
            boolean z11 = fVar.f50792s;
            File filesDir = this.f50881a.getFilesDir();
            kotlin.jvm.internal.r.f(filesDir, "context.filesDir");
            w1.a aVar = new w1.a(databaseName, filesDir, z11);
            try {
                w1.a.c(aVar, false, 1, null);
                if (!databaseFile.exists()) {
                    try {
                        kotlin.jvm.internal.r.f(databaseFile, "databaseFile");
                        c(databaseFile, z10);
                        aVar.d();
                        return;
                    } catch (IOException e10) {
                        throw new RuntimeException("Unable to copy database file.", e10);
                    }
                }
                try {
                    kotlin.jvm.internal.r.f(databaseFile, "databaseFile");
                    int c10 = s1.b.c(databaseFile);
                    if (c10 == this.f50885e) {
                        aVar.d();
                        return;
                    }
                    f fVar3 = this.f50887g;
                    if (fVar3 == null) {
                        kotlin.jvm.internal.r.x("databaseConfiguration");
                    } else {
                        fVar2 = fVar3;
                    }
                    if (fVar2.a(c10, this.f50885e)) {
                        aVar.d();
                        return;
                    }
                    if (this.f50881a.deleteDatabase(databaseName)) {
                        try {
                            c(databaseFile, z10);
                        } catch (IOException e11) {
                            Log.w("ROOM", "Unable to copy database file.", e11);
                        }
                    } else {
                        Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                    }
                    aVar.d();
                    return;
                } catch (IOException e12) {
                    Log.w("ROOM", "Unable to read database version.", e12);
                    aVar.d();
                    return;
                }
            } catch (Throwable th2) {
                aVar.d();
                throw th2;
            }
            aVar.d();
            throw th2;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // u1.j
    public u1.i H0() {
        if (!this.f50888h) {
            k(true);
            this.f50888h = true;
        }
        return b().H0();
    }

    @Override // q1.g
    public u1.j b() {
        return this.f50886f;
    }

    @Override // u1.j, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b().close();
        this.f50888h = false;
    }

    public final void f(f databaseConfiguration) {
        kotlin.jvm.internal.r.g(databaseConfiguration, "databaseConfiguration");
        this.f50887g = databaseConfiguration;
    }

    @Override // u1.j
    public String getDatabaseName() {
        return b().getDatabaseName();
    }

    @Override // u1.j
    public void setWriteAheadLoggingEnabled(boolean z10) {
        b().setWriteAheadLoggingEnabled(z10);
    }
}
