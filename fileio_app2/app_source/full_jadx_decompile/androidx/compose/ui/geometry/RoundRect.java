package androidx.compose.ui.geometry;
/* compiled from: RoundRect.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001>BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0016\u0010!\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0011J\u0016\u0010#\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0011J\u0016\u0010%\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010\u0011J\u0016\u0010'\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010\u0011J\u001b\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.Jc\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J(\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0003H\u0002J\b\u0010;\u001a\u00020\u0000H\u0002J\b\u0010<\u001a\u00020=H\u0016R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u000b\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\n\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\t\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006?"}, d2 = {"Landroidx/compose/ui/geometry/RoundRect;", "", "left", "", "top", "right", "bottom", "topLeftCornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "topRightCornerRadius", "bottomRightCornerRadius", "bottomLeftCornerRadius", "(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "_scaledRadiiRect", "getBottom", "()F", "getBottomLeftCornerRadius-kKHJgLs", "()J", "J", "getBottomRightCornerRadius-kKHJgLs", "height", "getHeight", "getLeft", "getRight", "getTop", "getTopLeftCornerRadius-kKHJgLs", "getTopRightCornerRadius-kKHJgLs", "width", "getWidth", "component1", "component2", "component3", "component4", "component5", "component5-kKHJgLs", "component6", "component6-kKHJgLs", "component7", "component7-kKHJgLs", "component8", "component8-kKHJgLs", "contains", "", "point", "Landroidx/compose/ui/geometry/Offset;", "contains-k-4lQ0M", "(J)Z", "copy", "copy-MDFrsts", "(FFFFJJJJ)Landroidx/compose/ui/geometry/RoundRect;", "equals", "other", "hashCode", "", "minRadius", "min", "radius1", "radius2", "limit", "scaledRadiiRect", "toString", "", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RoundRect {
    public static final int $stable = 0;
    public static final androidx.compose.ui.geometry.RoundRect.Companion Companion = null;
    private static final androidx.compose.ui.geometry.RoundRect Zero = null;
    private androidx.compose.ui.geometry.RoundRect _scaledRadiiRect;
    private final float bottom;
    private final long bottomLeftCornerRadius;
    private final long bottomRightCornerRadius;
    private final float left;
    private final float right;
    private final float top;
    private final long topLeftCornerRadius;
    private final long topRightCornerRadius;

    /* compiled from: RoundRect.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/geometry/RoundRect$Companion;", "", "()V", "Zero", "Landroidx/compose/ui/geometry/RoundRect;", "getZero$annotations", "getZero", "()Landroidx/compose/ui/geometry/RoundRect;", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        @kotlin.jvm.JvmStatic
        public static /* synthetic */ void getZero$annotations() {
                return
        }

        public final androidx.compose.ui.geometry.RoundRect getZero() {
                r1 = this;
                androidx.compose.ui.geometry.RoundRect r0 = androidx.compose.ui.geometry.RoundRect.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.geometry.RoundRect$Companion r0 = new androidx.compose.ui.geometry.RoundRect$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.geometry.RoundRect.Companion = r0
            androidx.compose.ui.geometry.CornerRadius$Companion r0 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r5 = r0.m3584getZerokKHJgLs()
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            androidx.compose.ui.geometry.RoundRect r0 = androidx.compose.ui.geometry.RoundRectKt.m3653RoundRectgG7oq9Y(r1, r2, r3, r4, r5)
            androidx.compose.ui.geometry.RoundRect.Zero = r0
            return
    }

    private RoundRect(float r1, float r2, float r3, float r4, long r5, long r7, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.left = r1
            r0.top = r2
            r0.right = r3
            r0.bottom = r4
            r0.topLeftCornerRadius = r5
            r0.topRightCornerRadius = r7
            r0.bottomRightCornerRadius = r9
            r0.bottomLeftCornerRadius = r11
            return
    }

    public /* synthetic */ RoundRect(float r18, float r19, float r20, float r21, long r22, long r24, long r26, long r28, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
            r17 = this;
            r0 = r30
            r1 = r0 & 16
            if (r1 == 0) goto Le
            androidx.compose.ui.geometry.CornerRadius$Companion r1 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r1 = r1.m3584getZerokKHJgLs()
            r8 = r1
            goto L10
        Le:
            r8 = r22
        L10:
            r1 = r0 & 32
            if (r1 == 0) goto L1c
            androidx.compose.ui.geometry.CornerRadius$Companion r1 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r1 = r1.m3584getZerokKHJgLs()
            r10 = r1
            goto L1e
        L1c:
            r10 = r24
        L1e:
            r1 = r0 & 64
            if (r1 == 0) goto L2a
            androidx.compose.ui.geometry.CornerRadius$Companion r1 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r1 = r1.m3584getZerokKHJgLs()
            r12 = r1
            goto L2c
        L2a:
            r12 = r26
        L2c:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L38
            androidx.compose.ui.geometry.CornerRadius$Companion r0 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r0 = r0.m3584getZerokKHJgLs()
            r14 = r0
            goto L3a
        L38:
            r14 = r28
        L3a:
            r16 = 0
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r3.<init>(r4, r5, r6, r7, r8, r10, r12, r14, r16)
            return
    }

    public /* synthetic */ RoundRect(float r1, float r2, float r3, float r4, long r5, long r7, long r9, long r11, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.RoundRect access$getZero$cp() {
            androidx.compose.ui.geometry.RoundRect r0 = androidx.compose.ui.geometry.RoundRect.Zero
            return r0
    }

    /* renamed from: copy-MDFrsts$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.geometry.RoundRect m3640copyMDFrsts$default(androidx.compose.ui.geometry.RoundRect r14, float r15, float r16, float r17, float r18, long r19, long r21, long r23, long r25, int r27, java.lang.Object r28) {
            r0 = r14
            r1 = r27
            r2 = r1 & 1
            if (r2 == 0) goto La
            float r2 = r0.left
            goto Lb
        La:
            r2 = r15
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            float r3 = r0.top
            goto L14
        L12:
            r3 = r16
        L14:
            r4 = r1 & 4
            if (r4 == 0) goto L1b
            float r4 = r0.right
            goto L1d
        L1b:
            r4 = r17
        L1d:
            r5 = r1 & 8
            if (r5 == 0) goto L24
            float r5 = r0.bottom
            goto L26
        L24:
            r5 = r18
        L26:
            r6 = r1 & 16
            if (r6 == 0) goto L2d
            long r6 = r0.topLeftCornerRadius
            goto L2f
        L2d:
            r6 = r19
        L2f:
            r8 = r1 & 32
            if (r8 == 0) goto L36
            long r8 = r0.topRightCornerRadius
            goto L38
        L36:
            r8 = r21
        L38:
            r10 = r1 & 64
            if (r10 == 0) goto L3f
            long r10 = r0.bottomRightCornerRadius
            goto L41
        L3f:
            r10 = r23
        L41:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L48
            long r12 = r0.bottomLeftCornerRadius
            goto L4a
        L48:
            r12 = r25
        L4a:
            r15 = r2
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r21 = r8
            r23 = r10
            r25 = r12
            androidx.compose.ui.geometry.RoundRect r0 = r14.m3646copyMDFrsts(r15, r16, r17, r18, r19, r21, r23, r25)
            return r0
    }

    public static final androidx.compose.ui.geometry.RoundRect getZero() {
            androidx.compose.ui.geometry.RoundRect$Companion r0 = androidx.compose.ui.geometry.RoundRect.Companion
            androidx.compose.ui.geometry.RoundRect r0 = r0.getZero()
            return r0
    }

    private final float minRadius(float r1, float r2, float r3, float r4) {
            r0 = this;
            float r2 = r2 + r3
            int r3 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r3 <= 0) goto L10
            r3 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 != 0) goto Lb
            goto L10
        Lb:
            float r4 = r4 / r2
            float r1 = java.lang.Math.min(r1, r4)
        L10:
            return r1
    }

    private final androidx.compose.ui.geometry.RoundRect scaledRadiiRect() {
            r17 = this;
            r0 = r17
            androidx.compose.ui.geometry.RoundRect r1 = r0._scaledRadiiRect
            if (r1 != 0) goto Lc1
            r1 = r0
            androidx.compose.ui.geometry.RoundRect r1 = (androidx.compose.ui.geometry.RoundRect) r1
            long r1 = r0.bottomLeftCornerRadius
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            long r2 = r0.topLeftCornerRadius
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            float r3 = r17.getHeight()
            r4 = 1065353216(0x3f800000, float:1.0)
            float r1 = r0.minRadius(r4, r1, r2, r3)
            long r2 = r0.topLeftCornerRadius
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            long r3 = r0.topRightCornerRadius
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r3)
            float r4 = r17.getWidth()
            float r1 = r0.minRadius(r1, r2, r3, r4)
            long r2 = r0.topRightCornerRadius
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            long r3 = r0.bottomRightCornerRadius
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r3)
            float r4 = r17.getHeight()
            float r1 = r0.minRadius(r1, r2, r3, r4)
            long r2 = r0.bottomRightCornerRadius
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            long r3 = r0.bottomLeftCornerRadius
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r3)
            float r4 = r17.getWidth()
            float r1 = r0.minRadius(r1, r2, r3, r4)
            androidx.compose.ui.geometry.RoundRect r15 = new androidx.compose.ui.geometry.RoundRect
            float r2 = r0.left
            float r3 = r2 * r1
            float r2 = r0.top
            float r4 = r2 * r1
            float r2 = r0.right
            float r5 = r2 * r1
            float r2 = r0.bottom
            float r6 = r2 * r1
            long r7 = r0.topLeftCornerRadius
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r7)
            float r2 = r2 * r1
            long r7 = r0.topLeftCornerRadius
            float r7 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r7)
            float r7 = r7 * r1
            long r7 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r2, r7)
            long r9 = r0.topRightCornerRadius
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r9)
            float r2 = r2 * r1
            long r9 = r0.topRightCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r9)
            float r9 = r9 * r1
            long r9 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r2, r9)
            long r11 = r0.bottomRightCornerRadius
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r11)
            float r2 = r2 * r1
            long r11 = r0.bottomRightCornerRadius
            float r11 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r11)
            float r11 = r11 * r1
            long r11 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r2, r11)
            long r13 = r0.bottomLeftCornerRadius
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r13)
            float r2 = r2 * r1
            long r13 = r0.bottomLeftCornerRadius
            float r13 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r13)
            float r13 = r13 * r1
            long r13 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(r2, r13)
            r1 = 0
            r2 = r15
            r16 = r15
            r15 = r1
            r2.<init>(r3, r4, r5, r6, r7, r9, r11, r13, r15)
            r1 = r16
            r0._scaledRadiiRect = r1
        Lc1:
            return r1
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.left
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    public final float component3() {
            r1 = this;
            float r0 = r1.right
            return r0
    }

    public final float component4() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    /* renamed from: component5-kKHJgLs  reason: not valid java name */
    public final long m3641component5kKHJgLs() {
            r2 = this;
            long r0 = r2.topLeftCornerRadius
            return r0
    }

    /* renamed from: component6-kKHJgLs  reason: not valid java name */
    public final long m3642component6kKHJgLs() {
            r2 = this;
            long r0 = r2.topRightCornerRadius
            return r0
    }

    /* renamed from: component7-kKHJgLs  reason: not valid java name */
    public final long m3643component7kKHJgLs() {
            r2 = this;
            long r0 = r2.bottomRightCornerRadius
            return r0
    }

    /* renamed from: component8-kKHJgLs  reason: not valid java name */
    public final long m3644component8kKHJgLs() {
            r2 = this;
            long r0 = r2.bottomLeftCornerRadius
            return r0
    }

    /* renamed from: contains-k-4lQ0M  reason: not valid java name */
    public final boolean m3645containsk4lQ0M(long r8) {
            r7 = this;
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r1 = r7.left
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 0
            if (r0 < 0) goto L16b
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r2 = r7.right
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L16b
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r2 = r7.top
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L16b
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r2 = r7.bottom
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L2b
            goto L16b
        L2b:
            androidx.compose.ui.geometry.RoundRect r0 = r7.scaledRadiiRect()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r3 = r7.left
            long r4 = r0.topLeftCornerRadius
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            float r3 = r3 + r4
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r3 = 1
            if (r2 >= 0) goto L7c
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r4 = r7.top
            long r5 = r0.topLeftCornerRadius
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r5)
            float r4 = r4 + r5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L7c
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r4 = r7.left
            float r2 = r2 - r4
            long r4 = r0.topLeftCornerRadius
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            float r2 = r2 - r4
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r9 = r7.top
            float r8 = r8 - r9
            long r4 = r0.topLeftCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            float r8 = r8 - r9
            long r4 = r0.topLeftCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            long r4 = r0.topLeftCornerRadius
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            goto L15d
        L7c:
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r4 = r7.right
            long r5 = r0.topRightCornerRadius
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r5)
            float r4 = r4 - r5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto Lc8
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r4 = r7.top
            long r5 = r0.topRightCornerRadius
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r5)
            float r4 = r4 + r5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto Lc8
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r4 = r7.right
            float r2 = r2 - r4
            long r4 = r0.topRightCornerRadius
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            float r2 = r2 + r4
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r9 = r7.top
            float r8 = r8 - r9
            long r4 = r0.topRightCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            float r8 = r8 - r9
            long r4 = r0.topRightCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            long r4 = r0.topRightCornerRadius
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            goto L15d
        Lc8:
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r4 = r7.right
            long r5 = r0.bottomRightCornerRadius
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r5)
            float r4 = r4 - r5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L113
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r4 = r7.bottom
            long r5 = r0.bottomRightCornerRadius
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r5)
            float r4 = r4 - r5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L113
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r4 = r7.right
            float r2 = r2 - r4
            long r4 = r0.bottomRightCornerRadius
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            float r2 = r2 + r4
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r9 = r7.bottom
            float r8 = r8 - r9
            long r4 = r0.bottomRightCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            float r8 = r8 + r9
            long r4 = r0.bottomRightCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            long r4 = r0.bottomRightCornerRadius
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            goto L15d
        L113:
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r4 = r7.left
            long r5 = r0.bottomLeftCornerRadius
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r5)
            float r4 = r4 + r5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L16a
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r4 = r7.bottom
            long r5 = r0.bottomLeftCornerRadius
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r5)
            float r4 = r4 - r5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L16a
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            float r4 = r7.left
            float r2 = r2 - r4
            long r4 = r0.bottomLeftCornerRadius
            float r4 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            float r2 = r2 - r4
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            float r9 = r7.bottom
            float r8 = r8 - r9
            long r4 = r0.bottomLeftCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            float r8 = r8 + r9
            long r4 = r0.bottomLeftCornerRadius
            float r9 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            long r4 = r0.bottomLeftCornerRadius
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
        L15d:
            float r2 = r2 / r9
            float r8 = r8 / r0
            float r2 = r2 * r2
            float r8 = r8 * r8
            float r2 = r2 + r8
            r8 = 1065353216(0x3f800000, float:1.0)
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 > 0) goto L169
            r1 = r3
        L169:
            return r1
        L16a:
            return r3
        L16b:
            return r1
    }

    /* renamed from: copy-MDFrsts  reason: not valid java name */
    public final androidx.compose.ui.geometry.RoundRect m3646copyMDFrsts(float r16, float r17, float r18, float r19, long r20, long r22, long r24, long r26) {
            r15 = this;
            androidx.compose.ui.geometry.RoundRect r14 = new androidx.compose.ui.geometry.RoundRect
            r13 = 0
            r0 = r14
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r7 = r22
            r9 = r24
            r11 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r13)
            return r14
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.geometry.RoundRect
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.geometry.RoundRect r8 = (androidx.compose.ui.geometry.RoundRect) r8
            float r1 = r7.left
            float r3 = r8.left
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r7.top
            float r3 = r8.top
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r7.right
            float r3 = r8.right
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r1 = r7.bottom
            float r3 = r8.bottom
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L38
            return r2
        L38:
            long r3 = r7.topLeftCornerRadius
            long r5 = r8.topLeftCornerRadius
            boolean r1 = androidx.compose.ui.geometry.CornerRadius.m3573equalsimpl0(r3, r5)
            if (r1 != 0) goto L43
            return r2
        L43:
            long r3 = r7.topRightCornerRadius
            long r5 = r8.topRightCornerRadius
            boolean r1 = androidx.compose.ui.geometry.CornerRadius.m3573equalsimpl0(r3, r5)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            long r3 = r7.bottomRightCornerRadius
            long r5 = r8.bottomRightCornerRadius
            boolean r1 = androidx.compose.ui.geometry.CornerRadius.m3573equalsimpl0(r3, r5)
            if (r1 != 0) goto L59
            return r2
        L59:
            long r3 = r7.bottomLeftCornerRadius
            long r5 = r8.bottomLeftCornerRadius
            boolean r8 = androidx.compose.ui.geometry.CornerRadius.m3573equalsimpl0(r3, r5)
            if (r8 != 0) goto L64
            return r2
        L64:
            return r0
    }

    public final float getBottom() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    /* renamed from: getBottomLeftCornerRadius-kKHJgLs  reason: not valid java name */
    public final long m3647getBottomLeftCornerRadiuskKHJgLs() {
            r2 = this;
            long r0 = r2.bottomLeftCornerRadius
            return r0
    }

    /* renamed from: getBottomRightCornerRadius-kKHJgLs  reason: not valid java name */
    public final long m3648getBottomRightCornerRadiuskKHJgLs() {
            r2 = this;
            long r0 = r2.bottomRightCornerRadius
            return r0
    }

    public final float getHeight() {
            r2 = this;
            float r0 = r2.bottom
            float r1 = r2.top
            float r0 = r0 - r1
            return r0
    }

    public final float getLeft() {
            r1 = this;
            float r0 = r1.left
            return r0
    }

    public final float getRight() {
            r1 = this;
            float r0 = r1.right
            return r0
    }

    public final float getTop() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    /* renamed from: getTopLeftCornerRadius-kKHJgLs  reason: not valid java name */
    public final long m3649getTopLeftCornerRadiuskKHJgLs() {
            r2 = this;
            long r0 = r2.topLeftCornerRadius
            return r0
    }

    /* renamed from: getTopRightCornerRadius-kKHJgLs  reason: not valid java name */
    public final long m3650getTopRightCornerRadiuskKHJgLs() {
            r2 = this;
            long r0 = r2.topRightCornerRadius
            return r0
    }

    public final float getWidth() {
            r2 = this;
            float r0 = r2.right
            float r1 = r2.left
            float r0 = r0 - r1
            return r0
    }

    public int hashCode() {
            r3 = this;
            float r0 = r3.left
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r3.top
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.right
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.bottom
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.topLeftCornerRadius
            int r1 = androidx.compose.ui.geometry.CornerRadius.m3576hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.topRightCornerRadius
            int r1 = androidx.compose.ui.geometry.CornerRadius.m3576hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.bottomRightCornerRadius
            int r1 = androidx.compose.ui.geometry.CornerRadius.m3576hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.bottomLeftCornerRadius
            int r1 = androidx.compose.ui.geometry.CornerRadius.m3576hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r13 = this;
            long r0 = r13.topLeftCornerRadius
            long r2 = r13.topRightCornerRadius
            long r4 = r13.bottomRightCornerRadius
            long r6 = r13.bottomLeftCornerRadius
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            float r9 = r13.left
            r10 = 1
            java.lang.String r9 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r9, r10)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r9 = ", "
            java.lang.StringBuilder r8 = r8.append(r9)
            float r11 = r13.top
            java.lang.String r11 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r11, r10)
            java.lang.StringBuilder r8 = r8.append(r11)
            java.lang.StringBuilder r8 = r8.append(r9)
            float r11 = r13.right
            java.lang.String r11 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r11, r10)
            java.lang.StringBuilder r8 = r8.append(r11)
            java.lang.StringBuilder r8 = r8.append(r9)
            float r9 = r13.bottom
            java.lang.String r9 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r9, r10)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            boolean r9 = androidx.compose.ui.geometry.CornerRadius.m3573equalsimpl0(r0, r2)
            r11 = 41
            java.lang.String r12 = "RoundRect(rect="
            if (r9 == 0) goto Lc4
            boolean r9 = androidx.compose.ui.geometry.CornerRadius.m3573equalsimpl0(r2, r4)
            if (r9 == 0) goto Lc4
            boolean r9 = androidx.compose.ui.geometry.CornerRadius.m3573equalsimpl0(r4, r6)
            if (r9 == 0) goto Lc4
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L8e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r12)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r3 = ", radius="
            java.lang.StringBuilder r2 = r2.append(r3)
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            java.lang.String r0 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r0, r10)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r0 = r0.toString()
            return r0
        L8e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r12)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r3 = ", x="
            java.lang.StringBuilder r2 = r2.append(r3)
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            java.lang.String r3 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r3, r10)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ", y="
            java.lang.StringBuilder r2 = r2.append(r3)
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r0)
            java.lang.String r0 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r0, r10)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r0 = r0.toString()
            return r0
        Lc4:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r12)
            java.lang.StringBuilder r8 = r9.append(r8)
            java.lang.String r9 = ", topLeft="
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r0 = androidx.compose.ui.geometry.CornerRadius.m3580toStringimpl(r0)
            java.lang.StringBuilder r0 = r8.append(r0)
            java.lang.String r1 = ", topRight="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = androidx.compose.ui.geometry.CornerRadius.m3580toStringimpl(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottomRight="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = androidx.compose.ui.geometry.CornerRadius.m3580toStringimpl(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottomLeft="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = androidx.compose.ui.geometry.CornerRadius.m3580toStringimpl(r6)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
