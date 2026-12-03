package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h61 implements hp1 {
    public static final List k;
    public final String[] h;
    public final Set i;
    public final ArrayList j;

    static {
        String o0 = us.o0(vs.P('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List P = vs.P(o0.concat("/Any"), o0.concat("/Nothing"), o0.concat("/Unit"), o0.concat("/Throwable"), o0.concat("/Number"), o0.concat("/Byte"), o0.concat("/Double"), o0.concat("/Float"), o0.concat("/Int"), o0.concat("/Long"), o0.concat("/Short"), o0.concat("/Boolean"), o0.concat("/Char"), o0.concat("/CharSequence"), o0.concat("/String"), o0.concat("/Comparable"), o0.concat("/Enum"), o0.concat("/Array"), o0.concat("/ByteArray"), o0.concat("/DoubleArray"), o0.concat("/FloatArray"), o0.concat("/IntArray"), o0.concat("/LongArray"), o0.concat("/ShortArray"), o0.concat("/BooleanArray"), o0.concat("/CharArray"), o0.concat("/Cloneable"), o0.concat("/Annotation"), o0.concat("/collections/Iterable"), o0.concat("/collections/MutableIterable"), o0.concat("/collections/Collection"), o0.concat("/collections/MutableCollection"), o0.concat("/collections/List"), o0.concat("/collections/MutableList"), o0.concat("/collections/Set"), o0.concat("/collections/MutableSet"), o0.concat("/collections/Map"), o0.concat("/collections/MutableMap"), o0.concat("/collections/Map.Entry"), o0.concat("/collections/MutableMap.MutableEntry"), o0.concat("/collections/Iterator"), o0.concat("/collections/MutableIterator"), o0.concat("/collections/ListIterator"), o0.concat("/collections/MutableListIterator"));
        k = P;
        oc L0 = us.L0(P);
        int j0 = uj1.j0(ws.T(L0));
        if (j0 < 16) {
            j0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0);
        Iterator it = L0.iterator();
        while (true) {
            pa0 pa0Var = (pa0) it;
            if (!pa0Var.i.hasNext()) {
                return;
            }
            uz0 uz0Var = (uz0) pa0Var.next();
            linkedHashMap.put((String) uz0Var.b, Integer.valueOf(uz0Var.a));
        }
    }

    public h61(a71 a71Var, String[] strArr) {
        strArr.getClass();
        List list = a71Var.j;
        Set K0 = list.isEmpty() ? dd0.h : us.K0(list);
        List<z61> list2 = a71Var.i;
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (z61 z61Var : list2) {
            int i = z61Var.j;
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(z61Var);
            }
        }
        arrayList.trimToSize();
        this.h = strArr;
        this.i = K0;
        this.j = arrayList;
    }

    @Override // defpackage.hp1
    public final boolean b(int i) {
        return this.i.contains(Integer.valueOf(i));
    }

    @Override // defpackage.hp1
    public final String getString(int i) {
        String str;
        z61 z61Var = (z61) this.j.get(i);
        int i2 = z61Var.i;
        if ((i2 & 4) == 4) {
            Object obj = z61Var.l;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                ol olVar = (ol) obj;
                String u = olVar.u();
                if (olVar.o()) {
                    z61Var.l = u;
                }
                str = u;
            }
        } else {
            if ((i2 & 2) == 2) {
                List list = k;
                int size = list.size();
                int i3 = z61Var.k;
                if (i3 >= 0 && i3 < size) {
                    str = (String) list.get(i3);
                }
            }
            str = this.h[i];
        }
        if (z61Var.n.size() >= 2) {
            List list2 = z61Var.n;
            list2.getClass();
            Integer num = (Integer) list2.get(0);
            Integer num2 = (Integer) list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= str.length()) {
                str = str.substring(num.intValue(), num2.intValue());
            }
        }
        if (z61Var.p.size() >= 2) {
            List list3 = z61Var.p;
            list3.getClass();
            Integer num3 = (Integer) list3.get(0);
            Integer num4 = (Integer) list3.get(1);
            str.getClass();
            str = str.replace((char) num3.intValue(), (char) num4.intValue());
            str.getClass();
        }
        y61 y61Var = z61Var.m;
        if (y61Var == null) {
            y61Var = y61.NONE;
        }
        int ordinal = y61Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                str.getClass();
                str = str.replace('$', '.');
                str.getClass();
            } else {
                if (ordinal != 2) {
                    ka1.a();
                    return null;
                }
                if (str.length() >= 2) {
                    str = str.substring(1, str.length() - 1);
                }
                str = str.replace('$', '.');
                str.getClass();
            }
        }
        str.getClass();
        return str;
    }

    @Override // defpackage.hp1
    public final String l0(int i) {
        return getString(i);
    }
}
