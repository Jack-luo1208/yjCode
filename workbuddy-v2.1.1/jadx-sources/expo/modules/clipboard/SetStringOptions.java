package expo.modules.clipboard;

import defpackage.lq2;
import defpackage.mv1;
import defpackage.nv1;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\n\u0012\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lexpo/modules/clipboard/SetStringOptions;", "Lexpo/modules/kotlin/records/Record;", "Lnv1;", "<init>", "()V", "Lmv1;", "getIntrospectionData", "()Lmv1;", "Lexpo/modules/clipboard/StringFormat;", "inputFormat", "Lexpo/modules/clipboard/StringFormat;", "getInputFormat", "()Lexpo/modules/clipboard/StringFormat;", "setInputFormat", "(Lexpo/modules/clipboard/StringFormat;)V", "getInputFormat$annotations", "", "isSensitive", "Z", "()Z", "setSensitive", "(Z)V", "isSensitive$annotations", "lq2", "expo-clipboard_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SetStringOptions implements Record, nv1 {
    public StringFormat inputFormat = StringFormat.PLAIN;
    public boolean isSensitive;

    @Field
    public static /* synthetic */ void getInputFormat$annotations() {
    }

    @Field
    public static /* synthetic */ void isSensitive$annotations() {
    }

    public final StringFormat getInputFormat() {
        return this.inputFormat;
    }

    @Override // defpackage.nv1
    public mv1 getIntrospectionData() {
        return lq2.a;
    }

    /* renamed from: isSensitive, reason: from getter */
    public final boolean getIsSensitive() {
        return this.isSensitive;
    }

    public final void setInputFormat(StringFormat stringFormat) {
        stringFormat.getClass();
        this.inputFormat = stringFormat;
    }

    public final void setSensitive(boolean z) {
        this.isSensitive = z;
    }
}
