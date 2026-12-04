package defpackage;

import ai.workbuddy.mobile.R;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.facebook.react.views.text.PreparedLayout;
import com.facebook.react.views.text.PreparedLayoutTextView;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sc2 extends a62 {
    public static final /* synthetic */ int y = 0;
    public final rc2 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc2(int i, View view, boolean z) {
        super(i, view, z);
        view.getClass();
        this.x = (rc2) this.q.getTag(R.id.accessibility_links);
    }

    public final Layout A() {
        View view = this.q;
        if (view instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
            if (preparedLayout != null) {
                return preparedLayout.a;
            }
            return null;
        }
        if (view instanceof pc2) {
            pc2 pc2Var = (pc2) view;
            if (pc2Var.getPreparedLayout() != null) {
                PreparedLayout preparedLayout2 = pc2Var.getPreparedLayout();
                if (preparedLayout2 != null) {
                    return preparedLayout2.a;
                }
                return null;
            }
        }
        if (view instanceof TextView) {
            return ((TextView) view).getLayout();
        }
        return null;
    }

    public final Spanned B() {
        View view = this.q;
        if (view instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) view).getPreparedLayout();
            CharSequence text = preparedLayout != null ? preparedLayout.a.getText() : null;
            if (text instanceof Spanned) {
                return (Spanned) text;
            }
        } else {
            if (view instanceof pc2) {
                pc2 pc2Var = (pc2) view;
                if (pc2Var.getPreparedLayout() != null) {
                    PreparedLayout preparedLayout2 = pc2Var.getPreparedLayout();
                    CharSequence text2 = preparedLayout2 != null ? preparedLayout2.a.getText() : null;
                    if (text2 instanceof Spanned) {
                        return (Spanned) text2;
                    }
                }
            }
            if (view instanceof TextView) {
                CharSequence text3 = ((TextView) view).getText();
                if (text3 instanceof Spanned) {
                    return (Spanned) text3;
                }
            }
        }
        return null;
    }

    @Override // defpackage.a62, defpackage.pf0, defpackage.j1
    public final tw2 b(View view) {
        view.getClass();
        if (this.x != null) {
            return y(view);
        }
        return null;
    }

    @Override // defpackage.a62, defpackage.pf0, defpackage.j1
    public final void d(View view, b2 b2Var) {
        view.getClass();
        super.d(view, b2Var);
        if (view instanceof PreparedLayoutTextView) {
            b2Var.q(((PreparedLayoutTextView) view).getText());
        }
    }

    @Override // defpackage.a62, defpackage.pf0
    public final int n(float f, float f2) {
        Spanned B;
        qc2 qc2Var;
        rc2 rc2Var = this.x;
        if (rc2Var == null) {
            return Integer.MIN_VALUE;
        }
        ArrayList arrayList = rc2Var.a;
        if (arrayList.size() == 0) {
            return Integer.MIN_VALUE;
        }
        View view = this.q;
        if (!(view instanceof TextView) && !(view instanceof PreparedLayoutTextView)) {
            return Integer.MIN_VALUE;
        }
        float paddingLeft = (f - view.getPaddingLeft()) + view.getScrollX();
        float paddingTop = (f2 - view.getPaddingTop()) + view.getScrollY();
        Layout A = A();
        if (A == null) {
            return Integer.MIN_VALUE;
        }
        int offsetForHorizontal = A.getOffsetForHorizontal(A.getLineForVertical((int) paddingTop), paddingLeft);
        ClickableSpan clickableSpan = (ClickableSpan) z(offsetForHorizontal, offsetForHorizontal);
        if (clickableSpan == null || (B = B()) == null) {
            return Integer.MIN_VALUE;
        }
        int spanStart = B.getSpanStart(clickableSpan);
        int spanEnd = B.getSpanEnd(clickableSpan);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                qc2Var = null;
                break;
            }
            qc2Var = (qc2) it.next();
            if (qc2Var.b == spanStart && qc2Var.c == spanEnd) {
                break;
            }
        }
        if (qc2Var != null) {
            return qc2Var.d;
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.a62, defpackage.pf0
    public final void o(ArrayList arrayList) {
        rc2 rc2Var = this.x;
        if (rc2Var == null) {
            return;
        }
        int size = rc2Var.a.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Integer.valueOf(i));
        }
    }

    @Override // defpackage.a62, defpackage.pf0
    public final boolean s(int i, int i2) {
        qc2 a;
        ClickableSpan clickableSpan;
        rc2 rc2Var = this.x;
        if (rc2Var == null || (a = rc2Var.a(i)) == null || (clickableSpan = (ClickableSpan) z(a.b, a.c)) == null || i2 != 16) {
            return false;
        }
        clickableSpan.onClick(this.q);
        return true;
    }

    @Override // defpackage.a62, defpackage.pf0
    public final void u(int i, b2 b2Var) {
        Rect rect;
        rc2 rc2Var = this.x;
        if (rc2Var == null) {
            b2Var.m("");
            b2Var.j(new Rect(0, 0, 1, 1));
            return;
        }
        qc2 a = rc2Var.a(i);
        if (a == null) {
            b2Var.m("");
            b2Var.j(new Rect(0, 0, 1, 1));
            return;
        }
        View view = this.q;
        if ((view instanceof TextView) || (view instanceof PreparedLayoutTextView)) {
            Layout A = A();
            if (A == null) {
                rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            } else {
                int i2 = a.b;
                int i3 = a.c;
                int lineForOffset = A.getLineForOffset(i2);
                int lineEnd = A.getLineEnd(lineForOffset);
                int lineForOffset2 = A.getLineForOffset(i3);
                int lineEnd2 = A.getLineEnd(lineForOffset2);
                if (i2 > lineEnd || i3 > lineEnd2) {
                    rect = null;
                } else {
                    Rect rect2 = new Rect();
                    double primaryHorizontal = A.getPrimaryHorizontal(i2);
                    boolean z = lineForOffset != lineForOffset2;
                    A.getLineBounds(lineForOffset, rect2);
                    int paddingTop = view.getPaddingTop() + view.getScrollY();
                    rect2.top += paddingTop;
                    rect2.bottom += paddingTop;
                    rect2.left = (int) (((primaryHorizontal + view.getPaddingLeft()) - view.getScrollX()) + rect2.left);
                    rect = z ? new Rect(rect2.left, rect2.top, rect2.right, rect2.bottom) : new Rect(rect2.left, rect2.top, (int) A.getPrimaryHorizontal(i3), rect2.bottom);
                }
            }
        } else {
            rect = new Rect(0, 0, view.getWidth(), view.getHeight());
        }
        if (rect == null) {
            b2Var.m("");
            b2Var.j(new Rect(0, 0, 1, 1));
            return;
        }
        b2Var.m(a.a);
        b2Var.a(16);
        b2Var.j(rect);
        b2Var.l(true);
        b2Var.o(view.getResources().getString(R.string.link_description));
        x52.h.getClass();
        b2Var.k(is1.t(x52.j));
    }

    @Override // defpackage.pf0
    public final void v(int i, boolean z) {
        qc2 a;
        ClickableSpan clickableSpan;
        rc2 rc2Var = this.x;
        if (rc2Var == null || (a = rc2Var.a(i)) == null || (clickableSpan = (ClickableSpan) z(a.b, a.c)) == null) {
            return;
        }
        boolean z2 = clickableSpan instanceof w62;
        View view = this.q;
        if (z2 && (view instanceof TextView)) {
            w62 w62Var = (w62) clickableSpan;
            w62Var.i = z;
            w62Var.j = ((TextView) view).getHighlightColor();
            view.invalidate();
            return;
        }
        if (view instanceof PreparedLayoutTextView) {
            if (!z) {
                ((PreparedLayoutTextView) view).a();
                return;
            }
            PreparedLayoutTextView preparedLayoutTextView = (PreparedLayoutTextView) view;
            int i2 = a.b;
            int i3 = a.c;
            PreparedLayout preparedLayout = preparedLayoutTextView.preparedLayout;
            if (preparedLayout == null) {
                w82.r("Required value was null.");
                return;
            }
            Layout layout = preparedLayout.a;
            if (i2 < 0 || i3 > layout.getText().length() || i2 >= i3) {
                int length = layout.getText().length();
                StringBuilder p = st2.p("setSelection start and end are not in valid range. start: ", i2, ", end: ", i3, ", text length: ");
                p.append(length);
                throw new IllegalArgumentException(p.toString());
            }
            kv kvVar = preparedLayoutTextView.i;
            if (kvVar == null) {
                Path path = new Path();
                layout.getSelectionPath(i2, i3, path);
                kv kvVar2 = new kv();
                kvVar2.a = i2;
                kvVar2.b = i3;
                kvVar2.c = path;
                preparedLayoutTextView.i = kvVar2;
            } else {
                kvVar.a = i2;
                kvVar.b = i3;
                layout.getSelectionPath(i2, i3, (Path) kvVar.c);
            }
            preparedLayoutTextView.invalidate();
        }
    }

    public final Object z(int i, int i2) {
        Spanned B = B();
        if (B == null) {
            return null;
        }
        Object[] spans = B.getSpans(i, i2, ClickableSpan.class);
        spans.getClass();
        if (spans.length == 0) {
            return null;
        }
        return spans[0];
    }
}
