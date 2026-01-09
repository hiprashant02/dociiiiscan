package javax.mail.internet;

import javax.mail.Session;
/* loaded from: classes5.dex */
class UniqueValue {

    /* renamed from: id  reason: collision with root package name */
    private static int f47100id;

    UniqueValue() {
    }

    public static String getUniqueBoundaryValue() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("----=_Part_");
        stringBuffer.append(getUniqueId());
        stringBuffer.append("_");
        stringBuffer.append(stringBuffer.hashCode());
        stringBuffer.append('.');
        stringBuffer.append(System.currentTimeMillis());
        return stringBuffer.toString();
    }

    private static synchronized int getUniqueId() {
        int i10;
        synchronized (UniqueValue.class) {
            i10 = f47100id;
            f47100id = i10 + 1;
        }
        return i10;
    }

    public static String getUniqueMessageIDValue(Session session) {
        String str;
        InternetAddress localAddress = InternetAddress.getLocalAddress(session);
        if (localAddress != null) {
            str = localAddress.getAddress();
        } else {
            str = "javamailuser@localhost";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(stringBuffer.hashCode());
        stringBuffer.append('.');
        stringBuffer.append(getUniqueId());
        stringBuffer.append('.');
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append('.');
        stringBuffer.append("JavaMail.");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
