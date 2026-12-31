package androidx.compose.ui.text.input;
/* compiled from: TextFieldValue.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007B#\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "", "text", "", "selection", "Landroidx/compose/ui/text/TextRange;", "composition", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextRange;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "annotatedString", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextRange;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnnotatedString", "()Landroidx/compose/ui/text/AnnotatedString;", "getComposition-MzsxiRA", "()Landroidx/compose/ui/text/TextRange;", "getSelection-d9O1mEE", "()J", "J", "getText", "()Ljava/lang/String;", "copy", "copy-3r_uNRQ", "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextRange;)Landroidx/compose/ui/text/input/TextFieldValue;", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextRange;)Landroidx/compose/ui/text/input/TextFieldValue;", "equals", "", "other", "hashCode", "", "toString", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldValue {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.input.TextFieldValue.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.input.TextFieldValue, java.lang.Object> Saver = null;
    private final androidx.compose.ui.text.AnnotatedString annotatedString;
    private final androidx.compose.ui.text.TextRange composition;
    private final long selection;

    /* compiled from: TextFieldValue.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/input/TextFieldValue;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.input.TextFieldValue, java.lang.Object> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.ui.text.input.TextFieldValue.access$getSaver$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.input.TextFieldValue$Companion r0 = new androidx.compose.ui.text.input.TextFieldValue$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.input.TextFieldValue.Companion = r0
            androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$1 r0 = androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$2 r1 = androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.input.TextFieldValue.Saver = r0
            return
    }

    private TextFieldValue(androidx.compose.ui.text.AnnotatedString r2, long r3, androidx.compose.ui.text.TextRange r5) {
            r1 = this;
            r1.<init>()
            r1.annotatedString = r2
            java.lang.String r2 = r1.getText()
            int r2 = r2.length()
            r0 = 0
            long r2 = androidx.compose.ui.text.TextRangeKt.m5790coerceIn8ffj60Q(r3, r0, r2)
            r1.selection = r2
            if (r5 == 0) goto L2b
            long r2 = r5.m5788unboximpl()
            java.lang.String r4 = r1.getText()
            int r4 = r4.length()
            long r2 = androidx.compose.ui.text.TextRangeKt.m5790coerceIn8ffj60Q(r2, r0, r4)
            androidx.compose.ui.text.TextRange r2 = androidx.compose.ui.text.TextRange.m5772boximpl(r2)
            goto L2c
        L2b:
            r2 = 0
        L2c:
            r1.composition = r2
            return
    }

    public /* synthetic */ TextFieldValue(androidx.compose.ui.text.AnnotatedString r7, long r8, androidx.compose.ui.text.TextRange r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r12 = r11 & 2
            if (r12 == 0) goto La
            androidx.compose.ui.text.TextRange$Companion r8 = androidx.compose.ui.text.TextRange.Companion
            long r8 = r8.m5789getZerod9O1mEE()
        La:
            r2 = r8
            r8 = r11 & 4
            if (r8 == 0) goto L10
            r10 = 0
        L10:
            r4 = r10
            r5 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r4, r5)
            return
    }

    public /* synthetic */ TextFieldValue(androidx.compose.ui.text.AnnotatedString r1, long r2, androidx.compose.ui.text.TextRange r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    private TextFieldValue(java.lang.String r8, long r9, androidx.compose.ui.text.TextRange r11) {
            r7 = this;
            androidx.compose.ui.text.AnnotatedString r6 = new androidx.compose.ui.text.AnnotatedString
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = r7
            r1 = r6
            r2 = r9
            r4 = r11
            r0.<init>(r1, r2, r4, r5)
            return
    }

    public /* synthetic */ TextFieldValue(java.lang.String r7, long r8, androidx.compose.ui.text.TextRange r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L6
            java.lang.String r7 = ""
        L6:
            r1 = r7
            r7 = r11 & 2
            if (r7 == 0) goto L11
            androidx.compose.ui.text.TextRange$Companion r7 = androidx.compose.ui.text.TextRange.Companion
            long r8 = r7.m5789getZerod9O1mEE()
        L11:
            r2 = r8
            r7 = r11 & 4
            if (r7 == 0) goto L17
            r10 = 0
        L17:
            r4 = r10
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r4, r5)
            return
    }

    public /* synthetic */ TextFieldValue(java.lang.String r1, long r2, androidx.compose.ui.text.TextRange r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.input.TextFieldValue, java.lang.Object> r0 = androidx.compose.ui.text.input.TextFieldValue.Saver
            return r0
    }

    /* renamed from: copy-3r_uNRQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.input.TextFieldValue m6026copy3r_uNRQ$default(androidx.compose.ui.text.input.TextFieldValue r0, androidx.compose.ui.text.AnnotatedString r1, long r2, androidx.compose.ui.text.TextRange r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            androidx.compose.ui.text.AnnotatedString r1 = r0.annotatedString
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            long r2 = r0.selection
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L12
            androidx.compose.ui.text.TextRange r4 = r0.composition
        L12:
            androidx.compose.ui.text.input.TextFieldValue r0 = r0.m6028copy3r_uNRQ(r1, r2, r4)
            return r0
    }

    /* renamed from: copy-3r_uNRQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.input.TextFieldValue m6027copy3r_uNRQ$default(androidx.compose.ui.text.input.TextFieldValue r0, java.lang.String r1, long r2, androidx.compose.ui.text.TextRange r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L6
            long r2 = r0.selection
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lc
            androidx.compose.ui.text.TextRange r4 = r0.composition
        Lc:
            androidx.compose.ui.text.input.TextFieldValue r0 = r0.m6029copy3r_uNRQ(r1, r2, r4)
            return r0
    }

    /* renamed from: copy-3r_uNRQ  reason: not valid java name */
    public final androidx.compose.ui.text.input.TextFieldValue m6028copy3r_uNRQ(androidx.compose.ui.text.AnnotatedString r8, long r9, androidx.compose.ui.text.TextRange r11) {
            r7 = this;
            androidx.compose.ui.text.input.TextFieldValue r6 = new androidx.compose.ui.text.input.TextFieldValue
            r5 = 0
            r0 = r6
            r1 = r8
            r2 = r9
            r4 = r11
            r0.<init>(r1, r2, r4, r5)
            return r6
    }

    /* renamed from: copy-3r_uNRQ  reason: not valid java name */
    public final androidx.compose.ui.text.input.TextFieldValue m6029copy3r_uNRQ(java.lang.String r9, long r10, androidx.compose.ui.text.TextRange r12) {
            r8 = this;
            androidx.compose.ui.text.input.TextFieldValue r6 = new androidx.compose.ui.text.input.TextFieldValue
            androidx.compose.ui.text.AnnotatedString r7 = new androidx.compose.ui.text.AnnotatedString
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r7
            r1 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = r6
            r1 = r7
            r2 = r10
            r4 = r12
            r0.<init>(r1, r2, r4, r5)
            return r6
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.text.input.TextFieldValue
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.selection
            androidx.compose.ui.text.input.TextFieldValue r8 = (androidx.compose.ui.text.input.TextFieldValue) r8
            long r5 = r8.selection
            boolean r1 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r3, r5)
            if (r1 == 0) goto L2b
            androidx.compose.ui.text.TextRange r1 = r7.composition
            androidx.compose.ui.text.TextRange r3 = r8.composition
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L2b
            androidx.compose.ui.text.AnnotatedString r1 = r7.annotatedString
            androidx.compose.ui.text.AnnotatedString r8 = r8.annotatedString
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 == 0) goto L2b
            goto L2c
        L2b:
            r0 = r2
        L2c:
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getAnnotatedString() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.annotatedString
            return r0
    }

    /* renamed from: getComposition-MzsxiRA  reason: not valid java name */
    public final androidx.compose.ui.text.TextRange m6030getCompositionMzsxiRA() {
            r1 = this;
            androidx.compose.ui.text.TextRange r0 = r1.composition
            return r0
    }

    /* renamed from: getSelection-d9O1mEE  reason: not valid java name */
    public final long m6031getSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.selection
            return r0
    }

    public final java.lang.String getText() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.annotatedString
            java.lang.String r0 = r0.getText()
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r3.annotatedString
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.selection
            int r1 = androidx.compose.ui.text.TextRange.m5785hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextRange r1 = r3.composition
            if (r1 == 0) goto L1e
            long r1 = r1.m5788unboximpl()
            int r1 = androidx.compose.ui.text.TextRange.m5785hashCodeimpl(r1)
            goto L1f
        L1e:
            r1 = 0
        L1f:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextFieldValue(text='"
            r0.<init>(r1)
            androidx.compose.ui.text.AnnotatedString r1 = r3.annotatedString
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "', selection="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.selection
            java.lang.String r1 = androidx.compose.ui.text.TextRange.m5787toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", composition="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.TextRange r1 = r3.composition
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
