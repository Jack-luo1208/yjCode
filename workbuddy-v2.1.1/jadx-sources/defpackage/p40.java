package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p40 implements o40 {
    public static final /* synthetic */ v91[] Y;
    public final li A;
    public final li B;
    public final li C;
    public final li D;
    public final li E;
    public final li F;
    public final li G;
    public final li H;
    public final li I;
    public final li J;
    public final li K;
    public final li L;
    public final li M;
    public final li N;
    public final li O;
    public final li P;
    public final li Q;
    public final li R;
    public final li S;
    public final li T;
    public final li U;
    public final li V;
    public final li W;
    public final li X;
    public boolean a;
    public final li b = new li(er.d, this);
    public final li c;
    public final li d;
    public final li e;
    public final li f;
    public final li g;
    public final li h;
    public final li i;
    public final li j;
    public final li k;
    public final li l;
    public final li m;
    public final li n;
    public final li o;
    public final li p;
    public final li q;
    public final li r;
    public final li s;
    public final li t;
    public final li u;
    public final li v;
    public final li w;
    public final li x;
    public final li y;
    public final li z;

    static {
        cp1 cp1Var = new cp1(p40.class, "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;", 0);
        bh2 bh2Var = ah2.a;
        Y = new v91[]{bh2Var.d(cp1Var), jv1.c(p40.class, "withDefinedIn", "getWithDefinedIn()Z", 0, bh2Var), jv1.c(p40.class, "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z", 0, bh2Var), jv1.c(p40.class, "modifiers", "getModifiers()Ljava/util/Set;", 0, bh2Var), jv1.c(p40.class, "startFromName", "getStartFromName()Z", 0, bh2Var), jv1.c(p40.class, "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z", 0, bh2Var), jv1.c(p40.class, "debugMode", "getDebugMode()Z", 0, bh2Var), jv1.c(p40.class, "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z", 0, bh2Var), jv1.c(p40.class, "verbose", "getVerbose()Z", 0, bh2Var), jv1.c(p40.class, "unitReturnType", "getUnitReturnType()Z", 0, bh2Var), jv1.c(p40.class, "withoutReturnType", "getWithoutReturnType()Z", 0, bh2Var), jv1.c(p40.class, "enhancedTypes", "getEnhancedTypes()Z", 0, bh2Var), jv1.c(p40.class, "normalizedVisibilities", "getNormalizedVisibilities()Z", 0, bh2Var), jv1.c(p40.class, "renderDefaultVisibility", "getRenderDefaultVisibility()Z", 0, bh2Var), jv1.c(p40.class, "renderDefaultModality", "getRenderDefaultModality()Z", 0, bh2Var), jv1.c(p40.class, "renderConstructorDelegation", "getRenderConstructorDelegation()Z", 0, bh2Var), jv1.c(p40.class, "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z", 0, bh2Var), jv1.c(p40.class, "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z", 0, bh2Var), jv1.c(p40.class, "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z", 0, bh2Var), jv1.c(p40.class, "includePropertyConstant", "getIncludePropertyConstant()Z", 0, bh2Var), jv1.c(p40.class, "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;", 0, bh2Var), jv1.c(p40.class, "withoutTypeParameters", "getWithoutTypeParameters()Z", 0, bh2Var), jv1.c(p40.class, "withoutSuperTypes", "getWithoutSuperTypes()Z", 0, bh2Var), jv1.c(p40.class, "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;", 0, bh2Var), jv1.c(p40.class, "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;", 0, bh2Var), jv1.c(p40.class, "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z", 0, bh2Var), jv1.c(p40.class, "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;", 0, bh2Var), jv1.c(p40.class, "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;", 0, bh2Var), jv1.c(p40.class, "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;", 0, bh2Var), jv1.c(p40.class, "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;", 0, bh2Var), jv1.c(p40.class, "receiverAfterName", "getReceiverAfterName()Z", 0, bh2Var), jv1.c(p40.class, "renderCompanionObjectName", "getRenderCompanionObjectName()Z", 0, bh2Var), jv1.c(p40.class, "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;", 0, bh2Var), jv1.c(p40.class, "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z", 0, bh2Var), jv1.c(p40.class, "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z", 0, bh2Var), jv1.c(p40.class, "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;", 0, bh2Var), jv1.c(p40.class, "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;", 0, bh2Var), jv1.c(p40.class, "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;", 0, bh2Var), jv1.c(p40.class, "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;", 0, bh2Var), jv1.c(p40.class, "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z", 0, bh2Var), jv1.c(p40.class, "renderConstructorKeyword", "getRenderConstructorKeyword()Z", 0, bh2Var), jv1.c(p40.class, "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z", 0, bh2Var), jv1.c(p40.class, "renderTypeExpansions", "getRenderTypeExpansions()Z", 0, bh2Var), jv1.c(p40.class, "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z", 0, bh2Var), jv1.c(p40.class, "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z", 0, bh2Var), jv1.c(p40.class, "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z", 0, bh2Var), jv1.c(p40.class, "renderFunctionContracts", "getRenderFunctionContracts()Z", 0, bh2Var), jv1.c(p40.class, "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z", 0, bh2Var), jv1.c(p40.class, "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z", 0, bh2Var), jv1.c(p40.class, "informativeErrorType", "getInformativeErrorType()Z", 0, bh2Var)};
    }

    public p40() {
        Boolean bool = Boolean.TRUE;
        this.c = new li(bool, this);
        this.d = new li(bool, this);
        this.e = new li(n40.i, this);
        Boolean bool2 = Boolean.FALSE;
        this.f = new li(bool2, this);
        this.g = new li(bool2, this);
        this.h = new li(bool2, this);
        this.i = new li(bool2, this);
        this.j = new li(bool2, this);
        this.k = new li(bool, this);
        this.l = new li(bool2, this);
        this.m = new li(bool2, this);
        this.n = new li(bool2, this);
        this.o = new li(bool, this);
        this.p = new li(bool, this);
        this.q = new li(bool2, this);
        this.r = new li(bool2, this);
        this.s = new li(bool2, this);
        this.t = new li(bool2, this);
        this.u = new li(bool2, this);
        this.v = new li((Object) null, this);
        this.w = new li(bool2, this);
        this.x = new li(bool2, this);
        this.y = new li(k6.y, this);
        this.z = new li(k6.z, this);
        this.A = new li(bool, this);
        this.B = new li(iv1.i, this);
        this.C = new li(k40.a, this);
        this.D = new li(rh2.h, this);
        this.E = new li(ow1.h, this);
        this.F = new li(bool2, this);
        this.G = new li(bool2, this);
        this.H = new li(m02.h, this);
        this.I = new li(bool2, this);
        this.J = new li(bool2, this);
        this.K = new li(dd0.h, this);
        this.L = new li(if0.a, this);
        this.M = new li((Object) null, this);
        this.N = new li(f6.NO_ARGUMENTS, this);
        this.O = new li(bool2, this);
        this.P = new li(bool, this);
        this.Q = new li(bool, this);
        this.R = new li(bool2, this);
        this.S = new li(bool2, this);
        this.T = new li(bool, this);
        this.U = new li(bool, this);
        this.V = new li(bool2, this);
        this.W = new li(bool2, this);
        this.X = new li(bool, this);
    }

    @Override // defpackage.o40
    public final void a() {
        this.F.c(Y[30], Boolean.TRUE);
    }

    @Override // defpackage.o40
    public final void b() {
        this.h.c(Y[6], Boolean.TRUE);
    }

    @Override // defpackage.o40
    public final void c() {
        this.G.c(Y[31], Boolean.TRUE);
    }

    @Override // defpackage.o40
    public final void d(ow1 ow1Var) {
        this.E.c(Y[29], ow1Var);
    }

    @Override // defpackage.o40
    public final void e(Set set) {
        set.getClass();
        this.e.c(Y[3], set);
    }

    @Override // defpackage.o40
    public final void f(er erVar) {
        this.b.c(Y[0], erVar);
    }

    @Override // defpackage.o40
    public final void g() {
        this.f.c(Y[4], Boolean.TRUE);
    }

    @Override // defpackage.o40
    public final void h() {
        this.c.c(Y[1], Boolean.FALSE);
    }

    @Override // defpackage.o40
    public final Set i() {
        v91 v91Var = Y[36];
        li liVar = this.L;
        liVar.getClass();
        v91Var.getClass();
        return (Set) liVar.a;
    }

    @Override // defpackage.o40
    public final void j(LinkedHashSet linkedHashSet) {
        this.L.c(Y[36], linkedHashSet);
    }

    @Override // defpackage.o40
    public final void k() {
        this.w.c(Y[21], Boolean.TRUE);
    }

    @Override // defpackage.o40
    public final void l() {
        this.D.c(Y[28], rh2.i);
    }

    @Override // defpackage.o40
    public final void m() {
        this.x.c(Y[22], Boolean.TRUE);
    }

    public final f6 n() {
        v91 v91Var = Y[38];
        li liVar = this.N;
        liVar.getClass();
        v91Var.getClass();
        return (f6) liVar.a;
    }

    public final boolean o() {
        v91 v91Var = Y[6];
        li liVar = this.h;
        liVar.getClass();
        v91Var.getClass();
        return ((Boolean) liVar.a).booleanValue();
    }
}
