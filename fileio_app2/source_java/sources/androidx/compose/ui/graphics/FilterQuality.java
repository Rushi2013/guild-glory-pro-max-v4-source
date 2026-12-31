package androidx.compose.ui.graphics;
/* compiled from: FilterQuality.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/FilterQuality;", "", "value", "", "constructor-impl", "(I)I", "getValue", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FilterQuality {
    public static final androidx.compose.ui.graphics.FilterQuality.Companion Companion = null;
    private static final int High = 0;
    private static final int Low = 0;
    private static final int Medium = 0;
    private static final int None = 0;
    private final int value;

    /* compiled from: FilterQuality.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/FilterQuality$Companion;", "", "()V", "High", "Landroidx/compose/ui/graphics/FilterQuality;", "getHigh-f-v9h1I", "()I", "I", "Low", "getLow-f-v9h1I", "Medium", "getMedium-f-v9h1I", "None", "getNone-f-v9h1I", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getHigh-f-v9h1I  reason: not valid java name */
        public final int m3939getHighfv9h1I() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.FilterQuality.access$getHigh$cp()
                return r0
        }

        /* renamed from: getLow-f-v9h1I  reason: not valid java name */
        public final int m3940getLowfv9h1I() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.FilterQuality.access$getLow$cp()
                return r0
        }

        /* renamed from: getMedium-f-v9h1I  reason: not valid java name */
        public final int m3941getMediumfv9h1I() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.FilterQuality.access$getMedium$cp()
                return r0
        }

        /* renamed from: getNone-f-v9h1I  reason: not valid java name */
        public final int m3942getNonefv9h1I() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.FilterQuality.access$getNone$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.FilterQuality$Companion r0 = new androidx.compose.ui.graphics.FilterQuality$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.FilterQuality.Companion = r0
            r0 = 0
            int r0 = m3933constructorimpl(r0)
            androidx.compose.ui.graphics.FilterQuality.None = r0
            r0 = 1
            int r0 = m3933constructorimpl(r0)
            androidx.compose.ui.graphics.FilterQuality.Low = r0
            r0 = 2
            int r0 = m3933constructorimpl(r0)
            androidx.compose.ui.graphics.FilterQuality.Medium = r0
            r0 = 3
            int r0 = m3933constructorimpl(r0)
            androidx.compose.ui.graphics.FilterQuality.High = r0
            return
    }

    private /* synthetic */ FilterQuality(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getHigh$cp() {
            int r0 = androidx.compose.ui.graphics.FilterQuality.High
            return r0
    }

    public static final /* synthetic */ int access$getLow$cp() {
            int r0 = androidx.compose.ui.graphics.FilterQuality.Low
            return r0
    }

    public static final /* synthetic */ int access$getMedium$cp() {
            int r0 = androidx.compose.ui.graphics.FilterQuality.Medium
            return r0
    }

    public static final /* synthetic */ int access$getNone$cp() {
            int r0 = androidx.compose.ui.graphics.FilterQuality.None
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.graphics.FilterQuality m3932boximpl(int r1) {
            androidx.compose.ui.graphics.FilterQuality r0 = new androidx.compose.ui.graphics.FilterQuality
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m3933constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3934equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.FilterQuality
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.FilterQuality r3 = (androidx.compose.ui.graphics.FilterQuality) r3
            int r3 = r3.m3938unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3935equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3936hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3937toStringimpl(int r1) {
            int r0 = androidx.compose.ui.graphics.FilterQuality.None
            boolean r0 = m3935equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "None"
            goto L2e
        Lb:
            int r0 = androidx.compose.ui.graphics.FilterQuality.Low
            boolean r0 = m3935equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "Low"
            goto L2e
        L16:
            int r0 = androidx.compose.ui.graphics.FilterQuality.Medium
            boolean r0 = m3935equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Medium"
            goto L2e
        L21:
            int r0 = androidx.compose.ui.graphics.FilterQuality.High
            boolean r1 = m3935equalsimpl0(r1, r0)
            if (r1 == 0) goto L2c
            java.lang.String r1 = "High"
            goto L2e
        L2c:
            java.lang.String r1 = "Unknown"
        L2e:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m3934equalsimpl(r0, r2)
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
            int r0 = m3936hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m3937toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m3938unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
