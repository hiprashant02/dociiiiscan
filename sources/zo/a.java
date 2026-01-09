package zo;

import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.b9;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Http2;
import org.tensorflow.Graph;
import org.tensorflow.Session;
import org.tensorflow.Tensor;
import org.tensorflow.TensorFlow;
import org.tensorflow.contrib.android.RunStats;
/* compiled from: TensorFlowInferenceInterface.java */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f56843a;

    /* renamed from: b  reason: collision with root package name */
    private final Graph f56844b;

    /* renamed from: c  reason: collision with root package name */
    private final Session f56845c;

    /* renamed from: d  reason: collision with root package name */
    private Session.b f56846d;

    /* renamed from: e  reason: collision with root package name */
    private List<String> f56847e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private List<Tensor<?>> f56848f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private List<String> f56849g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private List<Tensor<?>> f56850h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private RunStats f56851i;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TensorFlowInferenceInterface.java */
    /* renamed from: zo.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0797a {

        /* renamed from: a  reason: collision with root package name */
        String f56852a;

        /* renamed from: b  reason: collision with root package name */
        int f56853b;

        private C0797a() {
        }

        public static C0797a a(String str) {
            C0797a c0797a = new C0797a();
            int lastIndexOf = str.lastIndexOf(58);
            if (lastIndexOf < 0) {
                c0797a.f56853b = 0;
                c0797a.f56852a = str;
                return c0797a;
            }
            try {
                c0797a.f56853b = Integer.parseInt(str.substring(lastIndexOf + 1));
                c0797a.f56852a = str.substring(0, lastIndexOf);
            } catch (NumberFormatException unused) {
                c0797a.f56853b = 0;
                c0797a.f56852a = str;
            }
            return c0797a;
        }
    }

    public a(InputStream inputStream) {
        int i10;
        k();
        this.f56843a = "";
        Graph graph = new Graph();
        this.f56844b = graph;
        Session session = new Session(graph);
        this.f56845c = session;
        this.f56846d = session.q();
        try {
            Trace.beginSection("initializeTensorFlow");
            Trace.beginSection("readGraphDef");
            if (inputStream.available() > 16384) {
                i10 = inputStream.available();
            } else {
                i10 = 16384;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i10);
            byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
            while (true) {
                int read = inputStream.read(bArr, 0, Http2.INITIAL_MAX_FRAME_SIZE);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Trace.endSection();
                    j(byteArray, this.f56844b);
                    Log.i("TensorFlowInferenceInterface", "Successfully loaded model from the input stream");
                    Trace.endSection();
                    return;
                }
            }
        } catch (IOException e10) {
            throw new RuntimeException("Failed to load model from the input stream", e10);
        }
    }

    private void a(String str, Tensor<?> tensor) {
        C0797a a10 = C0797a.a(str);
        this.f56846d.b(a10.f56852a, a10.f56853b, tensor);
        this.f56847e.add(str);
        this.f56848f.add(tensor);
    }

    private void c() {
        for (Tensor<?> tensor : this.f56848f) {
            tensor.close();
        }
        this.f56848f.clear();
        this.f56847e.clear();
    }

    private void d() {
        for (Tensor<?> tensor : this.f56850h) {
            tensor.close();
        }
        this.f56850h.clear();
        this.f56849g.clear();
    }

    private Tensor<?> i(String str) {
        int i10 = 0;
        for (String str2 : this.f56849g) {
            if (str2.equals(str)) {
                return this.f56850h.get(i10);
            }
            i10++;
        }
        throw new RuntimeException("Node '" + str + "' was not provided to run(), so it cannot be read");
    }

    private void j(byte[] bArr, Graph graph) {
        long currentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("importGraphDef");
        try {
            graph.k(bArr);
            Trace.endSection();
            long currentTimeMillis2 = System.currentTimeMillis();
            Log.i("TensorFlowInferenceInterface", "Model load took " + (currentTimeMillis2 - currentTimeMillis) + "ms, TensorFlow version: " + TensorFlow.version());
        } catch (IllegalArgumentException e10) {
            throw new IOException("Not a valid TensorFlow Graph serialization: " + e10.getMessage());
        }
    }

    private void k() {
        Log.i("TensorFlowInferenceInterface", "Checking to see if TensorFlow native methods are already loaded");
        try {
            new RunStats();
            Log.i("TensorFlowInferenceInterface", "TensorFlow native methods already loaded");
        } catch (UnsatisfiedLinkError unused) {
            Log.i("TensorFlowInferenceInterface", "TensorFlow native methods not found, attempting to load via tensorflow_inference");
            try {
                System.loadLibrary("tensorflow_inference");
                Log.i("TensorFlowInferenceInterface", "Successfully loaded TensorFlow native methods (RunStats error may be ignored)");
            } catch (UnsatisfiedLinkError unused2) {
                throw new RuntimeException("Native TF methods not found; check that the correct native libraries are present in the APK.");
            }
        }
    }

    public void b() {
        c();
        d();
        this.f56845c.close();
        this.f56844b.close();
        RunStats runStats = this.f56851i;
        if (runStats != null) {
            runStats.close();
        }
        this.f56851i = null;
    }

    public void e(String str, float[] fArr, long... jArr) {
        a(str, Tensor.k(jArr, FloatBuffer.wrap(fArr)));
    }

    public void f(String str, boolean[] zArr, long... jArr) {
        byte[] bArr = new byte[zArr.length];
        for (int i10 = 0; i10 < zArr.length; i10++) {
            bArr[i10] = zArr[i10] ? (byte) 1 : (byte) 0;
        }
        a(str, Tensor.d(Boolean.class, jArr, ByteBuffer.wrap(bArr)));
    }

    protected void finalize() {
        try {
            b();
        } finally {
            super.finalize();
        }
    }

    public void g(String str, FloatBuffer floatBuffer) {
        i(str).w(floatBuffer);
    }

    public void h(String str, float[] fArr) {
        g(str, FloatBuffer.wrap(fArr));
    }

    public void l(String[] strArr) {
        m(strArr, false);
    }

    public void m(String[] strArr, boolean z10) {
        n(strArr, z10, new String[0]);
    }

    public void n(String[] strArr, boolean z10, String[] strArr2) {
        d();
        for (String str : strArr) {
            this.f56849g.add(str);
            C0797a a10 = C0797a.a(str);
            this.f56846d.c(a10.f56852a, a10.f56853b);
        }
        for (String str2 : strArr2) {
            this.f56846d.a(str2);
        }
        try {
            try {
                if (z10) {
                    Session.a f10 = this.f56846d.h(RunStats.c()).f();
                    this.f56850h = f10.f49955a;
                    if (this.f56851i == null) {
                        this.f56851i = new RunStats();
                    }
                    this.f56851i.b(f10.f49956b);
                } else {
                    this.f56850h = this.f56846d.e();
                }
            } catch (RuntimeException e10) {
                Log.e("TensorFlowInferenceInterface", "Failed to run TensorFlow inference with inputs:[" + TextUtils.join(", ", this.f56847e) + "], outputs:[" + TextUtils.join(", ", this.f56849g) + b9.i.f23668e);
                throw e10;
            }
        } finally {
            c();
            this.f56846d = this.f56845c.q();
        }
    }
}
