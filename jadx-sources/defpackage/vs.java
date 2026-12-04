package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class vs extends zk2 {
    public static int O(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static List P(Object... objArr) {
        objArr.getClass();
        if (objArr.length <= 0) {
            return zc0.h;
        }
        List asList = Arrays.asList(objArr);
        asList.getClass();
        return asList;
    }

    public static List Q(Object obj) {
        return obj != null ? zk2.w(obj) : zc0.h;
    }

    public static final List R(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : zk2.w(list.get(0)) : zc0.h;
    }

    public static void S() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
