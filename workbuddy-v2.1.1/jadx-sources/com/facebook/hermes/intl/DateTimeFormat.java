package com.facebook.hermes.intl;

import android.icu.text.DateFormat;
import defpackage.aq1;
import defpackage.bq1;
import defpackage.cx0;
import defpackage.dx0;
import defpackage.ex0;
import defpackage.gx0;
import defpackage.hx0;
import defpackage.ix0;
import defpackage.jh1;
import defpackage.jx0;
import defpackage.kx0;
import defpackage.lx0;
import defpackage.mx0;
import defpackage.nx0;
import defpackage.oc0;
import defpackage.ox0;
import defpackage.tx2;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class DateTimeFormat {
    public final oc0 a;
    public final jh1 b;
    public final jh1 c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final String g;
    public final Object h;
    public final hx0 i;
    public final nx0 j;
    public final ex0 k;
    public final ox0 l;
    public final jx0 m;
    public final dx0 n;
    public final gx0 o;
    public final ix0 p;
    public final kx0 q;
    public final mx0 r;
    public final cx0 s;
    public final lx0 t;
    public final String u;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if ((defpackage.aq1.e("timeStyle", r44) instanceof defpackage.v21) == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DateTimeFormat(java.util.List<java.lang.String> r43, java.util.Map<java.lang.String, java.lang.Object> r44) {
        /*
            Method dump skipped, instructions count: 1845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.hermes.intl.DateTimeFormat.<init>(java.util.List, java.util.Map):void");
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < 'A' || charAt > 'Z') {
                sb.append(charAt);
            } else {
                sb.append((char) (charAt + ' '));
            }
        }
        return sb.toString();
    }

    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) {
        String str = (String) tx2.b(map, "localeMatcher", 2, bq1.b, "best fit");
        String[] strArr = new String[list.size()];
        return str.equals("best fit") ? Arrays.asList(aq1.k((String[]) list.toArray(strArr))) : Arrays.asList(aq1.N((String[]) list.toArray(strArr)));
    }

    public String format(double d) {
        return ((DateFormat) this.a.i).format(new Date((long) d));
    }

    public List<Map<String, String>> formatToParts(double d) {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator formatToCharacterIterator = ((DateFormat) this.a.i).formatToCharacterIterator(Double.valueOf(d));
        StringBuilder sb = new StringBuilder();
        for (char first = formatToCharacterIterator.first(); first != 65535; first = formatToCharacterIterator.next()) {
            sb.append(first);
            if (formatToCharacterIterator.getIndex() + 1 == formatToCharacterIterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = formatToCharacterIterator.getAttributes().keySet().iterator();
                String str = "literal";
                if (it.hasNext()) {
                    AttributedCharacterIterator.Attribute next = it.next();
                    String sb2 = sb.toString();
                    if (next == DateFormat.Field.DAY_OF_WEEK) {
                        str = "weekday";
                    } else if (next == DateFormat.Field.ERA) {
                        str = "era";
                    } else if (next == DateFormat.Field.YEAR) {
                        try {
                            Double.parseDouble(sb2);
                            str = "year";
                        } catch (NumberFormatException unused) {
                            str = "yearName";
                        }
                    } else if (next == DateFormat.Field.MONTH) {
                        str = "month";
                    } else if (next == DateFormat.Field.DAY_OF_MONTH) {
                        str = "day";
                    } else if (next == DateFormat.Field.HOUR0 || next == DateFormat.Field.HOUR1 || next == DateFormat.Field.HOUR_OF_DAY0 || next == DateFormat.Field.HOUR_OF_DAY1) {
                        str = "hour";
                    } else if (next == DateFormat.Field.MINUTE) {
                        str = "minute";
                    } else if (next == DateFormat.Field.SECOND) {
                        str = "second";
                    } else if (next == DateFormat.Field.TIME_ZONE) {
                        str = "timeZoneName";
                    } else if (next == DateFormat.Field.AM_PM) {
                        str = "dayPeriod";
                    } else if (next.toString().equals("android.icu.text.DateFormat$Field(related year)")) {
                        str = "relatedYear";
                    }
                }
                String sb3 = sb.toString();
                sb.setLength(0);
                HashMap hashMap = new HashMap();
                hashMap.put("type", str);
                hashMap.put("value", sb3);
                arrayList.add(hashMap);
            }
        }
        return arrayList;
    }

    public Map<String, Object> resolvedOptions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        jh1 jh1Var = this.c;
        jh1Var.a();
        linkedHashMap.put("locale", jh1Var.a.toLanguageTag());
        linkedHashMap.put("numberingSystem", this.g);
        linkedHashMap.put("calendar", this.e);
        linkedHashMap.put("timeZone", this.u);
        hx0 hx0Var = hx0.l;
        hx0 hx0Var2 = this.i;
        if (hx0Var2 != hx0Var) {
            linkedHashMap.put("hourCycle", hx0Var2.toString());
            if (hx0Var2 == hx0.h || hx0Var2 == hx0.i) {
                linkedHashMap.put("hour12", Boolean.TRUE);
            } else {
                linkedHashMap.put("hour12", Boolean.FALSE);
            }
        }
        nx0 nx0Var = nx0.h;
        nx0 nx0Var2 = this.j;
        if (nx0Var2 != nx0Var) {
            linkedHashMap.put("weekday", nx0Var2.toString());
        }
        ex0 ex0Var = ex0.h;
        ex0 ex0Var2 = this.k;
        if (ex0Var2 != ex0Var) {
            linkedHashMap.put("era", ex0Var2.toString());
        }
        ox0 ox0Var = ox0.h;
        ox0 ox0Var2 = this.l;
        if (ox0Var2 != ox0Var) {
            linkedHashMap.put("year", ox0Var2.toString());
        }
        jx0 jx0Var = jx0.h;
        jx0 jx0Var2 = this.m;
        if (jx0Var2 != jx0Var) {
            linkedHashMap.put("month", jx0Var2.toString());
        }
        dx0 dx0Var = dx0.h;
        dx0 dx0Var2 = this.n;
        if (dx0Var2 != dx0Var) {
            linkedHashMap.put("day", dx0Var2.toString());
        }
        gx0 gx0Var = gx0.h;
        gx0 gx0Var2 = this.o;
        if (gx0Var2 != gx0Var) {
            linkedHashMap.put("hour", gx0Var2.toString());
        }
        ix0 ix0Var = ix0.h;
        ix0 ix0Var2 = this.p;
        if (ix0Var2 != ix0Var) {
            linkedHashMap.put("minute", ix0Var2.toString());
        }
        kx0 kx0Var = kx0.h;
        kx0 kx0Var2 = this.q;
        if (kx0Var2 != kx0Var) {
            linkedHashMap.put("second", kx0Var2.toString());
        }
        mx0 mx0Var = mx0.h;
        mx0 mx0Var2 = this.r;
        if (mx0Var2 != mx0Var) {
            linkedHashMap.put("timeZoneName", mx0Var2.toString());
        }
        cx0 cx0Var = cx0.h;
        cx0 cx0Var2 = this.s;
        if (cx0Var2 != cx0Var) {
            linkedHashMap.put("dateStyle", cx0Var2.toString());
        }
        lx0 lx0Var = lx0.h;
        lx0 lx0Var2 = this.t;
        if (lx0Var2 != lx0Var) {
            linkedHashMap.put("timeStyle", lx0Var2.toString());
        }
        return linkedHashMap;
    }
}
