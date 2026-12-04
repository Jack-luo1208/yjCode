package defpackage;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.facebook.react.views.view.ReactViewManager;
import com.swmansion.rnscreens.ScreenStackFragment;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class fr implements View.OnClickListener {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ fr(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                jr jrVar = (jr) obj;
                EditText editText = jrVar.i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                jrVar.p();
                return;
            case 1:
                fz fzVar = (fz) obj;
                View.OnClickListener onClickListener = fzVar.s0;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                fzVar.t0.d();
                return;
            case 2:
                pm2 pm2Var = (pm2) obj;
                if (pm2Var.getSheetClosesOnTouchOutside()) {
                    dp0 fragment = pm2Var.getFragment();
                    fragment.getClass();
                    ((ScreenStackFragment) fragment).f0();
                    return;
                }
                return;
            case 3:
                ((xa0) obj).t();
                return;
            case 4:
                ((c7) ((rz) obj).k).invoke();
                return;
            case BinaryTag.DOUBLE /* 5 */:
                ((uk1) obj).Y();
                throw null;
            case BinaryTag.LIST /* 6 */:
                sw1 sw1Var = (sw1) obj;
                EditText editText2 = sw1Var.f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = sw1Var.f;
                boolean z = editText3 != null && (editText3.getTransformationMethod() instanceof PasswordTransformationMethod);
                EditText editText4 = sw1Var.f;
                if (z) {
                    editText4.setTransformationMethod(null);
                } else {
                    editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                if (selectionEnd >= 0) {
                    sw1Var.f.setSelection(selectionEnd);
                }
                sw1Var.p();
                return;
            case BinaryTag.MAP /* 7 */:
                ReactViewManager.setFocusable$lambda$3((ad2) obj, view);
                return;
            case 8:
                on2.a((on2) obj);
                return;
            case 9:
                to2.s((to2) obj);
                return;
            default:
                ((jr0) obj).invoke();
                return;
        }
    }
}
