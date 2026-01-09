package jm;

import com.box.androidsdk.content.models.BoxItem;
import com.google.android.gms.ads.RequestConfiguration;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectorySlice;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import em.e;
import im.d;
import java.util.Hashtable;
import km.z;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class b extends a {
    public static final q A;
    public static final q B;
    public static final q C;
    public static final q D;
    public static final q E;
    public static final q F;
    public static final q G;
    public static final q H;
    public static final q I;
    public static final q J;
    public static final q K;
    public static final q L;
    public static final q M;
    public static final q N;
    private static final Hashtable O;
    private static final Hashtable P;
    public static final d Q;

    /* renamed from: c  reason: collision with root package name */
    public static final q f47274c;

    /* renamed from: d  reason: collision with root package name */
    public static final q f47275d;

    /* renamed from: e  reason: collision with root package name */
    public static final q f47276e;

    /* renamed from: f  reason: collision with root package name */
    public static final q f47277f;

    /* renamed from: g  reason: collision with root package name */
    public static final q f47278g;

    /* renamed from: h  reason: collision with root package name */
    public static final q f47279h;

    /* renamed from: i  reason: collision with root package name */
    public static final q f47280i;

    /* renamed from: j  reason: collision with root package name */
    public static final q f47281j;

    /* renamed from: k  reason: collision with root package name */
    public static final q f47282k;

    /* renamed from: l  reason: collision with root package name */
    public static final q f47283l;

    /* renamed from: m  reason: collision with root package name */
    public static final q f47284m;

    /* renamed from: n  reason: collision with root package name */
    public static final q f47285n;

    /* renamed from: o  reason: collision with root package name */
    public static final q f47286o;

    /* renamed from: p  reason: collision with root package name */
    public static final q f47287p;

    /* renamed from: q  reason: collision with root package name */
    public static final q f47288q;

    /* renamed from: r  reason: collision with root package name */
    public static final q f47289r;

    /* renamed from: s  reason: collision with root package name */
    public static final q f47290s;

    /* renamed from: t  reason: collision with root package name */
    public static final q f47291t;

    /* renamed from: u  reason: collision with root package name */
    public static final q f47292u;

    /* renamed from: v  reason: collision with root package name */
    public static final q f47293v;

    /* renamed from: w  reason: collision with root package name */
    public static final q f47294w;

    /* renamed from: x  reason: collision with root package name */
    public static final q f47295x;

    /* renamed from: y  reason: collision with root package name */
    public static final q f47296y;

    /* renamed from: z  reason: collision with root package name */
    public static final q f47297z;

    /* renamed from: b  reason: collision with root package name */
    protected final Hashtable f47299b = a.e(O);

    /* renamed from: a  reason: collision with root package name */
    protected final Hashtable f47298a = a.e(P);

    static {
        q z10 = new q("2.5.4.6").z();
        f47274c = z10;
        q z11 = new q("2.5.4.10").z();
        f47275d = z11;
        q z12 = new q("2.5.4.11").z();
        f47276e = z12;
        q z13 = new q("2.5.4.12").z();
        f47277f = z13;
        q z14 = new q("2.5.4.3").z();
        f47278g = z14;
        f47279h = new q("2.5.4.5").z();
        q z15 = new q("2.5.4.9").z();
        f47280i = z15;
        q z16 = new q("2.5.4.5").z();
        f47281j = z16;
        q z17 = new q("2.5.4.7").z();
        f47282k = z17;
        q z18 = new q("2.5.4.8").z();
        f47283l = z18;
        q z19 = new q("2.5.4.4").z();
        f47284m = z19;
        q z20 = new q("2.5.4.42").z();
        f47285n = z20;
        q z21 = new q("2.5.4.43").z();
        f47286o = z21;
        q z22 = new q("2.5.4.44").z();
        f47287p = z22;
        q z23 = new q("2.5.4.45").z();
        f47288q = z23;
        q z24 = new q("2.5.4.13").z();
        f47289r = z24;
        q z25 = new q("2.5.4.15").z();
        f47290s = z25;
        q z26 = new q("2.5.4.17").z();
        f47291t = z26;
        q z27 = new q("2.5.4.46").z();
        f47292u = z27;
        q z28 = new q("2.5.4.65").z();
        f47293v = z28;
        q z29 = new q("2.5.4.72").z();
        f47294w = z29;
        q z30 = new q("1.3.6.1.5.5.7.9.1").z();
        f47295x = z30;
        q z31 = new q("1.3.6.1.5.5.7.9.2").z();
        f47296y = z31;
        q z32 = new q("1.3.6.1.5.5.7.9.3").z();
        f47297z = z32;
        q z33 = new q("1.3.6.1.5.5.7.9.4").z();
        A = z33;
        q z34 = new q("1.3.6.1.5.5.7.9.5").z();
        B = z34;
        q z35 = new q("1.3.36.8.3.14").z();
        C = z35;
        q z36 = new q("2.5.4.16").z();
        D = z36;
        E = new q("2.5.4.54").z();
        q qVar = z.f47981g;
        F = qVar;
        q qVar2 = z.f47982h;
        G = qVar2;
        q qVar3 = z.f47983i;
        H = qVar3;
        q qVar4 = e.f42194a0;
        I = qVar4;
        q qVar5 = e.f42197b0;
        J = qVar5;
        q qVar6 = e.f42215h0;
        K = qVar6;
        L = qVar4;
        q qVar7 = new q("0.9.2342.19200300.100.1.25");
        M = qVar7;
        q qVar8 = new q("0.9.2342.19200300.100.1.1");
        N = qVar8;
        Hashtable hashtable = new Hashtable();
        O = hashtable;
        Hashtable hashtable2 = new Hashtable();
        P = hashtable2;
        hashtable.put(z10, "C");
        hashtable.put(z11, "O");
        hashtable.put(z13, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        hashtable.put(z12, "OU");
        hashtable.put(z14, "CN");
        hashtable.put(z17, "L");
        hashtable.put(z18, "ST");
        hashtable.put(z16, "SERIALNUMBER");
        hashtable.put(qVar4, "E");
        hashtable.put(qVar7, "DC");
        hashtable.put(qVar8, "UID");
        hashtable.put(z15, "STREET");
        hashtable.put(z19, "SURNAME");
        hashtable.put(z20, "GIVENNAME");
        hashtable.put(z21, "INITIALS");
        hashtable.put(z22, "GENERATION");
        hashtable.put(z24, "DESCRIPTION");
        hashtable.put(z29, "ROLE");
        hashtable.put(qVar6, "unstructuredAddress");
        hashtable.put(qVar5, "unstructuredName");
        hashtable.put(z23, "UniqueIdentifier");
        hashtable.put(z27, "DN");
        hashtable.put(z28, "Pseudonym");
        hashtable.put(z36, "PostalAddress");
        hashtable.put(z35, "NameAtBirth");
        hashtable.put(z33, "CountryOfCitizenship");
        hashtable.put(z34, "CountryOfResidence");
        hashtable.put(z32, "Gender");
        hashtable.put(z31, "PlaceOfBirth");
        hashtable.put(z30, "DateOfBirth");
        hashtable.put(z26, "PostalCode");
        hashtable.put(z25, "BusinessCategory");
        hashtable.put(qVar, "TelephoneNumber");
        hashtable.put(qVar2, "Name");
        hashtable.put(qVar3, "organizationIdentifier");
        hashtable2.put("c", z10);
        hashtable2.put("o", z11);
        hashtable2.put("t", z13);
        hashtable2.put("ou", z12);
        hashtable2.put("cn", z14);
        hashtable2.put("l", z17);
        hashtable2.put("st", z18);
        hashtable2.put("sn", z19);
        hashtable2.put("serialnumber", z16);
        hashtable2.put("street", z15);
        hashtable2.put("emailaddress", qVar4);
        hashtable2.put(AzureActiveDirectorySlice.DC_PARAMETER, qVar7);
        hashtable2.put("e", qVar4);
        hashtable2.put("uid", qVar8);
        hashtable2.put("surname", z19);
        hashtable2.put("givenname", z20);
        hashtable2.put("initials", z21);
        hashtable2.put("generation", z22);
        hashtable2.put(BoxItem.FIELD_DESCRIPTION, z24);
        hashtable2.put("role", z29);
        hashtable2.put("unstructuredaddress", qVar6);
        hashtable2.put("unstructuredname", qVar5);
        hashtable2.put("uniqueidentifier", z23);
        hashtable2.put("dn", z27);
        hashtable2.put("pseudonym", z28);
        hashtable2.put("postaladdress", z36);
        hashtable2.put("nameatbirth", z35);
        hashtable2.put("countryofcitizenship", z33);
        hashtable2.put("countryofresidence", z34);
        hashtable2.put(IDToken.GENDER, z32);
        hashtable2.put("placeofbirth", z31);
        hashtable2.put("dateofbirth", z30);
        hashtable2.put("postalcode", z26);
        hashtable2.put("businesscategory", z25);
        hashtable2.put("telephonenumber", qVar);
        hashtable2.put("name", qVar2);
        hashtable2.put("organizationidentifier", qVar3);
        Q = new b();
    }

    protected b() {
    }

    @Override // im.d
    public String b(im.c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        for (im.b bVar : cVar.j()) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append(',');
            }
            c.a(stringBuffer, bVar, this.f47299b);
        }
        return stringBuffer.toString();
    }
}
