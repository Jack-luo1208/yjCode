package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.core.util.Pools$SimplePool;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i30 {
    public static i30 g;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public i30(int i) {
        this.a = i;
        switch (i) {
            case 2:
                break;
            case 3:
                this.f = new LinkedHashMap();
                this.e = "GET";
                this.b = new wu0();
                break;
            default:
                this.d = new Object();
                this.f = new a5(8, this);
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.e = new Handler(Looper.getMainLooper());
                break;
        }
    }

    public i30(me2 me2Var) {
        this.a = 1;
        this.d = new Pools$SimplePool(30);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = me2Var;
        this.f = new oc0(23, this);
    }

    public /* synthetic */ i30(boolean z) {
        this.a = 3;
    }

    public void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        ((wu0) this.b).b(str, str2);
    }

    public c9 b() {
        Map unmodifiableMap;
        sw0 sw0Var = (sw0) this.d;
        if (sw0Var == null) {
            w82.r("url == null");
            return null;
        }
        String str = (String) this.e;
        xu0 f = ((wu0) this.b).f();
        zh2 zh2Var = (zh2) this.c;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f;
        byte[] bArr = ka3.a;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = ad0.h;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            unmodifiableMap.getClass();
        }
        return new c9(sw0Var, str, f, zh2Var, unmodifiableMap);
    }

    public boolean c(int i) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            r3 r3Var = (r3) arrayList.get(i2);
            int i3 = r3Var.a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = r3Var.b;
                    int i5 = r3Var.c + i4;
                    while (i4 < i5) {
                        if (h(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (h(r3Var.c, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void d(y yVar) {
        synchronized (this.d) {
            ((ArrayList) this.b).remove(yVar);
        }
    }

    public void e() {
        me2 me2Var = (me2) this.e;
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((me2) this.e).a((r3) arrayList.get(i));
        }
        n(arrayList);
        ArrayList arrayList2 = (ArrayList) this.b;
        int size2 = arrayList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            r3 r3Var = (r3) arrayList2.get(i2);
            int i3 = r3Var.a;
            if (i3 == 1) {
                me2Var.a(r3Var);
                me2Var.d(r3Var.b, r3Var.c);
            } else if (i3 == 2) {
                me2Var.a(r3Var);
                int i4 = r3Var.b;
                int i5 = r3Var.c;
                RecyclerView recyclerView = me2Var.a;
                recyclerView.O(i4, i5, true);
                recyclerView.n0 = true;
                recyclerView.k0.c += i5;
            } else if (i3 == 4) {
                me2Var.a(r3Var);
                me2Var.c(r3Var.b, r3Var.c);
            } else if (i3 == 8) {
                me2Var.a(r3Var);
                me2Var.e(r3Var.b, r3Var.c);
            }
        }
        n(arrayList2);
    }

    public void f(r3 r3Var) {
        int i;
        Pools$SimplePool pools$SimplePool = (Pools$SimplePool) this.d;
        int i2 = r3Var.a;
        if (i2 == 1 || i2 == 8) {
            ya.i("should not dispatch add or move for pre layout");
            return;
        }
        int p = p(r3Var.b, i2);
        int i3 = r3Var.b;
        int i4 = r3Var.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                w82.o("op should be remove or update.", r3Var);
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < r3Var.c; i6++) {
            int p2 = p((i * i6) + r3Var.b, r3Var.a);
            int i7 = r3Var.a;
            if (i7 == 2 ? p2 != p : !(i7 == 4 && p2 == p + 1)) {
                r3 l = l(i7, p, i5);
                g(l, i3);
                pools$SimplePool.a(l);
                if (r3Var.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                p = p2;
            } else {
                i5++;
            }
        }
        pools$SimplePool.a(r3Var);
        if (i5 > 0) {
            r3 l2 = l(r3Var.a, p, i5);
            g(l2, i3);
            pools$SimplePool.a(l2);
        }
    }

    public void g(r3 r3Var, int i) {
        me2 me2Var = (me2) this.e;
        me2Var.a(r3Var);
        int i2 = r3Var.a;
        if (i2 != 2) {
            if (i2 == 4) {
                me2Var.c(i, r3Var.c);
                return;
            } else {
                ya.i("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = r3Var.c;
        RecyclerView recyclerView = me2Var.a;
        recyclerView.O(i, i3, true);
        recyclerView.n0 = true;
        recyclerView.k0.c += i3;
    }

    public int h(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        while (i2 < size) {
            r3 r3Var = (r3) arrayList.get(i2);
            int i3 = r3Var.a;
            int i4 = r3Var.b;
            if (i3 == 8) {
                if (i4 == i) {
                    i = r3Var.c;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (r3Var.c <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = r3Var.c;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += r3Var.c;
            }
            i2++;
        }
        return i;
    }

    public boolean i() {
        return ((ArrayList) this.b).size() > 0;
    }

    public void j(String str, String str2) {
        str2.getClass();
        wu0 wu0Var = (wu0) this.b;
        wu0Var.getClass();
        f00.l(str);
        f00.n(str2, str);
        wu0Var.h(str);
        wu0Var.d(str, str2);
    }

    public void k(String str, zh2 zh2Var) {
        str.getClass();
        if (str.length() <= 0) {
            ya.i("method.isEmpty() == true");
            return;
        }
        if (zh2Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                ya.f(jv1.g("method ", str, " must have a request body."));
                return;
            }
        } else if (!aq1.b0(str)) {
            ya.f(jv1.g("method ", str, " must not have a request body."));
            return;
        }
        this.e = str;
        this.c = zh2Var;
    }

    public r3 l(int i, int i2, int i3) {
        r3 r3Var = (r3) ((Pools$SimplePool) this.d).b();
        if (r3Var != null) {
            r3Var.a = i;
            r3Var.b = i2;
            r3Var.c = i3;
            return r3Var;
        }
        r3 r3Var2 = new r3();
        r3Var2.a = i;
        r3Var2.b = i2;
        r3Var2.c = i3;
        return r3Var2;
    }

    public void m(r3 r3Var) {
        me2 me2Var = (me2) this.e;
        ((ArrayList) this.c).add(r3Var);
        int i = r3Var.a;
        if (i == 1) {
            me2Var.d(r3Var.b, r3Var.c);
            return;
        }
        if (i == 2) {
            int i2 = r3Var.b;
            int i3 = r3Var.c;
            RecyclerView recyclerView = me2Var.a;
            recyclerView.O(i2, i3, false);
            recyclerView.n0 = true;
            return;
        }
        if (i == 4) {
            me2Var.c(r3Var.b, r3Var.c);
        } else if (i == 8) {
            me2Var.e(r3Var.b, r3Var.c);
        } else {
            w82.o("Unknown update op type for ", r3Var);
        }
    }

    public void n(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            r3 r3Var = (r3) arrayList.get(i);
            r3Var.getClass();
            ((Pools$SimplePool) this.d).a(r3Var);
        }
        arrayList.clear();
    }

    public void o(Integer num) {
        if (((LinkedHashMap) this.f).isEmpty()) {
            this.f = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f;
        Object cast = Object.class.cast(num);
        cast.getClass();
        linkedHashMap.put(Object.class, cast);
    }

    public int p(int i, int i2) {
        int i3;
        int i4;
        Pools$SimplePool pools$SimplePool = (Pools$SimplePool) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            r3 r3Var = (r3) arrayList.get(size);
            int i5 = r3Var.a;
            int i6 = r3Var.b;
            if (i5 == 8) {
                int i7 = r3Var.c;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            r3Var.b = i6 + 1;
                            r3Var.c = i7 + 1;
                        } else if (i2 == 2) {
                            r3Var.b = i6 - 1;
                            r3Var.c = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        r3Var.c = i7 + 1;
                    } else if (i2 == 2) {
                        r3Var.c = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        r3Var.b = i6 + 1;
                    } else if (i2 == 2) {
                        r3Var.b = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= r3Var.c;
                } else if (i5 == 2) {
                    i += r3Var.c;
                }
            } else if (i2 == 1) {
                r3Var.b = i6 + 1;
            } else if (i2 == 2) {
                r3Var.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            r3 r3Var2 = (r3) arrayList.get(size2);
            int i8 = r3Var2.a;
            int i9 = r3Var2.c;
            if (i8 == 8) {
                if (i9 == r3Var2.b || i9 < 0) {
                    arrayList.remove(size2);
                    pools$SimplePool.a(r3Var2);
                }
            } else if (i9 <= 0) {
                arrayList.remove(size2);
                pools$SimplePool.a(r3Var2);
            }
        }
        return i;
    }

    public void q(String str) {
        str.getClass();
        if (gy2.D0(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (gy2.D0(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        rw0 rw0Var = new rw0(0);
        rw0Var.e(null, str);
        this.d = rw0Var.b();
    }

    public String toString() {
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder("KmVersionRequirement(kind=");
                sc1 sc1Var = (sc1) this.d;
                if (sc1Var == null) {
                    a21.Z("kind");
                    throw null;
                }
                sb.append(sc1Var);
                sb.append(", level=");
                rc1 rc1Var = (rc1) this.e;
                if (rc1Var == null) {
                    a21.Z("level");
                    throw null;
                }
                sb.append(rc1Var);
                sb.append(", version=");
                qc1 qc1Var = (qc1) this.f;
                if (qc1Var == null) {
                    a21.Z("version");
                    throw null;
                }
                sb.append(qc1Var);
                sb.append(", errorCode=");
                sb.append((Integer) this.b);
                sb.append(", message=");
                return st2.n(sb, (String) this.c, ')');
            default:
                return super.toString();
        }
    }
}
