package defpackage;

import java.util.ArrayList;
import kotlin.enums.EnumEntries;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class zd {
    public static final /* synthetic */ v91[] a;
    public static final rz b;
    public static final m9 c;

    static {
        cp1 cp1Var = new cp1(zd.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1);
        bh2 bh2Var = ah2.a;
        a = new v91[]{bh2Var.d(cp1Var), jv1.c(zd.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1, bh2Var), jv1.c(zd.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1, bh2Var), jv1.c(zd.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, bh2Var), jv1.c(zd.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1, bh2Var), jv1.c(zd.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1, bh2Var), jv1.c(zd.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Modality;", 1, bh2Var), jv1.c(zd.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Visibility;", 1, bh2Var), jv1.c(zd.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/metadata/ClassKind;", 1, bh2Var), jv1.c(zd.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1, bh2Var), jv1.c(zd.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1, bh2Var), jv1.c(zd.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1, bh2Var), jv1.c(zd.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1, bh2Var), jv1.c(zd.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1, bh2Var), jv1.c(zd.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1, bh2Var), jv1.c(zd.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1, bh2Var), jv1.c(zd.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/metadata/Visibility;", 1, bh2Var), jv1.c(zd.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1, bh2Var), jv1.c(zd.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1, bh2Var), jv1.c(zd.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/MemberKind;", 1, bh2Var), jv1.c(zd.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Visibility;", 1, bh2Var), jv1.c(zd.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Modality;", 1, bh2Var), jv1.c(zd.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1, bh2Var), jv1.c(zd.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Visibility;", 1, bh2Var), jv1.c(zd.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Modality;", 1, bh2Var), jv1.c(zd.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/MemberKind;", 1, bh2Var), jv1.c(zd.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1, bh2Var), jv1.c(zd.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1, bh2Var), jv1.c(zd.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1, bh2Var), jv1.c(zd.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1, bh2Var), jv1.c(zd.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1, bh2Var), jv1.c(zd.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1, bh2Var), jv1.c(zd.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1, bh2Var), jv1.c(zd.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Visibility;", 1, bh2Var), jv1.c(zd.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Modality;", 1, bh2Var), jv1.c(zd.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, bh2Var), jv1.c(zd.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, bh2Var), jv1.c(zd.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, bh2Var), jv1.c(zd.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1, bh2Var), jv1.c(zd.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1, bh2Var), jv1.c(zd.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1, bh2Var), jv1.c(zd.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1, bh2Var), jv1.c(zd.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/metadata/Visibility;", 1, bh2Var), jv1.c(zd.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1, bh2Var), jv1.c(zd.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1, bh2Var), jv1.c(zd.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1, bh2Var), jv1.c(zd.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1, bh2Var), jv1.c(zd.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1, bh2Var)};
        rl0 rl0Var = ul0.c;
        rl0Var.getClass();
        ql0 ql0Var = new ql0(rl0Var, 1);
        jl0 jl0Var = jl0.i;
        if (ql0Var.b != 1 || ql0Var.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var, " was passed"));
            return;
        }
        ql0 ql0Var2 = new ql0(rl0Var, 1);
        int i = kl0.i;
        if (ql0Var2.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var2, " was passed"));
            return;
        }
        f73.A(new ql0(rl0Var, 1));
        ql0 ql0Var3 = new ql0(rl0Var, 1);
        nl0 nl0Var = nl0.i;
        if (ql0Var3.b != 1 || ql0Var3.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var3, " was passed"));
            return;
        }
        ql0 ql0Var4 = new ql0(rl0Var, 1);
        int i2 = ml0.i;
        if (ql0Var4.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var4, " was passed"));
            return;
        }
        ql0 ql0Var5 = new ql0(rl0Var, 1);
        int i3 = pl0.i;
        if (ql0Var5.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var5, " was passed"));
            return;
        }
        ql0 ql0Var6 = new ql0(rl0Var, 1);
        int i4 = ld.j;
        if (ql0Var6.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var6, " was passed"));
            return;
        }
        f73.N(rd.i);
        f73.m0(xd.i);
        nd ndVar = nd.i;
        sl0 sl0Var = ul0.f;
        sl0Var.getClass();
        nd0 nd0Var = mq.l;
        ArrayList arrayList = new ArrayList(ws.T(nd0Var));
        e0 e0Var = new e0(0, nd0Var);
        while (e0Var.hasNext()) {
            arrayList.add(((mq) e0Var.next()).h);
        }
        b = new rz(ndVar, sl0Var, nd0Var, arrayList);
        rl0 rl0Var2 = ul0.g;
        rl0Var2.getClass();
        ql0 ql0Var7 = new ql0(rl0Var2, 1);
        jl0 jl0Var2 = jl0.i;
        if (ql0Var7.b != 1 || ql0Var7.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var7, " was passed"));
            return;
        }
        rl0 rl0Var3 = ul0.h;
        rl0Var3.getClass();
        ql0 ql0Var8 = new ql0(rl0Var3, 1);
        if (ql0Var8.b != 1 || ql0Var8.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var8, " was passed"));
            return;
        }
        rl0 rl0Var4 = ul0.i;
        rl0Var4.getClass();
        ql0 ql0Var9 = new ql0(rl0Var4, 1);
        if (ql0Var9.b != 1 || ql0Var9.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var9, " was passed"));
            return;
        }
        rl0 rl0Var5 = ul0.j;
        rl0Var5.getClass();
        ql0 ql0Var10 = new ql0(rl0Var5, 1);
        if (ql0Var10.b != 1 || ql0Var10.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var10, " was passed"));
            return;
        }
        rl0 rl0Var6 = ul0.k;
        rl0Var6.getClass();
        c = new m9(jl0Var2, new ql0(rl0Var6, 1));
        rl0 rl0Var7 = ul0.l;
        rl0Var7.getClass();
        ql0 ql0Var11 = new ql0(rl0Var7, 1);
        if (ql0Var11.b != 1 || ql0Var11.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var11, " was passed"));
            return;
        }
        rl0 rl0Var8 = ul0.m;
        rl0Var8.getClass();
        ql0 ql0Var12 = new ql0(rl0Var8, 1);
        if (ql0Var12.b != 1 || ql0Var12.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var12, " was passed"));
            return;
        }
        f73.m0(yd.i);
        rl0 rl0Var9 = ul0.n;
        rl0Var9.getClass();
        ql0 ql0Var13 = new ql0(rl0Var9, 1);
        int i5 = kl0.i;
        if (ql0Var13.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var13, " was passed"));
            return;
        }
        rl0 rl0Var10 = ul0.o;
        rl0Var10.getClass();
        ql0 ql0Var14 = new ql0(rl0Var10, 1);
        if (ql0Var14.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var14, " was passed"));
            return;
        }
        f73.M(od.i);
        f73.m0(td.i);
        f73.N(sd.i);
        rl0 rl0Var11 = ul0.q;
        rl0Var11.getClass();
        f73.A(new ql0(rl0Var11, 1));
        rl0 rl0Var12 = ul0.r;
        rl0Var12.getClass();
        f73.A(new ql0(rl0Var12, 1));
        rl0 rl0Var13 = ul0.s;
        rl0Var13.getClass();
        f73.A(new ql0(rl0Var13, 1));
        rl0 rl0Var14 = ul0.t;
        rl0Var14.getClass();
        f73.A(new ql0(rl0Var14, 1));
        rl0 rl0Var15 = ul0.u;
        rl0Var15.getClass();
        f73.A(new ql0(rl0Var15, 1));
        rl0 rl0Var16 = ul0.v;
        rl0Var16.getClass();
        f73.A(new ql0(rl0Var16, 1));
        rl0 rl0Var17 = ul0.w;
        rl0Var17.getClass();
        f73.A(new ql0(rl0Var17, 1));
        rl0 rl0Var18 = ul0.x;
        rl0Var18.getClass();
        f73.A(new ql0(rl0Var18, 1));
        f73.m0(ud.i);
        f73.N(pd.i);
        f73.M(md.i);
        rl0 rl0Var19 = ul0.y;
        rl0Var19.getClass();
        ql0 ql0Var15 = new ql0(rl0Var19, 1);
        nl0 nl0Var2 = nl0.i;
        if (ql0Var15.b != 1 || ql0Var15.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var15, " was passed"));
            return;
        }
        rl0 rl0Var20 = ul0.B;
        rl0Var20.getClass();
        ql0 ql0Var16 = new ql0(rl0Var20, 1);
        if (ql0Var16.b != 1 || ql0Var16.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var16, " was passed"));
            return;
        }
        rl0 rl0Var21 = ul0.C;
        rl0Var21.getClass();
        ql0 ql0Var17 = new ql0(rl0Var21, 1);
        if (ql0Var17.b != 1 || ql0Var17.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var17, " was passed"));
            return;
        }
        rl0 rl0Var22 = ul0.D;
        rl0Var22.getClass();
        ql0 ql0Var18 = new ql0(rl0Var22, 1);
        if (ql0Var18.b != 1 || ql0Var18.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var18, " was passed"));
            return;
        }
        rl0 rl0Var23 = ul0.E;
        rl0Var23.getClass();
        ql0 ql0Var19 = new ql0(rl0Var23, 1);
        if (ql0Var19.b != 1 || ql0Var19.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var19, " was passed"));
            return;
        }
        rl0 rl0Var24 = ul0.F;
        rl0Var24.getClass();
        ql0 ql0Var20 = new ql0(rl0Var24, 1);
        if (ql0Var20.b != 1 || ql0Var20.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var20, " was passed"));
            return;
        }
        rl0 rl0Var25 = ul0.G;
        rl0Var25.getClass();
        ql0 ql0Var21 = new ql0(rl0Var25, 1);
        if (ql0Var21.b != 1 || ql0Var21.c != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var21, " was passed"));
            return;
        }
        f73.m0(vd.i);
        f73.N(qd.i);
        rl0 rl0Var26 = ul0.K;
        rl0Var26.getClass();
        ql0 ql0Var22 = new ql0(rl0Var26, 1);
        int i6 = ml0.i;
        if (ql0Var22.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var22, " was passed"));
            return;
        }
        rl0 rl0Var27 = ul0.L;
        rl0Var27.getClass();
        ql0 ql0Var23 = new ql0(rl0Var27, 1);
        if (ql0Var23.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var23, " was passed"));
            return;
        }
        rl0 rl0Var28 = ul0.M;
        rl0Var28.getClass();
        ql0 ql0Var24 = new ql0(rl0Var28, 1);
        if (ql0Var24.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var24, " was passed"));
            return;
        }
        int i7 = ol0.i;
        rl0 rl0Var29 = ul0.a;
        int i8 = rl0Var29.a + 1;
        int i9 = rl0Var29.b;
        ql0 ql0Var25 = new ql0(i8, i9, 1);
        int i10 = ol0.i;
        if (i9 != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var25, " was passed"));
            return;
        }
        rl0 rl0Var30 = ul0.b;
        int i11 = rl0Var30.a + 1;
        int i12 = rl0Var30.b;
        ql0 ql0Var26 = new ql0(i11, i12, 1);
        int i13 = ol0.i;
        if (i12 != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var26, " was passed"));
            return;
        }
        int i14 = ld.j;
        f73.m0(wd.i);
        rl0 rl0Var31 = ul0.H;
        rl0Var31.getClass();
        ql0 ql0Var27 = new ql0(rl0Var31, 1);
        int i15 = pl0.i;
        if (ql0Var27.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var27, " was passed"));
            return;
        }
        rl0 rl0Var32 = ul0.I;
        rl0Var32.getClass();
        ql0 ql0Var28 = new ql0(rl0Var32, 1);
        int i16 = pl0.i;
        if (ql0Var28.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var28, " was passed"));
            return;
        }
        rl0 rl0Var33 = ul0.J;
        rl0Var33.getClass();
        ql0 ql0Var29 = new ql0(rl0Var33, 1);
        int i17 = pl0.i;
        if (ql0Var29.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var29, " was passed"));
            return;
        }
        int i18 = ld.j;
        rl0 rl0Var34 = ul0.N;
        rl0Var34.getClass();
        ql0 ql0Var30 = new ql0(rl0Var34, 1);
        if (ql0Var30.b != 1) {
            ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var30, " was passed"));
            return;
        }
        int i19 = ld.j;
        rl0 rl0Var35 = ul0.O;
        rl0Var35.getClass();
        ql0 ql0Var31 = new ql0(rl0Var35, 1);
        if (ql0Var31.b == 1) {
            return;
        }
        ya.f(st2.h("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", ql0Var31, " was passed"));
    }

    public static final mq a(yb1 yb1Var) {
        v91 v91Var = a[9];
        rz rzVar = b;
        rzVar.getClass();
        v91Var.getClass();
        return (mq) ((Enum) ((EnumEntries) rzVar.k).get(((j11) ((tl0) rzVar.j).c(((Number) ((cp1) rzVar.i).get(yb1Var)).intValue())).a()));
    }
}
