package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vm1 extends oa0 {
    public final int t;
    public final int u;
    public km1 v;
    public lm1 w;

    public vm1(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.t = 21;
            this.u = 22;
        } else {
            this.t = 22;
            this.u = 21;
        }
    }

    @Override // defpackage.oa0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        em1 em1Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.v != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                em1Var = (em1) headerViewListAdapter.getWrappedAdapter();
            } else {
                em1Var = (em1) adapter;
                i = 0;
            }
            lm1 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= em1Var.getCount()) ? null : em1Var.getItem(i2);
            lm1 lm1Var = this.w;
            if (lm1Var != item) {
                hm1 hm1Var = em1Var.h;
                if (lm1Var != null) {
                    this.v.i(hm1Var, lm1Var);
                }
                this.w = item;
                if (item != null) {
                    this.v.j(hm1Var, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.t) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.u) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (em1) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (em1) adapter).h.c(false);
        return true;
    }

    public void setHoverListener(km1 km1Var) {
        this.v = km1Var;
    }

    @Override // defpackage.oa0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
