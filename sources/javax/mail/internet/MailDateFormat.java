package javax.mail.internet;

import java.text.FieldPosition;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
/* loaded from: classes5.dex */
public class MailDateFormat extends SimpleDateFormat {
    static boolean debug = false;
    private static final long serialVersionUID = -8148227605210628779L;
    private static TimeZone tz = TimeZone.getTimeZone("GMT");
    private static Calendar cal = new GregorianCalendar(tz);

    public MailDateFormat() {
        super("EEE, d MMM yyyy HH:mm:ss 'XXXXX' (z)", Locale.US);
    }

    private static synchronized Date ourUTC(int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        Date time;
        synchronized (MailDateFormat.class) {
            cal.clear();
            cal.setLenient(z10);
            cal.set(1, i10);
            cal.set(2, i11);
            cal.set(5, i12);
            cal.set(11, i13);
            cal.set(12, i14 + i16);
            cal.set(13, i15);
            time = cal.getTime();
        }
        return time;
    }

    private static Date parseDate(char[] cArr, ParsePosition parsePosition, boolean z10) {
        int i10;
        try {
            MailDateParser mailDateParser = new MailDateParser(cArr);
            mailDateParser.skipUntilNumber();
            int parseNumber = mailDateParser.parseNumber();
            if (!mailDateParser.skipIfChar('-')) {
                mailDateParser.skipWhiteSpace();
            }
            int parseMonth = mailDateParser.parseMonth();
            if (!mailDateParser.skipIfChar('-')) {
                mailDateParser.skipWhiteSpace();
            }
            int parseNumber2 = mailDateParser.parseNumber();
            if (parseNumber2 < 50) {
                parseNumber2 += 2000;
            } else if (parseNumber2 < 100) {
                parseNumber2 += 1900;
            }
            mailDateParser.skipWhiteSpace();
            int parseNumber3 = mailDateParser.parseNumber();
            mailDateParser.skipChar(':');
            int parseNumber4 = mailDateParser.parseNumber();
            int i11 = 0;
            if (mailDateParser.skipIfChar(':')) {
                i10 = mailDateParser.parseNumber();
            } else {
                i10 = 0;
            }
            try {
                mailDateParser.skipWhiteSpace();
                i11 = mailDateParser.parseTimeZone();
            } catch (java.text.ParseException unused) {
                if (debug) {
                    System.out.println("No timezone? : '" + new String(cArr) + "'");
                }
            }
            parsePosition.setIndex(mailDateParser.getIndex());
            return ourUTC(parseNumber2, parseMonth, parseNumber, parseNumber3, parseNumber4, i10, i11, z10);
        } catch (Exception e10) {
            if (debug) {
                System.out.println("Bad date: '" + new String(cArr) + "'");
                e10.printStackTrace();
            }
            parsePosition.setIndex(1);
            return null;
        }
    }

    @Override // java.text.SimpleDateFormat, java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        int i10;
        int length = stringBuffer.length();
        super.format(date, stringBuffer, fieldPosition);
        int i11 = length + 25;
        while (stringBuffer.charAt(i11) != 'X') {
            i11++;
        }
        ((SimpleDateFormat) this).calendar.clear();
        ((SimpleDateFormat) this).calendar.setTime(date);
        int i12 = ((SimpleDateFormat) this).calendar.get(15) + ((SimpleDateFormat) this).calendar.get(16);
        if (i12 < 0) {
            i10 = i11 + 1;
            stringBuffer.setCharAt(i11, '-');
            i12 = -i12;
        } else {
            i10 = i11 + 1;
            stringBuffer.setCharAt(i11, '+');
        }
        int i13 = (i12 / 60) / 1000;
        int i14 = i13 / 60;
        int i15 = i13 % 60;
        int i16 = i10 + 1;
        stringBuffer.setCharAt(i10, Character.forDigit(i14 / 10, 10));
        int i17 = i16 + 1;
        stringBuffer.setCharAt(i16, Character.forDigit(i14 % 10, 10));
        stringBuffer.setCharAt(i17, Character.forDigit(i15 / 10, 10));
        stringBuffer.setCharAt(i17 + 1, Character.forDigit(i15 % 10, 10));
        return stringBuffer;
    }

    @Override // java.text.SimpleDateFormat, java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        return parseDate(str.toCharArray(), parsePosition, isLenient());
    }

    @Override // java.text.DateFormat
    public void setCalendar(Calendar calendar) {
        throw new RuntimeException("Method setCalendar() shouldn't be called");
    }

    @Override // java.text.DateFormat
    public void setNumberFormat(NumberFormat numberFormat) {
        throw new RuntimeException("Method setNumberFormat() shouldn't be called");
    }
}
