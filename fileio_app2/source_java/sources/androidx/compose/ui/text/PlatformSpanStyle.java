package androidx.compose.ui.text;
/* compiled from: AndroidTextStyle.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/PlatformSpanStyle;", "", "()V", "equals", "", "other", "hashCode", "", "merge", "toString", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformSpanStyle {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.PlatformSpanStyle.Companion Companion = null;
    private static final androidx.compose.ui.text.PlatformSpanStyle Default = null;

    /* compiled from: AndroidTextStyle.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/PlatformSpanStyle$Companion;", "", "()V", "Default", "Landroidx/compose/ui/text/PlatformSpanStyle;", "getDefault", "()Landroidx/compose/ui/text/PlatformSpanStyle;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.text.PlatformSpanStyle getDefault() {
                r1 = this;
                androidx.compose.ui.text.PlatformSpanStyle r0 = androidx.compose.ui.text.PlatformSpanStyle.access$getDefault$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.PlatformSpanStyle$Companion r0 = new androidx.compose.ui.text.PlatformSpanStyle$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.PlatformSpanStyle.Companion = r0
            androidx.compose.ui.text.PlatformSpanStyle r0 = new androidx.compose.ui.text.PlatformSpanStyle
            r0.<init>()
            androidx.compose.ui.text.PlatformSpanStyle.Default = r0
            return
    }

    public PlatformSpanStyle() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.PlatformSpanStyle access$getDefault$cp() {
            androidx.compose.ui.text.PlatformSpanStyle r0 = androidx.compose.ui.text.PlatformSpanStyle.Default
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r2 = r2 instanceof androidx.compose.ui.text.PlatformSpanStyle
            if (r2 != 0) goto La
            r2 = 0
            return r2
        La:
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = super.hashCode()
            return r0
    }

    public final androidx.compose.ui.text.PlatformSpanStyle merge(androidx.compose.ui.text.PlatformSpanStyle r1) {
            r0 = this;
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "PlatformSpanStyle()"
            return r0
    }
}
