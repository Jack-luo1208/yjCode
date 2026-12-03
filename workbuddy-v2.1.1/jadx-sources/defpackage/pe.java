package defpackage;

import android.util.Log;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenFragment;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pe implements rp0 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public String i;
    public int j;
    public CharSequence k;
    public int l;
    public CharSequence m;
    public ArrayList n;
    public ArrayList o;
    public boolean p;
    public ArrayList q;
    public final up0 r;
    public boolean s;
    public int t;

    public pe(up0 up0Var) {
        up0Var.I();
        fp0 fp0Var = up0Var.w;
        if (fp0Var != null) {
            fp0Var.v.getClassLoader();
        }
        this.a = new ArrayList();
        this.h = true;
        this.p = false;
        this.t = -1;
        this.r = up0Var;
    }

    @Override // defpackage.rp0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (up0.L(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.r.d.add(this);
        return true;
    }

    public final void b(gq0 gq0Var) {
        this.a.add(gq0Var);
        gq0Var.d = this.b;
        gq0Var.e = this.c;
        gq0Var.f = this.d;
        gq0Var.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (up0.L(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                gq0 gq0Var = (gq0) arrayList.get(i2);
                dp0 dp0Var = gq0Var.b;
                if (dp0Var != null) {
                    dp0Var.z += i;
                    if (up0.L(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + gq0Var.b + " to " + gq0Var.b.z);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            gq0 gq0Var = (gq0) arrayList.get(size);
            if (gq0Var.c) {
                if (gq0Var.a == 8) {
                    gq0Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = gq0Var.b.F;
                    gq0Var.a = 2;
                    gq0Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        gq0 gq0Var2 = (gq0) arrayList.get(i2);
                        if (gq0Var2.c && gq0Var2.b.F == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z, boolean z2) {
        if (this.s) {
            w82.r("commit already called");
            return 0;
        }
        if (up0.L(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new ci1());
            i("  ", printWriter, true);
            printWriter.close();
        }
        this.s = true;
        boolean z3 = this.g;
        up0 up0Var = this.r;
        if (z3) {
            this.t = up0Var.k.getAndIncrement();
        } else {
            this.t = -1;
        }
        if (z2) {
            up0Var.x(this, z);
        }
        return this.t;
    }

    public final void f() {
        if (this.g) {
            w82.r("This transaction is already being added to the back stack");
            return;
        }
        this.h = false;
        up0 up0Var = this.r;
        if (up0Var.w == null || up0Var.J) {
            return;
        }
        up0Var.y(true);
        pe peVar = up0Var.h;
        if (peVar != null) {
            peVar.s = false;
            peVar.d();
            if (up0.L(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + up0Var.h + " as part of execSingleAction for action " + this);
            }
            up0Var.h.e(false, false);
            up0Var.h.a(up0Var.L, up0Var.M);
            Iterator it = up0Var.h.a.iterator();
            while (it.hasNext()) {
                dp0 dp0Var = ((gq0) it.next()).b;
                if (dp0Var != null) {
                    dp0Var.t = false;
                }
            }
            up0Var.h = null;
        }
        a(up0Var.L, up0Var.M);
        up0Var.b = true;
        try {
            up0Var.X(up0Var.L, up0Var.M);
            up0Var.d();
            up0Var.i0();
            if (up0Var.K) {
                up0Var.K = false;
                up0Var.g0();
            }
            ((HashMap) up0Var.c.i).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            up0Var.d();
            throw th;
        }
    }

    public final void g(TabsScreenFragment tabsScreenFragment) {
        up0 up0Var = tabsScreenFragment.A;
        if (up0Var == null || up0Var == this.r) {
            b(new gq0(6, tabsScreenFragment));
        } else {
            ya.e(tabsScreenFragment, "Cannot detach Fragment attached to a different FragmentManager. Fragment ");
        }
    }

    public final void h(int i, dp0 dp0Var, String str, int i2) {
        String str2 = dp0Var.U;
        if (str2 != null) {
            eq0.c(dp0Var, str2);
        }
        Class<?> cls = dp0Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            w82.m(cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.", "Fragment ");
            return;
        }
        if (str != null) {
            String str3 = dp0Var.G;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(dp0Var);
                String str4 = dp0Var.G;
                sb.append(": was ");
                sb.append(str4);
                sb.append(" now ");
                sb.append(str);
                throw new IllegalStateException(sb.toString());
            }
            dp0Var.G = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + dp0Var + " with tag " + str + " to container view with no id");
            }
            int i3 = dp0Var.E;
            if (i3 != 0 && i3 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(dp0Var);
                int i4 = dp0Var.E;
                sb2.append(": was ");
                sb2.append(i4);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            dp0Var.E = i;
            dp0Var.F = i;
        }
        b(new gq0(i2, dp0Var));
        dp0Var.A = this.r;
    }

    public final void i(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            gq0 gq0Var = (gq0) arrayList.get(i);
            switch (gq0Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case BinaryTag.DOUBLE /* 5 */:
                    str2 = "SHOW";
                    break;
                case BinaryTag.LIST /* 6 */:
                    str2 = "DETACH";
                    break;
                case BinaryTag.MAP /* 7 */:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + gq0Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(gq0Var.b);
            if (z) {
                if (gq0Var.d != 0 || gq0Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(gq0Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(gq0Var.e));
                }
                if (gq0Var.f != 0 || gq0Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(gq0Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(gq0Var.g));
                }
            }
        }
    }

    public final void j(dp0 dp0Var) {
        up0 up0Var = dp0Var.A;
        if (up0Var == null || up0Var == this.r) {
            b(new gq0(3, dp0Var));
        } else {
            ya.e(dp0Var, "Cannot remove Fragment attached to a different FragmentManager. Fragment ");
        }
    }

    public final void k(boolean z, Runnable runnable) {
        if (!z) {
            if (this.g) {
                w82.r("This transaction is already being added to the back stack");
                return;
            }
            this.h = false;
        }
        if (this.q == null) {
            this.q = new ArrayList();
        }
        this.q.add(runnable);
    }

    public final void l(int i, int i2) {
        this.b = i;
        this.c = i2;
        this.d = 0;
        this.e = 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }
}
