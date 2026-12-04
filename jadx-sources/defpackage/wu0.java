package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wu0 {
    public final ArrayList a;

    public wu0() {
        this.a = new ArrayList(20);
    }

    public wu0(int i) {
        this.a = new ArrayList(i);
    }

    public wu0(ec1 ec1Var) {
        this.a = new ArrayList(1);
    }

    public void a(Object obj) {
        this.a.add(obj);
    }

    public void b(String str, String str2) {
        str.getClass();
        str2.getClass();
        f00.l(str);
        f00.n(str2, str);
        d(str, str2);
    }

    public void c(String str) {
        int J0 = yx2.J0(str, ':', 1, 4);
        if (J0 != -1) {
            d(str.substring(0, J0), str.substring(J0 + 1));
        } else if (str.charAt(0) == ':') {
            d("", str.substring(1));
        } else {
            d("", str);
        }
    }

    public void d(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = this.a;
        arrayList.add(str);
        arrayList.add(yx2.f1(str2).toString());
    }

    public void e(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.a;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public xu0 f() {
        Object[] array = this.a.toArray(new String[0]);
        if (array != null) {
            return new xu0((String[]) array);
        }
        ya.v("null cannot be cast to non-null type kotlin.Array<T>");
        return null;
    }

    public String g(String str) {
        str.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 2;
        x01 x01Var = new x01(size, wu1.y(size, 0, -1), -2);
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
        while (!str.equalsIgnoreCase((String) arrayList.get(i))) {
            if (i == i2) {
                return null;
            }
            i += i3;
        }
        return (String) arrayList.get(i + 1);
    }

    public void h(String str) {
        str.getClass();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }
}
