package m8;

import com.cv.lufick.common.model.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PDFFileModel.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public p f48778a;

    /* renamed from: b  reason: collision with root package name */
    public File f48779b;

    /* renamed from: c  reason: collision with root package name */
    public int f48780c = 1;

    public c(File file) {
        this.f48779b = file;
    }

    public static ArrayList<File> a(ArrayList<c> arrayList) {
        ArrayList<File> arrayList2 = new ArrayList<>();
        if (arrayList != null) {
            Iterator<c> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().f48779b);
            }
        }
        return arrayList2;
    }

    public static ArrayList<String> b(ArrayList<c> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        if (arrayList != null) {
            Iterator<c> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().f48779b.getAbsolutePath());
            }
        }
        return arrayList2;
    }

    public static int c(ArrayList<c> arrayList) {
        Iterator<c> it2 = arrayList.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            i10 += it2.next().f48780c;
        }
        return i10;
    }

    public c(p pVar, File file) {
        this.f48779b = file;
        this.f48778a = pVar;
    }
}
