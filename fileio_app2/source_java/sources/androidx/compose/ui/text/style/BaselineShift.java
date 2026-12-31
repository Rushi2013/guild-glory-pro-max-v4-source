package androidx.compose.ui.text.style;
/* compiled from: BaselineShift.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/style/BaselineShift;", "", "multiplier", "", "constructor-impl", "(F)F", "getMultiplier", "()F", "equals", "", "other", "equals-impl", "(FLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(F)I", "toString", "", "toString-impl", "(F)Ljava/lang/String;", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BaselineShift {
    public static final androidx.compose.ui.text.style.BaselineShift.Companion Companion = null;
    private static final float None = 0.0f;
    private static final float Subscript = 0.0f;
    private static final float Superscript = 0.0f;
    private final float multiplier;

    /* compiled from: BaselineShift.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R$\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\u0007R$\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/style/BaselineShift$Companion;", "", "()V", "None", "Landroidx/compose/ui/text/style/BaselineShift;", "getNone-y9eOQZs$annotations", "getNone-y9eOQZs", "()F", "F", "Subscript", "getSubscript-y9eOQZs$annotations", "getSubscript-y9eOQZs", "Superscript", "getSuperscript-y9eOQZs$annotations", "getSuperscript-y9eOQZs", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getNone-y9eOQZs$annotations  reason: not valid java name */
        public static /* synthetic */ void m6079getNoney9eOQZs$annotations() {
                return
        }

        /* renamed from: getSubscript-y9eOQZs$annotations  reason: not valid java name */
        public static /* synthetic */ void m6080getSubscripty9eOQZs$annotations() {
                return
        }

        /* renamed from: getSuperscript-y9eOQZs$annotations  reason: not valid java name */
        public static /* synthetic */ void m6081getSuperscripty9eOQZs$annotations() {
                return
        }

        /* renamed from: getNone-y9eOQZs  reason: not valid java name */
        public final float m6082getNoney9eOQZs() {
                r1 = this;
                float r0 = androidx.compose.ui.text.style.BaselineShift.access$getNone$cp()
                return r0
        }

        /* renamed from: getSubscript-y9eOQZs  reason: not valid java name */
        public final float m6083getSubscripty9eOQZs() {
                r1 = this;
                float r0 = androidx.compose.ui.text.style.BaselineShift.access$getSubscript$cp()
                return r0
        }

        /* renamed from: getSuperscript-y9eOQZs  reason: not valid java name */
        public final float m6084getSuperscripty9eOQZs() {
                r1 = this;
                float r0 = androidx.compose.ui.text.style.BaselineShift.access$getSuperscript$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.BaselineShift$Companion r0 = new androidx.compose.ui.text.style.BaselineShift$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.BaselineShift.Companion = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r0 = m6073constructorimpl(r0)
            androidx.compose.ui.text.style.BaselineShift.Superscript = r0
            r0 = -1090519040(0xffffffffbf000000, float:-0.5)
            float r0 = m6073constructorimpl(r0)
            androidx.compose.ui.text.style.BaselineShift.Subscript = r0
            r0 = 0
            float r0 = m6073constructorimpl(r0)
            androidx.compose.ui.text.style.BaselineShift.None = r0
            return
    }

    private /* synthetic */ BaselineShift(float r1) {
            r0 = this;
            r0.<init>()
            r0.multiplier = r1
            return
    }

    public static final /* synthetic */ float access$getNone$cp() {
            float r0 = androidx.compose.ui.text.style.BaselineShift.None
            return r0
    }

    public static final /* synthetic */ float access$getSubscript$cp() {
            float r0 = androidx.compose.ui.text.style.BaselineShift.Subscript
            return r0
    }

    public static final /* synthetic */ float access$getSuperscript$cp() {
            float r0 = androidx.compose.ui.text.style.BaselineShift.Superscript
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.style.BaselineShift m6072boximpl(float r1) {
            androidx.compose.ui.text.style.BaselineShift r0 = new androidx.compose.ui.text.style.BaselineShift
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static float m6073constructorimpl(float r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m6074equalsimpl(float r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.text.style.BaselineShift
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.style.BaselineShift r3 = (androidx.compose.ui.text.style.BaselineShift) r3
            float r3 = r3.m6078unboximpl()
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 == 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m6075equalsimpl0(float r0, float r1) {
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
    public static int m6076hashCodeimpl(float r0) {
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m6077toStringimpl(float r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BaselineShift(multiplier="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            float r0 = r1.multiplier
            boolean r2 = m6074equalsimpl(r0, r2)
            return r2
    }

    public final float getMultiplier() {
            r1 = this;
            float r0 = r1.multiplier
            return r0
    }

    public int hashCode() {
            r1 = this;
            float r0 = r1.multiplier
            int r0 = m6076hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            float r0 = r1.multiplier
            java.lang.String r0 = m6077toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ float m6078unboximpl() {
            r1 = this;
            float r0 = r1.multiplier
            return r0
    }
}
