package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qk1 extends View.BaseSavedState {
    public static final Parcelable.Creator<qk1> CREATOR = new z2(13);
    public int h;

    public final String toString() {
        StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" CheckedState=");
        int i = this.h;
        return st2.o(sb, i != 1 ? i != 2 ? "unchecked" : ReactProgressBarViewManager.PROP_INDETERMINATE : "checked", "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Integer.valueOf(this.h));
    }
}
