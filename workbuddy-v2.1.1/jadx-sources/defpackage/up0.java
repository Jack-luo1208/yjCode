package defpackage;

import ai.workbuddy.mobile.R;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.b;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.a;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class up0 {
    public final op0 A;
    public final jj1 B;
    public rz C;
    public rz D;
    public rz E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public xp0 O;
    public final a5 P;
    public boolean b;
    public ArrayList e;
    public b g;
    public final ArrayList n;
    public final jp0 o;
    public final CopyOnWriteArrayList p;
    public final kp0 q;
    public final kp0 r;
    public final kp0 s;
    public final kp0 t;
    public final np0 u;
    public int v;
    public fp0 w;
    public aq1 x;
    public dp0 y;
    public dp0 z;
    public final ArrayList a = new ArrayList();
    public final l c = new l(10, (byte) 0);
    public ArrayList d = new ArrayList();
    public final ip0 f = new ip0(this);
    public pe h = null;
    public boolean i = false;
    public final ez j = new ez(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = Collections.synchronizedMap(new HashMap());
    public final Map m = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [kp0] */
    /* JADX WARN: Type inference failed for: r0v17, types: [kp0] */
    /* JADX WARN: Type inference failed for: r0v18, types: [kp0] */
    /* JADX WARN: Type inference failed for: r0v19, types: [kp0] */
    public up0() {
        Collections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new jp0(this);
        this.p = new CopyOnWriteArrayList();
        final int i = 0;
        this.q = new xv(this) { // from class: kp0
            public final /* synthetic */ up0 b;

            {
                this.b = this;
            }

            @Override // defpackage.xv
            public final void accept(Object obj) {
                int i2 = i;
                up0 up0Var = this.b;
                switch (i2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (up0Var.N()) {
                            up0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (up0Var.N() && num.intValue() == 80) {
                            up0Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        to1 to1Var = (to1) obj;
                        if (up0Var.N()) {
                            boolean z = to1Var.a;
                            up0Var.n(false);
                            break;
                        }
                        break;
                    default:
                        ix1 ix1Var = (ix1) obj;
                        if (up0Var.N()) {
                            boolean z2 = ix1Var.a;
                            up0Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.r = new xv(this) { // from class: kp0
            public final /* synthetic */ up0 b;

            {
                this.b = this;
            }

            @Override // defpackage.xv
            public final void accept(Object obj) {
                int i22 = i2;
                up0 up0Var = this.b;
                switch (i22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (up0Var.N()) {
                            up0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (up0Var.N() && num.intValue() == 80) {
                            up0Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        to1 to1Var = (to1) obj;
                        if (up0Var.N()) {
                            boolean z = to1Var.a;
                            up0Var.n(false);
                            break;
                        }
                        break;
                    default:
                        ix1 ix1Var = (ix1) obj;
                        if (up0Var.N()) {
                            boolean z2 = ix1Var.a;
                            up0Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.s = new xv(this) { // from class: kp0
            public final /* synthetic */ up0 b;

            {
                this.b = this;
            }

            @Override // defpackage.xv
            public final void accept(Object obj) {
                int i22 = i3;
                up0 up0Var = this.b;
                switch (i22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (up0Var.N()) {
                            up0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (up0Var.N() && num.intValue() == 80) {
                            up0Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        to1 to1Var = (to1) obj;
                        if (up0Var.N()) {
                            boolean z = to1Var.a;
                            up0Var.n(false);
                            break;
                        }
                        break;
                    default:
                        ix1 ix1Var = (ix1) obj;
                        if (up0Var.N()) {
                            boolean z2 = ix1Var.a;
                            up0Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.t = new xv(this) { // from class: kp0
            public final /* synthetic */ up0 b;

            {
                this.b = this;
            }

            @Override // defpackage.xv
            public final void accept(Object obj) {
                int i22 = i4;
                up0 up0Var = this.b;
                switch (i22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (up0Var.N()) {
                            up0Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (up0Var.N() && num.intValue() == 80) {
                            up0Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        to1 to1Var = (to1) obj;
                        if (up0Var.N()) {
                            boolean z = to1Var.a;
                            up0Var.n(false);
                            break;
                        }
                        break;
                    default:
                        ix1 ix1Var = (ix1) obj;
                        if (up0Var.N()) {
                            boolean z2 = ix1Var.a;
                            up0Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        this.u = new np0(this);
        this.v = -1;
        this.A = new op0(this);
        this.B = new jj1(19);
        this.F = new ArrayDeque();
        this.P = new a5(15, this);
    }

    public static dp0 B(ViewGroup viewGroup) {
        dp0 E = E(viewGroup);
        if (E != null) {
            return E;
        }
        ya.p(viewGroup, " does not have a Fragment set", "View ");
        return null;
    }

    public static dp0 E(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            dp0 dp0Var = tag instanceof dp0 ? (dp0) tag : null;
            if (dp0Var != null) {
                return dp0Var;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public static HashSet G(pe peVar) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < peVar.a.size(); i++) {
            dp0 dp0Var = ((gq0) peVar.a.get(i)).b;
            if (dp0Var != null && peVar.g) {
                hashSet.add(dp0Var);
            }
        }
        return hashSet;
    }

    public static boolean L(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean M(dp0 dp0Var) {
        if (dp0Var.K && dp0Var.L) {
            return true;
        }
        Iterator it = dp0Var.C.c.q().iterator();
        boolean z = false;
        while (it.hasNext()) {
            dp0 dp0Var2 = (dp0) it.next();
            if (dp0Var2 != null) {
                z = M(dp0Var2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean O(dp0 dp0Var) {
        if (dp0Var == null) {
            return true;
        }
        if (dp0Var.L) {
            return dp0Var.A == null || O(dp0Var.D);
        }
        return false;
    }

    public static boolean P(dp0 dp0Var) {
        if (dp0Var == null) {
            return true;
        }
        up0 up0Var = dp0Var.A;
        return dp0Var == up0Var.z && P(up0Var.y);
    }

    public static void f0(dp0 dp0Var) {
        if (L(2)) {
            Log.v("FragmentManager", "show: " + dp0Var);
        }
        if (dp0Var.H) {
            dp0Var.H = false;
            dp0Var.S = !dp0Var.S;
        }
    }

    public final void A(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9 = i;
        boolean z4 = ((pe) arrayList.get(i9)).p;
        ArrayList arrayList3 = this.N;
        if (arrayList3 == null) {
            this.N = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.N;
        l lVar = this.c;
        arrayList4.addAll(lVar.u());
        dp0 dp0Var = this.z;
        int i10 = i9;
        boolean z5 = false;
        while (true) {
            int i11 = 1;
            if (i10 >= i2) {
                boolean z6 = z4;
                boolean z7 = z5;
                this.N.clear();
                if (!z6 && this.v >= 1) {
                    for (int i12 = i9; i12 < i2; i12++) {
                        Iterator it = ((pe) arrayList.get(i12)).a.iterator();
                        while (it.hasNext()) {
                            dp0 dp0Var2 = ((gq0) it.next()).b;
                            if (dp0Var2 != null && dp0Var2.A != null) {
                                lVar.z(g(dp0Var2));
                            }
                        }
                    }
                }
                int i13 = i9;
                while (i13 < i2) {
                    pe peVar = (pe) arrayList.get(i13);
                    if (((Boolean) arrayList2.get(i13)).booleanValue()) {
                        peVar.c(-1);
                        up0 up0Var = peVar.r;
                        ArrayList arrayList5 = peVar.a;
                        boolean z8 = true;
                        for (int size = arrayList5.size() - 1; size >= 0; size--) {
                            gq0 gq0Var = (gq0) arrayList5.get(size);
                            dp0 dp0Var3 = gq0Var.b;
                            if (dp0Var3 != null) {
                                if (dp0Var3.R != null) {
                                    dp0Var3.k().a = z8;
                                }
                                int i14 = peVar.f;
                                int i15 = 8194;
                                int i16 = 4097;
                                if (i14 != 4097) {
                                    if (i14 != 8194) {
                                        i15 = 4100;
                                        if (i14 != 8197) {
                                            i16 = 4099;
                                            if (i14 != 4099) {
                                                i15 = i14 != 4100 ? 0 : 8197;
                                            }
                                        }
                                    }
                                    i15 = i16;
                                }
                                if (dp0Var3.R != null || i15 != 0) {
                                    dp0Var3.k();
                                    dp0Var3.R.f = i15;
                                }
                                dp0Var3.k();
                                dp0Var3.R.getClass();
                            }
                            switch (gq0Var.a) {
                                case 1:
                                    dp0Var3.T(gq0Var.d, gq0Var.e, gq0Var.f, gq0Var.g);
                                    z8 = true;
                                    up0Var.b0(dp0Var3, true);
                                    up0Var.W(dp0Var3);
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + gq0Var.a);
                                case 3:
                                    dp0Var3.T(gq0Var.d, gq0Var.e, gq0Var.f, gq0Var.g);
                                    up0Var.a(dp0Var3);
                                    z8 = true;
                                case 4:
                                    dp0Var3.T(gq0Var.d, gq0Var.e, gq0Var.f, gq0Var.g);
                                    up0Var.getClass();
                                    f0(dp0Var3);
                                    z8 = true;
                                case BinaryTag.DOUBLE /* 5 */:
                                    dp0Var3.T(gq0Var.d, gq0Var.e, gq0Var.f, gq0Var.g);
                                    up0Var.b0(dp0Var3, true);
                                    up0Var.K(dp0Var3);
                                    z8 = true;
                                case BinaryTag.LIST /* 6 */:
                                    dp0Var3.T(gq0Var.d, gq0Var.e, gq0Var.f, gq0Var.g);
                                    up0Var.c(dp0Var3);
                                    z8 = true;
                                case BinaryTag.MAP /* 7 */:
                                    dp0Var3.T(gq0Var.d, gq0Var.e, gq0Var.f, gq0Var.g);
                                    up0Var.b0(dp0Var3, true);
                                    up0Var.h(dp0Var3);
                                    z8 = true;
                                case 8:
                                    up0Var.d0(null);
                                    z8 = true;
                                case 9:
                                    up0Var.d0(dp0Var3);
                                    z8 = true;
                                case 10:
                                    gq0Var.i = dp0Var3.V;
                                    up0Var.c0(dp0Var3, gq0Var.h);
                                    z8 = true;
                            }
                        }
                    } else {
                        peVar.c(1);
                        up0 up0Var2 = peVar.r;
                        ArrayList arrayList6 = peVar.a;
                        int size2 = arrayList6.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            gq0 gq0Var2 = (gq0) arrayList6.get(i17);
                            dp0 dp0Var4 = gq0Var2.b;
                            if (dp0Var4 != null) {
                                if (dp0Var4.R != null) {
                                    dp0Var4.k().a = false;
                                }
                                int i18 = peVar.f;
                                if (dp0Var4.R != null || i18 != 0) {
                                    dp0Var4.k();
                                    dp0Var4.R.f = i18;
                                }
                                dp0Var4.k();
                                dp0Var4.R.getClass();
                            }
                            switch (gq0Var2.a) {
                                case 1:
                                    i3 = i13;
                                    dp0Var4.T(gq0Var2.d, gq0Var2.e, gq0Var2.f, gq0Var2.g);
                                    up0Var2.b0(dp0Var4, false);
                                    up0Var2.a(dp0Var4);
                                    i17++;
                                    i13 = i3;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + gq0Var2.a);
                                case 3:
                                    i3 = i13;
                                    dp0Var4.T(gq0Var2.d, gq0Var2.e, gq0Var2.f, gq0Var2.g);
                                    up0Var2.W(dp0Var4);
                                    i17++;
                                    i13 = i3;
                                case 4:
                                    i3 = i13;
                                    dp0Var4.T(gq0Var2.d, gq0Var2.e, gq0Var2.f, gq0Var2.g);
                                    up0Var2.K(dp0Var4);
                                    i17++;
                                    i13 = i3;
                                case BinaryTag.DOUBLE /* 5 */:
                                    i3 = i13;
                                    dp0Var4.T(gq0Var2.d, gq0Var2.e, gq0Var2.f, gq0Var2.g);
                                    up0Var2.b0(dp0Var4, false);
                                    f0(dp0Var4);
                                    i17++;
                                    i13 = i3;
                                case BinaryTag.LIST /* 6 */:
                                    i3 = i13;
                                    dp0Var4.T(gq0Var2.d, gq0Var2.e, gq0Var2.f, gq0Var2.g);
                                    up0Var2.h(dp0Var4);
                                    i17++;
                                    i13 = i3;
                                case BinaryTag.MAP /* 7 */:
                                    i3 = i13;
                                    dp0Var4.T(gq0Var2.d, gq0Var2.e, gq0Var2.f, gq0Var2.g);
                                    up0Var2.b0(dp0Var4, false);
                                    up0Var2.c(dp0Var4);
                                    i17++;
                                    i13 = i3;
                                case 8:
                                    up0Var2.d0(dp0Var4);
                                    i3 = i13;
                                    i17++;
                                    i13 = i3;
                                case 9:
                                    up0Var2.d0(null);
                                    i3 = i13;
                                    i17++;
                                    i13 = i3;
                                case 10:
                                    gq0Var2.h = dp0Var4.V;
                                    up0Var2.c0(dp0Var4, gq0Var2.i);
                                    i3 = i13;
                                    i17++;
                                    i13 = i3;
                            }
                        }
                    }
                    i13++;
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
                ArrayList arrayList7 = this.n;
                if (z7 && !arrayList7.isEmpty()) {
                    LinkedHashSet<dp0> linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(G((pe) it2.next()));
                    }
                    if (this.h == null) {
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            qu2 qu2Var = (qu2) it3.next();
                            for (dp0 dp0Var5 : linkedHashSet) {
                                qu2Var.getClass();
                            }
                        }
                        Iterator it4 = arrayList7.iterator();
                        while (it4.hasNext()) {
                            qu2 qu2Var2 = (qu2) it4.next();
                            Iterator it5 = linkedHashSet.iterator();
                            while (it5.hasNext()) {
                                qu2Var2.a((dp0) it5.next());
                            }
                        }
                    }
                }
                for (int i19 = i9; i19 < i2; i19++) {
                    pe peVar2 = (pe) arrayList.get(i19);
                    if (booleanValue) {
                        for (int size3 = peVar2.a.size() - 1; size3 >= 0; size3--) {
                            dp0 dp0Var6 = ((gq0) peVar2.a.get(size3)).b;
                            if (dp0Var6 != null) {
                                g(dp0Var6).k();
                            }
                        }
                    } else {
                        Iterator it6 = peVar2.a.iterator();
                        while (it6.hasNext()) {
                            dp0 dp0Var7 = ((gq0) it6.next()).b;
                            if (dp0Var7 != null) {
                                g(dp0Var7).k();
                            }
                        }
                    }
                }
                R(this.v, true);
                Iterator it7 = f(arrayList, i9, i2).iterator();
                while (it7.hasNext()) {
                    b30 b30Var = (b30) it7.next();
                    b30Var.e = booleanValue;
                    b30Var.k();
                    b30Var.e();
                }
                while (i9 < i2) {
                    pe peVar3 = (pe) arrayList.get(i9);
                    if (((Boolean) arrayList2.get(i9)).booleanValue() && peVar3.t >= 0) {
                        peVar3.t = -1;
                    }
                    if (peVar3.q != null) {
                        for (int i20 = 0; i20 < peVar3.q.size(); i20++) {
                            ((Runnable) peVar3.q.get(i20)).run();
                        }
                        peVar3.q = null;
                    }
                    i9++;
                }
                if (z7) {
                    for (int i21 = 0; i21 < arrayList7.size(); i21++) {
                        ((qu2) arrayList7.get(i21)).getClass();
                    }
                    return;
                }
                return;
            }
            pe peVar4 = (pe) arrayList.get(i10);
            boolean booleanValue2 = ((Boolean) arrayList2.get(i10)).booleanValue();
            ArrayList arrayList8 = this.N;
            if (booleanValue2) {
                z = z4;
                i4 = i10;
                z2 = z5;
                int i22 = 1;
                ArrayList arrayList9 = peVar4.a;
                int size4 = arrayList9.size() - 1;
                while (size4 >= 0) {
                    gq0 gq0Var3 = (gq0) arrayList9.get(size4);
                    int i23 = gq0Var3.a;
                    if (i23 != i22) {
                        if (i23 != 3) {
                            switch (i23) {
                                case 8:
                                    dp0Var = null;
                                    break;
                                case 9:
                                    dp0Var = gq0Var3.b;
                                    break;
                                case 10:
                                    gq0Var3.i = gq0Var3.h;
                                    break;
                            }
                            size4--;
                            i22 = 1;
                        }
                        arrayList8.add(gq0Var3.b);
                        size4--;
                        i22 = 1;
                    }
                    arrayList8.remove(gq0Var3.b);
                    size4--;
                    i22 = 1;
                }
            } else {
                ArrayList arrayList10 = peVar4.a;
                int i24 = 0;
                while (i24 < arrayList10.size()) {
                    gq0 gq0Var4 = (gq0) arrayList10.get(i24);
                    boolean z9 = z4;
                    int i25 = gq0Var4.a;
                    if (i25 != i11) {
                        i5 = i10;
                        if (i25 != 2) {
                            if (i25 == 3 || i25 == 6) {
                                arrayList8.remove(gq0Var4.b);
                                dp0 dp0Var8 = gq0Var4.b;
                                if (dp0Var8 == dp0Var) {
                                    arrayList10.add(i24, new gq0(9, dp0Var8));
                                    i24++;
                                    z3 = z5;
                                    dp0Var = null;
                                    i6 = 1;
                                }
                            } else if (i25 == 7) {
                                i6 = 1;
                            } else if (i25 == 8) {
                                arrayList10.add(i24, new gq0(9, dp0Var, 0));
                                gq0Var4.c = true;
                                i24++;
                                dp0Var = gq0Var4.b;
                            }
                            z3 = z5;
                            i6 = 1;
                        } else {
                            dp0 dp0Var9 = gq0Var4.b;
                            int i26 = dp0Var9.F;
                            int size5 = arrayList8.size() - 1;
                            boolean z10 = false;
                            while (size5 >= 0) {
                                int i27 = size5;
                                dp0 dp0Var10 = (dp0) arrayList8.get(size5);
                                boolean z11 = z5;
                                if (dp0Var10.F != i26) {
                                    i7 = i26;
                                } else if (dp0Var10 == dp0Var9) {
                                    i7 = i26;
                                    z10 = true;
                                } else {
                                    if (dp0Var10 == dp0Var) {
                                        i7 = i26;
                                        i8 = 0;
                                        arrayList10.add(i24, new gq0(9, dp0Var10, 0));
                                        i24++;
                                        dp0Var = null;
                                    } else {
                                        i7 = i26;
                                        i8 = 0;
                                    }
                                    gq0 gq0Var5 = new gq0(3, dp0Var10, i8);
                                    gq0Var5.d = gq0Var4.d;
                                    gq0Var5.f = gq0Var4.f;
                                    gq0Var5.e = gq0Var4.e;
                                    gq0Var5.g = gq0Var4.g;
                                    arrayList10.add(i24, gq0Var5);
                                    arrayList8.remove(dp0Var10);
                                    i24++;
                                    dp0Var = dp0Var;
                                }
                                size5 = i27 - 1;
                                i26 = i7;
                                z5 = z11;
                            }
                            z3 = z5;
                            i6 = 1;
                            if (z10) {
                                arrayList10.remove(i24);
                                i24--;
                            } else {
                                gq0Var4.a = 1;
                                gq0Var4.c = true;
                                arrayList8.add(dp0Var9);
                            }
                        }
                        i24 += i6;
                        i11 = i6;
                        z4 = z9;
                        i10 = i5;
                        z5 = z3;
                    } else {
                        i5 = i10;
                        i6 = i11;
                    }
                    z3 = z5;
                    arrayList8.add(gq0Var4.b);
                    i24 += i6;
                    i11 = i6;
                    z4 = z9;
                    i10 = i5;
                    z5 = z3;
                }
                z = z4;
                i4 = i10;
                z2 = z5;
            }
            z5 = z2 || peVar4.g;
            i10 = i4 + 1;
            z4 = z;
        }
    }

    public final dp0 C(int i) {
        l lVar = this.c;
        ArrayList arrayList = (ArrayList) lVar.j;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dp0 dp0Var = (dp0) arrayList.get(size);
            if (dp0Var != null && dp0Var.E == i) {
                return dp0Var;
            }
        }
        for (a aVar : ((HashMap) lVar.i).values()) {
            if (aVar != null) {
                dp0 dp0Var2 = aVar.c;
                if (dp0Var2.E == i) {
                    return dp0Var2;
                }
            }
        }
        return null;
    }

    public final dp0 D(String str) {
        l lVar = this.c;
        ArrayList arrayList = (ArrayList) lVar.j;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            dp0 dp0Var = (dp0) arrayList.get(size);
            if (dp0Var != null && str.equals(dp0Var.G)) {
                return dp0Var;
            }
        }
        for (a aVar : ((HashMap) lVar.i).values()) {
            if (aVar != null) {
                dp0 dp0Var2 = aVar.c;
                if (str.equals(dp0Var2.G)) {
                    return dp0Var2;
                }
            }
        }
        return null;
    }

    public final void F() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            b30 b30Var = (b30) it.next();
            if (b30Var.f) {
                if (L(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                b30Var.f = false;
                b30Var.e();
            }
        }
    }

    public final ViewGroup H(dp0 dp0Var) {
        ViewGroup viewGroup = dp0Var.N;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (dp0Var.F <= 0 || !this.x.W()) {
            return null;
        }
        View T = this.x.T(dp0Var.F);
        if (T instanceof ViewGroup) {
            return (ViewGroup) T;
        }
        return null;
    }

    public final op0 I() {
        dp0 dp0Var = this.y;
        return dp0Var != null ? dp0Var.A.I() : this.A;
    }

    public final jj1 J() {
        dp0 dp0Var = this.y;
        return dp0Var != null ? dp0Var.A.J() : this.B;
    }

    public final void K(dp0 dp0Var) {
        if (L(2)) {
            Log.v("FragmentManager", "hide: " + dp0Var);
        }
        if (dp0Var.H) {
            return;
        }
        dp0Var.H = true;
        dp0Var.S = true ^ dp0Var.S;
        e0(dp0Var);
    }

    public final boolean N() {
        dp0 dp0Var = this.y;
        if (dp0Var == null) {
            return true;
        }
        return dp0Var.t() && this.y.p().N();
    }

    public final boolean Q() {
        return this.H || this.I;
    }

    public final void R(int i, boolean z) {
        fp0 fp0Var;
        if (this.w == null && i != -1) {
            w82.r("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            l lVar = this.c;
            HashMap hashMap = (HashMap) lVar.i;
            Iterator it = ((ArrayList) lVar.j).iterator();
            while (it.hasNext()) {
                a aVar = (a) hashMap.get(((dp0) it.next()).l);
                if (aVar != null) {
                    aVar.k();
                }
            }
            for (a aVar2 : hashMap.values()) {
                if (aVar2 != null) {
                    aVar2.k();
                    dp0 dp0Var = aVar2.c;
                    if (dp0Var.s && !dp0Var.v()) {
                        lVar.A(aVar2);
                    }
                }
            }
            g0();
            if (this.G && (fp0Var = this.w) != null && this.v == 7) {
                fp0Var.y.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void S() {
        if (this.w == null) {
            return;
        }
        this.H = false;
        this.I = false;
        this.O.i = false;
        for (dp0 dp0Var : this.c.u()) {
            if (dp0Var != null) {
                dp0Var.C.S();
            }
        }
    }

    public final boolean T() {
        return U(-1, 0);
    }

    public final boolean U(int i, int i2) {
        z(false);
        y(true);
        dp0 dp0Var = this.z;
        if (dp0Var != null && i < 0 && dp0Var.m().T()) {
            return true;
        }
        boolean V = V(this.L, this.M, null, i, i2);
        if (V) {
            this.b = true;
            try {
                X(this.L, this.M);
            } finally {
                d();
            }
        }
        i0();
        if (this.K) {
            this.K = false;
            g0();
        }
        ((HashMap) this.c.i).values().removeAll(Collections.singleton(null));
        return V;
    }

    public final boolean V(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int i3 = -1;
        if (!this.d.isEmpty()) {
            if (str != null || i >= 0) {
                int size = this.d.size() - 1;
                while (size >= 0) {
                    pe peVar = (pe) this.d.get(size);
                    if ((str != null && str.equals(peVar.i)) || (i >= 0 && i == peVar.t)) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    i3 = size;
                } else if (z) {
                    i3 = size;
                    while (i3 > 0) {
                        pe peVar2 = (pe) this.d.get(i3 - 1);
                        if ((str == null || !str.equals(peVar2.i)) && (i < 0 || i != peVar2.t)) {
                            break;
                        }
                        i3--;
                    }
                } else if (size != this.d.size() - 1) {
                    i3 = size + 1;
                }
            } else {
                i3 = z ? 0 : this.d.size() - 1;
            }
        }
        if (i3 < 0) {
            return false;
        }
        for (int size2 = this.d.size() - 1; size2 >= i3; size2--) {
            arrayList.add((pe) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void W(dp0 dp0Var) {
        if (L(2)) {
            Log.v("FragmentManager", "remove: " + dp0Var + " nesting=" + dp0Var.z);
        }
        boolean v = dp0Var.v();
        if (dp0Var.I && v) {
            return;
        }
        l lVar = this.c;
        synchronized (((ArrayList) lVar.j)) {
            ((ArrayList) lVar.j).remove(dp0Var);
        }
        dp0Var.r = false;
        if (M(dp0Var)) {
            this.G = true;
        }
        dp0Var.s = true;
        e0(dp0Var);
    }

    public final void X(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            w82.r("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((pe) arrayList.get(i)).p) {
                if (i2 != i) {
                    A(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((pe) arrayList.get(i2)).p) {
                        i2++;
                    }
                }
                A(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            A(arrayList, arrayList2, i2, size);
        }
    }

    public final void Y(Bundle bundle) {
        jp0 jp0Var;
        int i;
        boolean z;
        int i2;
        a aVar;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.w.v.getClassLoader());
                this.m.put(str.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.w.v.getClassLoader());
                hashMap.put(str2.substring(9), bundle2);
            }
        }
        l lVar = this.c;
        HashMap hashMap2 = (HashMap) lVar.k;
        HashMap hashMap3 = (HashMap) lVar.i;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        wp0 wp0Var = (wp0) bundle.getParcelable("state");
        if (wp0Var == null) {
            return;
        }
        hashMap3.clear();
        Iterator it = wp0Var.h.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            jp0Var = this.o;
            i = 2;
            if (!hasNext) {
                break;
            }
            Bundle G = lVar.G((String) it.next(), null);
            if (G != null) {
                dp0 dp0Var = (dp0) this.O.d.get(((cq0) G.getParcelable("state")).i);
                if (dp0Var != null) {
                    if (L(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + dp0Var);
                    }
                    aVar = new a(jp0Var, lVar, dp0Var, G);
                } else {
                    aVar = new a(this.o, this.c, this.w.v.getClassLoader(), I(), G);
                }
                dp0 dp0Var2 = aVar.c;
                dp0Var2.i = G;
                dp0Var2.A = this;
                if (L(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + dp0Var2.l + "): " + dp0Var2);
                }
                aVar.m(this.w.v.getClassLoader());
                lVar.z(aVar);
                aVar.e = this.v;
            }
        }
        xp0 xp0Var = this.O;
        xp0Var.getClass();
        Iterator it2 = new ArrayList(xp0Var.d.values()).iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            dp0 dp0Var3 = (dp0) it2.next();
            if (hashMap3.get(dp0Var3.l) == null) {
                if (L(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + dp0Var3 + " that was not found in the set of active Fragments " + wp0Var.h);
                }
                this.O.f(dp0Var3);
                dp0Var3.A = this;
                a aVar2 = new a(jp0Var, lVar, dp0Var3);
                aVar2.e = 1;
                aVar2.k();
                dp0Var3.s = true;
                aVar2.k();
            }
        }
        ArrayList<String> arrayList = wp0Var.i;
        ((ArrayList) lVar.j).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                dp0 d = lVar.d(str3);
                if (d == null) {
                    w82.r(jv1.g("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (L(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + d);
                }
                lVar.b(d);
            }
        }
        if (wp0Var.j != null) {
            this.d = new ArrayList(wp0Var.j.length);
            int i3 = 0;
            while (true) {
                qe[] qeVarArr = wp0Var.j;
                if (i3 >= qeVarArr.length) {
                    break;
                }
                qe qeVar = qeVarArr[i3];
                ArrayList arrayList2 = qeVar.i;
                pe peVar = new pe(this);
                int[] iArr = qeVar.h;
                int i4 = 0;
                int i5 = 0;
                while (i4 < iArr.length) {
                    gq0 gq0Var = new gq0();
                    int i6 = i4 + 1;
                    int i7 = i;
                    gq0Var.a = iArr[i4];
                    if (L(i7)) {
                        Log.v("FragmentManager", "Instantiate " + peVar + " op #" + i5 + " base fragment #" + iArr[i6]);
                    }
                    gq0Var.h = if1.values()[qeVar.j[i5]];
                    gq0Var.i = if1.values()[qeVar.k[i5]];
                    int i8 = i4 + 2;
                    gq0Var.c = iArr[i6] != 0 ? z : false;
                    int i9 = iArr[i8];
                    gq0Var.d = i9;
                    int i10 = iArr[i4 + 3];
                    gq0Var.e = i10;
                    int i11 = i4 + 5;
                    int i12 = iArr[i4 + 4];
                    gq0Var.f = i12;
                    i4 += 6;
                    int[] iArr2 = iArr;
                    int i13 = iArr2[i11];
                    gq0Var.g = i13;
                    peVar.b = i9;
                    peVar.c = i10;
                    peVar.d = i12;
                    peVar.e = i13;
                    peVar.b(gq0Var);
                    i5++;
                    i = i7;
                    iArr = iArr2;
                    z = true;
                }
                int i14 = i;
                peVar.f = qeVar.l;
                peVar.i = qeVar.m;
                peVar.g = true;
                peVar.j = qeVar.o;
                peVar.k = qeVar.p;
                peVar.l = qeVar.q;
                peVar.m = qeVar.r;
                peVar.n = qeVar.s;
                peVar.o = qeVar.t;
                peVar.p = qeVar.u;
                peVar.t = qeVar.n;
                for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                    String str4 = (String) arrayList2.get(i15);
                    if (str4 != null) {
                        ((gq0) peVar.a.get(i15)).b = lVar.d(str4);
                    }
                }
                peVar.c(1);
                if (L(i14)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + peVar.t + "): " + peVar);
                    PrintWriter printWriter = new PrintWriter(new ci1());
                    peVar.i("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(peVar);
                i3++;
                i = i14;
                z = true;
            }
            i2 = 0;
        } else {
            i2 = 0;
            this.d = new ArrayList();
        }
        this.k.set(wp0Var.k);
        String str5 = wp0Var.l;
        if (str5 != null) {
            dp0 d2 = lVar.d(str5);
            this.z = d2;
            r(d2);
        }
        ArrayList arrayList3 = wp0Var.m;
        if (arrayList3 != null) {
            for (int i16 = i2; i16 < arrayList3.size(); i16++) {
                this.l.put((String) arrayList3.get(i16), (re) wp0Var.n.get(i16));
            }
        }
        this.F = new ArrayDeque(wp0Var.o);
    }

    public final Bundle Z() {
        int i;
        ArrayList arrayList;
        qe[] qeVarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        F();
        w();
        z(true);
        this.H = true;
        this.O.i = true;
        l lVar = this.c;
        lVar.getClass();
        HashMap hashMap = (HashMap) lVar.i;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a aVar = (a) it.next();
            if (aVar != null) {
                dp0 dp0Var = aVar.c;
                String str = dp0Var.l;
                Bundle bundle3 = new Bundle();
                dp0 dp0Var2 = aVar.c;
                if (dp0Var2.h == -1 && (bundle = dp0Var2.i) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new cq0(dp0Var2));
                if (dp0Var2.h > 0) {
                    Bundle bundle4 = new Bundle();
                    dp0Var2.K(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    aVar.a.H0(dp0Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    dp0Var2.a0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Z = dp0Var2.C.Z();
                    if (!Z.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Z);
                    }
                    if (dp0Var2.O != null) {
                        aVar.o();
                    }
                    SparseArray<? extends Parcelable> sparseArray = dp0Var2.j;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = dp0Var2.k;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = dp0Var2.m;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                lVar.G(str, bundle3);
                arrayList2.add(dp0Var.l);
                if (L(2)) {
                    Log.v("FragmentManager", "Saved state of " + dp0Var + ": " + dp0Var.i);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.c.k;
        if (!hashMap2.isEmpty()) {
            l lVar2 = this.c;
            synchronized (((ArrayList) lVar2.j)) {
                try {
                    if (((ArrayList) lVar2.j).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) lVar2.j).size());
                        Iterator it2 = ((ArrayList) lVar2.j).iterator();
                        while (it2.hasNext()) {
                            dp0 dp0Var3 = (dp0) it2.next();
                            arrayList.add(dp0Var3.l);
                            if (L(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + dp0Var3.l + "): " + dp0Var3);
                            }
                        }
                    }
                } finally {
                }
            }
            int size = this.d.size();
            if (size > 0) {
                qeVarArr = new qe[size];
                for (i = 0; i < size; i++) {
                    qeVarArr[i] = new qe((pe) this.d.get(i));
                    if (L(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.d.get(i));
                    }
                }
            } else {
                qeVarArr = null;
            }
            wp0 wp0Var = new wp0();
            wp0Var.l = null;
            ArrayList arrayList3 = new ArrayList();
            wp0Var.m = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            wp0Var.n = arrayList4;
            wp0Var.h = arrayList2;
            wp0Var.i = arrayList;
            wp0Var.j = qeVarArr;
            wp0Var.k = this.k.get();
            dp0 dp0Var4 = this.z;
            if (dp0Var4 != null) {
                wp0Var.l = dp0Var4.l;
            }
            arrayList3.addAll(this.l.keySet());
            arrayList4.addAll(this.l.values());
            wp0Var.o = new ArrayList(this.F);
            bundle2.putParcelable("state", wp0Var);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(st2.j("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(st2.j("fragment_", str3), (Bundle) hashMap2.get(str3));
            }
        } else if (L(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle2;
        }
        return bundle2;
    }

    public final a a(dp0 dp0Var) {
        String str = dp0Var.U;
        if (str != null) {
            eq0.c(dp0Var, str);
        }
        if (L(2)) {
            Log.v("FragmentManager", "add: " + dp0Var);
        }
        a g = g(dp0Var);
        dp0Var.A = this;
        l lVar = this.c;
        lVar.z(g);
        if (!dp0Var.I) {
            lVar.b(dp0Var);
            dp0Var.s = false;
            if (dp0Var.O == null) {
                dp0Var.S = false;
            }
            if (M(dp0Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.w.w.removeCallbacks(this.P);
                    this.w.w.post(this.P);
                    i0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(fp0 fp0Var, aq1 aq1Var, dp0 dp0Var) {
        if (this.w != null) {
            w82.r("Already attached");
            return;
        }
        this.w = fp0Var;
        this.x = aq1Var;
        this.y = dp0Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (dp0Var != 0) {
            copyOnWriteArrayList.add(new pp0(dp0Var));
        } else if (fp0Var != null) {
            copyOnWriteArrayList.add(fp0Var);
        }
        if (this.y != null) {
            i0();
        }
        if (fp0Var != null) {
            b a = fp0Var.y.a();
            this.g = a;
            a.a(dp0Var != 0 ? dp0Var : fp0Var, this.j);
        }
        int i = 0;
        if (dp0Var != 0) {
            xp0 xp0Var = dp0Var.A.O;
            HashMap hashMap = xp0Var.e;
            xp0 xp0Var2 = (xp0) hashMap.get(dp0Var.l);
            if (xp0Var2 == null) {
                xp0Var2 = new xp0(xp0Var.g);
                hashMap.put(dp0Var.l, xp0Var2);
            }
            this.O = xp0Var2;
        } else if (fp0Var != null) {
            this.O = (xp0) new z53(fp0Var.y.g(), xp0.j).a(xp0.class);
        } else {
            this.O = new xp0(false);
        }
        this.O.i = Q();
        this.c.l = this.O;
        fp0 fp0Var2 = this.w;
        if (fp0Var2 != null && dp0Var == 0) {
            g8 b = fp0Var2.b();
            b.k("android:support:fragments", new lp0(0, (vp0) this));
            Bundle e = b.e("android:support:fragments");
            if (e != null) {
                Y(e);
            }
        }
        fp0 fp0Var3 = this.w;
        if (fp0Var3 != null) {
            yt ytVar = fp0Var3.y.r;
            String concat = "FragmentManager:".concat(dp0Var != 0 ? st2.o(new StringBuilder(), dp0Var.l, ":") : "");
            int i2 = 1;
            vp0 vp0Var = (vp0) this;
            this.C = ytVar.c(concat.concat("StartActivityForResult"), new l3(i2), new mp0(vp0Var, i2));
            int i3 = 2;
            this.D = ytVar.c(concat.concat("StartIntentSenderForResult"), new l3(i3), new mp0(vp0Var, i3));
            this.E = ytVar.c(concat.concat("RequestPermissions"), new l3(i), new mp0(vp0Var, i));
        }
        fp0 fp0Var4 = this.w;
        if (fp0Var4 != null) {
            fp0Var4.y.j(this.q);
        }
        fp0 fp0Var5 = this.w;
        if (fp0Var5 != null) {
            fp0Var5.y.t.add(this.r);
        }
        fp0 fp0Var6 = this.w;
        if (fp0Var6 != null) {
            fp0Var6.y.v.add(this.s);
        }
        fp0 fp0Var7 = this.w;
        if (fp0Var7 != null) {
            fp0Var7.y.w.add(this.t);
        }
        fp0 fp0Var8 = this.w;
        if (fp0Var8 == null || dp0Var != 0) {
            return;
        }
        rz rzVar = fp0Var8.y.j;
        ((CopyOnWriteArrayList) rzVar.j).add(this.u);
        ((Runnable) rzVar.i).run();
    }

    public final void b0(dp0 dp0Var, boolean z) {
        ViewGroup H = H(dp0Var);
        if (H == null || !(H instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) H).setDrawDisappearingViewsLast(!z);
    }

    public final void c(dp0 dp0Var) {
        if (L(2)) {
            Log.v("FragmentManager", "attach: " + dp0Var);
        }
        if (dp0Var.I) {
            dp0Var.I = false;
            if (dp0Var.r) {
                return;
            }
            this.c.b(dp0Var);
            if (L(2)) {
                Log.v("FragmentManager", "add from attach: " + dp0Var);
            }
            if (M(dp0Var)) {
                this.G = true;
            }
        }
    }

    public final void c0(dp0 dp0Var, if1 if1Var) {
        if (dp0Var == this.c.d(dp0Var.l) && (dp0Var.B == null || dp0Var.A == this)) {
            dp0Var.V = if1Var;
        } else {
            ya.m("Fragment ", dp0Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(dp0 dp0Var) {
        if (dp0Var != null) {
            if (dp0Var != this.c.d(dp0Var.l) || (dp0Var.B != null && dp0Var.A != this)) {
                ya.m("Fragment ", dp0Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        dp0 dp0Var2 = this.z;
        this.z = dp0Var;
        r(dp0Var2);
        r(this.z);
    }

    public final HashSet e() {
        b30 b30Var;
        HashSet hashSet = new HashSet();
        Iterator it = this.c.o().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((a) it.next()).c.N;
            if (viewGroup != null) {
                J().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof b30) {
                    b30Var = (b30) tag;
                } else {
                    b30Var = new b30(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, b30Var);
                }
                hashSet.add(b30Var);
            }
        }
        return hashSet;
    }

    public final void e0(dp0 dp0Var) {
        ViewGroup H = H(dp0Var);
        if (H != null) {
            cp0 cp0Var = dp0Var.R;
            if ((cp0Var == null ? 0 : cp0Var.e) + (cp0Var == null ? 0 : cp0Var.d) + (cp0Var == null ? 0 : cp0Var.c) + (cp0Var == null ? 0 : cp0Var.b) > 0) {
                if (H.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    H.setTag(R.id.visible_removing_fragment_view_tag, dp0Var);
                }
                dp0 dp0Var2 = (dp0) H.getTag(R.id.visible_removing_fragment_view_tag);
                cp0 cp0Var2 = dp0Var.R;
                boolean z = cp0Var2 != null ? cp0Var2.a : false;
                if (dp0Var2.R == null) {
                    return;
                }
                dp0Var2.k().a = z;
            }
        }
    }

    public final HashSet f(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator it = ((pe) arrayList.get(i)).a.iterator();
            while (it.hasNext()) {
                dp0 dp0Var = ((gq0) it.next()).b;
                if (dp0Var != null && (viewGroup = dp0Var.N) != null) {
                    hashSet.add(b30.i(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    public final a g(dp0 dp0Var) {
        String str = dp0Var.l;
        l lVar = this.c;
        a aVar = (a) ((HashMap) lVar.i).get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this.o, lVar, dp0Var);
        aVar2.m(this.w.v.getClassLoader());
        aVar2.e = this.v;
        return aVar2;
    }

    public final void g0() {
        Iterator it = this.c.o().iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            dp0 dp0Var = aVar.c;
            if (dp0Var.P) {
                if (this.b) {
                    this.K = true;
                } else {
                    dp0Var.P = false;
                    aVar.k();
                }
            }
        }
    }

    public final void h(dp0 dp0Var) {
        if (L(2)) {
            Log.v("FragmentManager", "detach: " + dp0Var);
        }
        if (dp0Var.I) {
            return;
        }
        dp0Var.I = true;
        if (dp0Var.r) {
            if (L(2)) {
                Log.v("FragmentManager", "remove from detach: " + dp0Var);
            }
            l lVar = this.c;
            synchronized (((ArrayList) lVar.j)) {
                ((ArrayList) lVar.j).remove(dp0Var);
            }
            dp0Var.r = false;
            if (M(dp0Var)) {
                this.G = true;
            }
            e0(dp0Var);
        }
    }

    public final void h0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ci1());
        fp0 fp0Var = this.w;
        if (fp0Var == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            fp0Var.y.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            h0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (dp0 dp0Var : this.c.u()) {
            if (dp0Var != null) {
                dp0Var.onConfigurationChanged(configuration);
                if (z) {
                    dp0Var.C.i(true, configuration);
                }
            }
        }
    }

    public final void i0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    this.j.h(true);
                    if (L(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = this.d.size() + (this.h != null ? 1 : 0) > 0 && P(this.y);
                if (L(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                this.j.h(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j() {
        if (this.v >= 1) {
            for (dp0 dp0Var : this.c.u()) {
                if (dp0Var != null) {
                    if (!dp0Var.H ? dp0Var.C.j() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        boolean z;
        boolean z2;
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z3 = false;
        for (dp0 dp0Var : this.c.u()) {
            if (dp0Var != null && O(dp0Var)) {
                if (dp0Var.H) {
                    z = false;
                } else {
                    if (dp0Var.K && dp0Var.L) {
                        dp0Var.B(menu, menuInflater);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z = z2 | dp0Var.C.k(menu, menuInflater);
                }
                if (z) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(dp0Var);
                    z3 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                dp0 dp0Var2 = (dp0) this.e.get(i);
                if (arrayList == null || !arrayList.contains(dp0Var2)) {
                    dp0Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z3;
    }

    public final void l() {
        Integer num;
        Integer num2;
        Integer num3;
        boolean z = true;
        this.J = true;
        z(true);
        w();
        fp0 fp0Var = this.w;
        l lVar = this.c;
        if (fp0Var != null) {
            z = ((xp0) lVar.l).h;
        } else {
            x7 x7Var = fp0Var.v;
            if (x7Var != null) {
                z = true ^ x7Var.isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((re) it.next()).h.iterator();
                while (it2.hasNext()) {
                    ((xp0) lVar.l).d((String) it2.next(), false);
                }
            }
        }
        u(-1);
        fp0 fp0Var2 = this.w;
        if (fp0Var2 != null) {
            fp0Var2.y.t.remove(this.r);
        }
        fp0 fp0Var3 = this.w;
        if (fp0Var3 != null) {
            fp0Var3.y.s.remove(this.q);
        }
        fp0 fp0Var4 = this.w;
        if (fp0Var4 != null) {
            fp0Var4.y.v.remove(this.s);
        }
        fp0 fp0Var5 = this.w;
        if (fp0Var5 != null) {
            fp0Var5.y.w.remove(this.t);
        }
        fp0 fp0Var6 = this.w;
        if (fp0Var6 != null && this.y == null) {
            rz rzVar = fp0Var6.y.j;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) rzVar.j;
            np0 np0Var = this.u;
            copyOnWriteArrayList.remove(np0Var);
            if (((HashMap) rzVar.k).remove(np0Var) == null) {
                ((Runnable) rzVar.i).run();
            } else {
                ya.a();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            this.j.g();
            this.g = null;
        }
        rz rzVar2 = this.C;
        if (rzVar2 != null) {
            yt ytVar = (yt) rzVar2.k;
            String str = (String) rzVar2.i;
            Bundle bundle = ytVar.g;
            HashMap hashMap = ytVar.f;
            if (!ytVar.d.contains(str) && (num3 = (Integer) ytVar.b.remove(str)) != null) {
                ytVar.a.remove(num3);
            }
            ytVar.e.remove(str);
            if (hashMap.containsKey(str)) {
                StringBuilder q = st2.q("Dropping pending result for request ", str, ": ");
                q.append(hashMap.get(str));
                Log.w("ActivityResultRegistry", q.toString());
                hashMap.remove(str);
            }
            if (bundle.containsKey(str)) {
                StringBuilder q2 = st2.q("Dropping pending result for request ", str, ": ");
                q2.append(bundle.getParcelable(str));
                Log.w("ActivityResultRegistry", q2.toString());
                bundle.remove(str);
            }
            if (ytVar.c.get(str) != null) {
                ya.a();
                return;
            }
            rz rzVar3 = this.D;
            yt ytVar2 = (yt) rzVar3.k;
            String str2 = (String) rzVar3.i;
            Bundle bundle2 = ytVar2.g;
            HashMap hashMap2 = ytVar2.f;
            if (!ytVar2.d.contains(str2) && (num2 = (Integer) ytVar2.b.remove(str2)) != null) {
                ytVar2.a.remove(num2);
            }
            ytVar2.e.remove(str2);
            if (hashMap2.containsKey(str2)) {
                StringBuilder q3 = st2.q("Dropping pending result for request ", str2, ": ");
                q3.append(hashMap2.get(str2));
                Log.w("ActivityResultRegistry", q3.toString());
                hashMap2.remove(str2);
            }
            if (bundle2.containsKey(str2)) {
                StringBuilder q4 = st2.q("Dropping pending result for request ", str2, ": ");
                q4.append(bundle2.getParcelable(str2));
                Log.w("ActivityResultRegistry", q4.toString());
                bundle2.remove(str2);
            }
            if (ytVar2.c.get(str2) != null) {
                ya.a();
                return;
            }
            rz rzVar4 = this.E;
            yt ytVar3 = (yt) rzVar4.k;
            String str3 = (String) rzVar4.i;
            Bundle bundle3 = ytVar3.g;
            HashMap hashMap3 = ytVar3.f;
            if (!ytVar3.d.contains(str3) && (num = (Integer) ytVar3.b.remove(str3)) != null) {
                ytVar3.a.remove(num);
            }
            ytVar3.e.remove(str3);
            if (hashMap3.containsKey(str3)) {
                StringBuilder q5 = st2.q("Dropping pending result for request ", str3, ": ");
                q5.append(hashMap3.get(str3));
                Log.w("ActivityResultRegistry", q5.toString());
                hashMap3.remove(str3);
            }
            if (bundle3.containsKey(str3)) {
                StringBuilder q6 = st2.q("Dropping pending result for request ", str3, ": ");
                q6.append(bundle3.getParcelable(str3));
                Log.w("ActivityResultRegistry", q6.toString());
                bundle3.remove(str3);
            }
            if (ytVar3.c.get(str3) == null) {
                return;
            }
            ya.a();
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            h0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (dp0 dp0Var : this.c.u()) {
            if (dp0Var != null) {
                dp0Var.M = true;
                if (z) {
                    dp0Var.C.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            h0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (dp0 dp0Var : this.c.u()) {
            if (dp0Var != null && z) {
                dp0Var.C.n(true);
            }
        }
    }

    public final void o() {
        Iterator it = this.c.q().iterator();
        while (it.hasNext()) {
            dp0 dp0Var = (dp0) it.next();
            if (dp0Var != null) {
                dp0Var.u();
                dp0Var.C.o();
            }
        }
    }

    public final boolean p() {
        if (this.v >= 1) {
            for (dp0 dp0Var : this.c.u()) {
                if (dp0Var != null) {
                    if (!dp0Var.H ? dp0Var.C.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v < 1) {
            return;
        }
        for (dp0 dp0Var : this.c.u()) {
            if (dp0Var != null && !dp0Var.H) {
                dp0Var.C.q();
            }
        }
    }

    public final void r(dp0 dp0Var) {
        if (dp0Var != null) {
            if (dp0Var != this.c.d(dp0Var.l)) {
                return;
            }
            dp0Var.A.getClass();
            boolean P = P(dp0Var);
            Boolean bool = dp0Var.q;
            if (bool == null || bool.booleanValue() != P) {
                dp0Var.q = Boolean.valueOf(P);
                vp0 vp0Var = dp0Var.C;
                vp0Var.i0();
                vp0Var.r(vp0Var.z);
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            h0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (dp0 dp0Var : this.c.u()) {
            if (dp0Var != null && z) {
                dp0Var.C.s(true);
            }
        }
    }

    public final boolean t(Menu menu) {
        boolean z;
        boolean z2;
        if (this.v < 1) {
            return false;
        }
        boolean z3 = false;
        for (dp0 dp0Var : this.c.u()) {
            if (dp0Var != null && O(dp0Var)) {
                if (dp0Var.H) {
                    z = false;
                } else {
                    if (dp0Var.K && dp0Var.L) {
                        dp0Var.I(menu);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z = dp0Var.C.t(menu) | z2;
                }
                if (z) {
                    z3 = true;
                }
            }
        }
        return z3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        dp0 dp0Var = this.y;
        if (dp0Var != null) {
            sb.append(dp0Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            fp0 fp0Var = this.w;
            if (fp0Var != null) {
                sb.append(fp0Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i) {
        try {
            this.b = true;
            for (a aVar : ((HashMap) this.c.i).values()) {
                if (aVar != null) {
                    aVar.e = i;
                }
            }
            R(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((b30) it.next()).h();
            }
            this.b = false;
            z(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2;
        String str3 = str + "    ";
        l lVar = this.c;
        ArrayList arrayList = (ArrayList) lVar.j;
        String str4 = str + "    ";
        HashMap hashMap = (HashMap) lVar.i;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (a aVar : hashMap.values()) {
                printWriter.print(str);
                if (aVar != null) {
                    dp0 dp0Var = aVar.c;
                    printWriter.println(dp0Var);
                    dp0Var.getClass();
                    printWriter.print(str4);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(dp0Var.E));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(dp0Var.F));
                    printWriter.print(" mTag=");
                    printWriter.println(dp0Var.G);
                    printWriter.print(str4);
                    printWriter.print("mState=");
                    printWriter.print(dp0Var.h);
                    printWriter.print(" mWho=");
                    printWriter.print(dp0Var.l);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(dp0Var.z);
                    printWriter.print(str4);
                    printWriter.print("mAdded=");
                    printWriter.print(dp0Var.r);
                    printWriter.print(" mRemoving=");
                    printWriter.print(dp0Var.s);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(dp0Var.u);
                    printWriter.print(" mInLayout=");
                    printWriter.println(dp0Var.v);
                    printWriter.print(str4);
                    printWriter.print("mHidden=");
                    printWriter.print(dp0Var.H);
                    printWriter.print(" mDetached=");
                    printWriter.print(dp0Var.I);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(dp0Var.L);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(dp0Var.K);
                    printWriter.print(str4);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(dp0Var.J);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(dp0Var.Q);
                    if (dp0Var.A != null) {
                        printWriter.print(str4);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(dp0Var.A);
                    }
                    if (dp0Var.B != null) {
                        printWriter.print(str4);
                        printWriter.print("mHost=");
                        printWriter.println(dp0Var.B);
                    }
                    if (dp0Var.D != null) {
                        printWriter.print(str4);
                        printWriter.print("mParentFragment=");
                        printWriter.println(dp0Var.D);
                    }
                    if (dp0Var.m != null) {
                        printWriter.print(str4);
                        printWriter.print("mArguments=");
                        printWriter.println(dp0Var.m);
                    }
                    if (dp0Var.i != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(dp0Var.i);
                    }
                    if (dp0Var.j != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(dp0Var.j);
                    }
                    if (dp0Var.k != null) {
                        printWriter.print(str4);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(dp0Var.k);
                    }
                    Object obj = dp0Var.n;
                    if (obj == null) {
                        up0 up0Var = dp0Var.A;
                        obj = (up0Var == null || (str2 = dp0Var.o) == null) ? null : up0Var.c.d(str2);
                    }
                    if (obj != null) {
                        printWriter.print(str4);
                        printWriter.print("mTarget=");
                        printWriter.print(obj);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(dp0Var.p);
                    }
                    printWriter.print(str4);
                    printWriter.print("mPopDirection=");
                    cp0 cp0Var = dp0Var.R;
                    printWriter.println(cp0Var == null ? false : cp0Var.a);
                    cp0 cp0Var2 = dp0Var.R;
                    if ((cp0Var2 == null ? 0 : cp0Var2.b) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getEnterAnim=");
                        cp0 cp0Var3 = dp0Var.R;
                        printWriter.println(cp0Var3 == null ? 0 : cp0Var3.b);
                    }
                    cp0 cp0Var4 = dp0Var.R;
                    if ((cp0Var4 == null ? 0 : cp0Var4.c) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getExitAnim=");
                        cp0 cp0Var5 = dp0Var.R;
                        printWriter.println(cp0Var5 == null ? 0 : cp0Var5.c);
                    }
                    cp0 cp0Var6 = dp0Var.R;
                    if ((cp0Var6 == null ? 0 : cp0Var6.d) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopEnterAnim=");
                        cp0 cp0Var7 = dp0Var.R;
                        printWriter.println(cp0Var7 == null ? 0 : cp0Var7.d);
                    }
                    cp0 cp0Var8 = dp0Var.R;
                    if ((cp0Var8 == null ? 0 : cp0Var8.e) != 0) {
                        printWriter.print(str4);
                        printWriter.print("getPopExitAnim=");
                        cp0 cp0Var9 = dp0Var.R;
                        printWriter.println(cp0Var9 == null ? 0 : cp0Var9.e);
                    }
                    if (dp0Var.N != null) {
                        printWriter.print(str4);
                        printWriter.print("mContainer=");
                        printWriter.println(dp0Var.N);
                    }
                    if (dp0Var.O != null) {
                        printWriter.print(str4);
                        printWriter.print("mView=");
                        printWriter.println(dp0Var.O);
                    }
                    if (dp0Var.n() != null) {
                        bu2 bu2Var = ((xg1) new z53(dp0Var.g(), xg1.e).a(xg1.class)).d;
                        if (bu2Var.e() > 0) {
                            printWriter.print(str4);
                            printWriter.println("Loaders:");
                            if (bu2Var.e() > 0) {
                                if (bu2Var.f(0) != null) {
                                    ya.a();
                                    return;
                                }
                                printWriter.print(str4);
                                printWriter.print("  #");
                                if (bu2Var.h) {
                                    zk2.a(bu2Var);
                                }
                                printWriter.print(bu2Var.i[0]);
                                printWriter.print(": ");
                                throw null;
                            }
                        }
                    }
                    printWriter.print(str4);
                    printWriter.println("Child " + dp0Var.C + ":");
                    dp0Var.C.v(str4.concat("  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                dp0 dp0Var2 = (dp0) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(dp0Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                dp0 dp0Var3 = (dp0) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(dp0Var3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                pe peVar = (pe) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(peVar.toString());
                peVar.i(str3, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj2 = (rp0) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void w() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((b30) it.next()).h();
        }
    }

    public final void x(rp0 rp0Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    w82.r("FragmentManager has been destroyed");
                    return;
                } else {
                    w82.r("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (Q()) {
                w82.r("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            try {
                if (this.w == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.a.add(rp0Var);
                    a0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(boolean z) {
        if (this.b) {
            w82.r("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                w82.r("FragmentManager has been destroyed");
                return;
            } else {
                w82.r("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.w.getLooper()) {
            w82.r("Must be called from main thread of fragment host");
            return;
        }
        if (!z && Q()) {
            w82.r("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }

    public final boolean z(boolean z) {
        boolean z2;
        ArrayList arrayList;
        pe peVar;
        y(z);
        if (!this.i && (peVar = this.h) != null) {
            peVar.s = false;
            peVar.d();
            if (L(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.h + " as part of execPendingActions for actions " + this.a);
            }
            this.h.e(false, false);
            this.a.add(0, this.h);
            Iterator it = this.h.a.iterator();
            while (it.hasNext()) {
                dp0 dp0Var = ((gq0) it.next()).b;
                if (dp0Var != null) {
                    dp0Var.t = false;
                }
            }
            this.h = null;
        }
        boolean z3 = false;
        while (true) {
            ArrayList arrayList2 = this.L;
            ArrayList arrayList3 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    z2 = false;
                } else {
                    try {
                        int size = this.a.size();
                        int i = 0;
                        z2 = false;
                        while (true) {
                            arrayList = this.a;
                            if (i >= size) {
                                break;
                            }
                            z2 |= ((rp0) arrayList.get(i)).a(arrayList2, arrayList3);
                            i++;
                        }
                        arrayList.clear();
                        this.w.w.removeCallbacks(this.P);
                    } finally {
                    }
                }
            }
            if (!z2) {
                break;
            }
            z3 = true;
            this.b = true;
            try {
                X(this.L, this.M);
            } finally {
                d();
            }
        }
        i0();
        if (this.K) {
            this.K = false;
            g0();
        }
        ((HashMap) this.c.i).values().removeAll(Collections.singleton(null));
        return z3;
    }
}
