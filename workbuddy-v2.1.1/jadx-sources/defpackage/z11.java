package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z11 implements Collection, p81 {
    public final boolean h;
    public y11 i;
    public final LinkedHashMap j = new LinkedHashMap();

    public z11(boolean z) {
        this.h = z;
    }

    public static y11 h(y11 y11Var) {
        v(y11Var);
        w(y11Var);
        int k = k(y11Var);
        if (k > 1) {
            if (k(y11Var.e) < 0) {
                y11 y11Var2 = y11Var.e;
                if (y11Var2 == null) {
                    ya.i("[IntervalTree] node.left must not be null when performing left rotation around it");
                    return null;
                }
                y11Var.e = t(y11Var2);
            }
            return u(y11Var);
        }
        if (k >= -1) {
            return y11Var;
        }
        if (k(y11Var.f) > 0) {
            y11 y11Var3 = y11Var.f;
            if (y11Var3 == null) {
                ya.i("[IntervalTree] node.right must not be null when performing right rotation around it");
                return null;
            }
            y11Var.f = u(y11Var3);
        }
        return t(y11Var);
    }

    public static int k(y11 y11Var) {
        if (y11Var == null) {
            return 0;
        }
        y11 y11Var2 = y11Var.e;
        int i = y11Var2 != null ? y11Var2.d : 0;
        y11 y11Var3 = y11Var.f;
        return i - (y11Var3 != null ? y11Var3.d : 0);
    }

    public static int l(x11 x11Var, x11 x11Var2) {
        int i = x11Var.a;
        int i2 = x11Var2.a;
        if (i != i2) {
            return a21.o(i, i2);
        }
        int i3 = x11Var.b;
        int i4 = x11Var2.b;
        return i3 != i4 ? a21.o(i3, i4) : x11Var.c.compareTo(x11Var2.c);
    }

    public static y11 m(y11 y11Var, y11 y11Var2) {
        if (y11Var == null) {
            return null;
        }
        if (l(y11Var2.a, y11Var.a) < 0) {
            y11Var.e = m(y11Var.e, y11Var2);
        } else if (l(y11Var2.a, y11Var.a) > 0) {
            y11Var.f = m(y11Var.f, y11Var2);
        } else {
            y11 y11Var3 = y11Var.e;
            y11 y11Var4 = y11Var.f;
            if (y11Var3 == null) {
                y11Var = y11Var4;
            } else if (y11Var4 == null) {
                y11Var = y11Var3;
            } else {
                y11 y11Var5 = y11Var4.e;
                if (y11Var5 != null) {
                    y11 y11Var6 = y11Var5.e;
                    if (y11Var6 != null) {
                        y11Var5 = n(y11Var6);
                    }
                    y11Var4 = y11Var5;
                }
                dd2 dd2Var = y11Var4.b;
                dd2Var.getClass();
                y11Var.b = dd2Var;
                y11Var.a = y11Var4.a;
                y11Var.f = m(y11Var.f, y11Var4);
            }
        }
        if (y11Var == null) {
            return null;
        }
        return h(y11Var);
    }

    public static y11 n(y11 y11Var) {
        y11 y11Var2 = y11Var.e;
        return y11Var2 != null ? n(y11Var2) : y11Var;
    }

    public static void p(y11 y11Var, ArrayList arrayList) {
        if (y11Var == null) {
            return;
        }
        p(y11Var.e, arrayList);
        arrayList.add(y11Var.b);
        p(y11Var.f, arrayList);
    }

    public static y11 q(y11 y11Var, y11 y11Var2) {
        if (y11Var == null) {
            return y11Var2;
        }
        if (l(y11Var2.a, y11Var.a) < 0) {
            y11Var.e = q(y11Var.e, y11Var2);
        } else {
            y11Var.f = q(y11Var.f, y11Var2);
        }
        return h(y11Var);
    }

    public static void r(y11 y11Var, x11 x11Var, HashSet hashSet) {
        int i = x11Var.a;
        if (y11Var != null) {
            int i2 = y11Var.c;
            int i3 = x11Var.b;
            if (i2 <= i) {
                return;
            }
            r(y11Var.e, x11Var, hashSet);
            x11 x11Var2 = y11Var.a;
            if (x11Var2.a < i3 && i < x11Var2.b) {
                hashSet.add(y11Var.b.getVirtualViewID());
            }
            if (y11Var.a.a < i3) {
                r(y11Var.f, x11Var, hashSet);
            }
        }
    }

    public static y11 t(y11 y11Var) {
        y11 y11Var2 = y11Var.f;
        if (y11Var2 == null) {
            ya.i("[IntervalTree] AVL node's right must not be null when rotating left.");
            return null;
        }
        y11 y11Var3 = y11Var2.e;
        y11Var2.e = y11Var;
        y11Var.f = y11Var3;
        v(y11Var);
        w(y11Var);
        v(y11Var2);
        w(y11Var2);
        return y11Var2;
    }

    public static y11 u(y11 y11Var) {
        y11 y11Var2 = y11Var.e;
        if (y11Var2 == null) {
            ya.i("[IntervalTree] AVL node's left must not be null when rotating right.");
            return null;
        }
        y11 y11Var3 = y11Var2.f;
        y11Var2.f = y11Var;
        y11Var.e = y11Var3;
        v(y11Var);
        w(y11Var);
        v(y11Var2);
        w(y11Var2);
        return y11Var2;
    }

    public static void v(y11 y11Var) {
        y11 y11Var2 = y11Var.e;
        int i = y11Var2 != null ? y11Var2.d : 0;
        y11 y11Var3 = y11Var.f;
        y11Var.d = Math.max(i, y11Var3 != null ? y11Var3.d : 0) + 1;
    }

    public static void w(y11 y11Var) {
        int i = y11Var.a.b;
        y11 y11Var2 = y11Var.e;
        int i2 = y11Var2 != null ? y11Var2.c : Integer.MIN_VALUE;
        y11 y11Var3 = y11Var.f;
        y11Var.c = Math.max(i, Math.max(i2, y11Var3 != null ? y11Var3.c : Integer.MIN_VALUE));
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (add((dd2) it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final boolean add(dd2 dd2Var) {
        boolean z;
        dd2Var.getClass();
        String virtualViewID = dd2Var.getVirtualViewID();
        LinkedHashMap linkedHashMap = this.j;
        y11 y11Var = (y11) linkedHashMap.get(virtualViewID);
        if (y11Var != null) {
            this.i = m(this.i, y11Var);
            z = false;
        } else {
            z = true;
        }
        x11 s = s(dd2Var.getContainerRelativeRect(), virtualViewID);
        int i = s.b;
        y11 y11Var2 = new y11();
        y11Var2.a = s;
        y11Var2.b = dd2Var;
        y11Var2.c = i;
        y11Var2.d = 1;
        y11Var2.e = null;
        y11Var2.f = null;
        this.i = q(this.i, y11Var2);
        linkedHashMap.put(virtualViewID, y11Var2);
        return z;
    }

    @Override // java.util.Collection
    public final void clear() {
        this.i = null;
        this.j.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof dd2) {
            return this.j.containsKey(((dd2) obj).getVirtualViewID());
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((dd2) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.j.size() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        p(this.i, arrayList);
        return arrayList.iterator();
    }

    public final dd2 o(String str) {
        str.getClass();
        y11 y11Var = (y11) this.j.get(str);
        if (y11Var != null) {
            return y11Var.b;
        }
        return null;
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        if (!(obj instanceof dd2)) {
            return false;
        }
        dd2 dd2Var = (dd2) obj;
        String virtualViewID = dd2Var.getVirtualViewID();
        LinkedHashMap linkedHashMap = this.j;
        y11 y11Var = (y11) linkedHashMap.get(virtualViewID);
        if (y11Var == null) {
            return false;
        }
        this.i = m(this.i, y11Var);
        linkedHashMap.remove(dd2Var.getVirtualViewID());
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (remove((dd2) it.next())) {
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        throw new Error("IntervalTree does not support retainAll yet");
    }

    public final x11 s(Rect rect, String str) {
        if (this.h) {
            int i = rect.left;
            int i2 = rect.right;
            if (str == null) {
                str = "";
            }
            return new x11(i, i2, str);
        }
        int i3 = rect.top;
        int i4 = rect.bottom;
        if (str == null) {
            str = "";
        }
        return new x11(i3, i4, str);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.j.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return a21.b0(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return a21.c0(this, objArr);
    }
}
