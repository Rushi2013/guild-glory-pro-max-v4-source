package androidx.compose.ui.text.android.animation;
/* compiled from: SegmentType.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/android/animation/SegmentType;", "", "(Ljava/lang/String;I)V", "Document", "Paragraph", "Line", "Word", "Character", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum SegmentType extends java.lang.Enum<androidx.compose.ui.text.android.animation.SegmentType> {
    private static final /* synthetic */ androidx.compose.ui.text.android.animation.SegmentType[] $VALUES = null;
    public static final androidx.compose.ui.text.android.animation.SegmentType Character = null;
    public static final androidx.compose.ui.text.android.animation.SegmentType Document = null;
    public static final androidx.compose.ui.text.android.animation.SegmentType Line = null;
    public static final androidx.compose.ui.text.android.animation.SegmentType Paragraph = null;
    public static final androidx.compose.ui.text.android.animation.SegmentType Word = null;

    private static final /* synthetic */ androidx.compose.ui.text.android.animation.SegmentType[] $values() {
            androidx.compose.ui.text.android.animation.SegmentType r0 = androidx.compose.ui.text.android.animation.SegmentType.Document
            androidx.compose.ui.text.android.animation.SegmentType r1 = androidx.compose.ui.text.android.animation.SegmentType.Paragraph
            androidx.compose.ui.text.android.animation.SegmentType r2 = androidx.compose.ui.text.android.animation.SegmentType.Line
            androidx.compose.ui.text.android.animation.SegmentType r3 = androidx.compose.ui.text.android.animation.SegmentType.Word
            androidx.compose.ui.text.android.animation.SegmentType r4 = androidx.compose.ui.text.android.animation.SegmentType.Character
            androidx.compose.ui.text.android.animation.SegmentType[] r0 = new androidx.compose.ui.text.android.animation.SegmentType[]{r0, r1, r2, r3, r4}
            return r0
    }

    static {
            androidx.compose.ui.text.android.animation.SegmentType r0 = new androidx.compose.ui.text.android.animation.SegmentType
            java.lang.String r1 = "Document"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.text.android.animation.SegmentType.Document = r0
            androidx.compose.ui.text.android.animation.SegmentType r0 = new androidx.compose.ui.text.android.animation.SegmentType
            java.lang.String r1 = "Paragraph"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.text.android.animation.SegmentType.Paragraph = r0
            androidx.compose.ui.text.android.animation.SegmentType r0 = new androidx.compose.ui.text.android.animation.SegmentType
            java.lang.String r1 = "Line"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.ui.text.android.animation.SegmentType.Line = r0
            androidx.compose.ui.text.android.animation.SegmentType r0 = new androidx.compose.ui.text.android.animation.SegmentType
            java.lang.String r1 = "Word"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.ui.text.android.animation.SegmentType.Word = r0
            androidx.compose.ui.text.android.animation.SegmentType r0 = new androidx.compose.ui.text.android.animation.SegmentType
            java.lang.String r1 = "Character"
            r2 = 4
            r0.<init>(r1, r2)
            androidx.compose.ui.text.android.animation.SegmentType.Character = r0
            androidx.compose.ui.text.android.animation.SegmentType[] r0 = $values()
            androidx.compose.ui.text.android.animation.SegmentType.$VALUES = r0
            return
    }

    SegmentType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.text.android.animation.SegmentType valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.text.android.animation.SegmentType> r0 = androidx.compose.ui.text.android.animation.SegmentType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.text.android.animation.SegmentType r1 = (androidx.compose.ui.text.android.animation.SegmentType) r1
            return r1
    }

    public static androidx.compose.ui.text.android.animation.SegmentType[] values() {
            androidx.compose.ui.text.android.animation.SegmentType[] r0 = androidx.compose.ui.text.android.animation.SegmentType.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.text.android.animation.SegmentType[] r0 = (androidx.compose.ui.text.android.animation.SegmentType[]) r0
            return r0
    }
}
