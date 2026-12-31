package androidx.compose.ui.draw;
/* compiled from: Blur.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/draw/BlurredEdgeTreatment;", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "constructor-impl", "(Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "equals", "", "other", "equals-impl", "(Landroidx/compose/ui/graphics/Shape;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroidx/compose/ui/graphics/Shape;)I", "toString", "", "toString-impl", "(Landroidx/compose/ui/graphics/Shape;)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BlurredEdgeTreatment {
    public static final androidx.compose.ui.draw.BlurredEdgeTreatment.Companion Companion = null;
    private static final androidx.compose.ui.graphics.Shape Rectangle = null;
    private static final androidx.compose.ui.graphics.Shape Unbounded = null;
    private final androidx.compose.ui.graphics.Shape shape;

    /* compiled from: Blur.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, d2 = {"Landroidx/compose/ui/draw/BlurredEdgeTreatment$Companion;", "", "()V", "Rectangle", "Landroidx/compose/ui/draw/BlurredEdgeTreatment;", "getRectangle---Goahg", "()Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/ui/graphics/Shape;", "Unbounded", "getUnbounded---Goahg", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getRectangle---Goahg  reason: not valid java name */
        public final androidx.compose.ui.graphics.Shape m3485getRectangleGoahg() {
                r1 = this;
                androidx.compose.ui.graphics.Shape r0 = androidx.compose.ui.draw.BlurredEdgeTreatment.access$getRectangle$cp()
                return r0
        }

        /* renamed from: getUnbounded---Goahg  reason: not valid java name */
        public final androidx.compose.ui.graphics.Shape m3486getUnboundedGoahg() {
                r1 = this;
                androidx.compose.ui.graphics.Shape r0 = androidx.compose.ui.draw.BlurredEdgeTreatment.access$getUnbounded$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.draw.BlurredEdgeTreatment$Companion r0 = new androidx.compose.ui.draw.BlurredEdgeTreatment$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.draw.BlurredEdgeTreatment.Companion = r0
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            androidx.compose.ui.graphics.Shape r0 = m3479constructorimpl(r0)
            androidx.compose.ui.draw.BlurredEdgeTreatment.Rectangle = r0
            androidx.compose.ui.graphics.Shape r0 = m3479constructorimpl(r1)
            androidx.compose.ui.draw.BlurredEdgeTreatment.Unbounded = r0
            return
    }

    private /* synthetic */ BlurredEdgeTreatment(androidx.compose.ui.graphics.Shape r1) {
            r0 = this;
            r0.<init>()
            r0.shape = r1
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.Shape access$getRectangle$cp() {
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.ui.draw.BlurredEdgeTreatment.Rectangle
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.Shape access$getUnbounded$cp() {
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.ui.draw.BlurredEdgeTreatment.Unbounded
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.draw.BlurredEdgeTreatment m3478boximpl(androidx.compose.ui.graphics.Shape r1) {
            androidx.compose.ui.draw.BlurredEdgeTreatment r0 = new androidx.compose.ui.draw.BlurredEdgeTreatment
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static androidx.compose.ui.graphics.Shape m3479constructorimpl(androidx.compose.ui.graphics.Shape r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3480equalsimpl(androidx.compose.ui.graphics.Shape r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.draw.BlurredEdgeTreatment
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.draw.BlurredEdgeTreatment r3 = (androidx.compose.ui.draw.BlurredEdgeTreatment) r3
            androidx.compose.ui.graphics.Shape r3 = r3.m3484unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3481equalsimpl0(androidx.compose.ui.graphics.Shape r0, androidx.compose.ui.graphics.Shape r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3482hashCodeimpl(androidx.compose.ui.graphics.Shape r0) {
            if (r0 != 0) goto L4
            r0 = 0
            goto L8
        L4:
            int r0 = r0.hashCode()
        L8:
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3483toStringimpl(androidx.compose.ui.graphics.Shape r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlurredEdgeTreatment(shape="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            boolean r2 = m3480equalsimpl(r0, r2)
            return r2
    }

    public final androidx.compose.ui.graphics.Shape getShape() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            int r0 = m3482hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            java.lang.String r0 = m3483toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.graphics.Shape m3484unboximpl() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }
}
