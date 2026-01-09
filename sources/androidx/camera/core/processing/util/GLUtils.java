package androidx.camera.core.processing.util;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.b0;
import androidx.camera.core.n1;
import androidx.core.util.i;
import com.google.firebase.crashlytics.internal.common.IdManager;
import f0.c0;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public final class GLUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f3256a = {12344};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f3257b = {12445, 13632, 12344};

    /* renamed from: c  reason: collision with root package name */
    public static final String f3258c;

    /* renamed from: d  reason: collision with root package name */
    public static final String f3259d;

    /* renamed from: e  reason: collision with root package name */
    private static final c0 f3260e;

    /* renamed from: f  reason: collision with root package name */
    private static final c0 f3261f;

    /* renamed from: g  reason: collision with root package name */
    private static final c0 f3262g;

    /* renamed from: h  reason: collision with root package name */
    public static final float[] f3263h;

    /* renamed from: i  reason: collision with root package name */
    public static final FloatBuffer f3264i;

    /* renamed from: j  reason: collision with root package name */
    public static final float[] f3265j;

    /* renamed from: k  reason: collision with root package name */
    public static final FloatBuffer f3266k;

    /* renamed from: l  reason: collision with root package name */
    public static final h0.f f3267l;

    /* loaded from: classes.dex */
    public enum InputFormat {
        UNKNOWN,
        DEFAULT,
        YUV
    }

    /* loaded from: classes.dex */
    class a implements c0 {
        a() {
        }

        @Override // f0.c0
        public String a(String str, String str2) {
            return String.format(Locale.US, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nvoid main() {\n    vec4 src = texture2D(%s, %s);\n    gl_FragColor = vec4(src.rgb, src.a * uAlphaScale);\n}\n", str2, str, str, str2);
        }
    }

    /* loaded from: classes.dex */
    class b implements c0 {
        b() {
        }

        @Override // f0.c0
        public String a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvoid main() {\n  vec4 src = texture(%s, %s);\n  outColor = vec4(src.rgb, src.a * uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* loaded from: classes.dex */
    class c implements c0 {
        c() {
        }

        @Override // f0.c0
        public String a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorMat = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(%s, %s).xyz;\n  vec3 srcRgb = yuvToRgb(srcYuv);\n  outColor = vec4(srcRgb, uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* loaded from: classes.dex */
    public static class d extends e {
        public d() {
            super("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e {

        /* renamed from: a  reason: collision with root package name */
        protected int f3268a;

        /* renamed from: b  reason: collision with root package name */
        protected int f3269b = -1;

        /* renamed from: c  reason: collision with root package name */
        protected int f3270c = -1;

        /* renamed from: d  reason: collision with root package name */
        protected int f3271d = -1;

        /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected e(java.lang.String r7, java.lang.String r8) {
            /*
                r6 = this;
                java.lang.String r0 = "glAttachShader"
                r6.<init>()
                r1 = -1
                r6.f3269b = r1
                r6.f3270c = r1
                r6.f3271d = r1
                r2 = 35633(0x8b31, float:4.9932E-41)
                int r7 = androidx.camera.core.processing.util.GLUtils.y(r2, r7)     // Catch: java.lang.IllegalArgumentException -> L6f java.lang.IllegalStateException -> L71
                r2 = 35632(0x8b30, float:4.9931E-41)
                int r8 = androidx.camera.core.processing.util.GLUtils.y(r2, r8)     // Catch: java.lang.IllegalArgumentException -> L6a java.lang.IllegalStateException -> L6c
                int r2 = android.opengl.GLES20.glCreateProgram()     // Catch: java.lang.IllegalArgumentException -> L65 java.lang.IllegalStateException -> L67
                java.lang.String r3 = "glCreateProgram"
                androidx.camera.core.processing.util.GLUtils.g(r3)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                android.opengl.GLES20.glAttachShader(r2, r7)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                androidx.camera.core.processing.util.GLUtils.g(r0)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                android.opengl.GLES20.glAttachShader(r2, r8)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                androidx.camera.core.processing.util.GLUtils.g(r0)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                android.opengl.GLES20.glLinkProgram(r2)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                r0 = 1
                int[] r3 = new int[r0]     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                r4 = 35714(0x8b82, float:5.0046E-41)
                r5 = 0
                android.opengl.GLES20.glGetProgramiv(r2, r4, r3, r5)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                r3 = r3[r5]     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                if (r3 != r0) goto L46
                r6.f3268a = r2     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                r6.c()
                return
            L46:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                r3.<init>()     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                java.lang.String r4 = "Could not link program: "
                r3.append(r4)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                java.lang.String r4 = android.opengl.GLES20.glGetProgramInfoLog(r2)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                r3.append(r4)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                java.lang.String r3 = r3.toString()     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                r0.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
                throw r0     // Catch: java.lang.IllegalArgumentException -> L61 java.lang.IllegalStateException -> L63
            L61:
                r0 = move-exception
                goto L75
            L63:
                r0 = move-exception
                goto L75
            L65:
                r0 = move-exception
                goto L68
            L67:
                r0 = move-exception
            L68:
                r2 = r1
                goto L75
            L6a:
                r0 = move-exception
                goto L6d
            L6c:
                r0 = move-exception
            L6d:
                r8 = r1
                goto L74
            L6f:
                r0 = move-exception
                goto L72
            L71:
                r0 = move-exception
            L72:
                r7 = r1
                r8 = r7
            L74:
                r2 = r8
            L75:
                if (r7 == r1) goto L7a
                android.opengl.GLES20.glDeleteShader(r7)
            L7a:
                if (r8 == r1) goto L7f
                android.opengl.GLES20.glDeleteShader(r8)
            L7f:
                if (r2 == r1) goto L84
                android.opengl.GLES20.glDeleteProgram(r2)
            L84:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.processing.util.GLUtils.e.<init>(java.lang.String, java.lang.String):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            int glGetAttribLocation = GLES20.glGetAttribLocation(this.f3268a, "aPosition");
            this.f3271d = glGetAttribLocation;
            GLUtils.j(glGetAttribLocation, "aPosition");
            int glGetUniformLocation = GLES20.glGetUniformLocation(this.f3268a, "uTransMatrix");
            this.f3269b = glGetUniformLocation;
            GLUtils.j(glGetUniformLocation, "uTransMatrix");
            int glGetUniformLocation2 = GLES20.glGetUniformLocation(this.f3268a, "uAlphaScale");
            this.f3270c = glGetUniformLocation2;
            GLUtils.j(glGetUniformLocation2, "uAlphaScale");
        }

        public void b() {
            GLES20.glDeleteProgram(this.f3268a);
        }

        public void d(float f10) {
            GLES20.glUniform1f(this.f3270c, f10);
            GLUtils.g("glUniform1f");
        }

        public void e(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f3269b, 1, false, fArr, 0);
            GLUtils.g("glUniformMatrix4fv");
        }

        public void f() {
            GLES20.glUseProgram(this.f3268a);
            GLUtils.g("glUseProgram");
            GLES20.glEnableVertexAttribArray(this.f3271d);
            GLUtils.g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f3271d, 2, 5126, false, 0, (Buffer) GLUtils.f3264i);
            GLUtils.g("glVertexAttribPointer");
            e(GLUtils.l());
            d(1.0f);
        }
    }

    /* loaded from: classes.dex */
    public static class f extends e {

        /* renamed from: e  reason: collision with root package name */
        private int f3272e;

        /* renamed from: f  reason: collision with root package name */
        private int f3273f;

        /* renamed from: g  reason: collision with root package name */
        private int f3274g;

        public f(b0 b0Var, InputFormat inputFormat) {
            this(b0Var, g(b0Var, inputFormat));
        }

        private void c() {
            c();
            int glGetUniformLocation = GLES20.glGetUniformLocation(this.f3268a, "sTexture");
            this.f3272e = glGetUniformLocation;
            GLUtils.j(glGetUniformLocation, "sTexture");
            int glGetAttribLocation = GLES20.glGetAttribLocation(this.f3268a, "aTextureCoord");
            this.f3274g = glGetAttribLocation;
            GLUtils.j(glGetAttribLocation, "aTextureCoord");
            int glGetUniformLocation2 = GLES20.glGetUniformLocation(this.f3268a, "uTexMatrix");
            this.f3273f = glGetUniformLocation2;
            GLUtils.j(glGetUniformLocation2, "uTexMatrix");
        }

        private static c0 g(b0 b0Var, InputFormat inputFormat) {
            boolean z10;
            if (!b0Var.d()) {
                return GLUtils.f3260e;
            }
            if (inputFormat != InputFormat.UNKNOWN) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.b(z10, "No default sampler shader available for" + inputFormat);
            return inputFormat == InputFormat.YUV ? GLUtils.f3262g : GLUtils.f3261f;
        }

        @Override // androidx.camera.core.processing.util.GLUtils.e
        public void f() {
            super.f();
            GLES20.glUniform1i(this.f3272e, 0);
            GLES20.glEnableVertexAttribArray(this.f3274g);
            GLUtils.g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f3274g, 2, 5126, false, 0, (Buffer) GLUtils.f3266k);
            GLUtils.g("glVertexAttribPointer");
        }

        public void h(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f3273f, 1, false, fArr, 0);
            GLUtils.g("glUniformMatrix4fv");
        }

        public f(b0 b0Var, c0 c0Var) {
            super(b0Var.d() ? GLUtils.f3259d : GLUtils.f3258c, GLUtils.v(c0Var));
            this.f3272e = -1;
            this.f3273f = -1;
            this.f3274g = -1;
            c();
        }
    }

    static {
        Locale locale = Locale.US;
        f3258c = String.format(locale, "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f3259d = String.format(locale, "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 %s;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f3260e = new a();
        f3261f = new b();
        f3262g = new c();
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        f3263h = fArr;
        f3264i = m(fArr);
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        f3265j = fArr2;
        f3266k = m(fArr2);
        f3267l = h0.f.d(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    public static void e(String str) {
        try {
            f(str);
        } catch (IllegalStateException e10) {
            n1.d("GLUtils", e10.toString(), e10);
        }
    }

    public static void f(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(eglGetError));
    }

    public static void g(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return;
        }
        throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(glGetError));
    }

    public static void h(Thread thread) {
        boolean z10;
        if (thread == Thread.currentThread()) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.j(z10, "Method call must be called on the GL thread.");
    }

    public static void i(AtomicBoolean atomicBoolean, boolean z10) {
        boolean z11;
        String str;
        if (z10 == atomicBoolean.get()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10) {
            str = "OpenGlRenderer is not initialized";
        } else {
            str = "OpenGlRenderer is already initialized";
        }
        i.j(z11, str);
    }

    public static void j(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalStateException("Unable to locate '" + str + "' in program");
    }

    public static int[] k(String str, b0 b0Var) {
        int[] iArr = f3256a;
        if (b0Var.b() == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return f3257b;
            }
            n1.l("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
            return iArr;
        }
        return iArr;
    }

    public static float[] l() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    public static FloatBuffer m(float[] fArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        return asFloatBuffer;
    }

    public static EGLSurface n(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i10, 12374, i11, 12344}, 0);
        f("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface != null) {
            return eglCreatePbufferSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static Map<InputFormat, e> o(b0 b0Var, Map<InputFormat, c0> map) {
        InputFormat[] values;
        Object fVar;
        InputFormat inputFormat;
        boolean z10;
        HashMap hashMap = new HashMap();
        for (InputFormat inputFormat2 : InputFormat.values()) {
            c0 c0Var = map.get(inputFormat2);
            if (c0Var != null) {
                fVar = new f(b0Var, c0Var);
            } else if (inputFormat2 != InputFormat.YUV && inputFormat2 != (inputFormat = InputFormat.DEFAULT)) {
                if (inputFormat2 == InputFormat.UNKNOWN) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i.j(z10, "Unhandled input format: " + inputFormat2);
                if (b0Var.d()) {
                    fVar = new d();
                } else {
                    c0 c0Var2 = map.get(inputFormat);
                    if (c0Var2 != null) {
                        fVar = new f(b0Var, c0Var2);
                    } else {
                        fVar = new f(b0Var, inputFormat);
                    }
                }
            } else {
                fVar = new f(b0Var, inputFormat2);
            }
            Log.d("GLUtils", "Shader program for input format " + inputFormat2 + " created: " + fVar);
            hashMap.put(inputFormat2, fVar);
        }
        return hashMap;
    }

    public static int p() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        g("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        g("glBindTexture " + i10);
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        g("glTexParameter");
        return i10;
    }

    public static EGLSurface q(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        f("eglCreateWindowSurface");
        if (eglCreateWindowSurface != null) {
            return eglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static void r(int i10) {
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        g("glDeleteFramebuffers");
    }

    public static void s(int i10) {
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        g("glDeleteTextures");
    }

    public static int t() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        g("glGenFramebuffers");
        return iArr[0];
    }

    public static int u() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        g("glGenTextures");
        return iArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String v(c0 c0Var) {
        try {
            String a10 = c0Var.a("sTexture", "vTextureCoord");
            if (a10 != null && a10.contains("vTextureCoord") && a10.contains("sTexture")) {
                return a10;
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th2) {
            if (th2 instanceof IllegalArgumentException) {
                throw th2;
            }
            throw new IllegalArgumentException("Unable retrieve fragment shader source", th2);
        }
    }

    public static String w() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (matcher.find()) {
            return ((String) i.g(matcher.group(1))) + "." + ((String) i.g(matcher.group(2)));
        }
        return IdManager.DEFAULT_VERSION_NAME;
    }

    public static Size x(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        return new Size(z(eGLDisplay, eGLSurface, 12375), z(eGLDisplay, eGLSurface, 12374));
    }

    public static int y(int i10, String str) {
        int glCreateShader = GLES20.glCreateShader(i10);
        g("glCreateShader type=" + i10);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        n1.l("GLUtils", "Could not compile shader: " + str);
        GLES20.glDeleteShader(glCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + ":" + GLES20.glGetShaderInfoLog(glCreateShader));
    }

    public static int z(EGLDisplay eGLDisplay, EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i10, iArr, 0);
        return iArr[0];
    }
}
