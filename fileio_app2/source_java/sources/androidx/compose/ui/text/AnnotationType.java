package androidx.compose.ui.text;
/* compiled from: Savers.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/AnnotationType;", "", "(Ljava/lang/String;I)V", "Paragraph", "Span", "VerbatimTts", "Url", "Link", "Clickable", "String", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
enum AnnotationType extends java.lang.Enum<androidx.compose.ui.text.AnnotationType> {
    private static final /* synthetic */ androidx.compose.ui.text.AnnotationType[] $VALUES = null;
    public static final androidx.compose.ui.text.AnnotationType Clickable = null;
    public static final androidx.compose.ui.text.AnnotationType Link = null;
    public static final androidx.compose.ui.text.AnnotationType Paragraph = null;
    public static final androidx.compose.ui.text.AnnotationType Span = null;
    public static final androidx.compose.ui.text.AnnotationType String = null;
    public static final androidx.compose.ui.text.AnnotationType Url = null;
    public static final androidx.compose.ui.text.AnnotationType VerbatimTts = null;

    private static final /* synthetic */ androidx.compose.ui.text.AnnotationType[] $values() {
            androidx.compose.ui.text.AnnotationType r0 = androidx.compose.ui.text.AnnotationType.Paragraph
            androidx.compose.ui.text.AnnotationType r1 = androidx.compose.ui.text.AnnotationType.Span
            androidx.compose.ui.text.AnnotationType r2 = androidx.compose.ui.text.AnnotationType.VerbatimTts
            androidx.compose.ui.text.AnnotationType r3 = androidx.compose.ui.text.AnnotationType.Url
            androidx.compose.ui.text.AnnotationType r4 = androidx.compose.ui.text.AnnotationType.Link
            androidx.compose.ui.text.AnnotationType r5 = androidx.compose.ui.text.AnnotationType.Clickable
            androidx.compose.ui.text.AnnotationType r6 = androidx.compose.ui.text.AnnotationType.String
            androidx.compose.ui.text.AnnotationType[] r0 = new androidx.compose.ui.text.AnnotationType[]{r0, r1, r2, r3, r4, r5, r6}
            return r0
    }

    static {
            androidx.compose.ui.text.AnnotationType r0 = new androidx.compose.ui.text.AnnotationType
            java.lang.String r1 = "Paragraph"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.text.AnnotationType.Paragraph = r0
            androidx.compose.ui.text.AnnotationType r0 = new androidx.compose.ui.text.AnnotationType
            java.lang.String r1 = "Span"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.text.AnnotationType.Span = r0
            androidx.compose.ui.text.AnnotationType r0 = new androidx.compose.ui.text.AnnotationType
            java.lang.String r1 = "VerbatimTts"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.ui.text.AnnotationType.VerbatimTts = r0
            androidx.compose.ui.text.AnnotationType r0 = new androidx.compose.ui.text.AnnotationType
            java.lang.String r1 = "Url"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.ui.text.AnnotationType.Url = r0
            androidx.compose.ui.text.AnnotationType r0 = new androidx.compose.ui.text.AnnotationType
            java.lang.String r1 = "Link"
            r2 = 4
            r0.<init>(r1, r2)
            androidx.compose.ui.text.AnnotationType.Link = r0
            androidx.compose.ui.text.AnnotationType r0 = new androidx.compose.ui.text.AnnotationType
            java.lang.String r1 = "Clickable"
            r2 = 5
            r0.<init>(r1, r2)
            androidx.compose.ui.text.AnnotationType.Clickable = r0
            androidx.compose.ui.text.AnnotationType r0 = new androidx.compose.ui.text.AnnotationType
            java.lang.String r1 = "String"
            r2 = 6
            r0.<init>(r1, r2)
            androidx.compose.ui.text.AnnotationType.String = r0
            androidx.compose.ui.text.AnnotationType[] r0 = $values()
            androidx.compose.ui.text.AnnotationType.$VALUES = r0
            return
    }

    AnnotationType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.text.AnnotationType valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.text.AnnotationType> r0 = androidx.compose.ui.text.AnnotationType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.text.AnnotationType r1 = (androidx.compose.ui.text.AnnotationType) r1
            return r1
    }

    public static androidx.compose.ui.text.AnnotationType[] values() {
            androidx.compose.ui.text.AnnotationType[] r0 = androidx.compose.ui.text.AnnotationType.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.text.AnnotationType[] r0 = (androidx.compose.ui.text.AnnotationType[]) r0
            return r0
    }
}
