package hk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import jk.l;
import kotlin.jvm.internal.r;
import xj.e0;
/* compiled from: ReadWrite.kt */
/* loaded from: classes5.dex */
public final class k {
    public static final long b(Reader reader, Writer out, int i10) {
        r.g(reader, "<this>");
        r.g(out, "out");
        char[] cArr = new char[i10];
        int read = reader.read(cArr);
        long j10 = 0;
        while (read >= 0) {
            out.write(cArr, 0, read);
            j10 += read;
            read = reader.read(cArr);
        }
        return j10;
    }

    public static /* synthetic */ long c(Reader reader, Writer writer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = UserMetadata.MAX_INTERNAL_KEY_SIZE;
        }
        return b(reader, writer, i10);
    }

    public static final void d(Reader reader, l<? super String, e0> action) {
        BufferedReader bufferedReader;
        r.g(reader, "<this>");
        r.g(action, "action");
        if (reader instanceof BufferedReader) {
            bufferedReader = (BufferedReader) reader;
        } else {
            bufferedReader = new BufferedReader(reader, UserMetadata.MAX_INTERNAL_KEY_SIZE);
        }
        try {
            for (String str : e(bufferedReader)) {
                action.invoke(str);
            }
            e0 e0Var = e0.f54843a;
            b.a(bufferedReader, null);
        } finally {
        }
    }

    public static final qk.d<String> e(BufferedReader bufferedReader) {
        qk.d<String> d10;
        r.g(bufferedReader, "<this>");
        d10 = qk.j.d(new i(bufferedReader));
        return d10;
    }

    public static final List<String> f(Reader reader) {
        r.g(reader, "<this>");
        ArrayList arrayList = new ArrayList();
        d(reader, new j(arrayList));
        return arrayList;
    }

    public static final e0 g(ArrayList arrayList, String it2) {
        r.g(it2, "it");
        arrayList.add(it2);
        return e0.f54843a;
    }

    public static final String h(Reader reader) {
        r.g(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        c(reader, stringWriter, 0, 2, null);
        String stringWriter2 = stringWriter.toString();
        r.f(stringWriter2, "toString(...)");
        return stringWriter2;
    }
}
