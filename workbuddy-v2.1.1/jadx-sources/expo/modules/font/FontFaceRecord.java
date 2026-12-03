package expo.modules.font;

import defpackage.a21;
import defpackage.mm0;
import defpackage.mv1;
import defpackage.nv1;
import defpackage.st2;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B)\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ2\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u000eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u0010R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u0012\u0004\b$\u0010\u001f\u001a\u0004\b#\u0010\u000e¨\u0006&"}, d2 = {"Lexpo/modules/font/FontFaceRecord;", "Lexpo/modules/kotlin/records/Record;", "Lnv1;", "", "localUri", "", "weight", "style", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Lmv1;", "getIntrospectionData", "()Lmv1;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lexpo/modules/font/FontFaceRecord;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLocalUri", "getLocalUri$annotations", "()V", "Ljava/lang/Integer;", "getWeight", "getWeight$annotations", "getStyle", "getStyle$annotations", "mm0", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class FontFaceRecord implements Record, nv1 {
    public String localUri;
    public String style;
    public Integer weight;

    public FontFaceRecord() {
        this(null, null, null, 7, null);
    }

    public FontFaceRecord(String str, Integer num, String str2) {
        str.getClass();
        this.localUri = str;
        this.weight = num;
        this.style = str2;
    }

    public /* synthetic */ FontFaceRecord(String str, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ FontFaceRecord copy$default(FontFaceRecord fontFaceRecord, String str, Integer num, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fontFaceRecord.localUri;
        }
        if ((i & 2) != 0) {
            num = fontFaceRecord.weight;
        }
        if ((i & 4) != 0) {
            str2 = fontFaceRecord.style;
        }
        return fontFaceRecord.copy(str, num, str2);
    }

    @Field
    public static /* synthetic */ void getLocalUri$annotations() {
    }

    @Field
    public static /* synthetic */ void getStyle$annotations() {
    }

    @Field
    public static /* synthetic */ void getWeight$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getLocalUri() {
        return this.localUri;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getWeight() {
        return this.weight;
    }

    /* renamed from: component3, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    public final FontFaceRecord copy(String localUri, Integer weight, String style) {
        localUri.getClass();
        return new FontFaceRecord(localUri, weight, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontFaceRecord)) {
            return false;
        }
        FontFaceRecord fontFaceRecord = (FontFaceRecord) other;
        return a21.h(this.localUri, fontFaceRecord.localUri) && a21.h(this.weight, fontFaceRecord.weight) && a21.h(this.style, fontFaceRecord.style);
    }

    @Override // defpackage.nv1
    public mv1 getIntrospectionData() {
        return mm0.a;
    }

    public final String getLocalUri() {
        return this.localUri;
    }

    public final String getStyle() {
        return this.style;
    }

    public final Integer getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int hashCode = this.localUri.hashCode() * 31;
        Integer num = this.weight;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.style;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.localUri;
        Integer num = this.weight;
        String str2 = this.style;
        StringBuilder sb = new StringBuilder("FontFaceRecord(localUri=");
        sb.append(str);
        sb.append(", weight=");
        sb.append(num);
        sb.append(", style=");
        return st2.o(sb, str2, ")");
    }
}
