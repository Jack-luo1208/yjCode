package defpackage;

import ai.workbuddy.mobile.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jd0 extends LinearLayout {
    public final AccessibilityManager A;
    public AccessibilityManager.TouchExplorationStateChangeListener B;
    public final hd0 C;
    public final TextInputLayout h;
    public final FrameLayout i;
    public final CheckableImageButton j;
    public ColorStateList k;
    public PorterDuff.Mode l;
    public View.OnLongClickListener m;
    public final CheckableImageButton n;
    public final ms o;
    public int p;
    public final LinkedHashSet q;
    public ColorStateList r;
    public PorterDuff.Mode s;
    public int t;
    public ImageView.ScaleType u;
    public View.OnLongClickListener v;
    public CharSequence w;
    public final na x;
    public boolean y;
    public EditText z;

    public jd0(TextInputLayout textInputLayout, rz rzVar) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.p = 0;
        this.q = new LinkedHashSet();
        this.C = new hd0(this);
        id0 id0Var = new id0(this);
        this.A = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.h = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.i = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton a = a(this, from, R.id.text_input_error_icon);
        this.j = a;
        CheckableImageButton a2 = a(frameLayout, from, R.id.text_input_end_icon);
        this.n = a2;
        this.o = new ms(this, rzVar);
        na naVar = new na(getContext(), null);
        this.x = naVar;
        TypedArray typedArray = (TypedArray) rzVar.j;
        if (typedArray.hasValue(38)) {
            this.k = f00.C(getContext(), rzVar, 38);
        }
        if (typedArray.hasValue(39)) {
            this.l = a21.U(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(rzVar.D(37));
        }
        a.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        a.setImportantForAccessibility(2);
        a.setClickable(false);
        a.setPressable(false);
        a.setCheckable(false);
        a.setFocusable(false);
        if (!typedArray.hasValue(54)) {
            if (typedArray.hasValue(32)) {
                this.r = f00.C(getContext(), rzVar, 32);
            }
            if (typedArray.hasValue(33)) {
                this.s = a21.U(typedArray.getInt(33, -1), null);
            }
        }
        int i = 1;
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && a2.getContentDescription() != (text = typedArray.getText(27))) {
                a2.setContentDescription(text);
            }
            a2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(54)) {
            if (typedArray.hasValue(55)) {
                this.r = f00.C(getContext(), rzVar, 55);
            }
            if (typedArray.hasValue(56)) {
                this.s = a21.U(typedArray.getInt(56, -1), null);
            }
            g(typedArray.getBoolean(54, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(52);
            if (a2.getContentDescription() != text2) {
                a2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            ya.i("endIconSize cannot be less than 0");
            throw null;
        }
        if (dimensionPixelSize != this.t) {
            this.t = dimensionPixelSize;
            a2.setMinimumWidth(dimensionPixelSize);
            a2.setMinimumHeight(dimensionPixelSize);
            a.setMinimumWidth(dimensionPixelSize);
            a.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType j = wa2.j(typedArray.getInt(31, -1));
            this.u = j;
            a2.setScaleType(j);
            a.setScaleType(j);
        }
        naVar.setVisibility(8);
        naVar.setId(R.id.textinput_suffix_text);
        naVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        naVar.setAccessibilityLiveRegion(1);
        naVar.setTextAppearance(typedArray.getResourceId(73, 0));
        if (typedArray.hasValue(74)) {
            naVar.setTextColor(rzVar.C(74));
        }
        CharSequence text3 = typedArray.getText(72);
        this.w = TextUtils.isEmpty(text3) ? null : text3;
        naVar.setText(text3);
        n();
        frameLayout.addView(a2);
        addView(naVar);
        addView(frameLayout);
        addView(a);
        textInputLayout.m0.add(id0Var);
        if (textInputLayout.l != null) {
            id0Var.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ko(i, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (f00.S(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final kd0 b() {
        kd0 bzVar;
        int i = this.p;
        ms msVar = this.o;
        SparseArray sparseArray = (SparseArray) msVar.c;
        kd0 kd0Var = (kd0) sparseArray.get(i);
        if (kd0Var != null) {
            return kd0Var;
        }
        jd0 jd0Var = (jd0) msVar.d;
        if (i != -1) {
            int i2 = 1;
            if (i == 0) {
                bzVar = new bz(jd0Var, i2);
            } else if (i == 1) {
                bzVar = new sw1(jd0Var, msVar.b);
            } else if (i == 2) {
                bzVar = new jr(jd0Var);
            } else {
                if (i != 3) {
                    ya.i(jv1.d(i, "Invalid end icon mode: "));
                    return null;
                }
                bzVar = new xa0(jd0Var);
            }
        } else {
            bzVar = new bz(jd0Var, 0);
        }
        sparseArray.append(i, bzVar);
        return bzVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.n;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        return this.x.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.i.getVisibility() == 0 && this.n.getVisibility() == 0;
    }

    public final boolean e() {
        return this.j.getVisibility() == 0;
    }

    public final void f(boolean z) {
        boolean z2;
        boolean isActivated;
        boolean z3;
        kd0 b = b();
        boolean j = b.j();
        CheckableImageButton checkableImageButton = this.n;
        boolean z4 = true;
        if (!j || (z3 = checkableImageButton.k) == b.k()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(b instanceof xa0) || (isActivated = checkableImageButton.isActivated()) == ((xa0) b).l) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!isActivated);
        }
        if (z || z4) {
            wa2.W(this.h, checkableImageButton, this.r);
        }
    }

    public final void g(int i) {
        if (this.p == i) {
            return;
        }
        kd0 b = b();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.B;
        AccessibilityManager accessibilityManager = this.A;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        }
        this.B = null;
        b.r();
        this.p = i;
        Iterator it = this.q.iterator();
        if (it.hasNext()) {
            throw st2.d(it);
        }
        h(i != 0);
        kd0 b2 = b();
        int i2 = this.o.a;
        if (i2 == 0) {
            i2 = b2.d();
        }
        Drawable v = i2 != 0 ? bq1.v(getContext(), i2) : null;
        CheckableImageButton checkableImageButton = this.n;
        checkableImageButton.setImageDrawable(v);
        TextInputLayout textInputLayout = this.h;
        if (v != null) {
            wa2.b(textInputLayout, checkableImageButton, this.r, this.s);
            wa2.W(textInputLayout, checkableImageButton, this.r);
        }
        int c = b2.c();
        CharSequence text = c != 0 ? getResources().getText(c) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(b2.j());
        if (!b2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        b2.q();
        AccessibilityManager.TouchExplorationStateChangeListener h = b2.h();
        this.B = h;
        if (h != null && accessibilityManager != null && isAttachedToWindow()) {
            accessibilityManager.addTouchExplorationStateChangeListener(this.B);
        }
        View.OnClickListener f = b2.f();
        View.OnLongClickListener onLongClickListener = this.v;
        checkableImageButton.setOnClickListener(f);
        wa2.c0(checkableImageButton, onLongClickListener);
        EditText editText = this.z;
        if (editText != null) {
            b2.l(editText);
            j(b2);
        }
        wa2.b(textInputLayout, checkableImageButton, this.r, this.s);
        f(true);
    }

    public final void h(boolean z) {
        if (d() != z) {
            this.n.setVisibility(z ? 0 : 8);
            k();
            m();
            this.h.s();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.j;
        checkableImageButton.setImageDrawable(drawable);
        l();
        wa2.b(this.h, checkableImageButton, this.k, this.l);
    }

    public final void j(kd0 kd0Var) {
        if (this.z == null) {
            return;
        }
        if (kd0Var.e() != null) {
            this.z.setOnFocusChangeListener(kd0Var.e());
        }
        if (kd0Var.g() != null) {
            this.n.setOnFocusChangeListener(kd0Var.g());
        }
    }

    public final void k() {
        this.i.setVisibility((this.n.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || !((this.w == null || this.y) ? 8 : false)) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.j;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.h;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.r.q && textInputLayout.o()) ? 0 : 8);
        k();
        m();
        if (this.p != 0) {
            return;
        }
        textInputLayout.s();
    }

    public final void m() {
        TextInputLayout textInputLayout = this.h;
        if (textInputLayout.l == null) {
            return;
        }
        this.x.setPaddingRelative(getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.l.getPaddingTop(), (d() || e()) ? 0 : textInputLayout.l.getPaddingEnd(), textInputLayout.l.getPaddingBottom());
    }

    public final void n() {
        na naVar = this.x;
        int visibility = naVar.getVisibility();
        int i = (this.w == null || this.y) ? 8 : 0;
        if (visibility != i) {
            b().o(i == 0);
        }
        k();
        naVar.setVisibility(i);
        this.h.s();
    }
}
