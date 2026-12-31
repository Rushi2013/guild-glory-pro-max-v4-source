package androidx.compose.ui.text.style;
/* compiled from: LineHeightStyle.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0003\u0014\u0015\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle;", "", "alignment", "Landroidx/compose/ui/text/style/LineHeightStyle$Alignment;", "trim", "Landroidx/compose/ui/text/style/LineHeightStyle$Trim;", "(FILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAlignment-PIaL0Z0", "()F", "F", "getTrim-EVpEnUU", "()I", "I", "equals", "", "other", "hashCode", "", "toString", "", "Alignment", "Companion", "Trim", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LineHeightStyle {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.style.LineHeightStyle.Companion Companion = null;
    private static final androidx.compose.ui.text.style.LineHeightStyle Default = null;
    private final float alignment;
    private final int trim;

    /* compiled from: LineHeightStyle.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Alignment;", "", "topRatio", "", "constructor-impl", "(F)F", "equals", "", "other", "equals-impl", "(FLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(F)I", "toString", "", "toString-impl", "(F)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Alignment {
        private static final float Bottom = 0.0f;
        private static final float Center = 0.0f;
        public static final androidx.compose.ui.text.style.LineHeightStyle.Alignment.Companion Companion = null;
        private static final float Proportional = 0.0f;
        private static final float Top = 0.0f;
        private final float topRatio;

        /* compiled from: LineHeightStyle.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Alignment$Companion;", "", "()V", "Bottom", "Landroidx/compose/ui/text/style/LineHeightStyle$Alignment;", "getBottom-PIaL0Z0", "()F", "F", "Center", "getCenter-PIaL0Z0", "Proportional", "getProportional-PIaL0Z0", "Top", "getTop-PIaL0Z0", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getBottom-PIaL0Z0  reason: not valid java name */
            public final float m6164getBottomPIaL0Z0() {
                    r1 = this;
                    float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.access$getBottom$cp()
                    return r0
            }

            /* renamed from: getCenter-PIaL0Z0  reason: not valid java name */
            public final float m6165getCenterPIaL0Z0() {
                    r1 = this;
                    float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.access$getCenter$cp()
                    return r0
            }

            /* renamed from: getProportional-PIaL0Z0  reason: not valid java name */
            public final float m6166getProportionalPIaL0Z0() {
                    r1 = this;
                    float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.access$getProportional$cp()
                    return r0
            }

            /* renamed from: getTop-PIaL0Z0  reason: not valid java name */
            public final float m6167getTopPIaL0Z0() {
                    r1 = this;
                    float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.access$getTop$cp()
                    return r0
            }
        }

        static {
                androidx.compose.ui.text.style.LineHeightStyle$Alignment$Companion r0 = new androidx.compose.ui.text.style.LineHeightStyle$Alignment$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.text.style.LineHeightStyle.Alignment.Companion = r0
                r0 = 0
                float r0 = m6158constructorimpl(r0)
                androidx.compose.ui.text.style.LineHeightStyle.Alignment.Top = r0
                r0 = 1056964608(0x3f000000, float:0.5)
                float r0 = m6158constructorimpl(r0)
                androidx.compose.ui.text.style.LineHeightStyle.Alignment.Center = r0
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                float r0 = m6158constructorimpl(r0)
                androidx.compose.ui.text.style.LineHeightStyle.Alignment.Proportional = r0
                r0 = 1065353216(0x3f800000, float:1.0)
                float r0 = m6158constructorimpl(r0)
                androidx.compose.ui.text.style.LineHeightStyle.Alignment.Bottom = r0
                return
        }

        private /* synthetic */ Alignment(float r1) {
                r0 = this;
                r0.<init>()
                r0.topRatio = r1
                return
        }

        public static final /* synthetic */ float access$getBottom$cp() {
                float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Bottom
                return r0
        }

        public static final /* synthetic */ float access$getCenter$cp() {
                float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Center
                return r0
        }

        public static final /* synthetic */ float access$getProportional$cp() {
                float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Proportional
                return r0
        }

        public static final /* synthetic */ float access$getTop$cp() {
                float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Top
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.text.style.LineHeightStyle.Alignment m6157boximpl(float r1) {
                androidx.compose.ui.text.style.LineHeightStyle$Alignment r0 = new androidx.compose.ui.text.style.LineHeightStyle$Alignment
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static float m6158constructorimpl(float r1) {
                r0 = 0
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 > 0) goto Lc
                r0 = 1065353216(0x3f800000, float:1.0)
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 > 0) goto Lc
                goto L12
            Lc:
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 != 0) goto L13
            L12:
                return r1
            L13:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "topRatio should be in [0..1] range or -1"
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m6159equalsimpl(float r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.ui.text.style.LineHeightStyle.Alignment
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.ui.text.style.LineHeightStyle$Alignment r3 = (androidx.compose.ui.text.style.LineHeightStyle.Alignment) r3
                float r3 = r3.m6163unboximpl()
                int r2 = java.lang.Float.compare(r2, r3)
                if (r2 == 0) goto L13
                return r1
            L13:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m6160equalsimpl0(float r0, float r1) {
                int r0 = java.lang.Float.compare(r0, r1)
                if (r0 != 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m6161hashCodeimpl(float r0) {
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m6162toStringimpl(float r2) {
                float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Top
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L9
                java.lang.String r2 = "LineHeightStyle.Alignment.Top"
                goto L39
            L9:
                float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Center
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L12
                java.lang.String r2 = "LineHeightStyle.Alignment.Center"
                goto L39
            L12:
                float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Proportional
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L1b
                java.lang.String r2 = "LineHeightStyle.Alignment.Proportional"
                goto L39
            L1b:
                float r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Bottom
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 != 0) goto L24
                java.lang.String r2 = "LineHeightStyle.Alignment.Bottom"
                goto L39
            L24:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LineHeightStyle.Alignment(topPercentage = "
                r0.<init>(r1)
                java.lang.StringBuilder r2 = r0.append(r2)
                r0 = 41
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r2 = r2.toString()
            L39:
                return r2
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                float r0 = r1.topRatio
                boolean r2 = m6159equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.topRatio
                int r0 = m6161hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                float r0 = r1.topRatio
                java.lang.String r0 = m6162toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ float m6163unboximpl() {
                r1 = this;
                float r0 = r1.topRatio
                return r0
        }
    }

    /* compiled from: LineHeightStyle.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Companion;", "", "()V", "Default", "Landroidx/compose/ui/text/style/LineHeightStyle;", "getDefault", "()Landroidx/compose/ui/text/style/LineHeightStyle;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.text.style.LineHeightStyle getDefault() {
                r1 = this;
                androidx.compose.ui.text.style.LineHeightStyle r0 = androidx.compose.ui.text.style.LineHeightStyle.access$getDefault$cp()
                return r0
        }
    }

    /* compiled from: LineHeightStyle.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Trim;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "isTrimFirstLineTop", "isTrimFirstLineTop-impl$ui_text_release", "(I)Z", "isTrimLastLineBottom", "isTrimLastLineBottom-impl$ui_text_release", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Trim {
        private static final int Both = 0;
        public static final androidx.compose.ui.text.style.LineHeightStyle.Trim.Companion Companion = null;
        private static final int FirstLineTop = 0;
        private static final int FlagTrimBottom = 16;
        private static final int FlagTrimTop = 1;
        private static final int LastLineBottom = 0;
        private static final int None = 0;
        private final int value;

        /* compiled from: LineHeightStyle.kt */
        @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000e\u0010\u0006R\u0019\u0010\u000f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0010\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle$Trim$Companion;", "", "()V", "Both", "Landroidx/compose/ui/text/style/LineHeightStyle$Trim;", "getBoth-EVpEnUU", "()I", "I", "FirstLineTop", "getFirstLineTop-EVpEnUU", "FlagTrimBottom", "", "FlagTrimTop", "LastLineBottom", "getLastLineBottom-EVpEnUU", "None", "getNone-EVpEnUU", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getBoth-EVpEnUU  reason: not valid java name */
            public final int m6177getBothEVpEnUU() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.access$getBoth$cp()
                    return r0
            }

            /* renamed from: getFirstLineTop-EVpEnUU  reason: not valid java name */
            public final int m6178getFirstLineTopEVpEnUU() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.access$getFirstLineTop$cp()
                    return r0
            }

            /* renamed from: getLastLineBottom-EVpEnUU  reason: not valid java name */
            public final int m6179getLastLineBottomEVpEnUU() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.access$getLastLineBottom$cp()
                    return r0
            }

            /* renamed from: getNone-EVpEnUU  reason: not valid java name */
            public final int m6180getNoneEVpEnUU() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.access$getNone$cp()
                    return r0
            }
        }

        static {
                androidx.compose.ui.text.style.LineHeightStyle$Trim$Companion r0 = new androidx.compose.ui.text.style.LineHeightStyle$Trim$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.text.style.LineHeightStyle.Trim.Companion = r0
                r0 = 1
                int r0 = m6169constructorimpl(r0)
                androidx.compose.ui.text.style.LineHeightStyle.Trim.FirstLineTop = r0
                r0 = 16
                int r0 = m6169constructorimpl(r0)
                androidx.compose.ui.text.style.LineHeightStyle.Trim.LastLineBottom = r0
                r0 = 17
                int r0 = m6169constructorimpl(r0)
                androidx.compose.ui.text.style.LineHeightStyle.Trim.Both = r0
                r0 = 0
                int r0 = m6169constructorimpl(r0)
                androidx.compose.ui.text.style.LineHeightStyle.Trim.None = r0
                return
        }

        private /* synthetic */ Trim(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ int access$getBoth$cp() {
                int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.Both
                return r0
        }

        public static final /* synthetic */ int access$getFirstLineTop$cp() {
                int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.FirstLineTop
                return r0
        }

        public static final /* synthetic */ int access$getLastLineBottom$cp() {
                int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.LastLineBottom
                return r0
        }

        public static final /* synthetic */ int access$getNone$cp() {
                int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.None
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.text.style.LineHeightStyle.Trim m6168boximpl(int r1) {
                androidx.compose.ui.text.style.LineHeightStyle$Trim r0 = new androidx.compose.ui.text.style.LineHeightStyle$Trim
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        private static int m6169constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m6170equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.ui.text.style.LineHeightStyle.Trim
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.ui.text.style.LineHeightStyle$Trim r3 = (androidx.compose.ui.text.style.LineHeightStyle.Trim) r3
                int r3 = r3.m6176unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m6171equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m6172hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: isTrimFirstLineTop-impl$ui_text_release  reason: not valid java name */
        public static final boolean m6173isTrimFirstLineTopimpl$ui_text_release(int r1) {
                r0 = 1
                r1 = r1 & r0
                if (r1 <= 0) goto L5
                goto L6
            L5:
                r0 = 0
            L6:
                return r0
        }

        /* renamed from: isTrimLastLineBottom-impl$ui_text_release  reason: not valid java name */
        public static final boolean m6174isTrimLastLineBottomimpl$ui_text_release(int r0) {
                r0 = r0 & 16
                if (r0 <= 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m6175toStringimpl(int r1) {
                int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.FirstLineTop
                if (r1 != r0) goto L7
                java.lang.String r1 = "LineHeightStyle.Trim.FirstLineTop"
                goto L1e
            L7:
                int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.LastLineBottom
                if (r1 != r0) goto Le
                java.lang.String r1 = "LineHeightStyle.Trim.LastLineBottom"
                goto L1e
            Le:
                int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.Both
                if (r1 != r0) goto L15
                java.lang.String r1 = "LineHeightStyle.Trim.Both"
                goto L1e
            L15:
                int r0 = androidx.compose.ui.text.style.LineHeightStyle.Trim.None
                if (r1 != r0) goto L1c
                java.lang.String r1 = "LineHeightStyle.Trim.None"
                goto L1e
            L1c:
                java.lang.String r1 = "Invalid"
            L1e:
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.value
                boolean r2 = m6170equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.value
                int r0 = m6172hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.value
                java.lang.String r0 = m6175toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m6176unboximpl() {
                r1 = this;
                int r0 = r1.value
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.LineHeightStyle$Companion r0 = new androidx.compose.ui.text.style.LineHeightStyle$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.LineHeightStyle.Companion = r0
            androidx.compose.ui.text.style.LineHeightStyle r0 = new androidx.compose.ui.text.style.LineHeightStyle
            androidx.compose.ui.text.style.LineHeightStyle$Alignment$Companion r2 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.Companion
            float r2 = r2.m6166getProportionalPIaL0Z0()
            androidx.compose.ui.text.style.LineHeightStyle$Trim$Companion r3 = androidx.compose.ui.text.style.LineHeightStyle.Trim.Companion
            int r3 = r3.m6177getBothEVpEnUU()
            r0.<init>(r2, r3, r1)
            androidx.compose.ui.text.style.LineHeightStyle.Default = r0
            return
    }

    private LineHeightStyle(float r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.alignment = r1
            r0.trim = r2
            return
    }

    public /* synthetic */ LineHeightStyle(float r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.LineHeightStyle access$getDefault$cp() {
            androidx.compose.ui.text.style.LineHeightStyle r0 = androidx.compose.ui.text.style.LineHeightStyle.Default
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.style.LineHeightStyle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.alignment
            androidx.compose.ui.text.style.LineHeightStyle r5 = (androidx.compose.ui.text.style.LineHeightStyle) r5
            float r3 = r5.alignment
            boolean r1 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.m6160equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.trim
            int r5 = r5.trim
            boolean r5 = androidx.compose.ui.text.style.LineHeightStyle.Trim.m6171equalsimpl0(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    /* renamed from: getAlignment-PIaL0Z0  reason: not valid java name */
    public final float m6155getAlignmentPIaL0Z0() {
            r1 = this;
            float r0 = r1.alignment
            return r0
    }

    /* renamed from: getTrim-EVpEnUU  reason: not valid java name */
    public final int m6156getTrimEVpEnUU() {
            r1 = this;
            int r0 = r1.trim
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.alignment
            int r0 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.m6161hashCodeimpl(r0)
            int r0 = r0 * 31
            int r1 = r2.trim
            int r1 = androidx.compose.ui.text.style.LineHeightStyle.Trim.m6172hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LineHeightStyle(alignment="
            r0.<init>(r1)
            float r1 = r2.alignment
            java.lang.String r1 = androidx.compose.ui.text.style.LineHeightStyle.Alignment.m6162toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", trim="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.trim
            java.lang.String r1 = androidx.compose.ui.text.style.LineHeightStyle.Trim.m6175toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
