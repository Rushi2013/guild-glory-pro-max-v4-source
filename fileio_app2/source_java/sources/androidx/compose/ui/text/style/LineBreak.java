package androidx.compose.ui.text.style;
/* compiled from: LineBreak.android.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u001e2\u00020\u0001:\u0004\u001e\u001f !B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0002\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u000e\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0002\u001a\u00020\u00038Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00058Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00078Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f\u0088\u0001\n\u0092\u0001\u00020\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Landroidx/compose/ui/text/style/LineBreak;", "", "strategy", "Landroidx/compose/ui/text/style/LineBreak$Strategy;", "strictness", "Landroidx/compose/ui/text/style/LineBreak$Strictness;", "wordBreak", "Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "constructor-impl", "(III)I", "mask", "", "(I)I", "getStrategy-fcGXIks", "getStrictness-usljTpc", "getWordBreak-jp8hJ3c", "copy", "copy-gijOMQM", "(IIII)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "Strategy", "Strictness", "WordBreak", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LineBreak {
    public static final androidx.compose.ui.text.style.LineBreak.Companion Companion = null;
    private static final int Heading = 0;
    private static final int Paragraph = 0;
    private static final int Simple = 0;
    private static final int Unspecified = 0;
    private final int mask;

    /* compiled from: LineBreak.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007R$\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0007R$\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Companion;", "", "()V", "Heading", "Landroidx/compose/ui/text/style/LineBreak;", "getHeading-rAG3T2k$annotations", "getHeading-rAG3T2k", "()I", "I", "Paragraph", "getParagraph-rAG3T2k$annotations", "getParagraph-rAG3T2k", "Simple", "getSimple-rAG3T2k$annotations", "getSimple-rAG3T2k", "Unspecified", "getUnspecified-rAG3T2k$annotations", "getUnspecified-rAG3T2k", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getHeading-rAG3T2k$annotations  reason: not valid java name */
        public static /* synthetic */ void m6114getHeadingrAG3T2k$annotations() {
                return
        }

        /* renamed from: getParagraph-rAG3T2k$annotations  reason: not valid java name */
        public static /* synthetic */ void m6115getParagraphrAG3T2k$annotations() {
                return
        }

        /* renamed from: getSimple-rAG3T2k$annotations  reason: not valid java name */
        public static /* synthetic */ void m6116getSimplerAG3T2k$annotations() {
                return
        }

        /* renamed from: getUnspecified-rAG3T2k$annotations  reason: not valid java name */
        public static /* synthetic */ void m6117getUnspecifiedrAG3T2k$annotations() {
                return
        }

        /* renamed from: getHeading-rAG3T2k  reason: not valid java name */
        public final int m6118getHeadingrAG3T2k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.LineBreak.access$getHeading$cp()
                return r0
        }

        /* renamed from: getParagraph-rAG3T2k  reason: not valid java name */
        public final int m6119getParagraphrAG3T2k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.LineBreak.access$getParagraph$cp()
                return r0
        }

        /* renamed from: getSimple-rAG3T2k  reason: not valid java name */
        public final int m6120getSimplerAG3T2k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.LineBreak.access$getSimple$cp()
                return r0
        }

        /* renamed from: getUnspecified-rAG3T2k  reason: not valid java name */
        public final int m6121getUnspecifiedrAG3T2k() {
                r1 = this;
                int r0 = androidx.compose.ui.text.style.LineBreak.access$getUnspecified$cp()
                return r0
        }
    }

    /* compiled from: LineBreak.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strategy;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Strategy {
        private static final int Balanced = 0;
        public static final androidx.compose.ui.text.style.LineBreak.Strategy.Companion Companion = null;
        private static final int HighQuality = 0;
        private static final int Simple = 0;
        private static final int Unspecified = 0;
        private final int value;

        /* compiled from: LineBreak.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strategy$Companion;", "", "()V", "Balanced", "Landroidx/compose/ui/text/style/LineBreak$Strategy;", "getBalanced-fcGXIks", "()I", "I", "HighQuality", "getHighQuality-fcGXIks", "Simple", "getSimple-fcGXIks", "Unspecified", "getUnspecified-fcGXIks", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getBalanced-fcGXIks  reason: not valid java name */
            public final int m6129getBalancedfcGXIks() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.access$getBalanced$cp()
                    return r0
            }

            /* renamed from: getHighQuality-fcGXIks  reason: not valid java name */
            public final int m6130getHighQualityfcGXIks() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.access$getHighQuality$cp()
                    return r0
            }

            /* renamed from: getSimple-fcGXIks  reason: not valid java name */
            public final int m6131getSimplefcGXIks() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.access$getSimple$cp()
                    return r0
            }

            /* renamed from: getUnspecified-fcGXIks  reason: not valid java name */
            public final int m6132getUnspecifiedfcGXIks() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.access$getUnspecified$cp()
                    return r0
            }
        }

        static {
                androidx.compose.ui.text.style.LineBreak$Strategy$Companion r0 = new androidx.compose.ui.text.style.LineBreak$Strategy$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.text.style.LineBreak.Strategy.Companion = r0
                r0 = 1
                int r0 = m6123constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strategy.Simple = r0
                r0 = 2
                int r0 = m6123constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strategy.HighQuality = r0
                r0 = 3
                int r0 = m6123constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strategy.Balanced = r0
                r0 = 0
                int r0 = m6123constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strategy.Unspecified = r0
                return
        }

        private /* synthetic */ Strategy(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ int access$getBalanced$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Balanced
                return r0
        }

        public static final /* synthetic */ int access$getHighQuality$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.HighQuality
                return r0
        }

        public static final /* synthetic */ int access$getSimple$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Simple
                return r0
        }

        public static final /* synthetic */ int access$getUnspecified$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Unspecified
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.text.style.LineBreak.Strategy m6122boximpl(int r1) {
                androidx.compose.ui.text.style.LineBreak$Strategy r0 = new androidx.compose.ui.text.style.LineBreak$Strategy
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static int m6123constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m6124equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.ui.text.style.LineBreak.Strategy
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.ui.text.style.LineBreak$Strategy r3 = (androidx.compose.ui.text.style.LineBreak.Strategy) r3
                int r3 = r3.m6128unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m6125equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m6126hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m6127toStringimpl(int r1) {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Simple
                boolean r0 = m6125equalsimpl0(r1, r0)
                if (r0 == 0) goto Lb
                java.lang.String r1 = "Strategy.Simple"
                goto L2e
            Lb:
                int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.HighQuality
                boolean r0 = m6125equalsimpl0(r1, r0)
                if (r0 == 0) goto L16
                java.lang.String r1 = "Strategy.HighQuality"
                goto L2e
            L16:
                int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Balanced
                boolean r0 = m6125equalsimpl0(r1, r0)
                if (r0 == 0) goto L21
                java.lang.String r1 = "Strategy.Balanced"
                goto L2e
            L21:
                int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Unspecified
                boolean r1 = m6125equalsimpl0(r1, r0)
                if (r1 == 0) goto L2c
                java.lang.String r1 = "Strategy.Unspecified"
                goto L2e
            L2c:
                java.lang.String r1 = "Invalid"
            L2e:
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.value
                boolean r2 = m6124equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.value
                int r0 = m6126hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.value
                java.lang.String r0 = m6127toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m6128unboximpl() {
                r1 = this;
                int r0 = r1.value
                return r0
        }
    }

    /* compiled from: LineBreak.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strictness;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Strictness {
        public static final androidx.compose.ui.text.style.LineBreak.Strictness.Companion Companion = null;
        private static final int Default = 0;
        private static final int Loose = 0;
        private static final int Normal = 0;
        private static final int Strict = 0;
        private static final int Unspecified = 0;
        private final int value;

        /* compiled from: LineBreak.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$Strictness$Companion;", "", "()V", "Default", "Landroidx/compose/ui/text/style/LineBreak$Strictness;", "getDefault-usljTpc", "()I", "I", "Loose", "getLoose-usljTpc", "Normal", "getNormal-usljTpc", "Strict", "getStrict-usljTpc", "Unspecified", "getUnspecified-usljTpc", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getDefault-usljTpc  reason: not valid java name */
            public final int m6140getDefaultusljTpc() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.access$getDefault$cp()
                    return r0
            }

            /* renamed from: getLoose-usljTpc  reason: not valid java name */
            public final int m6141getLooseusljTpc() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.access$getLoose$cp()
                    return r0
            }

            /* renamed from: getNormal-usljTpc  reason: not valid java name */
            public final int m6142getNormalusljTpc() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.access$getNormal$cp()
                    return r0
            }

            /* renamed from: getStrict-usljTpc  reason: not valid java name */
            public final int m6143getStrictusljTpc() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.access$getStrict$cp()
                    return r0
            }

            /* renamed from: getUnspecified-usljTpc  reason: not valid java name */
            public final int m6144getUnspecifiedusljTpc() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.access$getUnspecified$cp()
                    return r0
            }
        }

        static {
                androidx.compose.ui.text.style.LineBreak$Strictness$Companion r0 = new androidx.compose.ui.text.style.LineBreak$Strictness$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.text.style.LineBreak.Strictness.Companion = r0
                r0 = 1
                int r0 = m6134constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strictness.Default = r0
                r0 = 2
                int r0 = m6134constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strictness.Loose = r0
                r0 = 3
                int r0 = m6134constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strictness.Normal = r0
                r0 = 4
                int r0 = m6134constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strictness.Strict = r0
                r0 = 0
                int r0 = m6134constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.Strictness.Unspecified = r0
                return
        }

        private /* synthetic */ Strictness(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ int access$getDefault$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Default
                return r0
        }

        public static final /* synthetic */ int access$getLoose$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Loose
                return r0
        }

        public static final /* synthetic */ int access$getNormal$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Normal
                return r0
        }

        public static final /* synthetic */ int access$getStrict$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Strict
                return r0
        }

        public static final /* synthetic */ int access$getUnspecified$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Unspecified
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.text.style.LineBreak.Strictness m6133boximpl(int r1) {
                androidx.compose.ui.text.style.LineBreak$Strictness r0 = new androidx.compose.ui.text.style.LineBreak$Strictness
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static int m6134constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m6135equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.ui.text.style.LineBreak.Strictness
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.ui.text.style.LineBreak$Strictness r3 = (androidx.compose.ui.text.style.LineBreak.Strictness) r3
                int r3 = r3.m6139unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m6136equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m6137hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m6138toStringimpl(int r1) {
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Default
                boolean r0 = m6136equalsimpl0(r1, r0)
                if (r0 == 0) goto Lb
                java.lang.String r1 = "Strictness.None"
                goto L39
            Lb:
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Loose
                boolean r0 = m6136equalsimpl0(r1, r0)
                if (r0 == 0) goto L16
                java.lang.String r1 = "Strictness.Loose"
                goto L39
            L16:
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Normal
                boolean r0 = m6136equalsimpl0(r1, r0)
                if (r0 == 0) goto L21
                java.lang.String r1 = "Strictness.Normal"
                goto L39
            L21:
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Strict
                boolean r0 = m6136equalsimpl0(r1, r0)
                if (r0 == 0) goto L2c
                java.lang.String r1 = "Strictness.Strict"
                goto L39
            L2c:
                int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.Unspecified
                boolean r1 = m6136equalsimpl0(r1, r0)
                if (r1 == 0) goto L37
                java.lang.String r1 = "Strictness.Unspecified"
                goto L39
            L37:
                java.lang.String r1 = "Invalid"
            L39:
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.value
                boolean r2 = m6135equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.value
                int r0 = m6137hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.value
                java.lang.String r0 = m6138toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m6139unboximpl() {
                r1 = this;
                int r0 = r1.value
                return r0
        }
    }

    /* compiled from: LineBreak.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class WordBreak {
        public static final androidx.compose.ui.text.style.LineBreak.WordBreak.Companion Companion = null;
        private static final int Default = 0;
        private static final int Phrase = 0;
        private static final int Unspecified = 0;
        private final int value;

        /* compiled from: LineBreak.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/style/LineBreak$WordBreak$Companion;", "", "()V", "Default", "Landroidx/compose/ui/text/style/LineBreak$WordBreak;", "getDefault-jp8hJ3c", "()I", "I", "Phrase", "getPhrase-jp8hJ3c", "Unspecified", "getUnspecified-jp8hJ3c", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getDefault-jp8hJ3c  reason: not valid java name */
            public final int m6152getDefaultjp8hJ3c() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.access$getDefault$cp()
                    return r0
            }

            /* renamed from: getPhrase-jp8hJ3c  reason: not valid java name */
            public final int m6153getPhrasejp8hJ3c() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.access$getPhrase$cp()
                    return r0
            }

            /* renamed from: getUnspecified-jp8hJ3c  reason: not valid java name */
            public final int m6154getUnspecifiedjp8hJ3c() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.access$getUnspecified$cp()
                    return r0
            }
        }

        static {
                androidx.compose.ui.text.style.LineBreak$WordBreak$Companion r0 = new androidx.compose.ui.text.style.LineBreak$WordBreak$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.text.style.LineBreak.WordBreak.Companion = r0
                r0 = 1
                int r0 = m6146constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.WordBreak.Default = r0
                r0 = 2
                int r0 = m6146constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.WordBreak.Phrase = r0
                r0 = 0
                int r0 = m6146constructorimpl(r0)
                androidx.compose.ui.text.style.LineBreak.WordBreak.Unspecified = r0
                return
        }

        private /* synthetic */ WordBreak(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ int access$getDefault$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.Default
                return r0
        }

        public static final /* synthetic */ int access$getPhrase$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.Phrase
                return r0
        }

        public static final /* synthetic */ int access$getUnspecified$cp() {
                int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.Unspecified
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.text.style.LineBreak.WordBreak m6145boximpl(int r1) {
                androidx.compose.ui.text.style.LineBreak$WordBreak r0 = new androidx.compose.ui.text.style.LineBreak$WordBreak
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static int m6146constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m6147equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.ui.text.style.LineBreak.WordBreak
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.ui.text.style.LineBreak$WordBreak r3 = (androidx.compose.ui.text.style.LineBreak.WordBreak) r3
                int r3 = r3.m6151unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m6148equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m6149hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m6150toStringimpl(int r1) {
                int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.Default
                boolean r0 = m6148equalsimpl0(r1, r0)
                if (r0 == 0) goto Lb
                java.lang.String r1 = "WordBreak.None"
                goto L23
            Lb:
                int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.Phrase
                boolean r0 = m6148equalsimpl0(r1, r0)
                if (r0 == 0) goto L16
                java.lang.String r1 = "WordBreak.Phrase"
                goto L23
            L16:
                int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.Unspecified
                boolean r1 = m6148equalsimpl0(r1, r0)
                if (r1 == 0) goto L21
                java.lang.String r1 = "WordBreak.Unspecified"
                goto L23
            L21:
                java.lang.String r1 = "Invalid"
            L23:
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.value
                boolean r2 = m6147equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.value
                int r0 = m6149hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.value
                java.lang.String r0 = m6150toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m6151unboximpl() {
                r1 = this;
                int r0 = r1.value
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.LineBreak$Companion r0 = new androidx.compose.ui.text.style.LineBreak$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.LineBreak.Companion = r0
            androidx.compose.ui.text.style.LineBreak$Strategy$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Companion
            int r0 = r0.m6131getSimplefcGXIks()
            androidx.compose.ui.text.style.LineBreak$Strictness$Companion r1 = androidx.compose.ui.text.style.LineBreak.Strictness.Companion
            int r1 = r1.m6142getNormalusljTpc()
            androidx.compose.ui.text.style.LineBreak$WordBreak$Companion r2 = androidx.compose.ui.text.style.LineBreak.WordBreak.Companion
            int r2 = r2.m6152getDefaultjp8hJ3c()
            int r0 = androidx.compose.ui.text.style.LineBreak_androidKt.access$packBytes(r0, r1, r2)
            int r0 = m6102constructorimpl(r0)
            androidx.compose.ui.text.style.LineBreak.Simple = r0
            androidx.compose.ui.text.style.LineBreak$Strategy$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Companion
            int r0 = r0.m6129getBalancedfcGXIks()
            androidx.compose.ui.text.style.LineBreak$Strictness$Companion r1 = androidx.compose.ui.text.style.LineBreak.Strictness.Companion
            int r1 = r1.m6141getLooseusljTpc()
            androidx.compose.ui.text.style.LineBreak$WordBreak$Companion r2 = androidx.compose.ui.text.style.LineBreak.WordBreak.Companion
            int r2 = r2.m6153getPhrasejp8hJ3c()
            int r0 = androidx.compose.ui.text.style.LineBreak_androidKt.access$packBytes(r0, r1, r2)
            int r0 = m6102constructorimpl(r0)
            androidx.compose.ui.text.style.LineBreak.Heading = r0
            androidx.compose.ui.text.style.LineBreak$Strategy$Companion r0 = androidx.compose.ui.text.style.LineBreak.Strategy.Companion
            int r0 = r0.m6130getHighQualityfcGXIks()
            androidx.compose.ui.text.style.LineBreak$Strictness$Companion r1 = androidx.compose.ui.text.style.LineBreak.Strictness.Companion
            int r1 = r1.m6143getStrictusljTpc()
            androidx.compose.ui.text.style.LineBreak$WordBreak$Companion r2 = androidx.compose.ui.text.style.LineBreak.WordBreak.Companion
            int r2 = r2.m6152getDefaultjp8hJ3c()
            int r0 = androidx.compose.ui.text.style.LineBreak_androidKt.access$packBytes(r0, r1, r2)
            int r0 = m6102constructorimpl(r0)
            androidx.compose.ui.text.style.LineBreak.Paragraph = r0
            r0 = 0
            int r0 = m6102constructorimpl(r0)
            androidx.compose.ui.text.style.LineBreak.Unspecified = r0
            return
    }

    private /* synthetic */ LineBreak(int r1) {
            r0 = this;
            r0.<init>()
            r0.mask = r1
            return
    }

    public static final /* synthetic */ int access$getHeading$cp() {
            int r0 = androidx.compose.ui.text.style.LineBreak.Heading
            return r0
    }

    public static final /* synthetic */ int access$getParagraph$cp() {
            int r0 = androidx.compose.ui.text.style.LineBreak.Paragraph
            return r0
    }

    public static final /* synthetic */ int access$getSimple$cp() {
            int r0 = androidx.compose.ui.text.style.LineBreak.Simple
            return r0
    }

    public static final /* synthetic */ int access$getUnspecified$cp() {
            int r0 = androidx.compose.ui.text.style.LineBreak.Unspecified
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.style.LineBreak m6101boximpl(int r1) {
            androidx.compose.ui.text.style.LineBreak r0 = new androidx.compose.ui.text.style.LineBreak
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static int m6102constructorimpl(int r0) {
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m6103constructorimpl(int r0, int r1, int r2) {
            int r0 = androidx.compose.ui.text.style.LineBreak_androidKt.access$packBytes(r0, r1, r2)
            int r0 = m6102constructorimpl(r0)
            return r0
    }

    /* renamed from: copy-gijOMQM  reason: not valid java name */
    public static final int m6104copygijOMQM(int r0, int r1, int r2, int r3) {
            int r0 = m6103constructorimpl(r1, r2, r3)
            return r0
    }

    /* renamed from: copy-gijOMQM$default  reason: not valid java name */
    public static /* synthetic */ int m6105copygijOMQM$default(int r0, int r1, int r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L8
            int r1 = m6108getStrategyfcGXIks(r0)
        L8:
            r5 = r4 & 2
            if (r5 == 0) goto L10
            int r2 = m6109getStrictnessusljTpc(r0)
        L10:
            r4 = r4 & 4
            if (r4 == 0) goto L18
            int r3 = m6110getWordBreakjp8hJ3c(r0)
        L18:
            int r0 = m6104copygijOMQM(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6106equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.style.LineBreak
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.style.LineBreak r3 = (androidx.compose.ui.text.style.LineBreak) r3
            int r3 = r3.m6113unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6107equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: getStrategy-fcGXIks  reason: not valid java name */
    public static final int m6108getStrategyfcGXIks(int r0) {
            int r0 = androidx.compose.ui.text.style.LineBreak_androidKt.access$unpackByte1(r0)
            int r0 = androidx.compose.ui.text.style.LineBreak.Strategy.m6123constructorimpl(r0)
            return r0
    }

    /* renamed from: getStrictness-usljTpc  reason: not valid java name */
    public static final int m6109getStrictnessusljTpc(int r0) {
            int r0 = androidx.compose.ui.text.style.LineBreak_androidKt.access$unpackByte2(r0)
            int r0 = androidx.compose.ui.text.style.LineBreak.Strictness.m6134constructorimpl(r0)
            return r0
    }

    /* renamed from: getWordBreak-jp8hJ3c  reason: not valid java name */
    public static final int m6110getWordBreakjp8hJ3c(int r0) {
            int r0 = androidx.compose.ui.text.style.LineBreak_androidKt.access$unpackByte3(r0)
            int r0 = androidx.compose.ui.text.style.LineBreak.WordBreak.m6146constructorimpl(r0)
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m6111hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6112toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LineBreak(strategy="
            r0.<init>(r1)
            int r1 = m6108getStrategyfcGXIks(r2)
            java.lang.String r1 = androidx.compose.ui.text.style.LineBreak.Strategy.m6127toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", strictness="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = m6109getStrictnessusljTpc(r2)
            java.lang.String r1 = androidx.compose.ui.text.style.LineBreak.Strictness.m6138toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", wordBreak="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = m6110getWordBreakjp8hJ3c(r2)
            java.lang.String r2 = androidx.compose.ui.text.style.LineBreak.WordBreak.m6150toStringimpl(r2)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.mask
            boolean r2 = m6106equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.mask
            int r0 = m6111hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.mask
            java.lang.String r0 = m6112toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m6113unboximpl() {
            r1 = this;
            int r0 = r1.mask
            return r0
    }
}
