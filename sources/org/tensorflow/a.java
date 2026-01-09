package org.tensorflow;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NativeLibrary.java */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f49969a;

    static {
        boolean z10;
        if (System.getProperty("org.tensorflow.NativeLibrary.DEBUG") != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        f49969a = z10;
    }

    private a() {
    }

    private static String a() {
        String lowerCase = System.getProperty("os.arch").toLowerCase();
        if (lowerCase.equals("amd64")) {
            return "x86_64";
        }
        return lowerCase;
    }

    private static long b(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            byte[] bArr = new byte[1048576];
            long j10 = 0;
            while (true) {
                int read = inputStream.read(bArr);
                if (read >= 0) {
                    fileOutputStream.write(bArr, 0, read);
                    j10 += read;
                } else {
                    return j10;
                }
            }
        } finally {
            fileOutputStream.close();
            inputStream.close();
        }
    }

    private static File c() {
        File file = new File(System.getProperty("java.io.tmpdir"));
        String str = "tensorflow_native_libraries-" + System.currentTimeMillis() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR;
        for (int i10 = 0; i10 < 1000; i10++) {
            File file2 = new File(file, str + i10);
            if (file2.mkdir()) {
                return file2;
            }
        }
        throw new IllegalStateException("Could not create a temporary directory (tried to make " + str + "*) to extract TensorFlow native libraries.");
    }

    private static String d(InputStream inputStream, String str, String str2) {
        File file = new File(str2, str);
        file.deleteOnExit();
        String file2 = file.toString();
        g("extracting native library to: " + file2);
        g(String.format("copied %d bytes to %s", Long.valueOf(b(inputStream, file)), file2));
        return file2;
    }

    private static boolean e() {
        try {
            TensorFlow.version();
            g("isLoaded: true");
            return true;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public static void f() {
        if (!e() && !k()) {
            String mapLibraryName = System.mapLibraryName("tensorflow_jni");
            String h10 = h(mapLibraryName);
            g("jniResourceName: " + h10);
            InputStream resourceAsStream = a.class.getClassLoader().getResourceAsStream(h10);
            String i10 = i(System.mapLibraryName("tensorflow_framework"));
            String h11 = h(i10);
            g("frameworkResourceName: " + h11);
            InputStream resourceAsStream2 = a.class.getClassLoader().getResourceAsStream(h11);
            if (resourceAsStream != null) {
                try {
                    File c10 = c();
                    c10.deleteOnExit();
                    String file = c10.toString();
                    if (resourceAsStream2 != null) {
                        d(resourceAsStream2, i10, file);
                    } else {
                        g(h11 + " not found. This is fine assuming " + h10 + " is not built to depend on it.");
                    }
                    System.load(d(resourceAsStream, mapLibraryName, file));
                    return;
                } catch (IOException e10) {
                    throw new UnsatisfiedLinkError(String.format("Unable to extract native library into a temporary file (%s)", e10.toString()));
                }
            }
            throw new UnsatisfiedLinkError(String.format("Cannot find TensorFlow native library for OS: %s, architecture: %s. See https://github.com/tensorflow/tensorflow/tree/master/tensorflow/java/README.md for possible solutions (such as building the library from source). Additional information on attempts to find the native library can be obtained by adding org.tensorflow.NativeLibrary.DEBUG=1 to the system properties of the JVM.", j(), a()));
        }
    }

    private static void g(String str) {
        if (f49969a) {
            PrintStream printStream = System.err;
            printStream.println("org.tensorflow.NativeLibrary: " + str);
        }
    }

    private static String h(String str) {
        return "org/tensorflow/native/" + String.format("%s-%s/", j(), a()) + str;
    }

    private static String i(String str) {
        if (!System.getProperty("os.name").contains("OS X")) {
            return str;
        }
        if (a.class.getClassLoader().getResource(h(str)) != null) {
            return str;
        }
        if (!str.endsWith(".dylib")) {
            return str;
        }
        return str.substring(0, str.length() - 6) + ".so";
    }

    private static String j() {
        String lowerCase = System.getProperty("os.name").toLowerCase();
        if (lowerCase.contains("linux")) {
            return "linux";
        }
        if (lowerCase.contains("os x") || lowerCase.contains("darwin")) {
            return "darwin";
        }
        if (lowerCase.contains("windows")) {
            return "windows";
        }
        return lowerCase.replaceAll("\\s", "");
    }

    private static boolean k() {
        try {
            System.loadLibrary("tensorflow_jni");
            return true;
        } catch (UnsatisfiedLinkError e10) {
            g("tryLoadLibraryFailed: " + e10.getMessage());
            return false;
        }
    }
}
