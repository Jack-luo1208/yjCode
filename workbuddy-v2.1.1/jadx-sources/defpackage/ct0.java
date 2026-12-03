package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ct0 implements Runnable {
    public static final ThreadLocal l = new ThreadLocal();
    public static final hl1 m = new hl1(6);
    public ArrayList h;
    public long i;
    public long j;
    public ArrayList k;

    public static jf2 c(RecyclerView recyclerView, int i, long j) {
        int K = recyclerView.l.K();
        for (int i2 = 0; i2 < K; i2++) {
            jf2 I = RecyclerView.I(recyclerView.l.J(i2));
            if (I.c == i && !I.f()) {
                return null;
            }
        }
        bf2 bf2Var = recyclerView.i;
        try {
            recyclerView.P();
            jf2 j2 = bf2Var.j(i, j);
            if (j2 != null) {
                if (!j2.e() || j2.f()) {
                    bf2Var.a(j2, false);
                } else {
                    bf2Var.g(j2.a);
                }
            }
            recyclerView.Q(false);
            return j2;
        } catch (Throwable th) {
            recyclerView.Q(false);
            throw th;
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.x && this.i == 0) {
            this.i = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        at0 at0Var = recyclerView.j0;
        at0Var.a = i;
        at0Var.b = i2;
    }

    public final void b(long j) {
        bt0 bt0Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        bt0 bt0Var2;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            at0 at0Var = recyclerView3.j0;
            if (windowVisibility == 0) {
                at0Var.b(recyclerView3, false);
                i += at0Var.d;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                at0 at0Var2 = recyclerView4.j0;
                int abs = Math.abs(at0Var2.b) + Math.abs(at0Var2.a);
                for (int i5 = 0; i5 < at0Var2.d * 2; i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        bt0Var2 = new bt0();
                        arrayList.add(bt0Var2);
                    } else {
                        bt0Var2 = (bt0) arrayList.get(i3);
                    }
                    int[] iArr = at0Var2.c;
                    int i6 = iArr[i5 + 1];
                    bt0Var2.a = i6 <= abs;
                    bt0Var2.b = abs;
                    bt0Var2.c = i6;
                    bt0Var2.d = recyclerView4;
                    bt0Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, m);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (bt0Var = (bt0) arrayList.get(i7)).d) != null; i7++) {
            jf2 c = c(recyclerView, bt0Var.e, bt0Var.a ? Long.MAX_VALUE : j);
            if (c != null && c.b != null && c.e() && !c.f() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.G && recyclerView2.l.K() != 0) {
                    bf2 bf2Var = recyclerView2.i;
                    re2 re2Var = recyclerView2.P;
                    if (re2Var != null) {
                        re2Var.e();
                    }
                    ve2 ve2Var = recyclerView2.s;
                    if (ve2Var != null) {
                        ve2Var.h0(bf2Var);
                        recyclerView2.s.i0(bf2Var);
                    }
                    bf2Var.a.clear();
                    bf2Var.e();
                }
                at0 at0Var3 = recyclerView2.j0;
                at0Var3.b(recyclerView2, true);
                if (at0Var3.d != 0) {
                    try {
                        int i8 = s43.a;
                        Trace.beginSection("RV Nested Prefetch");
                        gf2 gf2Var = recyclerView2.k0;
                        ne2 ne2Var = recyclerView2.r;
                        gf2Var.d = 1;
                        gf2Var.e = ne2Var.a();
                        gf2Var.g = false;
                        gf2Var.h = false;
                        gf2Var.i = false;
                        for (int i9 = 0; i9 < at0Var3.d * 2; i9 += 2) {
                            c(recyclerView2, at0Var3.c[i9], j);
                        }
                        Trace.endSection();
                        bt0Var.a = false;
                        bt0Var.b = 0;
                        bt0Var.c = 0;
                        bt0Var.d = null;
                        bt0Var.e = 0;
                    } catch (Throwable th) {
                        int i10 = s43.a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            bt0Var.a = false;
            bt0Var.b = 0;
            bt0Var.c = 0;
            bt0Var.d = null;
            bt0Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.h;
        try {
            int i = s43.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j) + this.j);
                }
            }
            this.i = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.i = 0L;
            int i3 = s43.a;
            Trace.endSection();
            throw th;
        }
    }
}
