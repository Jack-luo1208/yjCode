package defpackage;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class c93 extends rs0 implements Function1 {
    public static final c93 h = new c93(1, b93.class, "<init>", "<init>(Lexpo/modules/kotlin/jni/JavaScriptTypedArray;)V", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JavaScriptTypedArray javaScriptTypedArray = (JavaScriptTypedArray) obj;
        javaScriptTypedArray.getClass();
        return new b93(javaScriptTypedArray);
    }
}
