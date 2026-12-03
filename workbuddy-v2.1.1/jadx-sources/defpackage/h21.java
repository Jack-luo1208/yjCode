package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.records.Record;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h21 extends o0 {
    public final /* synthetic */ int i;
    public final qz2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h21(p63 p63Var, r63 r63Var, int i) {
        super(p63Var, r63Var);
        this.i = i;
        r63Var.getClass();
        switch (i) {
            case 1:
                super(p63Var, r63Var);
                this.j = new qz2(new wa(r63Var, 8, p63Var));
                break;
            default:
                this.j = new qz2(new wa(this, 3, p63Var));
                break;
        }
    }

    @Override // defpackage.o0
    public final Record o0(Map map, xa xaVar, boolean z) {
        int i = this.i;
        Class cls = Double.TYPE;
        Class cls2 = Float.TYPE;
        Class cls3 = Long.TYPE;
        Class cls4 = Integer.TYPE;
        qz2 qz2Var = this.j;
        Object obj = this.h;
        switch (i) {
            case 0:
                Object d = w0(pa3.I(((r63) obj).a.a())).d();
                for (f21 f21Var : (List) qz2Var.getValue()) {
                    String str = f21Var.a;
                    r63 r63Var = f21Var.b;
                    if (map.containsKey(str)) {
                        Object obj2 = map.get(str);
                        if (obj2 instanceof Number) {
                            Class a = r63Var.a.a();
                            obj2 = a21.h(a, cls4) ? Integer.valueOf(((Number) obj2).intValue()) : a21.h(a, cls3) ? Long.valueOf(((Number) obj2).longValue()) : a21.h(a, cls2) ? Float.valueOf(((Number) obj2).floatValue()) : a21.h(a, cls) ? Double.valueOf(((Number) obj2).doubleValue()) : (Number) obj2;
                        }
                        try {
                            f21Var.c.invoke(d, f21Var.d.a(obj2, xaVar, z));
                        } catch (Throwable th) {
                            throw new tb(f21Var.a, r63Var, obj2, !(th instanceof CodedException) ? new UnexpectedException(th) : th);
                        }
                    } else if (f21Var.e) {
                        throw new bs(str);
                    }
                }
                d.getClass();
                return (Record) d;
            default:
                r63 r63Var2 = (r63) obj;
                Object d2 = w0(pa3.I(r63Var2.a.a())).d();
                for (Map.Entry entry : ((Map) qz2Var.getValue()).entrySet()) {
                    o91 o91Var = (o91) entry.getKey();
                    eh2 eh2Var = (eh2) entry.getValue();
                    Object obj3 = eh2Var.b;
                    if (map.containsKey(obj3)) {
                        Object obj4 = map.get(obj3);
                        if (obj4 instanceof Number) {
                            b81 i2 = o91Var.getReturnType().i();
                            bh2 bh2Var = ah2.a;
                            obj4 = a21.h(i2, bh2Var.b(cls4)) ? Integer.valueOf(((Number) obj4).intValue()) : a21.h(i2, bh2Var.b(cls3)) ? Long.valueOf(((Number) obj4).longValue()) : a21.h(i2, bh2Var.b(cls2)) ? Float.valueOf(((Number) obj4).floatValue()) : a21.h(i2, bh2Var.b(cls)) ? Double.valueOf(((Number) obj4).doubleValue()) : (Number) obj4;
                        }
                        Field o = fr0.o(o91Var);
                        o.getClass();
                        try {
                            Object a2 = eh2Var.a.a(obj4, xaVar, z);
                            o.setAccessible(true);
                            o.set(d2, a2);
                        } catch (Throwable th2) {
                            throw new tb(o91Var.getName(), o91Var.getReturnType(), r63Var2, !(th2 instanceof CodedException) ? new UnexpectedException(th2) : th2);
                        }
                    } else if (eh2Var.c) {
                        throw new bs(o91Var);
                    }
                }
                d2.getClass();
                return (Record) d2;
        }
    }

    @Override // defpackage.o0
    public final Record p0(ReadableMap readableMap, xa xaVar, boolean z) {
        tb tbVar;
        tb tbVar2;
        int i = this.i;
        qz2 qz2Var = this.j;
        Object obj = this.h;
        switch (i) {
            case 0:
                Object d = w0(pa3.I(((r63) obj).a.a())).d();
                for (f21 f21Var : (List) qz2Var.getValue()) {
                    String str = f21Var.a;
                    if (readableMap.hasKey(str)) {
                        try {
                            try {
                                f21Var.c.invoke(d, f21Var.d.a(readableMap.getDynamic(str), xaVar, z));
                            } finally {
                            }
                        } finally {
                        }
                    } else if (f21Var.e) {
                        throw new bs(str);
                    }
                }
                d.getClass();
                return (Record) d;
            default:
                Object d2 = w0(pa3.I(((r63) obj).a.a())).d();
                for (Map.Entry entry : ((Map) qz2Var.getValue()).entrySet()) {
                    o91 o91Var = (o91) entry.getKey();
                    eh2 eh2Var = (eh2) entry.getValue();
                    String str2 = eh2Var.b;
                    if (readableMap.hasKey(str2)) {
                        Dynamic dynamic = readableMap.getDynamic(str2);
                        try {
                            Field o = fr0.o(o91Var);
                            o.getClass();
                            try {
                                Object a = eh2Var.a.a(dynamic, xaVar, z);
                                o.setAccessible(true);
                                o.set(d2, a);
                            } finally {
                            }
                        } finally {
                        }
                    } else if (eh2Var.c) {
                        throw new bs(o91Var);
                    }
                }
                d2.getClass();
                return (Record) d2;
        }
    }
}
