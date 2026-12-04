package defpackage;

import android.content.Context;
import com.google.android.material.appbar.MaterialToolbar;
import com.swmansion.rnscreens.gamma.stack.header.StackHeaderAppBarLayoutBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class tu2 extends u7 {
    public static final /* synthetic */ int I = 0;

    public tu2(Context context) {
        super(context);
        bx bxVar = new bx(-1, -2);
        bxVar.b(new StackHeaderAppBarLayoutBehavior());
        setLayoutParams(bxVar);
        setLiftOnScroll(true);
        setFitsSystemWindows(true);
    }

    public abstract MaterialToolbar getToolbar();
}
