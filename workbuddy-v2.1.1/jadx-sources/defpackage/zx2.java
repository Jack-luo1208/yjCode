package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class zx2 extends f00 {
    public static String s0(String str) {
        int i;
        Comparable comparable;
        String str2;
        List P0 = yx2.P0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : P0) {
            if (!yx2.M0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            int length = str3.length();
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (!pa3.U(str3.charAt(i))) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                i = str3.length();
            }
            arrayList2.add(Integer.valueOf(i));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        P0.size();
        int size = P0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : P0) {
            int i2 = i + 1;
            if (i < 0) {
                vs.S();
                throw null;
            }
            String str4 = (String) obj2;
            if ((i == 0 || i == size) && yx2.M0(str4)) {
                str2 = null;
            } else {
                str4.getClass();
                if (intValue < 0) {
                    ya.f(st2.g("Requested character count ", intValue, " is less than zero."));
                    return null;
                }
                int length3 = str4.length();
                if (intValue <= length3) {
                    length3 = intValue;
                }
                str2 = str4.substring(length3);
            }
            if (str2 != null) {
                arrayList3.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length2);
        us.n0(arrayList3, sb, "\n", null, null, null, 124);
        return sb.toString();
    }

    public static String t0(String str) {
        if (yx2.M0("|")) {
            ya.i("marginPrefix must be non-blank string.");
            return null;
        }
        List P0 = yx2.P0(str);
        int length = str.length();
        P0.size();
        int size = P0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : P0) {
            int i2 = i + 1;
            if (i < 0) {
                vs.S();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && yx2.M0(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!pa3.U(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String substring = (i3 != -1 && gy2.C0(i3, str2, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (substring != null) {
                    str2 = substring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        us.n0(arrayList, sb, "\n", null, null, null, 124);
        return sb.toString();
    }
}
