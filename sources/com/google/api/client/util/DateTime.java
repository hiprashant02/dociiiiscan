package com.google.api.client.util;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public final class DateTime implements Serializable {
    private static final TimeZone GMT = TimeZone.getTimeZone("GMT");
    private static final Pattern RFC3339_PATTERN = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d+)?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");
    private static final long serialVersionUID = 1;
    private final boolean dateOnly;
    private final int tzShift;
    private final long value;

    public DateTime(Date date, TimeZone timeZone) {
        this(false, date.getTime(), timeZone == null ? null : Integer.valueOf(timeZone.getOffset(date.getTime()) / 60000));
    }

    private static void appendInt(StringBuilder sb2, int i10, int i11) {
        if (i10 < 0) {
            sb2.append('-');
            i10 = -i10;
        }
        int i12 = i10;
        while (i12 > 0) {
            i12 /= 10;
            i11--;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            sb2.append('0');
        }
        if (i10 != 0) {
            sb2.append(i10);
        }
    }

    public static DateTime parseRfc3339(String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        int i11;
        int i12;
        int i13;
        Integer num;
        int i14;
        Matcher matcher = RFC3339_PATTERN.matcher(str);
        if (matcher.matches()) {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2)) - 1;
            int parseInt3 = Integer.parseInt(matcher.group(3));
            if (matcher.group(4) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            String group = matcher.group(9);
            if (group != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 && !z10) {
                throw new NumberFormatException("Invalid date/time format, cannot specify time zone shift without specifying time: " + str);
            }
            if (z10) {
                int parseInt4 = Integer.parseInt(matcher.group(5));
                int parseInt5 = Integer.parseInt(matcher.group(6));
                int parseInt6 = Integer.parseInt(matcher.group(7));
                if (matcher.group(8) != null) {
                    z12 = z10;
                    i10 = (int) (Integer.parseInt(matcher.group(8).substring(1)) / Math.pow(10.0d, matcher.group(8).substring(1).length() - 3));
                    i12 = parseInt5;
                    i13 = parseInt6;
                } else {
                    z12 = z10;
                    i12 = parseInt5;
                    i13 = parseInt6;
                    i10 = 0;
                }
                i11 = parseInt4;
            } else {
                z12 = z10;
                i10 = 0;
                i11 = 0;
                i12 = 0;
                i13 = 0;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
            gregorianCalendar.set(parseInt, parseInt2, parseInt3, i11, i12, i13);
            gregorianCalendar.set(14, i10);
            long timeInMillis = gregorianCalendar.getTimeInMillis();
            if (z12 && z11) {
                if (Character.toUpperCase(group.charAt(0)) == 'Z') {
                    i14 = 0;
                } else {
                    int parseInt7 = (Integer.parseInt(matcher.group(11)) * 60) + Integer.parseInt(matcher.group(12));
                    if (matcher.group(10).charAt(0) == '-') {
                        parseInt7 = -parseInt7;
                    }
                    i14 = parseInt7;
                    timeInMillis -= i14 * 60000;
                }
                num = Integer.valueOf(i14);
            } else {
                num = null;
            }
            return new DateTime(true ^ z12, timeInMillis, num);
        }
        throw new NumberFormatException("Invalid date/time format: " + str);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DateTime)) {
            return false;
        }
        DateTime dateTime = (DateTime) obj;
        if (this.dateOnly == dateTime.dateOnly && this.value == dateTime.value && this.tzShift == dateTime.tzShift) {
            return true;
        }
        return false;
    }

    public int getTimeZoneShift() {
        return this.tzShift;
    }

    public long getValue() {
        return this.value;
    }

    public int hashCode() {
        long j10;
        long[] jArr = new long[3];
        jArr[0] = this.value;
        if (this.dateOnly) {
            j10 = 1;
        } else {
            j10 = 0;
        }
        jArr[1] = j10;
        jArr[2] = this.tzShift;
        return Arrays.hashCode(jArr);
    }

    public boolean isDateOnly() {
        return this.dateOnly;
    }

    public String toString() {
        return toStringRfc3339();
    }

    public String toStringRfc3339() {
        StringBuilder sb2 = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.setTimeInMillis(this.value + (this.tzShift * 60000));
        appendInt(sb2, gregorianCalendar.get(1), 4);
        sb2.append('-');
        appendInt(sb2, gregorianCalendar.get(2) + 1, 2);
        sb2.append('-');
        appendInt(sb2, gregorianCalendar.get(5), 2);
        if (!this.dateOnly) {
            sb2.append('T');
            appendInt(sb2, gregorianCalendar.get(11), 2);
            sb2.append(':');
            appendInt(sb2, gregorianCalendar.get(12), 2);
            sb2.append(':');
            appendInt(sb2, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                sb2.append('.');
                appendInt(sb2, gregorianCalendar.get(14), 3);
            }
            int i10 = this.tzShift;
            if (i10 == 0) {
                sb2.append('Z');
            } else {
                if (i10 > 0) {
                    sb2.append('+');
                } else {
                    sb2.append('-');
                    i10 = -i10;
                }
                appendInt(sb2, i10 / 60, 2);
                sb2.append(':');
                appendInt(sb2, i10 % 60, 2);
            }
        }
        return sb2.toString();
    }

    public DateTime(long j10) {
        this(false, j10, null);
    }

    public DateTime(Date date) {
        this(date.getTime());
    }

    public DateTime(long j10, int i10) {
        this(false, j10, Integer.valueOf(i10));
    }

    public DateTime(boolean z10, long j10, Integer num) {
        int offset;
        this.dateOnly = z10;
        this.value = j10;
        if (z10) {
            offset = 0;
        } else {
            offset = num == null ? TimeZone.getDefault().getOffset(j10) / 60000 : num.intValue();
        }
        this.tzShift = offset;
    }

    public DateTime(String str) {
        DateTime parseRfc3339 = parseRfc3339(str);
        this.dateOnly = parseRfc3339.dateOnly;
        this.value = parseRfc3339.value;
        this.tzShift = parseRfc3339.tzShift;
    }
}
