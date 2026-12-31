package androidx.compose.ui.unit;
/* compiled from: Dp.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0001*B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B%\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\u0016\u0010\u0018\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0010J\u0016\u0010\u001a\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0010J\u0016\u0010\u001c\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0010J\u0016\u0010\u001e\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0010J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R$\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R$\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R$\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/ui/unit/DpRect;", "", "origin", "Landroidx/compose/ui/unit/DpOffset;", "size", "Landroidx/compose/ui/unit/DpSize;", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "left", "Landroidx/compose/ui/unit/Dp;", "top", "right", "bottom", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBottom-D9Ej5fM$annotations", "()V", "getBottom-D9Ej5fM", "()F", "F", "getLeft-D9Ej5fM$annotations", "getLeft-D9Ej5fM", "getRight-D9Ej5fM$annotations", "getRight-D9Ej5fM", "getTop-D9Ej5fM$annotations", "getTop-D9Ej5fM", "component1", "component1-D9Ej5fM", "component2", "component2-D9Ej5fM", "component3", "component3-D9Ej5fM", "component4", "component4-D9Ej5fM", "copy", "copy-a9UjIt4", "(FFFF)Landroidx/compose/ui/unit/DpRect;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DpRect {
    public static final int $stable = 0;
    public static final androidx.compose.ui.unit.DpRect.Companion Companion = null;
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;

    /* compiled from: Dp.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/DpRect$Companion;", "", "()V", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    }

    static {
            androidx.compose.ui.unit.DpRect$Companion r0 = new androidx.compose.ui.unit.DpRect$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.unit.DpRect.Companion = r0
            return
    }

    private DpRect(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.left = r1
            r0.top = r2
            r0.right = r3
            r0.bottom = r4
            return
    }

    public /* synthetic */ DpRect(float r1, float r2, float r3, float r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    private DpRect(long r7, long r9) {
            r6 = this;
            float r1 = androidx.compose.ui.unit.DpOffset.m6360getXD9Ej5fM(r7)
            float r2 = androidx.compose.ui.unit.DpOffset.m6362getYD9Ej5fM(r7)
            float r0 = androidx.compose.ui.unit.DpOffset.m6360getXD9Ej5fM(r7)
            float r3 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r9)
            float r0 = r0 + r3
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r7 = androidx.compose.ui.unit.DpOffset.m6362getYD9Ej5fM(r7)
            float r8 = androidx.compose.ui.unit.DpSize.m6395getHeightD9Ej5fM(r9)
            float r7 = r7 + r8
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ DpRect(long r1, long r3, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r3)
            return
    }

    /* renamed from: copy-a9UjIt4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.unit.DpRect m6371copya9UjIt4$default(androidx.compose.ui.unit.DpRect r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            float r1 = r0.left
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            float r2 = r0.top
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            float r3 = r0.right
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            float r4 = r0.bottom
        L18:
            androidx.compose.ui.unit.DpRect r0 = r0.m6380copya9UjIt4(r1, r2, r3, r4)
            return r0
    }

    /* renamed from: getBottom-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m6372getBottomD9Ej5fM$annotations() {
            return
    }

    /* renamed from: getLeft-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m6373getLeftD9Ej5fM$annotations() {
            return
    }

    /* renamed from: getRight-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m6374getRightD9Ej5fM$annotations() {
            return
    }

    /* renamed from: getTop-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m6375getTopD9Ej5fM$annotations() {
            return
    }

    /* renamed from: component1-D9Ej5fM  reason: not valid java name */
    public final float m6376component1D9Ej5fM() {
            r1 = this;
            float r0 = r1.left
            return r0
    }

    /* renamed from: component2-D9Ej5fM  reason: not valid java name */
    public final float m6377component2D9Ej5fM() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    /* renamed from: component3-D9Ej5fM  reason: not valid java name */
    public final float m6378component3D9Ej5fM() {
            r1 = this;
            float r0 = r1.right
            return r0
    }

    /* renamed from: component4-D9Ej5fM  reason: not valid java name */
    public final float m6379component4D9Ej5fM() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    /* renamed from: copy-a9UjIt4  reason: not valid java name */
    public final androidx.compose.ui.unit.DpRect m6380copya9UjIt4(float r8, float r9, float r10, float r11) {
            r7 = this;
            androidx.compose.ui.unit.DpRect r6 = new androidx.compose.ui.unit.DpRect
            r5 = 0
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.unit.DpRect
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.unit.DpRect r5 = (androidx.compose.ui.unit.DpRect) r5
            float r1 = r4.left
            float r3 = r5.left
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r1 = r4.top
            float r3 = r5.top
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            float r1 = r4.right
            float r3 = r5.right
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            float r1 = r4.bottom
            float r5 = r5.bottom
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r5)
            if (r5 != 0) goto L38
            return r2
        L38:
            return r0
    }

    /* renamed from: getBottom-D9Ej5fM  reason: not valid java name */
    public final float m6381getBottomD9Ej5fM() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    /* renamed from: getLeft-D9Ej5fM  reason: not valid java name */
    public final float m6382getLeftD9Ej5fM() {
            r1 = this;
            float r0 = r1.left
            return r0
    }

    /* renamed from: getRight-D9Ej5fM  reason: not valid java name */
    public final float m6383getRightD9Ej5fM() {
            r1 = this;
            float r0 = r1.right
            return r0
    }

    /* renamed from: getTop-D9Ej5fM  reason: not valid java name */
    public final float m6384getTopD9Ej5fM() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.left
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            float r1 = r2.top
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.right
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.bottom
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DpRect(left="
            r0.<init>(r1)
            float r1 = r2.left
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", top="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.top
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", right="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.right
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottom="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.bottom
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
