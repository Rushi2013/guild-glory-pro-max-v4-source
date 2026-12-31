package androidx.compose.ui.text.font;
/* compiled from: FontLoadingStrategy.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/font/FontLoadingStrategy;", "", "value", "", "constructor-impl", "(I)I", "getValue", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontLoadingStrategy {
    private static final int Async = 0;
    private static final int Blocking = 0;
    public static final androidx.compose.ui.text.font.FontLoadingStrategy.Companion Companion = null;
    private static final int OptionalLocal = 0;
    private final int value;

    /* compiled from: FontLoadingStrategy.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/font/FontLoadingStrategy$Companion;", "", "()V", "Async", "Landroidx/compose/ui/text/font/FontLoadingStrategy;", "getAsync-PKNRLFQ", "()I", "I", "Blocking", "getBlocking-PKNRLFQ", "OptionalLocal", "getOptionalLocal-PKNRLFQ", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getAsync-PKNRLFQ  reason: not valid java name */
        public final int m5885getAsyncPKNRLFQ() {
                r1 = this;
                int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.access$getAsync$cp()
                return r0
        }

        /* renamed from: getBlocking-PKNRLFQ  reason: not valid java name */
        public final int m5886getBlockingPKNRLFQ() {
                r1 = this;
                int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.access$getBlocking$cp()
                return r0
        }

        /* renamed from: getOptionalLocal-PKNRLFQ  reason: not valid java name */
        public final int m5887getOptionalLocalPKNRLFQ() {
                r1 = this;
                int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.access$getOptionalLocal$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.font.FontLoadingStrategy$Companion r0 = new androidx.compose.ui.text.font.FontLoadingStrategy$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.font.FontLoadingStrategy.Companion = r0
            r0 = 0
            int r0 = m5879constructorimpl(r0)
            androidx.compose.ui.text.font.FontLoadingStrategy.Blocking = r0
            r0 = 1
            int r0 = m5879constructorimpl(r0)
            androidx.compose.ui.text.font.FontLoadingStrategy.OptionalLocal = r0
            r0 = 2
            int r0 = m5879constructorimpl(r0)
            androidx.compose.ui.text.font.FontLoadingStrategy.Async = r0
            return
    }

    private /* synthetic */ FontLoadingStrategy(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getAsync$cp() {
            int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.Async
            return r0
    }

    public static final /* synthetic */ int access$getBlocking$cp() {
            int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.Blocking
            return r0
    }

    public static final /* synthetic */ int access$getOptionalLocal$cp() {
            int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.OptionalLocal
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.font.FontLoadingStrategy m5878boximpl(int r1) {
            androidx.compose.ui.text.font.FontLoadingStrategy r0 = new androidx.compose.ui.text.font.FontLoadingStrategy
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m5879constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5880equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.font.FontLoadingStrategy
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.font.FontLoadingStrategy r3 = (androidx.compose.ui.text.font.FontLoadingStrategy) r3
            int r3 = r3.m5884unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5881equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5882hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5883toStringimpl(int r2) {
            int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.Blocking
            boolean r0 = m5881equalsimpl0(r2, r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = "Blocking"
            goto L36
        Lb:
            int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.OptionalLocal
            boolean r0 = m5881equalsimpl0(r2, r0)
            if (r0 == 0) goto L16
            java.lang.String r2 = "Optional"
            goto L36
        L16:
            int r0 = androidx.compose.ui.text.font.FontLoadingStrategy.Async
            boolean r0 = m5881equalsimpl0(r2, r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "Async"
            goto L36
        L21:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid(value="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
        L36:
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m5880equalsimpl(r0, r2)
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
            int r0 = m5882hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m5883toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m5884unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
