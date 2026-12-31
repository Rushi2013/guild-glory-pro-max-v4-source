package androidx.compose.ui.text.android.style;
/* compiled from: PlaceholderSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJR\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%H\u0016J4\u0010&\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\fH\u0017R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00058F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00058F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Landroidx/compose/ui/text/android/style/PlaceholderSpan;", "Landroid/text/style/ReplacementSpan;", "width", "", "widthUnit", "", "height", "heightUnit", "pxPerSp", "verticalAlign", "(FIFIFI)V", "<set-?>", "Landroid/graphics/Paint$FontMetricsInt;", "fontMetrics", "getFontMetrics", "()Landroid/graphics/Paint$FontMetricsInt;", "heightPx", "getHeightPx", "()I", "isLaidOut", "", "getVerticalAlign", "widthPx", "getWidthPx", "draw", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "end", "x", "top", "y", "bottom", "paint", "Landroid/graphics/Paint;", "getSize", "fm", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlaceholderSpan extends android.text.style.ReplacementSpan {
    public static final int $stable = 0;
    public static final int ALIGN_ABOVE_BASELINE = 0;
    public static final int ALIGN_BOTTOM = 2;
    public static final int ALIGN_CENTER = 3;
    public static final int ALIGN_TEXT_BOTTOM = 5;
    public static final int ALIGN_TEXT_CENTER = 6;
    public static final int ALIGN_TEXT_TOP = 4;
    public static final int ALIGN_TOP = 1;
    public static final androidx.compose.ui.text.android.style.PlaceholderSpan.Companion Companion = null;
    public static final int UNIT_EM = 1;
    public static final int UNIT_SP = 0;
    public static final int UNIT_UNSPECIFIED = 2;
    private android.graphics.Paint.FontMetricsInt fontMetrics;
    private final float height;
    private int heightPx;
    private final int heightUnit;
    private boolean isLaidOut;
    private final float pxPerSp;
    private final int verticalAlign;
    private final float width;
    private int widthPx;
    private final int widthUnit;

    /* compiled from: PlaceholderSpan.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/android/style/PlaceholderSpan$Companion;", "", "()V", "ALIGN_ABOVE_BASELINE", "", "ALIGN_BOTTOM", "ALIGN_CENTER", "ALIGN_TEXT_BOTTOM", "ALIGN_TEXT_CENTER", "ALIGN_TEXT_TOP", "ALIGN_TOP", "UNIT_EM", "UNIT_SP", "UNIT_UNSPECIFIED", "Unit", "VerticalAlign", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {

        /* compiled from: PlaceholderSpan.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/android/style/PlaceholderSpan$Companion$Unit;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(kotlin.annotation.AnnotationRetention.SOURCE)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public @interface Unit {
        }

        /* compiled from: PlaceholderSpan.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/text/android/style/PlaceholderSpan$Companion$VerticalAlign;", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(kotlin.annotation.AnnotationRetention.SOURCE)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public @interface VerticalAlign {
        }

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
    }

    static {
            androidx.compose.ui.text.android.style.PlaceholderSpan$Companion r0 = new androidx.compose.ui.text.android.style.PlaceholderSpan$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.android.style.PlaceholderSpan.Companion = r0
            r0 = 8
            androidx.compose.ui.text.android.style.PlaceholderSpan.$stable = r0
            return
    }

    public PlaceholderSpan(float r1, int r2, float r3, int r4, float r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.width = r1
            r0.widthUnit = r2
            r0.height = r3
            r0.heightUnit = r4
            r0.pxPerSp = r5
            r0.verticalAlign = r6
            return
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(android.graphics.Canvas r1, java.lang.CharSequence r2, int r3, int r4, float r5, int r6, int r7, int r8, android.graphics.Paint r9) {
            r0 = this;
            return
    }

    public final android.graphics.Paint.FontMetricsInt getFontMetrics() {
            r1 = this;
            android.graphics.Paint$FontMetricsInt r0 = r1.fontMetrics
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "fontMetrics"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
    }

    public final int getHeightPx() {
            r2 = this;
            boolean r0 = r2.isLaidOut
            if (r0 == 0) goto L7
            int r0 = r2.heightPx
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "PlaceholderSpan is not laid out yet."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(android.graphics.Paint r2, java.lang.CharSequence r3, int r4, int r5, android.graphics.Paint.FontMetricsInt r6) {
            r1 = this;
            r3 = 1
            r1.isLaidOut = r3
            float r4 = r2.getTextSize()
            android.graphics.Paint$FontMetricsInt r2 = r2.getFontMetricsInt()
            r1.fontMetrics = r2
            android.graphics.Paint$FontMetricsInt r2 = r1.getFontMetrics()
            int r2 = r2.descent
            android.graphics.Paint$FontMetricsInt r5 = r1.getFontMetrics()
            int r5 = r5.ascent
            if (r2 <= r5) goto Lff
            int r2 = r1.widthUnit
            java.lang.String r5 = "Unsupported unit."
            if (r2 == 0) goto L2d
            if (r2 != r3) goto L27
            float r2 = r1.width
            float r2 = r2 * r4
            goto L32
        L27:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r5)
            throw r2
        L2d:
            float r2 = r1.width
            float r0 = r1.pxPerSp
            float r2 = r2 * r0
        L32:
            int r2 = androidx.compose.ui.text.android.style.PlaceholderSpan_androidKt.ceilToInt(r2)
            r1.widthPx = r2
            int r2 = r1.heightUnit
            if (r2 == 0) goto L4c
            if (r2 != r3) goto L46
            float r2 = r1.height
            float r2 = r2 * r4
            int r2 = androidx.compose.ui.text.android.style.PlaceholderSpan_androidKt.ceilToInt(r2)
            goto L55
        L46:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r5)
            throw r2
        L4c:
            float r2 = r1.height
            float r3 = r1.pxPerSp
            float r2 = r2 * r3
            int r2 = androidx.compose.ui.text.android.style.PlaceholderSpan_androidKt.ceilToInt(r2)
        L55:
            r1.heightPx = r2
            if (r6 == 0) goto Lfa
            android.graphics.Paint$FontMetricsInt r2 = r1.getFontMetrics()
            int r2 = r2.ascent
            r6.ascent = r2
            android.graphics.Paint$FontMetricsInt r2 = r1.getFontMetrics()
            int r2 = r2.descent
            r6.descent = r2
            android.graphics.Paint$FontMetricsInt r2 = r1.getFontMetrics()
            int r2 = r2.leading
            r6.leading = r2
            int r2 = r1.verticalAlign
            switch(r2) {
                case 0: goto Lce;
                case 1: goto Lb9;
                case 2: goto La4;
                case 3: goto L7e;
                case 4: goto Lb9;
                case 5: goto La4;
                case 6: goto L7e;
                default: goto L76;
            }
        L76:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Unknown verticalAlign."
            r2.<init>(r3)
            throw r2
        L7e:
            int r2 = r6.descent
            int r3 = r6.ascent
            int r2 = r2 - r3
            int r3 = r1.getHeightPx()
            if (r2 >= r3) goto Lde
            int r2 = r6.ascent
            int r3 = r1.getHeightPx()
            int r4 = r6.descent
            int r5 = r6.ascent
            int r4 = r4 - r5
            int r3 = r3 - r4
            int r3 = r3 / 2
            int r2 = r2 - r3
            r6.ascent = r2
            int r2 = r6.ascent
            int r3 = r1.getHeightPx()
            int r2 = r2 + r3
            r6.descent = r2
            goto Lde
        La4:
            int r2 = r6.ascent
            int r3 = r6.descent
            int r4 = r1.getHeightPx()
            int r3 = r3 - r4
            if (r2 <= r3) goto Lde
            int r2 = r6.descent
            int r3 = r1.getHeightPx()
            int r2 = r2 - r3
            r6.ascent = r2
            goto Lde
        Lb9:
            int r2 = r6.ascent
            int r3 = r1.getHeightPx()
            int r2 = r2 + r3
            int r3 = r6.descent
            if (r2 <= r3) goto Lde
            int r2 = r6.ascent
            int r3 = r1.getHeightPx()
            int r2 = r2 + r3
            r6.descent = r2
            goto Lde
        Lce:
            int r2 = r6.ascent
            int r3 = r1.getHeightPx()
            int r3 = -r3
            if (r2 <= r3) goto Lde
            int r2 = r1.getHeightPx()
            int r2 = -r2
            r6.ascent = r2
        Lde:
            android.graphics.Paint$FontMetricsInt r2 = r1.getFontMetrics()
            int r2 = r2.top
            int r3 = r6.ascent
            int r2 = java.lang.Math.min(r2, r3)
            r6.top = r2
            android.graphics.Paint$FontMetricsInt r2 = r1.getFontMetrics()
            int r2 = r2.bottom
            int r3 = r6.descent
            int r2 = java.lang.Math.max(r2, r3)
            r6.bottom = r2
        Lfa:
            int r2 = r1.getWidthPx()
            return r2
        Lff:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid fontMetrics: line height can not be negative."
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public final int getVerticalAlign() {
            r1 = this;
            int r0 = r1.verticalAlign
            return r0
    }

    public final int getWidthPx() {
            r2 = this;
            boolean r0 = r2.isLaidOut
            if (r0 == 0) goto L7
            int r0 = r2.widthPx
            return r0
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "PlaceholderSpan is not laid out yet."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
