package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lt21;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "s21", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class t21 extends qn1 {
    public di1 c;

    @Override // defpackage.qn1
    public final un1 a() {
        Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(t21.class + ".ModuleDefinition")));
        try {
            tn1 tn1Var = new tn1(this, false);
            tn1Var.l = "ExpoModulesCoreJSLogger";
            tn1Var.b("ExpoModulesCoreJSLogger.onNewError", "ExpoModulesCoreJSLogger.onNewWarning", "ExpoModulesCoreJSLogger.onNewDebug", "ExpoModulesCoreJSLogger.onNewInfo", "ExpoModulesCoreJSLogger.onNewTrace");
            LinkedHashMap linkedHashMap = tn1Var.n;
            af0 af0Var = af0.h;
            linkedHashMap.put(af0Var, new hg(af0Var, new y0(15, this)));
            return tn1Var.j();
        } finally {
            Trace.endSection();
        }
    }
}
