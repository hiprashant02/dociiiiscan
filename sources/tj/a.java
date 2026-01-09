package tj;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
/* compiled from: ICC_Profile.java */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static HashMap<String, Integer> f53076c;

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f53077a;

    /* renamed from: b  reason: collision with root package name */
    protected int f53078b;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        f53076c = hashMap;
        hashMap.put("XYZ ", 3);
        f53076c.put("Lab ", 3);
        f53076c.put("Luv ", 3);
        f53076c.put("YCbr", 3);
        f53076c.put("Yxy ", 3);
        f53076c.put("RGB ", 3);
        f53076c.put("GRAY", 1);
        f53076c.put("HSV ", 3);
        f53076c.put("HLS ", 3);
        f53076c.put("CMYK", 4);
        f53076c.put("CMY ", 3);
        f53076c.put("2CLR", 2);
        f53076c.put("3CLR", 3);
        f53076c.put("4CLR", 4);
        f53076c.put("5CLR", 5);
        f53076c.put("6CLR", 6);
        f53076c.put("7CLR", 7);
        f53076c.put("8CLR", 8);
        f53076c.put("9CLR", 9);
        f53076c.put("ACLR", 10);
        f53076c.put("BCLR", 11);
        f53076c.put("CCLR", 12);
        f53076c.put("DCLR", 13);
        f53076c.put("ECLR", 14);
        f53076c.put("FCLR", 15);
    }

    protected a() {
    }

    public static a b(byte[] bArr) {
        int intValue;
        try {
            Integer num = f53076c.get(new String(bArr, 16, 4, "US-ASCII"));
            if (num == null) {
                intValue = 0;
            } else {
                intValue = num.intValue();
            }
            return c(bArr, intValue);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static a c(byte[] bArr, int i10) {
        int intValue;
        if (bArr.length >= 128 && bArr[36] == 97 && bArr[37] == 99 && bArr[38] == 115 && bArr[39] == 112) {
            try {
                a aVar = new a();
                aVar.f53077a = bArr;
                Integer num = f53076c.get(new String(bArr, 16, 4, "US-ASCII"));
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                aVar.f53078b = intValue;
                if (intValue == i10) {
                    return aVar;
                }
                throw new IllegalArgumentException("Invalid ICC Profile");
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException(e10);
            }
        }
        throw new IllegalArgumentException("Invalid ICC Profile");
    }

    public byte[] a() {
        return this.f53077a;
    }

    public int d() {
        return this.f53078b;
    }
}
