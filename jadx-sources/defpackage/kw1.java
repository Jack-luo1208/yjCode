package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import expo.modules.kotlin.records.Record;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kw1 extends gb0 {
    public final /* synthetic */ int a;
    public final r63 b;
    public final Object c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0062  */
    /* JADX WARN: Type inference failed for: r5v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kw1(defpackage.p63 r12, defpackage.r63 r13, int r14) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw1.<init>(p63, r63, int):void");
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        switch (this.a) {
            case 0:
                return new ExpectedType(new SingleType(qy.s, null));
            default:
                return new ExpectedType(qy.t);
        }
    }

    @Override // defpackage.ss1, defpackage.n63
    public final boolean c() {
        switch (this.a) {
        }
        return false;
    }

    @Override // defpackage.gb0
    public final Object e(Object obj, xa xaVar, boolean z) {
        switch (this.a) {
            case 0:
                if (!(obj instanceof ReadableArray)) {
                    return (Pair) obj;
                }
                ReadableArray readableArray = (ReadableArray) obj;
                return new Pair(g(xaVar, readableArray, 0, z), g(xaVar, readableArray, 1, z));
            default:
                o0 o0Var = (o0) this.c;
                return obj instanceof ReadableMap ? o0Var.p0((ReadableMap) obj, xaVar, z) : obj instanceof Map ? o0Var.o0((Map) obj, xaVar, z) : (Record) obj;
        }
    }

    @Override // defpackage.gb0
    public final Object f(Dynamic dynamic, xa xaVar, boolean z) {
        switch (this.a) {
            case 0:
                ReadableArray asArray = dynamic.asArray();
                if (asArray != null) {
                    return new Pair(g(xaVar, asArray, 0, z), g(xaVar, asArray, 1, z));
                }
                throw new DynamicCastException(ah2.a.b(ReadableArray.class));
            default:
                try {
                    ReadableMap asMap = dynamic.asMap();
                    if (asMap != null) {
                        return ((o0) this.c).p0(asMap, xaVar, z);
                    }
                    throw new DynamicCastException(ah2.a.b(ReadableMap.class));
                } catch (Throwable th) {
                    CodedException unexpectedException = !(th instanceof CodedException) ? new UnexpectedException(th) : th;
                    r63 r63Var = this.b;
                    r63Var.getClass();
                    throw new tb("Cannot create a record of the type: '" + r63Var + "'.", unexpectedException);
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    public Object g(xa xaVar, ReadableArray readableArray, int i, boolean z) {
        Dynamic dynamic = readableArray.getDynamic(i);
        try {
            Object a = ((n63) ((List) this.c).get(i)).a(dynamic, xaVar, z);
            dynamic.recycle();
            return a;
        } catch (Throwable th) {
            try {
                CodedException unexpectedException = th instanceof CodedException ? th : new UnexpectedException(th);
                r63 r63Var = this.b;
                t52 t52Var = r63Var.a;
                boolean z2 = t52Var instanceof r52;
                ?? r1 = zc0.h;
                if (!z2) {
                    if (t52Var instanceof q52) {
                        ArrayList arrayList = ((q52) t52Var).d;
                        r1 = new ArrayList(ws.T(arrayList));
                        Iterator it = arrayList.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                vs.S();
                                throw null;
                            }
                            r1.add(new r63((t52) next, new n71(i2, 1, r63Var)));
                            i2 = i3;
                        }
                    } else if (!a21.h(t52Var, s52.a)) {
                        throw new qf();
                    }
                }
                throw new tb(r63Var, (r63) r1.get(i), dynamic.getType(), unexpectedException);
            } catch (Throwable th2) {
                dynamic.recycle();
                throw th2;
            }
        }
    }
}
