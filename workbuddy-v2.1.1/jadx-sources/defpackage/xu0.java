package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xu0 implements Iterable, n81 {
    public final String[] h;

    public xu0(String[] strArr) {
        this.h = strArr;
    }

    public final String c(String str) {
        str.getClass();
        String[] strArr = this.h;
        int length = strArr.length - 2;
        x01 x01Var = new x01(length, wu1.y(length, 0, -1), -2);
        int i = x01Var.h;
        int i2 = x01Var.i;
        int i3 = x01Var.j;
        if (i3 >= 0) {
            if (i > i2) {
                return null;
            }
        } else if (i < i2) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[i])) {
            if (i == i2) {
                return null;
            }
            i += i3;
        }
        return strArr[i + 1];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xu0) {
            return Arrays.equals(this.h, ((xu0) obj).h);
        }
        return false;
    }

    public final String h(int i) {
        return this.h[i * 2];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = new Pair(h(i), m(i));
        }
        return new e0(pairArr);
    }

    public final wu0 k() {
        wu0 wu0Var = new wu0();
        at.V(wu0Var.a, this.h);
        return wu0Var;
    }

    public final TreeMap l() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i = 0; i < size; i++) {
            String h = h(i);
            Locale locale = Locale.US;
            locale.getClass();
            if (h == null) {
                ya.v("null cannot be cast to non-null type java.lang.String");
                return null;
            }
            String lowerCase = h.toLowerCase(locale);
            lowerCase.getClass();
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(m(i));
        }
        return treeMap;
    }

    public final String m(int i) {
        return this.h[(i * 2) + 1];
    }

    public final List n(String str) {
        str.getClass();
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(h(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m(i));
            }
        }
        if (arrayList == null) {
            return zc0.h;
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        unmodifiableList.getClass();
        return unmodifiableList;
    }

    public final int size() {
        return this.h.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String h = h(i);
            String m = m(i);
            sb.append(h);
            sb.append(": ");
            if (ka3.p(h)) {
                m = "██";
            }
            sb.append(m);
            sb.append("\n");
        }
        return sb.toString();
    }
}
