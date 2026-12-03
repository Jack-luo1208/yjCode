package defpackage;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class yk2 extends rs0 implements zr0 {
    public static final yk2 h = new yk2(5, zk2.class, "handleOnInsetsChange", "handleOnInsetsChange(Lcom/th3rdwave/safeareacontext/SafeAreaProvider;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/Rect;)V", 1);

    @Override // defpackage.zr0
    public final Object a(wk2 wk2Var, kb0 kb0Var, kb0 kb0Var2, kb0 kb0Var3, ke2 ke2Var) {
        Context context = wk2Var.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        a21.x(reactContext).a(new o01(a21.C(reactContext), wk2Var.getId(), kb0Var, kb0Var2, kb0Var3, ke2Var));
        return Unit.INSTANCE;
    }
}
