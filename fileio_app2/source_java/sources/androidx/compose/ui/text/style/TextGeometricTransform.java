package androidx.compose.ui.text.style;
/* compiled from: TextGeometricTransform.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/TextGeometricTransform;", "", "scaleX", "", "skewX", "(FF)V", "getScaleX", "()F", "getSkewX", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextGeometricTransform {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.style.TextGeometricTransform.Companion Companion = null;
    private static final androidx.compose.ui.text.style.TextGeometricTransform None = null;
    private final float scaleX;
    private final float skewX;

    /* compiled from: TextGeometricTransform.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/style/TextGeometricTransform$Companion;", "", "()V", "None", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "getNone$ui_text_release$annotations", "getNone$ui_text_release", "()Landroidx/compose/ui/text/style/TextGeometricTransform;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getNone$ui_text_release$annotations() {
                return
        }

        public final androidx.compose.ui.text.style.TextGeometricTransform getNone$ui_text_release() {
                r1 = this;
                androidx.compose.ui.text.style.TextGeometricTransform r0 = androidx.compose.ui.text.style.TextGeometricTransform.access$getNone$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.TextGeometricTransform$Companion r0 = new androidx.compose.ui.text.style.TextGeometricTransform$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.style.TextGeometricTransform.Companion = r0
            androidx.compose.ui.text.style.TextGeometricTransform r0 = new androidx.compose.ui.text.style.TextGeometricTransform
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.text.style.TextGeometricTransform.None = r0
            return
    }

    public TextGeometricTransform() {
            r3 = this;
            r0 = 3
            r1 = 0
            r2 = 0
            r3.<init>(r2, r2, r0, r1)
            return
    }

    public TextGeometricTransform(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.scaleX = r1
            r0.skewX = r2
            return
    }

    public /* synthetic */ TextGeometricTransform(float r1, float r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L6
            r1 = 1065353216(0x3f800000, float:1.0)
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lb
            r2 = 0
        Lb:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.TextGeometricTransform access$getNone$cp() {
            androidx.compose.ui.text.style.TextGeometricTransform r0 = androidx.compose.ui.text.style.TextGeometricTransform.None
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.style.TextGeometricTransform copy$default(androidx.compose.ui.text.style.TextGeometricTransform r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            float r1 = r0.scaleX
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            float r2 = r0.skewX
        Lc:
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.ui.text.style.TextGeometricTransform copy(float r2, float r3) {
            r1 = this;
            androidx.compose.ui.text.style.TextGeometricTransform r0 = new androidx.compose.ui.text.style.TextGeometricTransform
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.style.TextGeometricTransform
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.scaleX
            androidx.compose.ui.text.style.TextGeometricTransform r5 = (androidx.compose.ui.text.style.TextGeometricTransform) r5
            float r3 = r5.scaleX
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L1d
            float r1 = r4.skewX
            float r5 = r5.skewX
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L1d
            return r0
        L1d:
            return r2
    }

    public final float getScaleX() {
            r1 = this;
            float r0 = r1.scaleX
            return r0
    }

    public final float getSkewX() {
            r1 = this;
            float r0 = r1.skewX
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.scaleX
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.skewX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextGeometricTransform(scaleX="
            r0.<init>(r1)
            float r1 = r2.scaleX
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", skewX="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.skewX
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
