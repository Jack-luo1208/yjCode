package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dd1 {
    public static final dd1 A;
    public static final dd1 B;
    public static final dd1 C;
    public static final dd1 D;
    public static final dd1 E;
    public static final dd1 F;
    public static final dd1 G;
    public static final dd1 H;
    public static final dd1 I;
    public static final dd1 J;
    public static final dd1 K;
    public static final dd1 L;
    public static final dd1 M;
    public static final dd1 N;
    public static final dd1 O;
    public static final dd1 P;
    public static final /* synthetic */ dd1[] Q;
    public static final /* synthetic */ nd0 R;
    public static final HashMap i;
    public static final List j;
    public static final List k;
    public static final List l;
    public static final List m;
    public static final List n;
    public static final List o;
    public static final List p;
    public static final List q;
    public static final List r;
    public static final List s;
    public static final List t;
    public static final List u;
    public static final dd1 v;
    public static final dd1 w;
    public static final dd1 x;
    public static final dd1 y;
    public static final dd1 z;
    public final boolean h;

    static {
        dd1 dd1Var = new dd1("CLASS", 0, true);
        v = dd1Var;
        dd1 dd1Var2 = new dd1("ANNOTATION_CLASS", 1, true);
        w = dd1Var2;
        dd1 dd1Var3 = new dd1("TYPE_PARAMETER", 2, false);
        x = dd1Var3;
        dd1 dd1Var4 = new dd1("PROPERTY", 3, true);
        y = dd1Var4;
        dd1 dd1Var5 = new dd1("FIELD", 4, true);
        z = dd1Var5;
        dd1 dd1Var6 = new dd1("LOCAL_VARIABLE", 5, true);
        A = dd1Var6;
        dd1 dd1Var7 = new dd1("VALUE_PARAMETER", 6, true);
        B = dd1Var7;
        dd1 dd1Var8 = new dd1("CONSTRUCTOR", 7, true);
        C = dd1Var8;
        dd1 dd1Var9 = new dd1("FUNCTION", 8, true);
        D = dd1Var9;
        dd1 dd1Var10 = new dd1("PROPERTY_GETTER", 9, true);
        E = dd1Var10;
        dd1 dd1Var11 = new dd1("PROPERTY_SETTER", 10, true);
        F = dd1Var11;
        dd1 dd1Var12 = new dd1("TYPE", 11, false);
        G = dd1Var12;
        dd1 dd1Var13 = new dd1("EXPRESSION", 12, false);
        dd1 dd1Var14 = new dd1("FILE", 13, false);
        H = dd1Var14;
        dd1 dd1Var15 = new dd1("TYPEALIAS", 14, false);
        dd1 dd1Var16 = new dd1("TYPE_PROJECTION", 15, false);
        dd1 dd1Var17 = new dd1("STAR_PROJECTION", 16, false);
        dd1 dd1Var18 = new dd1("PROPERTY_PARAMETER", 17, false);
        dd1 dd1Var19 = new dd1("CLASS_ONLY", 18, false);
        I = dd1Var19;
        dd1 dd1Var20 = new dd1("OBJECT", 19, false);
        J = dd1Var20;
        dd1 dd1Var21 = new dd1("STANDALONE_OBJECT", 20, false);
        K = dd1Var21;
        dd1 dd1Var22 = new dd1("COMPANION_OBJECT", 21, false);
        L = dd1Var22;
        dd1 dd1Var23 = new dd1("INTERFACE", 22, false);
        M = dd1Var23;
        dd1 dd1Var24 = new dd1("ENUM_CLASS", 23, false);
        N = dd1Var24;
        dd1 dd1Var25 = new dd1("ENUM_ENTRY", 24, false);
        O = dd1Var25;
        dd1 dd1Var26 = new dd1("LOCAL_CLASS", 25, false);
        P = dd1Var26;
        dd1[] dd1VarArr = {dd1Var, dd1Var2, dd1Var3, dd1Var4, dd1Var5, dd1Var6, dd1Var7, dd1Var8, dd1Var9, dd1Var10, dd1Var11, dd1Var12, dd1Var13, dd1Var14, dd1Var15, dd1Var16, dd1Var17, dd1Var18, dd1Var19, dd1Var20, dd1Var21, dd1Var22, dd1Var23, dd1Var24, dd1Var25, dd1Var26, new dd1("LOCAL_FUNCTION", 26, false), new dd1("MEMBER_FUNCTION", 27, false), new dd1("TOP_LEVEL_FUNCTION", 28, false), new dd1("MEMBER_PROPERTY", 29, false), new dd1("MEMBER_PROPERTY_WITH_BACKING_FIELD", 30, false), new dd1("MEMBER_PROPERTY_WITH_DELEGATE", 31, false), new dd1("MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 32, false), new dd1("TOP_LEVEL_PROPERTY", 33, false), new dd1("TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD", 34, false), new dd1("TOP_LEVEL_PROPERTY_WITH_DELEGATE", 35, false), new dd1("TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 36, false), new dd1("BACKING_FIELD", 37, true), new dd1("INITIALIZER", 38, false), new dd1("DESTRUCTURING_DECLARATION", 39, false), new dd1("LAMBDA_EXPRESSION", 40, false), new dd1("ANONYMOUS_FUNCTION", 41, false), new dd1("OBJECT_LITERAL", 42, false)};
        Q = dd1VarArr;
        nd0 nd0Var = new nd0(dd1VarArr);
        R = nd0Var;
        i = new HashMap();
        e0 e0Var = new e0(0, nd0Var);
        while (e0Var.hasNext()) {
            dd1 dd1Var27 = (dd1) e0Var.next();
            i.put(dd1Var27.name(), dd1Var27);
        }
        nd0 nd0Var2 = R;
        ArrayList arrayList = new ArrayList();
        nd0Var2.getClass();
        e0 e0Var2 = new e0(0, nd0Var2);
        while (e0Var2.hasNext()) {
            Object next = e0Var2.next();
            if (((dd1) next).h) {
                arrayList.add(next);
            }
        }
        us.K0(arrayList);
        us.K0(R);
        dd1 dd1Var28 = w;
        dd1 dd1Var29 = v;
        j = vs.P(dd1Var28, dd1Var29);
        k = vs.P(P, dd1Var29);
        l = vs.P(I, dd1Var29);
        dd1 dd1Var30 = L;
        dd1 dd1Var31 = J;
        m = vs.P(dd1Var30, dd1Var31, dd1Var29);
        n = vs.P(K, dd1Var31, dd1Var29);
        o = vs.P(M, dd1Var29);
        p = vs.P(N, dd1Var29);
        dd1 dd1Var32 = O;
        dd1 dd1Var33 = y;
        dd1 dd1Var34 = z;
        q = vs.P(dd1Var32, dd1Var33, dd1Var34);
        dd1 dd1Var35 = F;
        r = zk2.w(dd1Var35);
        dd1 dd1Var36 = E;
        s = zk2.w(dd1Var36);
        t = zk2.w(D);
        dd1 dd1Var37 = H;
        u = zk2.w(dd1Var37);
        r6 r6Var = r6.CONSTRUCTOR_PARAMETER;
        dd1 dd1Var38 = B;
        tj1.n0(new Pair(r6Var, dd1Var38), new Pair(r6.FIELD, dd1Var34), new Pair(r6.PROPERTY, dd1Var33), new Pair(r6.FILE, dd1Var37), new Pair(r6.PROPERTY_GETTER, dd1Var36), new Pair(r6.PROPERTY_SETTER, dd1Var35), new Pair(r6.RECEIVER, dd1Var38), new Pair(r6.SETTER_PARAMETER, dd1Var38), new Pair(r6.PROPERTY_DELEGATE_FIELD, dd1Var34));
    }

    public dd1(String str, int i2, boolean z2) {
        this.h = z2;
    }

    public static dd1 valueOf(String str) {
        return (dd1) Enum.valueOf(dd1.class, str);
    }

    public static dd1[] values() {
        return (dd1[]) Q.clone();
    }
}
