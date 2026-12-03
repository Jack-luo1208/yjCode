package defpackage;

import android.os.Trace;
import java.net.URI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lbd;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-asset_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class bd extends qn1 {
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(defpackage.bd r10, defpackage.xa r11, java.net.URI r12, java.io.File r13, defpackage.rw r14) {
        /*
            boolean r0 = r14 instanceof defpackage.yc
            if (r0 == 0) goto L13
            r0 = r14
            yc r0 = (defpackage.yc) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            yc r0 = new yc
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.h
            int r1 = r0.j
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2d
            if (r1 != r3) goto L27
            defpackage.f73.f0(r14)
            goto L9c
        L27:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r10)
            return r2
        L2d:
            defpackage.f73.f0(r14)
            java.io.File r14 = r13.getParentFile()
            if (r14 == 0) goto L3d
            boolean r14 = r14.exists()
            if (r14 != r3) goto L3d
            goto L40
        L3d:
            r13.mkdirs()
        L40:
            r11.c()
            xa r14 = r10.b()
            dj1 r14 = r14.b
            com.facebook.react.bridge.ReactApplicationContext r14 = r14.f()
            if (r14 == 0) goto Lba
            java.lang.String r1 = r13.getParent()
            if (r1 == 0) goto Lb4
            java.util.EnumSet r14 = expo.modules.kotlin.services.FilePermissionService.a(r14, r1)
            yh0 r1 = defpackage.yh0.i
            boolean r14 = r14.contains(r1)
            r8 = 0
            if (r14 == 0) goto La0
            mw r11 = r11.f
            zc r4 = new zc
            r9 = 0
            r5 = r10
            r6 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            vx r10 = r11.getI()
            xc0 r11 = defpackage.xc0.h
            vx r10 = defpackage.a21.v(r10, r11, r3)
            l20 r11 = defpackage.k80.a
            if (r10 == r11) goto L87
            is1 r12 = defpackage.is1.l
            tx r12 = r10.get(r12)
            if (r12 != 0) goto L87
            vx r10 = r10.plus(r11)
        L87:
            h30 r11 = new h30
            r11.<init>(r10, r3)
            hy r10 = defpackage.hy.h
            r11.U(r10, r11, r4)
            r0.j = r3
            java.lang.Object r14 = r11.h(r0)
            fy r10 = defpackage.fy.h
            if (r14 != r10) goto L9c
            return r10
        L9c:
            r14.getClass()
            return r14
        La0:
            r6 = r12
            tl2 r10 = new tl2
            java.lang.String r11 = r6.toString()
            r11.getClass()
            java.lang.String r12 = "Unable to download asset from url: "
            java.lang.String r11 = r12.concat(r11)
            r10.<init>(r11, r8)
            throw r10
        Lb4:
            java.lang.String r10 = "Required value was null."
            defpackage.ya.i(r10)
            return r2
        Lba:
            bs r10 = new bs
            r11 = 10
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd.d(bd, xa, java.net.URI, java.io.File, rw):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x013f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(defpackage.bd r6, java.net.URI r7, defpackage.rw r8) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd.e(bd, java.net.URI, rw):java.lang.Object");
    }

    @Override // defpackage.qn1
    public final un1 a() {
        Object cj2Var;
        Object cj2Var2;
        Object cj2Var3;
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(bd.class + ".ModuleDefinition")));
        try {
            int i = 0;
            tn1 tn1Var = new tn1(this, false);
            tn1Var.l = "ExpoAsset";
            cd a = tn1Var.a("downloadAsync");
            String str = a.a;
            p63 p63Var = a.b;
            Map map = h7.a;
            d7 d7Var = (d7) h7.a.get(new Pair(ah2.a.b(URI.class), Boolean.FALSE));
            pw pwVar = null;
            if (d7Var == null) {
                try {
                    cj2Var = new r63(wu1.P(wv1.a(URI.class, false, null)), g7.s);
                } catch (Throwable th) {
                    cj2Var = new cj2(th);
                }
                if (cj2Var instanceof cj2) {
                    cj2Var = null;
                }
                r63 r63Var = (r63) cj2Var;
                if (r63Var == null) {
                    r63Var = bq1.Q(ah2.d(URI.class));
                }
                d7Var = new d7(p63Var, r63Var);
            }
            Map map2 = h7.a;
            d7 d7Var2 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.TRUE));
            if (d7Var2 == null) {
                try {
                    cj2Var2 = new r63(wu1.P(wv1.j), g7.t);
                } catch (Throwable th2) {
                    cj2Var2 = new cj2(th2);
                }
                if (cj2Var2 instanceof cj2) {
                    cj2Var2 = null;
                }
                r63 r63Var2 = (r63) cj2Var2;
                if (r63Var2 == null) {
                    r63Var2 = bq1.Q(ah2.b(String.class));
                }
                d7Var2 = new d7(p63Var, r63Var2);
            }
            Map map3 = h7.a;
            d7 d7Var3 = (d7) h7.a.get(new Pair(ah2.a.b(String.class), Boolean.FALSE));
            if (d7Var3 == null) {
                try {
                    cj2Var3 = new r63(wu1.P(wv1.i), g7.u);
                } catch (Throwable th3) {
                    cj2Var3 = new cj2(th3);
                }
                if (cj2Var3 instanceof cj2) {
                    cj2Var3 = null;
                }
                r63 r63Var3 = (r63) cj2Var3;
                if (r63Var3 == null) {
                    r63Var3 = bq1.Q(ah2.d(String.class));
                }
                d7Var3 = new d7(p63Var, r63Var3);
            }
            a.c = new bz2(str, new d7[]{d7Var, d7Var2, d7Var3}, new xc(i, pwVar, this));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }
}
