package androidx.compose.ui.text.style;
/* compiled from: TextIndent.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/style/TextIndent;", "", "firstLine", "Landroidx/compose/ui/unit/TextUnit;", "restLine", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getFirstLine-XSAIIZE", "()J", "J", "getRestLine-XSAIIZE", "copy", "copy-NB67dxo", "(JJ)Landroidx/compose/ui/text/style/TextIndent;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextIndent {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.style.TextIndent.Companion Companion = null;
    private static final androidx.compose.ui.text.style.TextIndent None = null;
    private final long firstLine;
    private final long restLine;

    /* compiled from: TextIndent.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/style/TextIndent$Companion;", "", "()V", "None", "Landroidx/compose/ui/text/style/TextIndent;", "getNone$annotations", "getNone", "()Landroidx/compose/ui/text/style/TextIndent;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getNone$annotations() {
                return
        }

        public final androidx.compose.ui.text.style.TextIndent getNone() {
                r1 = this;
                androidx.compose.ui.text.style.TextIndent r0 = androidx.compose.ui.text.style.TextIndent.access$getNone$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.TextIndent$Companion r0 = new androidx.compose.ui.text.style.TextIndent$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextIndent.Companion = r0
            androidx.compose.ui.text.style.TextIndent r0 = new androidx.compose.ui.text.style.TextIndent
            r7 = 3
            r8 = 0
            r3 = 0
            r5 = 0
            r2 = r0
            r2.<init>(r3, r5, r7, r8)
            androidx.compose.ui.text.style.TextIndent.None = r0
            return
    }

    private TextIndent(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.firstLine = r1
            r0.restLine = r3
            return
    }

    public /* synthetic */ TextIndent(long r8, long r10, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r7 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L9
            long r8 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
        L9:
            r2 = r8
            r8 = r12 & 2
            if (r8 == 0) goto L12
            long r10 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
        L12:
            r4 = r10
            r6 = 0
            r1 = r7
            r1.<init>(r2, r4, r6)
            return
    }

    public /* synthetic */ TextIndent(long r1, long r3, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r3)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.TextIndent access$getNone$cp() {
            androidx.compose.ui.text.style.TextIndent r0 = androidx.compose.ui.text.style.TextIndent.None
            return r0
    }

    /* renamed from: copy-NB67dxo$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.style.TextIndent m6210copyNB67dxo$default(androidx.compose.ui.text.style.TextIndent r0, long r1, long r3, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            long r1 = r0.firstLine
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            long r3 = r0.restLine
        Lc:
            androidx.compose.ui.text.style.TextIndent r0 = r0.m6211copyNB67dxo(r1, r3)
            return r0
    }

    /* renamed from: copy-NB67dxo  reason: not valid java name */
    public final androidx.compose.ui.text.style.TextIndent m6211copyNB67dxo(long r8, long r10) {
            r7 = this;
            androidx.compose.ui.text.style.TextIndent r6 = new androidx.compose.ui.text.style.TextIndent
            r5 = 0
            r0 = r6
            r1 = r8
            r3 = r10
            r0.<init>(r1, r3, r5)
            return r6
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.text.style.TextIndent
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.firstLine
            androidx.compose.ui.text.style.TextIndent r8 = (androidx.compose.ui.text.style.TextIndent) r8
            long r5 = r8.firstLine
            boolean r1 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.restLine
            long r5 = r8.restLine
            boolean r8 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r3, r5)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    /* renamed from: getFirstLine-XSAIIZE  reason: not valid java name */
    public final long m6212getFirstLineXSAIIZE() {
            r2 = this;
            long r0 = r2.firstLine
            return r0
    }

    /* renamed from: getRestLine-XSAIIZE  reason: not valid java name */
    public final long m6213getRestLineXSAIIZE() {
            r2 = this;
            long r0 = r2.restLine
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.firstLine
            int r0 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.restLine
            int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextIndent(firstLine="
            r0.<init>(r1)
            long r1 = r3.firstLine
            java.lang.String r1 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", restLine="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.restLine
            java.lang.String r1 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
