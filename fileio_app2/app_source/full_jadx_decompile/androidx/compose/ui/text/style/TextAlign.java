package androidx.compose.ui.text.style;
/* compiled from: TextAlign.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/TextAlign;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextAlign {
    private static final int Center = 0;
    public static final androidx.compose.ui.text.style.TextAlign.Companion Companion = null;
    private static final int End = 0;
    private static final int Justify = 0;
    private static final int Left = 0;
    private static final int Right = 0;
    private static final int Start = 0;
    private static final int Unspecified = 0;
    private final int value;

    /* compiled from: TextAlign.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0013\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/style/TextAlign$Companion;", "", "()V", "Center", "Landroidx/compose/ui/text/style/TextAlign;", "getCenter-e0LSkKk", "()I", "I", "End", "getEnd-e0LSkKk", "Justify", "getJustify-e0LSkKk", "Left", "getLeft-e0LSkKk", "Right", "getRight-e0LSkKk", "Start", "getStart-e0LSkKk", "Unspecified", "getUnspecified-e0LSkKk", "values", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getCenter-e0LSkKk  reason: not valid java name */
        public final int m6188getCentere0LSkKk() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextAlign.access$getCenter$cp()
                return r0
        }

        /* renamed from: getEnd-e0LSkKk  reason: not valid java name */
        public final int m6189getEnde0LSkKk() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextAlign.access$getEnd$cp()
                return r0
        }

        /* renamed from: getJustify-e0LSkKk  reason: not valid java name */
        public final int m6190getJustifye0LSkKk() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextAlign.access$getJustify$cp()
                return r0
        }

        /* renamed from: getLeft-e0LSkKk  reason: not valid java name */
        public final int m6191getLefte0LSkKk() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextAlign.access$getLeft$cp()
                return r0
        }

        /* renamed from: getRight-e0LSkKk  reason: not valid java name */
        public final int m6192getRighte0LSkKk() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextAlign.access$getRight$cp()
                return r0
        }

        /* renamed from: getStart-e0LSkKk  reason: not valid java name */
        public final int m6193getStarte0LSkKk() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextAlign.access$getStart$cp()
                return r0
        }

        /* renamed from: getUnspecified-e0LSkKk  reason: not valid java name */
        public final int m6194getUnspecifiede0LSkKk() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.TextAlign.access$getUnspecified$cp()
                return r0
        }

        public final java.util.List<androidx.compose.ui.text.style.TextAlign> values() {
                r3 = this;
                r0 = 6
                androidx.compose.ui.text.style.TextAlign[] r0 = new androidx.compose.ui.text.style.TextAlign[r0]
                int r1 = r3.m6191getLefte0LSkKk()
                androidx.compose.ui.text.style.TextAlign r1 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
                r2 = 0
                r0[r2] = r1
                int r1 = r3.m6192getRighte0LSkKk()
                androidx.compose.ui.text.style.TextAlign r1 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
                r2 = 1
                r0[r2] = r1
                int r1 = r3.m6188getCentere0LSkKk()
                androidx.compose.ui.text.style.TextAlign r1 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
                r2 = 2
                r0[r2] = r1
                int r1 = r3.m6190getJustifye0LSkKk()
                androidx.compose.ui.text.style.TextAlign r1 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
                r2 = 3
                r0[r2] = r1
                int r1 = r3.m6193getStarte0LSkKk()
                androidx.compose.ui.text.style.TextAlign r1 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
                r2 = 4
                r0[r2] = r1
                int r1 = r3.m6189getEnde0LSkKk()
                androidx.compose.ui.text.style.TextAlign r1 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
                r2 = 5
                r0[r2] = r1
                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.TextAlign$Companion r0 = new androidx.compose.ui.text.style.TextAlign$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextAlign.Companion = r0
            r0 = 1
            int r0 = m6182constructorimpl(r0)
            androidx.compose.ui.text.style.TextAlign.Left = r0
            r0 = 2
            int r0 = m6182constructorimpl(r0)
            androidx.compose.ui.text.style.TextAlign.Right = r0
            r0 = 3
            int r0 = m6182constructorimpl(r0)
            androidx.compose.ui.text.style.TextAlign.Center = r0
            r0 = 4
            int r0 = m6182constructorimpl(r0)
            androidx.compose.ui.text.style.TextAlign.Justify = r0
            r0 = 5
            int r0 = m6182constructorimpl(r0)
            androidx.compose.ui.text.style.TextAlign.Start = r0
            r0 = 6
            int r0 = m6182constructorimpl(r0)
            androidx.compose.ui.text.style.TextAlign.End = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r0 = m6182constructorimpl(r0)
            androidx.compose.ui.text.style.TextAlign.Unspecified = r0
            return
    }

    private /* synthetic */ TextAlign(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getCenter$cp() {
            int r0 = androidx.compose.ui.text.style.TextAlign.Center
            return r0
    }

    public static final /* synthetic */ int access$getEnd$cp() {
            int r0 = androidx.compose.ui.text.style.TextAlign.End
            return r0
    }

    public static final /* synthetic */ int access$getJustify$cp() {
            int r0 = androidx.compose.ui.text.style.TextAlign.Justify
            return r0
    }

    public static final /* synthetic */ int access$getLeft$cp() {
            int r0 = androidx.compose.ui.text.style.TextAlign.Left
            return r0
    }

    public static final /* synthetic */ int access$getRight$cp() {
            int r0 = androidx.compose.ui.text.style.TextAlign.Right
            return r0
    }

    public static final /* synthetic */ int access$getStart$cp() {
            int r0 = androidx.compose.ui.text.style.TextAlign.Start
            return r0
    }

    public static final /* synthetic */ int access$getUnspecified$cp() {
            int r0 = androidx.compose.ui.text.style.TextAlign.Unspecified
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.style.TextAlign m6181boximpl(int r1) {
            androidx.compose.ui.text.style.TextAlign r0 = new androidx.compose.ui.text.style.TextAlign
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m6182constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6183equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.style.TextAlign
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.style.TextAlign r3 = (androidx.compose.ui.text.style.TextAlign) r3
            int r3 = r3.m6187unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6184equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m6185hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6186toStringimpl(int r1) {
            int r0 = androidx.compose.ui.text.style.TextAlign.Left
            boolean r0 = m6184equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Left"
            goto L4f
        Lb:
            int r0 = androidx.compose.ui.text.style.TextAlign.Right
            boolean r0 = m6184equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "Right"
            goto L4f
        L16:
            int r0 = androidx.compose.ui.text.style.TextAlign.Center
            boolean r0 = m6184equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Center"
            goto L4f
        L21:
            int r0 = androidx.compose.ui.text.style.TextAlign.Justify
            boolean r0 = m6184equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "Justify"
            goto L4f
        L2c:
            int r0 = androidx.compose.ui.text.style.TextAlign.Start
            boolean r0 = m6184equalsimpl0(r1, r0)
            if (r0 == 0) goto L37
            java.lang.String r1 = "Start"
            goto L4f
        L37:
            int r0 = androidx.compose.ui.text.style.TextAlign.End
            boolean r0 = m6184equalsimpl0(r1, r0)
            if (r0 == 0) goto L42
            java.lang.String r1 = "End"
            goto L4f
        L42:
            int r0 = androidx.compose.ui.text.style.TextAlign.Unspecified
            boolean r1 = m6184equalsimpl0(r1, r0)
            if (r1 == 0) goto L4d
            java.lang.String r1 = "Unspecified"
            goto L4f
        L4d:
            java.lang.String r1 = "Invalid"
        L4f:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m6183equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m6185hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m6186toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m6187unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
