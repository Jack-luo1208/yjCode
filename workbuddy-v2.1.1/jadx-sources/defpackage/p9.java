package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class p9 {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        bw bwVar;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                bwVar = new tw2(clipData, 3);
            } else {
                cw cwVar = new cw();
                cwVar.i = clipData;
                cwVar.j = 3;
                bwVar = cwVar;
            }
            tc3.l(textView, bwVar.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        bw bwVar;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            bwVar = new tw2(clipData, 3);
        } else {
            cw cwVar = new cw();
            cwVar.i = clipData;
            cwVar.j = 3;
            bwVar = cwVar;
        }
        tc3.l(view, bwVar.build());
        return true;
    }
}
