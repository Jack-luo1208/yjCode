package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f4 implements l2, je2, qh {
    public final /* synthetic */ int h;
    public int i;
    public Object j;

    public f4(int i) {
        this.h = i;
        switch (i) {
            case 4:
                this.i = 1;
                this.j = Collections.singletonList(null);
                break;
            case 8:
                this.j = new Object[256];
                break;
            default:
                this.j = new String[5];
                this.i = 0;
                break;
        }
    }

    public /* synthetic */ f4(int i, int i2, Object obj) {
        this.h = i2;
        this.j = obj;
        this.i = i;
    }

    public f4(int i, gy0 gy0Var) {
        this.h = 5;
        gy0Var.getClass();
        this.i = i;
        this.j = gy0Var;
    }

    public /* synthetic */ f4(int i, Object obj) {
        this.h = i;
        this.j = obj;
        this.i = 0;
    }

    public /* synthetic */ f4(int i, boolean z) {
        this.h = i;
    }

    public f4(Context context) {
        this.h = 0;
        int g = g4.g(context, 0);
        this.j = new b4(new ContextThemeWrapper(context, g4.g(context, g)));
        this.i = g;
    }

    public f4(ArrayList arrayList) {
        this.h = 10;
        this.j = arrayList;
    }

    @Override // defpackage.qh
    public synchronized boolean a(int i) {
        boolean z;
        if (i == this.i) {
            z = j10.D((j10) this.j);
        }
        return z;
    }

    @Override // defpackage.qh
    public synchronized j10 b() {
        return j10.m((j10) this.j);
    }

    @Override // defpackage.qh
    public void c(int i, j10 j10Var) {
        j10Var.getClass();
    }

    @Override // defpackage.qh
    public synchronized void clear() {
        h();
    }

    @Override // defpackage.qh
    public synchronized void d(int i, j10 j10Var) {
        try {
            j10Var.getClass();
            if (((j10) this.j) != null) {
                Object u = j10Var.u();
                j10 j10Var2 = (j10) this.j;
                if (u.equals(j10Var2 != null ? (Bitmap) j10Var2.u() : null)) {
                    return;
                }
            }
            j10.n((j10) this.j);
            this.j = j10Var.j();
            this.i = i;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.l2
    public boolean e(View view) {
        ((BottomSheetBehavior) this.j).P(this.i);
        return true;
    }

    @Override // defpackage.qh
    public synchronized j10 f() {
        try {
        } finally {
            h();
        }
        return j10.m((j10) this.j);
    }

    @Override // defpackage.qh
    public synchronized j10 g(int i) {
        return this.i == i ? j10.m((j10) this.j) : null;
    }

    public synchronized void h() {
        j10.n((j10) this.j);
        this.j = null;
        this.i = -1;
    }

    @Override // defpackage.je2
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, mt2[] mt2VarArr) {
        int i;
        je2[] je2VarArr;
        do {
            i = this.i;
            je2VarArr = (je2[]) this.j;
            if (i >= 8) {
                return false;
            }
            this.i = i + 1;
        } while (!je2VarArr[i].i(unsatisfiedLinkError, mt2VarArr));
        return true;
    }

    public g4 j() {
        b4 b4Var = (b4) this.j;
        g4 g4Var = new g4(b4Var.a, this.i);
        View view = b4Var.e;
        e4 e4Var = g4Var.m;
        if (view != null) {
            e4Var.w = view;
        } else {
            CharSequence charSequence = b4Var.d;
            if (charSequence != null) {
                e4Var.d = charSequence;
                TextView textView = e4Var.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = b4Var.c;
            if (drawable != null) {
                e4Var.s = drawable;
                ImageView imageView = e4Var.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    e4Var.t.setImageDrawable(drawable);
                }
            }
        }
        String str = b4Var.f;
        if (str != null) {
            e4Var.e = str;
            TextView textView2 = e4Var.v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        String str2 = b4Var.g;
        if (str2 != null) {
            e4Var.c(-1, str2, b4Var.h);
        }
        CharSequence charSequence2 = b4Var.i;
        if (charSequence2 != null) {
            e4Var.c(-2, charSequence2, b4Var.j);
        }
        String str3 = b4Var.k;
        if (str3 != null) {
            e4Var.c(-3, str3, b4Var.l);
        }
        if (b4Var.n != null || b4Var.o != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) b4Var.b.inflate(e4Var.A, (ViewGroup) null);
            int i = b4Var.r ? e4Var.B : e4Var.C;
            ListAdapter listAdapter = b4Var.o;
            if (listAdapter == null) {
                listAdapter = new d4(b4Var.a, i, R.id.text1, b4Var.n);
            }
            e4Var.x = listAdapter;
            e4Var.y = b4Var.s;
            if (b4Var.p != null) {
                alertController$RecycleListView.setOnItemClickListener(new a4(b4Var, e4Var));
            }
            if (b4Var.r) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            e4Var.f = alertController$RecycleListView;
        }
        View view2 = b4Var.q;
        if (view2 != null) {
            e4Var.g = view2;
            e4Var.h = false;
        }
        g4Var.setCancelable(true);
        g4Var.setCanceledOnTouchOutside(true);
        g4Var.setOnCancelListener(null);
        g4Var.setOnDismissListener(null);
        im1 im1Var = b4Var.m;
        if (im1Var != null) {
            g4Var.setOnKeyListener(im1Var);
        }
        return g4Var;
    }

    public boolean k() {
        return this.i < ((ArrayList) this.j).size();
    }

    public void l(int i, kd kdVar) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            kd kdVar2 = ((kd[]) this.j)[i2];
            kdVar2.getClass();
            if (a21.p(0L, kdVar.c - kdVar2.c) <= 0) {
                break;
            }
            kdVar2.f = i;
            ((kd[]) this.j)[i] = kdVar2;
            i = i2;
        }
        ((kd[]) this.j)[i] = kdVar;
        kdVar.f = i;
    }

    public synchronized boolean m(String str) {
        for (String str2 : (String[]) this.j) {
            if (str.equals(str2)) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder("Recording new base apk path: ");
        sb.append(str);
        sb.append("\n");
        p(sb);
        Log.w("SoLoader", sb.toString());
        String[] strArr = (String[]) this.j;
        int i = this.i;
        strArr[i % strArr.length] = str;
        this.i = i + 1;
        return true;
    }

    public void n(ic icVar) {
        int i = this.i;
        Object[] objArr = (Object[]) this.j;
        if (i < objArr.length) {
            objArr[i] = icVar;
            this.i = i + 1;
        }
    }

    public void o(kd kdVar) {
        kd kdVar2;
        int i = kdVar.f;
        if (i == -1) {
            ya.i("Failed requirement.");
            return;
        }
        int i2 = this.i;
        kd kdVar3 = ((kd[]) this.j)[i2];
        kdVar3.getClass();
        kdVar.f = -1;
        ((kd[]) this.j)[i2] = null;
        this.i = i2 - 1;
        if (kdVar == kdVar3) {
            return;
        }
        int p = a21.p(0L, kdVar3.c - kdVar.c);
        if (p == 0) {
            ((kd[]) this.j)[i] = kdVar3;
            kdVar3.f = i;
            return;
        }
        if (p >= 0) {
            l(i, kdVar3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.i;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                kdVar2 = ((kd[]) this.j)[i3];
                kdVar2.getClass();
            } else {
                kdVar2 = ((kd[]) this.j)[i3];
                kdVar2.getClass();
                kd kdVar4 = ((kd[]) this.j)[i4];
                kdVar4.getClass();
                if (a21.p(0L, kdVar4.c - kdVar2.c) >= 0) {
                    kdVar2 = kdVar4;
                }
            }
            if (a21.p(0L, kdVar2.c - kdVar3.c) <= 0) {
                break;
            }
            int i6 = kdVar2.f;
            kdVar2.f = i;
            ((kd[]) this.j)[i] = kdVar2;
            i = i6;
        }
        ((kd[]) this.j)[i] = kdVar3;
        kdVar3.f = i;
    }

    public synchronized void p(StringBuilder sb) {
        try {
            sb.append("Previously recorded ");
            sb.append(this.i);
            sb.append(" base apk paths.");
            if (this.i > 0) {
                sb.append(" Most recent ones:");
            }
            int i = 0;
            while (true) {
                String[] strArr = (String[]) this.j;
                if (i < strArr.length) {
                    int i2 = (this.i - i) - 1;
                    if (i2 >= 0) {
                        String str = strArr[i2 % strArr.length];
                        sb.append("\n");
                        sb.append(str);
                        sb.append(" (");
                        sb.append(new File(str).exists() ? "exists" : "does not exist");
                        sb.append(")");
                    }
                    i++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        switch (this.h) {
            case BinaryTag.DOUBLE /* 5 */:
                return String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.i)}, 1));
            default:
                return super.toString();
        }
    }
}
