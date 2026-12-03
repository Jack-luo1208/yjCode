package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j40 {
    public static final ms1 c = new ms1(16);
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final j40 m;
    public static final j40 n;
    public static final j40 o;
    public static final j40 p;
    public static final j40 q;
    public static final ArrayList r;
    public static final ArrayList s;
    public final List a;
    public final int b;

    static {
        i40 i40Var;
        int i2 = d;
        int i3 = i2 << 1;
        e = i2;
        int i4 = i2 << 2;
        f = i3;
        int i5 = i2 << 3;
        g = i4;
        int i6 = i2 << 4;
        h = i5;
        int i7 = i2 << 5;
        i = i6;
        j = i7;
        d = i2 << 7;
        int i8 = (i2 << 6) - 1;
        k = i8;
        int i9 = i2 | i3 | i4;
        l = i9;
        m = new j40(i8);
        n = new j40(i6 | i7);
        new j40(i2);
        new j40(i3);
        new j40(i4);
        o = new j40(i9);
        new j40(i5);
        p = new j40(i6);
        q = new j40(i7);
        new j40(i3 | i6 | i7);
        Field[] fields = j40.class.getFields();
        fields.getClass();
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            i40 i40Var2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            j40 j40Var = obj instanceof j40 ? (j40) obj : null;
            if (j40Var != null) {
                int i10 = j40Var.b;
                String name = field2.getName();
                name.getClass();
                i40Var2 = new i40(i10, name);
            }
            if (i40Var2 != null) {
                arrayList2.add(i40Var2);
            }
        }
        r = arrayList2;
        Field[] fields2 = j40.class.getFields();
        fields2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (a21.h(((Field) next).getType(), Integer.TYPE)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            Field field4 = (Field) it3.next();
            Object obj2 = field4.get(null);
            obj2.getClass();
            int intValue = ((Integer) obj2).intValue();
            if (intValue == ((-intValue) & intValue)) {
                String name2 = field4.getName();
                name2.getClass();
                i40Var = new i40(intValue, name2);
            } else {
                i40Var = null;
            }
            if (i40Var != null) {
                arrayList5.add(i40Var);
            }
        }
        s = arrayList5;
    }

    public /* synthetic */ j40(int i2) {
        this(i2, zc0.h);
    }

    public j40(int i2, List list) {
        list.getClass();
        this.a = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i2 &= ~((h40) it.next()).a();
        }
        this.b = i2;
    }

    public final boolean a(int i2) {
        return (this.b & i2) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!j40.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        j40 j40Var = (j40) obj;
        return a21.h(this.a, j40Var.a) && this.b == j40Var.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        Object obj;
        Iterator it = r.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((i40) obj).a == this.b) {
                break;
            }
        }
        i40 i40Var = (i40) obj;
        String str = i40Var != null ? i40Var.b : null;
        if (str == null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = s.iterator();
            while (it2.hasNext()) {
                i40 i40Var2 = (i40) it2.next();
                String str2 = a(i40Var2.a) ? i40Var2.b : null;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            str = us.o0(arrayList, " | ", null, null, null, 62);
        }
        StringBuilder q2 = st2.q("DescriptorKindFilter(", str, ", ");
        q2.append(this.a);
        q2.append(')');
        return q2.toString();
    }
}
