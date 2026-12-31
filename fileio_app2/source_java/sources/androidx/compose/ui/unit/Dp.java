package androidx.compose.ui.unit;
/* compiled from: Dp.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0097\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0087\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\u001e\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0087\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u000fJ\u001b\u0010\u001c\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u000fJ\u001e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0087\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u000fJ\u001e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0087\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0011J\u000f\u0010 \u001a\u00020!H\u0017¢\u0006\u0004\b\"\u0010#J\u0016\u0010$\u001a\u00020\u0000H\u0087\nø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b%\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, d2 = {"Landroidx/compose/ui/unit/Dp;", "", "value", "", "constructor-impl", "(F)F", "getValue", "()F", "compareTo", "", "other", "compareTo-0680j_4", "(FF)I", "div", "div-0680j_4", "(FF)F", "div-u2uoSUM", "(FI)F", "equals", "", "", "equals-impl", "(FLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "(F)I", "minus", "minus-5rwHm24", "plus", "plus-5rwHm24", "times", "times-u2uoSUM", "toString", "", "toString-impl", "(F)Ljava/lang/String;", "unaryMinus", "unaryMinus-D9Ej5fM", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Dp implements java.lang.Comparable<androidx.compose.ui.unit.Dp> {
    public static final androidx.compose.ui.unit.Dp.Companion Companion = null;
    private static final float Hairline = 0.0f;
    private static final float Infinity = 0.0f;
    private static final float Unspecified = 0.0f;
    private final float value;

    /* compiled from: Dp.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007R$\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/unit/Dp$Companion;", "", "()V", "Hairline", "Landroidx/compose/ui/unit/Dp;", "getHairline-D9Ej5fM$annotations", "getHairline-D9Ej5fM", "()F", "F", "Infinity", "getInfinity-D9Ej5fM$annotations", "getInfinity-D9Ej5fM", "Unspecified", "getUnspecified-D9Ej5fM$annotations", "getUnspecified-D9Ej5fM", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getHairline-D9Ej5fM$annotations  reason: not valid java name */
        public static /* synthetic */ void m6314getHairlineD9Ej5fM$annotations() {
                return
        }

        /* renamed from: getInfinity-D9Ej5fM$annotations  reason: not valid java name */
        public static /* synthetic */ void m6315getInfinityD9Ej5fM$annotations() {
                return
        }

        /* renamed from: getUnspecified-D9Ej5fM$annotations  reason: not valid java name */
        public static /* synthetic */ void m6316getUnspecifiedD9Ej5fM$annotations() {
                return
        }

        /* renamed from: getHairline-D9Ej5fM  reason: not valid java name */
        public final float m6317getHairlineD9Ej5fM() {
                r1 = this;
                float r0 = androidx.compose.ui.unit.Dp.access$getHairline$cp()
                return r0
        }

        /* renamed from: getInfinity-D9Ej5fM  reason: not valid java name */
        public final float m6318getInfinityD9Ej5fM() {
                r1 = this;
                float r0 = androidx.compose.ui.unit.Dp.access$getInfinity$cp()
                return r0
        }

        /* renamed from: getUnspecified-D9Ej5fM  reason: not valid java name */
        public final float m6319getUnspecifiedD9Ej5fM() {
                r1 = this;
                float r0 = androidx.compose.ui.unit.Dp.access$getUnspecified$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.unit.Dp$Companion r0 = new androidx.compose.ui.unit.Dp$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.unit.Dp.Companion = r0
            r0 = 0
            float r0 = m6299constructorimpl(r0)
            androidx.compose.ui.unit.Dp.Hairline = r0
            r0 = 2139095040(0x7f800000, float:Infinity)
            float r0 = m6299constructorimpl(r0)
            androidx.compose.ui.unit.Dp.Infinity = r0
            r0 = 2143289344(0x7fc00000, float:NaN)
            float r0 = m6299constructorimpl(r0)
            androidx.compose.ui.unit.Dp.Unspecified = r0
            return
    }

    private /* synthetic */ Dp(float r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ float access$getHairline$cp() {
            float r0 = androidx.compose.ui.unit.Dp.Hairline
            return r0
    }

    public static final /* synthetic */ float access$getInfinity$cp() {
            float r0 = androidx.compose.ui.unit.Dp.Infinity
            return r0
    }

    public static final /* synthetic */ float access$getUnspecified$cp() {
            float r0 = androidx.compose.ui.unit.Dp.Unspecified
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.unit.Dp m6297boximpl(float r1) {
            androidx.compose.ui.unit.Dp r0 = new androidx.compose.ui.unit.Dp
            r0.<init>(r1)
            return r0
    }

    /* renamed from: compareTo-0680j_4  reason: not valid java name */
    public static int m6298compareTo0680j_4(float r0, float r1) {
            int r0 = java.lang.Float.compare(r0, r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static float m6299constructorimpl(float r0) {
            return r0
    }

    /* renamed from: div-0680j_4  reason: not valid java name */
    public static final float m6300div0680j_4(float r0, float r1) {
            float r0 = r0 / r1
            return r0
    }

    /* renamed from: div-u2uoSUM  reason: not valid java name */
    public static final float m6301divu2uoSUM(float r0, float r1) {
            float r0 = r0 / r1
            float r0 = m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: div-u2uoSUM  reason: not valid java name */
    public static final float m6302divu2uoSUM(float r0, int r1) {
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6303equalsimpl(float r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.unit.Dp
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.unit.Dp r3 = (androidx.compose.ui.unit.Dp) r3
            float r3 = r3.m6313unboximpl()
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 == 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6304equalsimpl0(float r0, float r1) {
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
    public static int m6305hashCodeimpl(float r0) {
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    /* renamed from: minus-5rwHm24  reason: not valid java name */
    public static final float m6306minus5rwHm24(float r0, float r1) {
            float r0 = r0 - r1
            float r0 = m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: plus-5rwHm24  reason: not valid java name */
    public static final float m6307plus5rwHm24(float r0, float r1) {
            float r0 = r0 + r1
            float r0 = m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: times-u2uoSUM  reason: not valid java name */
    public static final float m6308timesu2uoSUM(float r0, float r1) {
            float r0 = r0 * r1
            float r0 = m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: times-u2uoSUM  reason: not valid java name */
    public static final float m6309timesu2uoSUM(float r0, int r1) {
            float r1 = (float) r1
            float r0 = r0 * r1
            float r0 = m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6310toStringimpl(float r1) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 == 0) goto L9
            java.lang.String r1 = "Dp.Unspecified"
            goto L1c
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r0 = ".dp"
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
        L1c:
            return r1
    }

    /* renamed from: unaryMinus-D9Ej5fM  reason: not valid java name */
    public static final float m6311unaryMinusD9Ej5fM(float r0) {
            float r0 = -r0
            float r0 = m6299constructorimpl(r0)
            return r0
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(androidx.compose.ui.unit.Dp r1) {
            r0 = this;
            androidx.compose.ui.unit.Dp r1 = (androidx.compose.ui.unit.Dp) r1
            float r1 = r1.m6313unboximpl()
            int r1 = r0.m6312compareTo0680j_4(r1)
            return r1
    }

    /* renamed from: compareTo-0680j_4  reason: not valid java name */
    public int m6312compareTo0680j_4(float r2) {
            r1 = this;
            float r0 = r1.value
            int r2 = m6298compareTo0680j_4(r0, r2)
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            float r0 = r1.value
            boolean r2 = m6303equalsimpl(r0, r2)
            return r2
    }

    public final float getValue() {
            r1 = this;
            float r0 = r1.value
            return r0
    }

    public int hashCode() {
            r1 = this;
            float r0 = r1.value
            int r0 = m6305hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            float r0 = r1.value
            java.lang.String r0 = m6310toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ float m6313unboximpl() {
            r1 = this;
            float r0 = r1.value
            return r0
    }
}
