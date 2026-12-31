package androidx.compose.ui.text.font;
/* compiled from: FontStyle.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/font/FontStyle;", "", "value", "", "constructor-impl", "(I)I", "getValue", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontStyle {
    public static final androidx.compose.ui.text.font.FontStyle.Companion Companion = null;
    private static final int Italic = 0;
    private static final int Normal = 0;
    private final int value;

    /* compiled from: FontStyle.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rR\u001f\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001f\u0010\t\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/font/FontStyle$Companion;", "", "()V", "Italic", "Landroidx/compose/ui/text/font/FontStyle;", "getItalic-_-LCdwA$annotations", "getItalic-_-LCdwA", "()I", "I", "Normal", "getNormal-_-LCdwA$annotations", "getNormal-_-LCdwA", "values", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: getItalic-_-LCdwA$annotations  reason: not valid java name */
        public static /* synthetic */ void m5898getItalic_LCdwA$annotations() {
                return
        }

        /* renamed from: getNormal-_-LCdwA$annotations  reason: not valid java name */
        public static /* synthetic */ void m5899getNormal_LCdwA$annotations() {
                return
        }

        /* renamed from: getItalic-_-LCdwA  reason: not valid java name */
        public final int m5900getItalic_LCdwA() {
                r1 = this;
                int r0 = androidx.compose.ui.text.font.FontStyle.access$getItalic$cp()
                return r0
        }

        /* renamed from: getNormal-_-LCdwA  reason: not valid java name */
        public final int m5901getNormal_LCdwA() {
                r1 = this;
                int r0 = androidx.compose.ui.text.font.FontStyle.access$getNormal$cp()
                return r0
        }

        public final java.util.List<androidx.compose.ui.text.font.FontStyle> values() {
                r3 = this;
                r0 = 2
                androidx.compose.ui.text.font.FontStyle[] r0 = new androidx.compose.ui.text.font.FontStyle[r0]
                int r1 = r3.m5901getNormal_LCdwA()
                androidx.compose.ui.text.font.FontStyle r1 = androidx.compose.ui.text.font.FontStyle.m5891boximpl(r1)
                r2 = 0
                r0[r2] = r1
                int r1 = r3.m5900getItalic_LCdwA()
                androidx.compose.ui.text.font.FontStyle r1 = androidx.compose.ui.text.font.FontStyle.m5891boximpl(r1)
                r2 = 1
                r0[r2] = r1
                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                return r0
        }
    }

    static {
            androidx.compose.ui.text.font.FontStyle$Companion r0 = new androidx.compose.ui.text.font.FontStyle$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontStyle.Companion = r0
            r0 = 0
            int r0 = m5892constructorimpl(r0)
            androidx.compose.ui.text.font.FontStyle.Normal = r0
            r0 = 1
            int r0 = m5892constructorimpl(r0)
            androidx.compose.ui.text.font.FontStyle.Italic = r0
            return
    }

    @kotlin.Deprecated(message = "Please use FontStyle.Normal or FontStyle.Italic", replaceWith = @kotlin.ReplaceWith(expression = "FontStyle.", imports = {}))
    private /* synthetic */ FontStyle(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getItalic$cp() {
            int r0 = androidx.compose.ui.text.font.FontStyle.Italic
            return r0
    }

    public static final /* synthetic */ int access$getNormal$cp() {
            int r0 = androidx.compose.ui.text.font.FontStyle.Normal
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.font.FontStyle m5891boximpl(int r1) {
            androidx.compose.ui.text.font.FontStyle r0 = new androidx.compose.ui.text.font.FontStyle
            r0.<init>(r1)
            return r0
    }

    @kotlin.Deprecated(message = "Please use FontStyle.Normal or FontStyle.Italic", replaceWith = @kotlin.ReplaceWith(expression = "FontStyle.", imports = {}))
    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m5892constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5893equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.font.FontStyle
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.font.FontStyle r3 = (androidx.compose.ui.text.font.FontStyle) r3
            int r3 = r3.m5897unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5894equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5895hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5896toStringimpl(int r1) {
            int r0 = androidx.compose.ui.text.font.FontStyle.Normal
            boolean r0 = m5894equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Normal"
            goto L18
        Lb:
            int r0 = androidx.compose.ui.text.font.FontStyle.Italic
            boolean r1 = m5894equalsimpl0(r1, r0)
            if (r1 == 0) goto L16
            java.lang.String r1 = "Italic"
            goto L18
        L16:
            java.lang.String r1 = "Invalid"
        L18:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m5893equalsimpl(r0, r2)
            return r2
    }

    public final int getValue() {
            r1 = this;
            int r0 = r1.value
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m5895hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m5896toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m5897unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
