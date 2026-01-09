package bg;

import java.util.ArrayList;
/* compiled from: DuplicateNameGenerator.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<String> f7672a = new ArrayList<>();

    public String a(String str) {
        if (!this.f7672a.contains(str)) {
            this.f7672a.add(str);
            return str;
        }
        int i10 = 1;
        while (true) {
            String str2 = str + " (" + i10 + ")";
            if (!this.f7672a.contains(str2)) {
                this.f7672a.add(str2);
                return str2;
            }
            i10++;
        }
    }
}
