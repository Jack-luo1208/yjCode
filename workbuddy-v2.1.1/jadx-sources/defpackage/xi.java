package defpackage;

import androidx.appcompat.widget.ActionMenuView;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.File;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xi implements qe3, jk0, xm1 {
    public final /* synthetic */ int h;
    public boolean i;
    public final Object j;

    public xi() {
        this.h = 4;
        this.j = new HashMap();
        this.i = true;
    }

    public /* synthetic */ xi(int i, Object obj) {
        this.h = i;
        this.j = obj;
    }

    public /* synthetic */ xi(Object obj, boolean z, int i) {
        this.h = i;
        this.j = obj;
        this.i = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xi(ks1 ks1Var, boolean z) {
        this(5, ks1Var);
        this.h = 5;
        this.i = z;
    }

    public boolean a() {
        return this.i;
    }

    @Override // defpackage.xm1
    public void b(hm1 hm1Var, boolean z) {
        b3 b3Var;
        a43 a43Var = (a43) this.j;
        if (this.i) {
            return;
        }
        this.i = true;
        ActionMenuView actionMenuView = a43Var.f.a.h;
        if (actionMenuView != null && (b3Var = actionMenuView.A) != null) {
            b3Var.c();
            w2 w2Var = b3Var.B;
            if (w2Var != null && w2Var.b()) {
                w2Var.i.dismiss();
            }
        }
        a43Var.g.onPanelClosed(108, hm1Var);
        this.i = false;
    }

    public boolean c(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            w82.a();
            return false;
        }
        if (((ks1) this.j) == null) {
            return a();
        }
        char c = 2;
        for (int i2 = 0; i2 < i && c == 2; i2++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i2));
            xi xiVar = a23.a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            c = 2;
                            break;
                    }
                }
                c = 0;
            }
            c = 1;
        }
        if (c == 0) {
            return true;
        }
        if (c != 1) {
            return a();
        }
        return false;
    }

    public void d(String str, HashMap hashMap) {
        if (this.i) {
            ((HashMap) this.j).put(str, hashMap);
        } else {
            w82.r("Underlying map has already been built");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    @Override // defpackage.qe3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.wh3 g(android.view.View r17, defpackage.wh3 r18, defpackage.re3 r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            sh3 r4 = r2.a
            r5 = 519(0x207, float:7.27E-43)
            m01 r5 = r4.h(r5)
            r6 = 32
            m01 r4 = r4.h(r6)
            java.lang.Object r6 = r0.j
            com.google.android.material.bottomsheet.BottomSheetBehavior r6 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r6
            boolean r7 = r6.o
            int r8 = r5.b
            int r9 = r5.c
            int r10 = r5.a
            r6.w = r8
            int r8 = r1.getLayoutDirection()
            r12 = 1
            if (r8 != r12) goto L2d
            r8 = r12
            goto L2e
        L2d:
            r8 = 0
        L2e:
            int r13 = r1.getPaddingBottom()
            int r14 = r1.getPaddingLeft()
            int r15 = r1.getPaddingRight()
            if (r7 == 0) goto L45
            int r13 = r2.a()
            r6.v = r13
            int r11 = r3.d
            int r13 = r13 + r11
        L45:
            boolean r11 = r6.p
            if (r11 == 0) goto L52
            if (r8 == 0) goto L4e
            int r11 = r3.c
            goto L50
        L4e:
            int r11 = r3.a
        L50:
            int r14 = r11 + r10
        L52:
            boolean r11 = r6.q
            if (r11 == 0) goto L5f
            if (r8 == 0) goto L5b
            int r3 = r3.a
            goto L5d
        L5b:
            int r3 = r3.c
        L5d:
            int r15 = r3 + r9
        L5f:
            android.view.ViewGroup$LayoutParams r3 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            boolean r8 = r6.s
            if (r8 == 0) goto L71
            int r8 = r3.leftMargin
            if (r8 == r10) goto L71
            r3.leftMargin = r10
            r11 = r12
            goto L72
        L71:
            r11 = 0
        L72:
            boolean r8 = r6.t
            if (r8 == 0) goto L7d
            int r8 = r3.rightMargin
            if (r8 == r9) goto L7d
            r3.rightMargin = r9
            r11 = r12
        L7d:
            boolean r8 = r6.u
            if (r8 == 0) goto L8a
            int r8 = r3.topMargin
            int r5 = r5.b
            if (r8 == r5) goto L8a
            r3.topMargin = r5
            goto L8b
        L8a:
            r12 = r11
        L8b:
            if (r12 == 0) goto L90
            r1.setLayoutParams(r3)
        L90:
            int r3 = r1.getPaddingTop()
            r1.setPadding(r14, r3, r15, r13)
            boolean r0 = r0.i
            if (r0 == 0) goto L9f
            int r1 = r4.d
            r6.m = r1
        L9f:
            if (r7 != 0) goto La5
            if (r0 == 0) goto La4
            goto La5
        La4:
            return r2
        La5:
            r6.X()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi.g(android.view.View, wh3, re3):wh3");
    }

    @Override // defpackage.jk0
    public void k(File file) {
        if (this.i || !a21.h(file, (File) ((c5) this.j).c)) {
            return;
        }
        this.i = true;
    }

    @Override // defpackage.jk0
    public void l(File file) {
        c5 c5Var = (c5) this.j;
        if (!((File) c5Var.b).equals(file) && !this.i) {
            file.getClass();
            file.delete();
        }
        if (this.i && a21.h(file, (File) c5Var.c)) {
            this.i = false;
        }
    }

    @Override // defpackage.jk0
    public void n(File file) {
        c5 c5Var;
        m9 i;
        if (this.i && (i = c5.i((c5Var = (c5) this.j), file)) != null) {
            String str = (String) i.i;
            if (str != ".tmp") {
                aq1.p(str == ".cnt");
                return;
            }
            long lastModified = file.lastModified();
            ((js1) c5Var.e).getClass();
            if (lastModified > System.currentTimeMillis() - 1800000) {
                return;
            }
        }
        file.delete();
    }

    @Override // defpackage.xm1
    public boolean r(hm1 hm1Var) {
        ((a43) this.j).g.onMenuOpened(108, hm1Var);
        return true;
    }

    public String toString() {
        switch (this.h) {
            case 3:
                return this.i ? "FALL_THROUGH" : String.valueOf(this.j);
            default:
                return super.toString();
        }
    }
}
