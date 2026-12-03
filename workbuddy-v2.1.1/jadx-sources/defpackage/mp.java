package defpackage;

import ai.workbuddy.mobile.R;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mp extends pf0 {
    public final /* synthetic */ Chip q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp(Chip chip, Chip chip2) {
        super(chip2);
        this.q = chip;
    }

    @Override // defpackage.pf0
    public final int n(float f, float f2) {
        RectF closeIconTouchBounds;
        Rect rect = Chip.D;
        Chip chip = this.q;
        if (!chip.d()) {
            return 0;
        }
        closeIconTouchBounds = chip.getCloseIconTouchBounds();
        return closeIconTouchBounds.contains(f, f2) ? 1 : 0;
    }

    @Override // defpackage.pf0
    public final void o(ArrayList arrayList) {
        np npVar;
        arrayList.add(0);
        Rect rect = Chip.D;
        Chip chip = this.q;
        if (!chip.d() || (npVar = chip.l) == null || !npVar.b0 || chip.o == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // defpackage.pf0
    public final boolean s(int i, int i2) {
        boolean z = false;
        if (i2 == 16) {
            Chip chip = this.q;
            if (i == 0) {
                return chip.performClick();
            }
            if (i == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.o;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z = true;
                }
                if (chip.z) {
                    chip.y.x(1, 1);
                }
            }
        }
        return z;
    }

    @Override // defpackage.pf0
    public final void t(b2 b2Var) {
        Chip chip = this.q;
        np npVar = chip.l;
        b2Var.a.setCheckable(npVar != null && npVar.h0);
        b2Var.l(chip.isClickable());
        b2Var.k(chip.getAccessibilityClassName());
        b2Var.q(chip.getText());
    }

    @Override // defpackage.pf0
    public final void u(int i, b2 b2Var) {
        Rect closeIconTouchBoundsInt;
        if (i != 1) {
            b2Var.m("");
            b2Var.j(Chip.D);
            return;
        }
        Chip chip = this.q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            b2Var.m(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            b2Var.m(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        closeIconTouchBoundsInt = chip.getCloseIconTouchBoundsInt();
        b2Var.j(closeIconTouchBoundsInt);
        b2Var.b(u1.g);
        b2Var.a.setEnabled(chip.isEnabled());
        b2Var.k(Button.class.getName());
    }

    @Override // defpackage.pf0
    public final void v(int i, boolean z) {
        Chip chip = this.q;
        if (i == 1) {
            chip.t = z;
        }
        np npVar = chip.l;
        boolean z2 = chip.t;
        boolean z3 = false;
        if (npVar.c0 != null) {
            z3 = npVar.S(z2 ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : np.W0);
        }
        if (z3) {
            chip.refreshDrawableState();
        }
    }
}
