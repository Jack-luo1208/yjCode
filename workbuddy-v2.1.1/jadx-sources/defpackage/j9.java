package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class j9 extends ImageView {
    public final b8 h;
    public final i9 i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m33.a(context);
        this.j = false;
        u23.a(this, getContext());
        b8 b8Var = new b8(this);
        this.h = b8Var;
        b8Var.e(attributeSet, i);
        i9 i9Var = new i9(this);
        this.i = i9Var;
        i9Var.h(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.a();
        }
        i9 i9Var = this.i;
        if (i9Var != null) {
            i9Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        b8 b8Var = this.h;
        if (b8Var != null) {
            return b8Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        b8 b8Var = this.h;
        if (b8Var != null) {
            return b8Var.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        ru ruVar;
        i9 i9Var = this.i;
        if (i9Var == null || (ruVar = (ru) i9Var.d) == null) {
            return null;
        }
        return (ColorStateList) ruVar.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        ru ruVar;
        i9 i9Var = this.i;
        if (i9Var == null || (ruVar = (ru) i9Var.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) ruVar.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.i.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        i9 i9Var = this.i;
        if (i9Var != null) {
            i9Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        i9 i9Var = this.i;
        if (i9Var != null && drawable != null && !this.j) {
            i9Var.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (i9Var != null) {
            i9Var.a();
            if (this.j) {
                return;
            }
            ImageView imageView = (ImageView) i9Var.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(i9Var.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.j = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        i9 i9Var = this.i;
        if (i9Var != null) {
            ImageView imageView = (ImageView) i9Var.c;
            if (i != 0) {
                Drawable v = bq1.v(imageView.getContext(), i);
                if (v != null) {
                    s90.a(v);
                }
                imageView.setImageDrawable(v);
            } else {
                imageView.setImageDrawable(null);
            }
            i9Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        i9 i9Var = this.i;
        if (i9Var != null) {
            i9Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        b8 b8Var = this.h;
        if (b8Var != null) {
            b8Var.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        i9 i9Var = this.i;
        if (i9Var != null) {
            if (((ru) i9Var.d) == null) {
                i9Var.d = new ru();
            }
            ru ruVar = (ru) i9Var.d;
            ruVar.c = colorStateList;
            ruVar.b = true;
            i9Var.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        i9 i9Var = this.i;
        if (i9Var != null) {
            if (((ru) i9Var.d) == null) {
                i9Var.d = new ru();
            }
            ru ruVar = (ru) i9Var.d;
            ruVar.d = mode;
            ruVar.a = true;
            i9Var.a();
        }
    }
}
