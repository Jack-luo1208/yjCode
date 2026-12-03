package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class k6 implements Function1 {
    public final /* synthetic */ int h;
    public static final k6 i = new k6(0);
    public static final k6 j = new k6(1);
    public static final k6 k = new k6(2);
    public static final k6 l = new k6(3);
    public static final k6 m = new k6(4);
    public static final k6 n = new k6(5);
    public static final k6 o = new k6(6);
    public static final k6 p = new k6(7);
    public static final k6 q = new k6(8);
    public static final k6 r = new k6(9);
    public static final k6 s = new k6(10);
    public static final k6 t = new k6(11);
    public static final k6 u = new k6(12);
    public static final k6 v = new k6(13);
    public static final k6 w = new k6(14);
    public static final k6 x = new k6(15);
    public static final k6 y = new k6(16);
    public static final k6 z = new k6(17);
    public static final k6 A = new k6(18);
    public static final k6 B = new k6(19);
    public static final k6 C = new k6(20);
    public static final k6 D = new k6(21);
    public static final k6 E = new k6(22);
    public static final k6 F = new k6(23);
    public static final k6 G = new k6(24);
    public static final k6 H = new k6(25);
    public static final k6 I = new k6(26);
    public static final k6 J = new k6(27);
    public static final k6 K = new k6(28);
    public static final k6 L = new k6(29);

    public /* synthetic */ k6(int i2) {
        this.h = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String obj2;
        ed1 type;
        int i2 = this.h;
        zc0 zc0Var = zc0.h;
        switch (i2) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    obj2 = Arrays.toString((boolean[]) value);
                    obj2.getClass();
                } else if (value instanceof char[]) {
                    obj2 = Arrays.toString((char[]) value);
                    obj2.getClass();
                } else if (value instanceof byte[]) {
                    obj2 = Arrays.toString((byte[]) value);
                    obj2.getClass();
                } else if (value instanceof short[]) {
                    obj2 = Arrays.toString((short[]) value);
                    obj2.getClass();
                } else if (value instanceof int[]) {
                    obj2 = Arrays.toString((int[]) value);
                    obj2.getClass();
                } else if (value instanceof float[]) {
                    obj2 = Arrays.toString((float[]) value);
                    obj2.getClass();
                } else if (value instanceof long[]) {
                    obj2 = Arrays.toString((long[]) value);
                    obj2.getClass();
                } else if (value instanceof double[]) {
                    obj2 = Arrays.toString((double[]) value);
                    obj2.getClass();
                } else if (value instanceof Object[]) {
                    obj2 = Arrays.toString((Object[]) value);
                    obj2.getClass();
                } else {
                    obj2 = value.toString();
                }
                return str + '=' + obj2;
            case 1:
                om omVar = (om) obj;
                int i3 = jl.l;
                omVar.getClass();
                return Boolean.valueOf(us.d0(ju2.f, m83.m(omVar)));
            case 2:
                om omVar2 = (om) obj;
                int i4 = jl.l;
                omVar2.getClass();
                return Boolean.valueOf((omVar2 instanceof ms0) && us.d0(ju2.f, m83.m(omVar2)));
            case 3:
                Class cls = (Class) obj;
                m9 m9Var = hm.a;
                cls.getClass();
                return new w71(cls);
            case 4:
                Class cls2 = (Class) obj;
                m9 m9Var2 = hm.a;
                cls2.getClass();
                return new d91(cls2);
            case BinaryTag.DOUBLE /* 5 */:
                Class cls3 = (Class) obj;
                m9 m9Var3 = hm.a;
                cls3.getClass();
                return ir0.s(hm.a(cls3), zc0Var, false, zc0Var);
            case BinaryTag.LIST /* 6 */:
                Class cls4 = (Class) obj;
                m9 m9Var4 = hm.a;
                cls4.getClass();
                return ir0.s(hm.a(cls4), zc0Var, true, zc0Var);
            case BinaryTag.MAP /* 7 */:
                m9 m9Var5 = hm.a;
                ((Class) obj).getClass();
                return new ConcurrentHashMap();
            case 8:
                ea3 ea3Var = (ea3) obj;
                ea3Var.getClass();
                return Boolean.valueOf(ea3Var.h0() instanceof ao);
            case 9:
                ((ms0) obj).getClass();
                return null;
            case 10:
                ((ms0) obj).getClass();
                return null;
            case 11:
                ((ms0) obj).getClass();
                return null;
            case 12:
                om omVar3 = (om) obj;
                omVar3.getClass();
                return Boolean.valueOf(jo0.B(omVar3));
            case 13:
                w6 w6Var = (w6) obj;
                w6Var.getClass();
                return new pc(1 == true ? 1 : 0, w6Var);
            case 14:
                ed1 ed1Var = (ed1) obj;
                m40 m40Var = m40.c;
                ed1Var.getClass();
                return ed1Var;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                m40 m40Var2 = m40.c;
                return "";
            case 16:
                ed1 ed1Var2 = (ed1) obj;
                v91[] v91VarArr = p40.Y;
                ed1Var2.getClass();
                return ed1Var2;
            case 17:
                v91[] v91VarArr2 = p40.Y;
                ((eb3) obj).getClass();
                return "...";
            case 18:
                k00 k00Var = (k00) obj;
                int i5 = t40.a;
                k00Var.getClass();
                return k00Var.i();
            case 19:
                return ((eb3) obj).getType();
            case 20:
                ((lq) obj).getClass();
                return 0;
            case 21:
                return Boolean.TRUE;
            case 22:
                ed1 ed1Var3 = (ed1) obj;
                ed1Var3.getClass();
                return ed1Var3.toString();
            case 23:
                ed1 ed1Var4 = (ed1) obj;
                ed1Var4.getClass();
                return ed1Var4.toString();
            case 24:
                vn1 vn1Var = (vn1) obj;
                Map map = f31.a;
                vn1Var.getClass();
                eb3 u2 = jo0.u(d31.b, vn1Var.h().j(zw2.t));
                return (u2 == null || (type = u2.getType()) == null) ? he0.c(ge0.J, new String[0]) : type;
            case 25:
                vn1 vn1Var2 = (vn1) obj;
                h10 h10Var = k51.d;
                vn1Var2.getClass();
                List list = (List) pa3.N(vn1Var2.Q(k51.f).l, re1.o[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (obj3 instanceof fl) {
                        arrayList.add(obj3);
                    }
                }
                return (fl) us.i0(arrayList);
            case 26:
                Class<?> returnType = ((Method) obj).getReturnType();
                returnType.getClass();
                return tf2.b(returnType);
            case 27:
                Class cls5 = (Class) obj;
                cls5.getClass();
                return tf2.b(cls5);
            case 28:
                r02 r02Var = (r02) obj;
                gh2 gh2Var = i81.h;
                r02Var.getClass();
                return m40.e.w(r02Var) + " | " + sk2.b(r02Var).e();
            default:
                ms0 ms0Var = (ms0) obj;
                gh2 gh2Var2 = i81.h;
                ms0Var.getClass();
                return m40.e.w(ms0Var) + " | " + sk2.c(ms0Var).a();
        }
    }
}
