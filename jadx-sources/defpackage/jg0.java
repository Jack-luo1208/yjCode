package defpackage;

import ai.workbuddy.mobile.R;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jg0 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ kg0 i;

    public /* synthetic */ jg0(kg0 kg0Var, int i) {
        this.h = i;
        this.i = kg0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        kg0 kg0Var = this.i;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                String str = (String) objArr[1];
                String str2 = (String) obj2;
                Map map = kg0.c;
                if (!a21.h(str, "dark") && !a21.h(str, "light")) {
                    str = kg0Var.e();
                }
                return kg0Var.d(a21.h(str, "dark") ? R.style.Theme_Material3_Dark : R.style.Theme_Material3_Light, str2);
            default:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj3 = objArr2[0];
                String str3 = (String) objArr2[1];
                String str4 = (String) obj3;
                Map map2 = kg0.c;
                if (!a21.h(str3, "dark") && !a21.h(str3, "light")) {
                    str3 = kg0Var.e();
                }
                return kg0Var.d(a21.h(str3, "dark") ? R.style.Theme_Material3_DynamicColors_Dark : R.style.Theme_Material3_DynamicColors_Light, str4);
        }
    }
}
