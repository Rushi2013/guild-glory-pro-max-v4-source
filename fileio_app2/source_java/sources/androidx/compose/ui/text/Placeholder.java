package androidx.compose.ui.text;
/* compiled from: Placeholder.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000e\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/Placeholder;", "", "width", "Landroidx/compose/ui/unit/TextUnit;", "height", "placeholderVerticalAlign", "Landroidx/compose/ui/text/PlaceholderVerticalAlign;", "(JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getHeight-XSAIIZE", "()J", "J", "getPlaceholderVerticalAlign-J6kI3mc", "()I", "I", "getWidth-XSAIIZE", "copy", "copy-K8Q-__8", "(JJI)Landroidx/compose/ui/text/Placeholder;", "equals", "", "other", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Placeholder {
    public static final int $stable = 0;
    private final long height;
    private final int placeholderVerticalAlign;
    private final long width;

    static {
            return
    }

    private Placeholder(long r1, long r3, int r5) {
            r0 = this;
            r0.<init>()
            r0.width = r1
            r0.height = r3
            r0.placeholderVerticalAlign = r5
            boolean r1 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r1)
            if (r1 != 0) goto L22
            boolean r1 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r3)
            if (r1 != 0) goto L16
            return
        L16:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "height cannot be TextUnit.Unspecified"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L22:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "width cannot be TextUnit.Unspecified"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public /* synthetic */ Placeholder(long r1, long r3, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r3, r5)
            return
    }

    /* renamed from: copy-K8Q-__8$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.Placeholder m5694copyK8Q__8$default(androidx.compose.ui.text.Placeholder r6, long r7, long r9, int r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L6
            long r7 = r6.width
        L6:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto Ld
            long r9 = r6.height
        Ld:
            r3 = r9
            r7 = r12 & 4
            if (r7 == 0) goto L14
            int r11 = r6.placeholderVerticalAlign
        L14:
            r5 = r11
            r0 = r6
            androidx.compose.ui.text.Placeholder r6 = r0.m5695copyK8Q__8(r1, r3, r5)
            return r6
    }

    /* renamed from: copy-K8Q-__8  reason: not valid java name */
    public final androidx.compose.ui.text.Placeholder m5695copyK8Q__8(long r9, long r11, int r13) {
            r8 = this;
            androidx.compose.ui.text.Placeholder r7 = new androidx.compose.ui.text.Placeholder
            r6 = 0
            r0 = r7
            r1 = r9
            r3 = r11
            r5 = r13
            r0.<init>(r1, r3, r5, r6)
            return r7
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.text.Placeholder
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.width
            androidx.compose.ui.text.Placeholder r8 = (androidx.compose.ui.text.Placeholder) r8
            long r5 = r8.width
            boolean r1 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.height
            long r5 = r8.height
            boolean r1 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r7.placeholderVerticalAlign
            int r8 = r8.placeholderVerticalAlign
            boolean r8 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5702equalsimpl0(r1, r8)
            if (r8 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    /* renamed from: getHeight-XSAIIZE  reason: not valid java name */
    public final long m5696getHeightXSAIIZE() {
            r2 = this;
            long r0 = r2.height
            return r0
    }

    /* renamed from: getPlaceholderVerticalAlign-J6kI3mc  reason: not valid java name */
    public final int m5697getPlaceholderVerticalAlignJ6kI3mc() {
            r1 = this;
            int r0 = r1.placeholderVerticalAlign
            return r0
    }

    /* renamed from: getWidth-XSAIIZE  reason: not valid java name */
    public final long m5698getWidthXSAIIZE() {
            r2 = this;
            long r0 = r2.width
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.width
            int r0 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.height
            int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.placeholderVerticalAlign
            int r1 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5703hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Placeholder(width="
            r0.<init>(r1)
            long r1 = r3.width
            java.lang.String r1 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", height="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.height
            java.lang.String r1 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", placeholderVerticalAlign="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.placeholderVerticalAlign
            java.lang.String r1 = androidx.compose.ui.text.PlaceholderVerticalAlign.m5704toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
