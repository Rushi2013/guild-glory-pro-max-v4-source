package androidx.compose.ui.text.style;
/* compiled from: TextMotion.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001c\u0010\u0002\u001a\u00020\u0003X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/style/TextMotion;", "", "linearity", "Landroidx/compose/ui/text/style/TextMotion$Linearity;", "subpixelTextPositioning", "", "(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLinearity-4e0Vf04$ui_text_release", "()I", "I", "getSubpixelTextPositioning$ui_text_release", "()Z", "copy", "copy-JdDtMQo$ui_text_release", "(IZ)Landroidx/compose/ui/text/style/TextMotion;", "equals", "other", "hashCode", "", "toString", "", "Companion", "Linearity", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextMotion {
    public static final int $stable = 0;
    private static final androidx.compose.ui.text.style.TextMotion Animated = null;
    public static final androidx.compose.ui.text.style.TextMotion.Companion Companion = null;
    private static final androidx.compose.ui.text.style.TextMotion Static = null;
    private final int linearity;
    private final boolean subpixelTextPositioning;

    /* compiled from: TextMotion.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/style/TextMotion$Companion;", "", "()V", "Animated", "Landroidx/compose/ui/text/style/TextMotion;", "getAnimated", "()Landroidx/compose/ui/text/style/TextMotion;", "Static", "getStatic", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.text.style.TextMotion getAnimated() {
                r1 = this;
                androidx.compose.ui.text.style.TextMotion r0 = androidx.compose.ui.text.style.TextMotion.access$getAnimated$cp()
                return r0
        }

        public final androidx.compose.ui.text.style.TextMotion getStatic() {
                r1 = this;
                androidx.compose.ui.text.style.TextMotion r0 = androidx.compose.ui.text.style.TextMotion.access$getStatic$cp()
                return r0
        }
    }

    /* compiled from: TextMotion.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/TextMotion$Linearity;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Linearity {
        public static final androidx.compose.ui.text.style.TextMotion.Linearity.Companion Companion = null;
        private static final int FontHinting = 0;
        private static final int Linear = 0;
        private static final int None = 0;
        private final int value;

        /* compiled from: TextMotion.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/style/TextMotion$Linearity$Companion;", "", "()V", "FontHinting", "Landroidx/compose/ui/text/style/TextMotion$Linearity;", "getFontHinting-4e0Vf04", "()I", "I", "Linear", "getLinear-4e0Vf04", "None", "getNone-4e0Vf04", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getFontHinting-4e0Vf04  reason: not valid java name */
            public final int m6224getFontHinting4e0Vf04() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.access$getFontHinting$cp()
                    return r0
            }

            /* renamed from: getLinear-4e0Vf04  reason: not valid java name */
            public final int m6225getLinear4e0Vf04() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.access$getLinear$cp()
                    return r0
            }

            /* renamed from: getNone-4e0Vf04  reason: not valid java name */
            public final int m6226getNone4e0Vf04() {
                    r1 = this;
                    int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.access$getNone$cp()
                    return r0
            }
        }

        static {
                androidx.compose.ui.text.style.TextMotion$Linearity$Companion r0 = new androidx.compose.ui.text.style.TextMotion$Linearity$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.ui.text.style.TextMotion.Linearity.Companion = r0
                r0 = 1
                int r0 = m6218constructorimpl(r0)
                androidx.compose.ui.text.style.TextMotion.Linearity.Linear = r0
                r0 = 2
                int r0 = m6218constructorimpl(r0)
                androidx.compose.ui.text.style.TextMotion.Linearity.FontHinting = r0
                r0 = 3
                int r0 = m6218constructorimpl(r0)
                androidx.compose.ui.text.style.TextMotion.Linearity.None = r0
                return
        }

        private /* synthetic */ Linearity(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ int access$getFontHinting$cp() {
                int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.FontHinting
                return r0
        }

        public static final /* synthetic */ int access$getLinear$cp() {
                int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.Linear
                return r0
        }

        public static final /* synthetic */ int access$getNone$cp() {
                int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.None
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.text.style.TextMotion.Linearity m6217boximpl(int r1) {
                androidx.compose.ui.text.style.TextMotion$Linearity r0 = new androidx.compose.ui.text.style.TextMotion$Linearity
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        private static int m6218constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m6219equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.ui.text.style.TextMotion.Linearity
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.ui.text.style.TextMotion$Linearity r3 = (androidx.compose.ui.text.style.TextMotion.Linearity) r3
                int r3 = r3.m6223unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m6220equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m6221hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m6222toStringimpl(int r1) {
                int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.Linear
                boolean r0 = m6220equalsimpl0(r1, r0)
                if (r0 == 0) goto Lb
                java.lang.String r1 = "Linearity.Linear"
                goto L23
            Lb:
                int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.FontHinting
                boolean r0 = m6220equalsimpl0(r1, r0)
                if (r0 == 0) goto L16
                java.lang.String r1 = "Linearity.FontHinting"
                goto L23
            L16:
                int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.None
                boolean r1 = m6220equalsimpl0(r1, r0)
                if (r1 == 0) goto L21
                java.lang.String r1 = "Linearity.None"
                goto L23
            L21:
                java.lang.String r1 = "Invalid"
            L23:
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.value
                boolean r2 = m6219equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.value
                int r0 = m6221hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.value
                java.lang.String r0 = m6222toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m6223unboximpl() {
                r1 = this;
                int r0 = r1.value
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.TextMotion$Companion r0 = new androidx.compose.ui.text.style.TextMotion$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextMotion.Companion = r0
            androidx.compose.ui.text.style.TextMotion r0 = new androidx.compose.ui.text.style.TextMotion
            androidx.compose.ui.text.style.TextMotion$Linearity$Companion r2 = androidx.compose.ui.text.style.TextMotion.Linearity.Companion
            int r2 = r2.m6224getFontHinting4e0Vf04()
            r3 = 0
            r0.<init>(r2, r3, r1)
            androidx.compose.ui.text.style.TextMotion.Static = r0
            androidx.compose.ui.text.style.TextMotion r0 = new androidx.compose.ui.text.style.TextMotion
            androidx.compose.ui.text.style.TextMotion$Linearity$Companion r2 = androidx.compose.ui.text.style.TextMotion.Linearity.Companion
            int r2 = r2.m6225getLinear4e0Vf04()
            r3 = 1
            r0.<init>(r2, r3, r1)
            androidx.compose.ui.text.style.TextMotion.Animated = r0
            return
    }

    private TextMotion(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.linearity = r1
            r0.subpixelTextPositioning = r2
            return
    }

    public /* synthetic */ TextMotion(int r1, boolean r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.TextMotion access$getAnimated$cp() {
            androidx.compose.ui.text.style.TextMotion r0 = androidx.compose.ui.text.style.TextMotion.Animated
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.TextMotion access$getStatic$cp() {
            androidx.compose.ui.text.style.TextMotion r0 = androidx.compose.ui.text.style.TextMotion.Static
            return r0
    }

    /* renamed from: copy-JdDtMQo$ui_text_release$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.style.TextMotion m6214copyJdDtMQo$ui_text_release$default(androidx.compose.ui.text.style.TextMotion r0, int r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            int r1 = r0.linearity
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            boolean r2 = r0.subpixelTextPositioning
        Lc:
            androidx.compose.ui.text.style.TextMotion r0 = r0.m6215copyJdDtMQo$ui_text_release(r1, r2)
            return r0
    }

    /* renamed from: copy-JdDtMQo$ui_text_release  reason: not valid java name */
    public final androidx.compose.ui.text.style.TextMotion m6215copyJdDtMQo$ui_text_release(int r3, boolean r4) {
            r2 = this;
            androidx.compose.ui.text.style.TextMotion r0 = new androidx.compose.ui.text.style.TextMotion
            r1 = 0
            r0.<init>(r3, r4, r1)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.style.TextMotion
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r4.linearity
            androidx.compose.ui.text.style.TextMotion r5 = (androidx.compose.ui.text.style.TextMotion) r5
            int r3 = r5.linearity
            boolean r1 = androidx.compose.ui.text.style.TextMotion.Linearity.m6220equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.subpixelTextPositioning
            boolean r5 = r5.subpixelTextPositioning
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    /* renamed from: getLinearity-4e0Vf04$ui_text_release  reason: not valid java name */
    public final int m6216getLinearity4e0Vf04$ui_text_release() {
            r1 = this;
            int r0 = r1.linearity
            return r0
    }

    public final boolean getSubpixelTextPositioning$ui_text_release() {
            r1 = this;
            boolean r0 = r1.subpixelTextPositioning
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.linearity
            int r0 = androidx.compose.ui.text.style.TextMotion.Linearity.m6221hashCodeimpl(r0)
            int r0 = r0 * 31
            boolean r1 = r2.subpixelTextPositioning
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.ui.text.style.TextMotion r0 = androidx.compose.ui.text.style.TextMotion.Static
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r0 = "TextMotion.Static"
            goto L18
        Lb:
            androidx.compose.ui.text.style.TextMotion r0 = androidx.compose.ui.text.style.TextMotion.Animated
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = "TextMotion.Animated"
            goto L18
        L16:
            java.lang.String r0 = "Invalid"
        L18:
            return r0
    }
}
