package androidx.compose.ui.text.style;
/* compiled from: TextDirection.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/TextDirection;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextDirection {
    public static final androidx.compose.ui.text.style.TextDirection.Companion Companion = null;
    private static final int Content = 0;
    private static final int ContentOrLtr = 0;
    private static final int ContentOrRtl = 0;
    private static final int Ltr = 0;
    private static final int Rtl = 0;
    private static final int Unspecified = 0;
    private final int value;

    /* compiled from: TextDirection.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/TextDirection$Companion;", "", "()V", "Content", "Landroidx/compose/ui/text/style/TextDirection;", "getContent-s_7X-co", "()I", "I", "ContentOrLtr", "getContentOrLtr-s_7X-co", "ContentOrRtl", "getContentOrRtl-s_7X-co", "Ltr", "getLtr-s_7X-co", "Rtl", "getRtl-s_7X-co", "Unspecified", "getUnspecified-s_7X-co", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getContent-s_7X-co  reason: not valid java name */
        public final int m6202getContents_7Xco() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextDirection.access$getContent$cp()
                return r0
        }

        /* renamed from: getContentOrLtr-s_7X-co  reason: not valid java name */
        public final int m6203getContentOrLtrs_7Xco() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextDirection.access$getContentOrLtr$cp()
                return r0
        }

        /* renamed from: getContentOrRtl-s_7X-co  reason: not valid java name */
        public final int m6204getContentOrRtls_7Xco() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextDirection.access$getContentOrRtl$cp()
                return r0
        }

        /* renamed from: getLtr-s_7X-co  reason: not valid java name */
        public final int m6205getLtrs_7Xco() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextDirection.access$getLtr$cp()
                return r0
        }

        /* renamed from: getRtl-s_7X-co  reason: not valid java name */
        public final int m6206getRtls_7Xco() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextDirection.access$getRtl$cp()
                return r0
        }

        /* renamed from: getUnspecified-s_7X-co  reason: not valid java name */
        public final int m6207getUnspecifieds_7Xco() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextDirection.access$getUnspecified$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.TextDirection$Companion r0 = new androidx.compose.ui.text.style.TextDirection$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextDirection.Companion = r0
            r0 = 1
            int r0 = m6196constructorimpl(r0)
            androidx.compose.ui.text.style.TextDirection.Ltr = r0
            r0 = 2
            int r0 = m6196constructorimpl(r0)
            androidx.compose.ui.text.style.TextDirection.Rtl = r0
            r0 = 3
            int r0 = m6196constructorimpl(r0)
            androidx.compose.ui.text.style.TextDirection.Content = r0
            r0 = 4
            int r0 = m6196constructorimpl(r0)
            androidx.compose.ui.text.style.TextDirection.ContentOrLtr = r0
            r0 = 5
            int r0 = m6196constructorimpl(r0)
            androidx.compose.ui.text.style.TextDirection.ContentOrRtl = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = m6196constructorimpl(r0)
            androidx.compose.ui.text.style.TextDirection.Unspecified = r0
            return
    }

    private /* synthetic */ TextDirection(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getContent$cp() {
            int r0 = androidx.compose.ui.text.style.TextDirection.Content
            return r0
    }

    public static final /* synthetic */ int access$getContentOrLtr$cp() {
            int r0 = androidx.compose.ui.text.style.TextDirection.ContentOrLtr
            return r0
    }

    public static final /* synthetic */ int access$getContentOrRtl$cp() {
            int r0 = androidx.compose.ui.text.style.TextDirection.ContentOrRtl
            return r0
    }

    public static final /* synthetic */ int access$getLtr$cp() {
            int r0 = androidx.compose.ui.text.style.TextDirection.Ltr
            return r0
    }

    public static final /* synthetic */ int access$getRtl$cp() {
            int r0 = androidx.compose.ui.text.style.TextDirection.Rtl
            return r0
    }

    public static final /* synthetic */ int access$getUnspecified$cp() {
            int r0 = androidx.compose.ui.text.style.TextDirection.Unspecified
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.style.TextDirection m6195boximpl(int r1) {
            androidx.compose.ui.text.style.TextDirection r0 = new androidx.compose.ui.text.style.TextDirection
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m6196constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6197equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.style.TextDirection
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.style.TextDirection r3 = (androidx.compose.ui.text.style.TextDirection) r3
            int r3 = r3.m6201unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6198equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m6199hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6200toStringimpl(int r1) {
            int r0 = androidx.compose.ui.text.style.TextDirection.Ltr
            boolean r0 = m6198equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Ltr"
            goto L44
        Lb:
            int r0 = androidx.compose.ui.text.style.TextDirection.Rtl
            boolean r0 = m6198equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "Rtl"
            goto L44
        L16:
            int r0 = androidx.compose.ui.text.style.TextDirection.Content
            boolean r0 = m6198equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Content"
            goto L44
        L21:
            int r0 = androidx.compose.ui.text.style.TextDirection.ContentOrLtr
            boolean r0 = m6198equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "ContentOrLtr"
            goto L44
        L2c:
            int r0 = androidx.compose.ui.text.style.TextDirection.ContentOrRtl
            boolean r0 = m6198equalsimpl0(r1, r0)
            if (r0 == 0) goto L37
            java.lang.String r1 = "ContentOrRtl"
            goto L44
        L37:
            int r0 = androidx.compose.ui.text.style.TextDirection.Unspecified
            boolean r1 = m6198equalsimpl0(r1, r0)
            if (r1 == 0) goto L42
            java.lang.String r1 = "Unspecified"
            goto L44
        L42:
            java.lang.String r1 = "Invalid"
        L44:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m6197equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m6199hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m6200toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m6201unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
