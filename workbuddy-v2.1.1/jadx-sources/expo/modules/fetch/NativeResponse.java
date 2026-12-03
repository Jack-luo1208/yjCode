package expo.modules.fetch;

import android.util.Log;
import defpackage.a21;
import defpackage.aj2;
import defpackage.ej0;
import defpackage.ey;
import defpackage.km;
import defpackage.kq1;
import defpackage.mc;
import defpackage.mu0;
import defpackage.rm;
import defpackage.wa2;
import defpackage.xa;
import defpackage.xp;
import defpackage.zi2;
import defpackage.zk2;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lexpo/modules/fetch/NativeResponse;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Lrm;", "expo_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class NativeResponse extends SharedObject implements rm {
    public final ey j;
    public final zi2 k;
    public aj2 l;
    public final ArrayList m;
    public kq1 n;
    public Exception o;
    public NativeRequestRedirect p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeResponse(xa xaVar, ey eyVar) {
        super(xaVar.b);
        eyVar.getClass();
        this.j = eyVar;
        this.k = new zi2(0);
        this.l = aj2.INITIALIZED;
        this.m = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050 A[Catch: IOException -> 0x002a, TryCatch #0 {IOException -> 0x002a, blocks: (B:11:0x0026, B:12:0x004b, B:18:0x0050, B:21:0x005f, B:23:0x0065, B:24:0x0035, B:28:0x0072, B:30:0x0078), top: B:10:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0048 -> B:12:0x004b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object r(expo.modules.fetch.NativeResponse r6, defpackage.uk r7, defpackage.rw r8) {
        /*
            boolean r0 = r8 instanceof defpackage.jq1
            if (r0 == 0) goto L13
            r0 = r8
            jq1 r0 = (defpackage.jq1) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            jq1 r0 = new jq1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            int r1 = r0.k
            r2 = 0
            aj2 r3 = defpackage.aj2.BODY_STREAMING_STARTED
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 != r4) goto L2c
            uk r7 = r0.h
            defpackage.f73.f0(r8)     // Catch: java.io.IOException -> L2a
            goto L4b
        L2a:
            r7 = move-exception
            goto L82
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r6)
            return r2
        L32:
            defpackage.f73.f0(r8)
        L35:
            l20 r8 = defpackage.k80.a     // Catch: java.io.IOException -> L2a
            a20 r8 = defpackage.a20.h     // Catch: java.io.IOException -> L2a
            iq1 r1 = new iq1     // Catch: java.io.IOException -> L2a
            r1.<init>(r7, r2, r4)     // Catch: java.io.IOException -> L2a
            r0.h = r7     // Catch: java.io.IOException -> L2a
            r0.k = r4     // Catch: java.io.IOException -> L2a
            java.lang.Object r8 = defpackage.wa2.i0(r8, r1, r0)     // Catch: java.io.IOException -> L2a
            fy r1 = defpackage.fy.h
            if (r8 != r1) goto L4b
            return r1
        L4b:
            byte[] r8 = (byte[]) r8     // Catch: java.io.IOException -> L2a
            if (r8 != 0) goto L50
            goto L9c
        L50:
            aj2 r1 = defpackage.aj2.RESPONSE_RECEIVED     // Catch: java.io.IOException -> L2a
            aj2 r5 = defpackage.aj2.BODY_STREAMING_CANCELED     // Catch: java.io.IOException -> L2a
            aj2[] r5 = new defpackage.aj2[]{r1, r3, r5}     // Catch: java.io.IOException -> L2a
            boolean r5 = r6.y(r5)     // Catch: java.io.IOException -> L2a
            if (r5 == 0) goto L5f
            goto L9c
        L5f:
            aj2 r5 = r6.u()     // Catch: java.io.IOException -> L2a
            if (r5 != r1) goto L72
            zi2 r1 = r6.k     // Catch: java.io.IOException -> L2a
            r1.getClass()     // Catch: java.io.IOException -> L2a
            r1.b = r4     // Catch: java.io.IOException -> L2a
            java.util.ArrayList r1 = r1.a     // Catch: java.io.IOException -> L2a
            r1.add(r8)     // Catch: java.io.IOException -> L2a
            goto L35
        L72:
            aj2 r1 = r6.u()     // Catch: java.io.IOException -> L2a
            if (r1 != r3) goto L9c
            java.lang.String r1 = "didReceiveResponseData"
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch: java.io.IOException -> L2a
            r6.j(r1, r8)     // Catch: java.io.IOException -> L2a
            goto L35
        L82:
            r6.o = r7
            aj2 r8 = r6.u()
            if (r8 != r3) goto L97
            java.lang.String r7 = defpackage.zk2.x(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "didFailWithError"
            r6.j(r8, r7)
        L97:
            aj2 r7 = defpackage.aj2.ERROR_RECEIVED
            r6.D(r7)
        L9c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.fetch.NativeResponse.r(expo.modules.fetch.NativeResponse, uk, rw):java.lang.Object");
    }

    public final void D(aj2 aj2Var) {
        synchronized (this) {
            this.l = aj2Var;
        }
        wa2.G(this.j, null, null, new ej0(this, aj2Var, null, 6), 3);
    }

    public final byte[] J() {
        aj2 aj2Var = aj2.RESPONSE_RECEIVED;
        aj2 aj2Var2 = aj2.BODY_COMPLETED;
        if (y(aj2Var, aj2Var2)) {
            return null;
        }
        aj2 u = u();
        zi2 zi2Var = this.k;
        if (u == aj2Var) {
            D(aj2.BODY_STREAMING_STARTED);
            j("didReceiveResponseData", new Object[]{zi2Var.b(false).array()});
        } else if (u() == aj2Var2) {
            return zi2Var.b(false).array();
        }
        return null;
    }

    public final void K(List list, Function1 function1) {
        if (list.contains(u())) {
            function1.invoke(u());
        } else {
            this.m.add(new mu0(list, 1, function1));
        }
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void b() {
        this.k.b(false);
    }

    @Override // defpackage.rm
    public final void onFailure(km kmVar, IOException iOException) {
        if (a21.h(iOException.getMessage(), "Canceled")) {
            return;
        }
        aj2 aj2Var = aj2.BODY_STREAMING_CANCELED;
        aj2 aj2Var2 = aj2.STARTED;
        aj2 aj2Var3 = aj2.RESPONSE_RECEIVED;
        aj2 aj2Var4 = aj2.BODY_STREAMING_STARTED;
        if (y(aj2Var2, aj2Var3, aj2Var4, aj2Var)) {
            return;
        }
        if (u() == aj2Var4) {
            j("didFailWithError", new Object[]{zk2.x(iOException)});
        }
        this.o = iOException;
        D(aj2.ERROR_RECEIVED);
        j("readyForJSFinalization", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005e A[LOOP:0: B:6:0x0055->B:8:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0071 A[SYNTHETIC] */
    @Override // defpackage.rm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResponse(defpackage.km r10, defpackage.xi2 r11) {
        /*
            r9 = this;
            int r2 = r11.l
            r10 = 0
            r0 = 308(0x134, float:4.32E-43)
            r1 = 307(0x133, float:4.3E-43)
            if (r2 == r1) goto Lf
            if (r2 == r0) goto Lf
            switch(r2) {
                case 300: goto Lf;
                case 301: goto Lf;
                case 302: goto Lf;
                case 303: goto Lf;
                default: goto Le;
            }
        Le:
            goto L43
        Lf:
            expo.modules.fetch.NativeRequestRedirect r3 = r9.p
            expo.modules.fetch.NativeRequestRedirect r4 = expo.modules.fetch.NativeRequestRedirect.ERROR
            if (r3 != r4) goto L43
            r11.close()
            bs r11 = new bs
            r0 = 22
            r11.<init>(r0)
            r9.o = r11
            aj2 r0 = r9.u()
            aj2 r1 = defpackage.aj2.BODY_STREAMING_STARTED
            if (r0 != r1) goto L36
            java.lang.String r11 = defpackage.zk2.x(r11)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r0 = "didFailWithError"
            r9.j(r0, r11)
        L36:
            aj2 r11 = defpackage.aj2.ERROR_RECEIVED
            r9.D(r11)
            java.lang.String r11 = "readyForJSFinalization"
            java.lang.Object[] r10 = new java.lang.Object[r10]
            r9.j(r11, r10)
            return
        L43:
            java.lang.String r3 = r11.k
            xu0 r4 = r11.n
            r5 = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r6 = defpackage.ws.T(r4)
            r1.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L55:
            r6 = r4
            e0 r6 = (defpackage.e0) r6
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L71
            java.lang.Object r6 = r6.next()
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r7 = r6.h
            java.lang.Object r6 = r6.i
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r7, r6)
            r1.add(r8)
            goto L55
        L71:
            int r4 = r11.l
            if (r4 == r5) goto L7c
            if (r4 == r0) goto L7c
            switch(r4) {
                case 300: goto L7c;
                case 301: goto L7c;
                case 302: goto L7c;
                case 303: goto L7c;
                default: goto L7a;
            }
        L7a:
            r5 = r10
            goto L7e
        L7c:
            r10 = 1
            goto L7a
        L7e:
            c9 r10 = r11.i
            java.lang.Object r10 = r10.j
            sw0 r10 = (defpackage.sw0) r10
            java.lang.String r4 = r10.i
            kq1 r0 = new kq1
            r0.<init>(r1, r2, r3, r4, r5)
            r9.n = r0
            aj2 r10 = defpackage.aj2.RESPONSE_RECEIVED
            r9.D(r10)
            zc r10 = new zc
            r0 = 0
            r10.<init>(r11, r9, r0)
            r11 = 3
            ey r9 = r9.j
            defpackage.wa2.G(r9, r0, r0, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.fetch.NativeResponse.onResponse(km, xi2):void");
    }

    public final aj2 u() {
        aj2 aj2Var;
        synchronized (this) {
            aj2Var = this.l;
        }
        return aj2Var;
    }

    public final boolean y(aj2... aj2VarArr) {
        if (mc.b0(u(), aj2VarArr)) {
            return false;
        }
        String u0 = mc.u0(aj2VarArr, ",", null, null, new xp(15), 30);
        Log.w("NativeResponse", "Invalid state - currentState[" + u().h + "] validStates[" + u0 + "]");
        return true;
    }
}
