package androidx.compose.ui.graphics;
/* compiled from: Shadow.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0010\u0012\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0010\u0012\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/graphics/Shadow;", "", "color", "Landroidx/compose/ui/graphics/Color;", "offset", "Landroidx/compose/ui/geometry/Offset;", "blurRadius", "", "(JJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBlurRadius$annotations", "()V", "getBlurRadius", "()F", "getColor-0d7_KjU$annotations", "getColor-0d7_KjU", "()J", "J", "getOffset-F1C5BW0$annotations", "getOffset-F1C5BW0", "copy", "copy-qcb84PM", "(JJF)Landroidx/compose/ui/graphics/Shadow;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Shadow {
    public static final androidx.compose.ui.graphics.Shadow.Companion Companion = null;
    private static final androidx.compose.ui.graphics.Shadow None = null;
    private final float blurRadius;
    private final long color;
    private final long offset;

    /* compiled from: Shadow.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/Shadow$Companion;", "", "()V", "None", "Landroidx/compose/ui/graphics/Shadow;", "getNone$annotations", "getNone", "()Landroidx/compose/ui/graphics/Shadow;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getNone$annotations() {
                return
        }

        public final androidx.compose.ui.graphics.Shadow getNone() {
                r1 = this;
                androidx.compose.ui.graphics.Shadow r0 = androidx.compose.ui.graphics.Shadow.access$getNone$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.Shadow$Companion r0 = new androidx.compose.ui.graphics.Shadow$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.Shadow.Companion = r0
            androidx.compose.ui.graphics.Shadow r0 = new androidx.compose.ui.graphics.Shadow
            r8 = 7
            r9 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r2 = r0
            r2.<init>(r3, r5, r7, r8, r9)
            androidx.compose.ui.graphics.Shadow.None = r0
            return
    }

    private Shadow(long r1, long r3, float r5) {
            r0 = this;
            r0.<init>()
            r0.color = r1
            r0.offset = r3
            r0.blurRadius = r5
            return
    }

    public /* synthetic */ Shadow(long r8, long r10, float r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 1
            if (r14 == 0) goto Ld
            r8 = 4278190080(0xff000000, double:2.113706745E-314)
            long r8 = androidx.compose.ui.graphics.ColorKt.Color(r8)
        Ld:
            r1 = r8
            r8 = r13 & 2
            if (r8 == 0) goto L18
            androidx.compose.ui.geometry.Offset$Companion r8 = androidx.compose.ui.geometry.Offset.Companion
            long r10 = r8.m3615getZeroF1C5BW0()
        L18:
            r3 = r10
            r8 = r13 & 4
            if (r8 == 0) goto L1e
            r12 = 0
        L1e:
            r5 = r12
            r6 = 0
            r0 = r7
            r0.<init>(r1, r3, r5, r6)
            return
    }

    public /* synthetic */ Shadow(long r1, long r3, float r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r3, r5)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.Shadow access$getNone$cp() {
            androidx.compose.ui.graphics.Shadow r0 = androidx.compose.ui.graphics.Shadow.None
            return r0
    }

    /* renamed from: copy-qcb84PM$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.graphics.Shadow m4161copyqcb84PM$default(androidx.compose.ui.graphics.Shadow r6, long r7, long r9, float r11, int r12, java.lang.Object r13) {
            r13 = r12 & 1
            if (r13 == 0) goto L6
            long r7 = r6.color
        L6:
            r1 = r7
            r7 = r12 & 2
            if (r7 == 0) goto Ld
            long r9 = r6.offset
        Ld:
            r3 = r9
            r7 = r12 & 4
            if (r7 == 0) goto L14
            float r11 = r6.blurRadius
        L14:
            r5 = r11
            r0 = r6
            androidx.compose.ui.graphics.Shadow r6 = r0.m4164copyqcb84PM(r1, r3, r5)
            return r6
    }

    public static /* synthetic */ void getBlurRadius$annotations() {
            return
    }

    /* renamed from: getColor-0d7_KjU$annotations  reason: not valid java name */
    public static /* synthetic */ void m4162getColor0d7_KjU$annotations() {
            return
    }

    /* renamed from: getOffset-F1C5BW0$annotations  reason: not valid java name */
    public static /* synthetic */ void m4163getOffsetF1C5BW0$annotations() {
            return
    }

    /* renamed from: copy-qcb84PM  reason: not valid java name */
    public final androidx.compose.ui.graphics.Shadow m4164copyqcb84PM(long r9, long r11, float r13) {
            r8 = this;
            androidx.compose.ui.graphics.Shadow r7 = new androidx.compose.ui.graphics.Shadow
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
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.Shadow
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            long r3 = r7.color
            androidx.compose.ui.graphics.Shadow r8 = (androidx.compose.ui.graphics.Shadow) r8
            long r5 = r8.color
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.offset
            long r5 = r8.offset
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            float r1 = r7.blurRadius
            float r8 = r8.blurRadius
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 != 0) goto L2b
            return r0
        L2b:
            return r2
    }

    public final float getBlurRadius() {
            r1 = this;
            float r0 = r1.blurRadius
            return r0
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m4165getColor0d7_KjU() {
            r2 = this;
            long r0 = r2.color
            return r0
    }

    /* renamed from: getOffset-F1C5BW0  reason: not valid java name */
    public final long m4166getOffsetF1C5BW0() {
            r2 = this;
            long r0 = r2.offset
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.color
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.offset
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r3.blurRadius
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Shadow(color="
            r0.<init>(r1)
            long r1 = r3.color
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", offset="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.offset
            java.lang.String r1 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", blurRadius="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r3.blurRadius
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
