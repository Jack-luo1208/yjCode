package defpackage;

import android.view.View;
import androidx.activity.b;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class iu1 extends rs0 implements jr0 {
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iu1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.h = i3;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 0:
                ((b) this.receiver).e();
                break;
            case 1:
                ((b) this.receiver).e();
                break;
            case 2:
                i03 i03Var = (i03) this.receiver;
                i03Var.measure(View.MeasureSpec.makeMeasureSpec(i03Var.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i03Var.getHeight(), 1073741824));
                i03Var.layout(i03Var.getLeft(), i03Var.getTop(), i03Var.getRight(), i03Var.getBottom());
                break;
            case 3:
                s03 s03Var = (s03) this.receiver;
                s03Var.t = true;
                s03Var.e();
                break;
            default:
                s03 s03Var2 = (s03) this.receiver;
                s03Var2.t = true;
                s03Var2.e();
                break;
        }
        return Unit.INSTANCE;
    }
}
