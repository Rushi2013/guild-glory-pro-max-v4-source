package androidx.compose.ui.text.android.style;
/* compiled from: IndentationFixSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000\u001a\u001e\u0010\t\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"EllipsisChar", "", "getEllipsizedLeftPadding", "", "Landroid/text/Layout;", "lineIndex", "", "paint", "Landroid/graphics/Paint;", "getEllipsizedRightPadding", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IndentationFixSpan_androidKt {
    private static final java.lang.String EllipsisChar = "…";

    /* compiled from: IndentationFixSpan.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                android.text.Layout$Alignment[] r0 = android.text.Layout.Alignment.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.text.android.style.IndentationFixSpan_androidKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final float getEllipsizedLeftPadding(android.text.Layout r4, int r5, android.graphics.Paint r6) {
            float r0 = r4.getLineLeft(r5)
            boolean r1 = androidx.compose.ui.text.android.TextLayout_androidKt.isLineEllipsized(r4, r5)
            r2 = 0
            if (r1 == 0) goto L58
            int r1 = r4.getParagraphDirection(r5)
            r3 = 1
            if (r1 != r3) goto L58
            int r1 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r1 >= 0) goto L58
            int r1 = r4.getLineStart(r5)
            int r2 = r4.getEllipsisStart(r5)
            int r1 = r1 + r2
            float r1 = r4.getPrimaryHorizontal(r1)
            float r1 = r1 - r0
            java.lang.String r2 = "…"
            float r6 = r6.measureText(r2)
            float r1 = r1 + r6
            android.text.Layout$Alignment r5 = r4.getParagraphAlignment(r5)
            if (r5 != 0) goto L34
            r5 = -1
            goto L3c
        L34:
            int[] r6 = androidx.compose.ui.text.android.style.IndentationFixSpan_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r6[r5]
        L3c:
            if (r5 != r3) goto L4c
            float r5 = java.lang.Math.abs(r0)
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r1
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r6
            goto L56
        L4c:
            float r5 = java.lang.Math.abs(r0)
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r4 = r4 - r1
        L56:
            float r5 = r5 + r4
            return r5
        L58:
            return r2
    }

    public static /* synthetic */ float getEllipsizedLeftPadding$default(android.text.Layout r0, int r1, android.graphics.Paint r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto La
            android.text.TextPaint r2 = r0.getPaint()
            android.graphics.Paint r2 = (android.graphics.Paint) r2
        La:
            float r0 = getEllipsizedLeftPadding(r0, r1, r2)
            return r0
    }

    public static final float getEllipsizedRightPadding(android.text.Layout r3, int r4, android.graphics.Paint r5) {
            boolean r0 = androidx.compose.ui.text.android.TextLayout_androidKt.isLineEllipsized(r3, r4)
            if (r0 == 0) goto L6c
            int r0 = r3.getParagraphDirection(r4)
            r1 = -1
            if (r0 != r1) goto L6c
            int r0 = r3.getWidth()
            float r0 = (float) r0
            float r2 = r3.getLineRight(r4)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L6c
            int r0 = r3.getLineStart(r4)
            int r2 = r3.getEllipsisStart(r4)
            int r0 = r0 + r2
            float r0 = r3.getPrimaryHorizontal(r0)
            float r2 = r3.getLineRight(r4)
            float r2 = r2 - r0
            java.lang.String r0 = "…"
            float r5 = r5.measureText(r0)
            float r2 = r2 + r5
            android.text.Layout$Alignment r5 = r3.getParagraphAlignment(r4)
            if (r5 != 0) goto L3b
            goto L43
        L3b:
            int[] r0 = androidx.compose.ui.text.android.style.IndentationFixSpan_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r1 = r0[r5]
        L43:
            r5 = 1
            if (r1 != r5) goto L5a
            int r5 = r3.getWidth()
            float r5 = (float) r5
            float r4 = r3.getLineRight(r4)
            float r5 = r5 - r4
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r3 = r3 - r2
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            goto L6a
        L5a:
            int r5 = r3.getWidth()
            float r5 = (float) r5
            float r4 = r3.getLineRight(r4)
            float r5 = r5 - r4
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r3 = r3 - r2
        L6a:
            float r5 = r5 - r3
            return r5
        L6c:
            r3 = 0
            return r3
    }

    public static /* synthetic */ float getEllipsizedRightPadding$default(android.text.Layout r0, int r1, android.graphics.Paint r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto La
            android.text.TextPaint r2 = r0.getPaint()
            android.graphics.Paint r2 = (android.graphics.Paint) r2
        La:
            float r0 = getEllipsizedRightPadding(r0, r1, r2)
            return r0
    }
}
