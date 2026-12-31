package androidx.compose.foundation.content;
/* compiled from: MediaType.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/content/MediaType;", "", "representation", "", "(Ljava/lang/String;)V", "getRepresentation", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toString", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MediaType {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.content.MediaType All = null;
    public static final androidx.compose.foundation.content.MediaType.Companion Companion = null;
    private static final androidx.compose.foundation.content.MediaType HtmlText = null;
    private static final androidx.compose.foundation.content.MediaType Image = null;
    private static final androidx.compose.foundation.content.MediaType PlainText = null;
    private static final androidx.compose.foundation.content.MediaType Text = null;
    private final java.lang.String representation;

    /* compiled from: MediaType.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/content/MediaType$Companion;", "", "()V", "All", "Landroidx/compose/foundation/content/MediaType;", "getAll", "()Landroidx/compose/foundation/content/MediaType;", "HtmlText", "getHtmlText", "Image", "getImage", "PlainText", "getPlainText", "Text", "getText", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.foundation.content.MediaType getAll() {
                r1 = this;
                androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.access$getAll$cp()
                return r0
        }

        public final androidx.compose.foundation.content.MediaType getHtmlText() {
                r1 = this;
                androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.access$getHtmlText$cp()
                return r0
        }

        public final androidx.compose.foundation.content.MediaType getImage() {
                r1 = this;
                androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.access$getImage$cp()
                return r0
        }

        public final androidx.compose.foundation.content.MediaType getPlainText() {
                r1 = this;
                androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.access$getPlainText$cp()
                return r0
        }

        public final androidx.compose.foundation.content.MediaType getText() {
                r1 = this;
                androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.access$getText$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.content.MediaType$Companion r0 = new androidx.compose.foundation.content.MediaType$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.content.MediaType.Companion = r0
            androidx.compose.foundation.content.MediaType r0 = new androidx.compose.foundation.content.MediaType
            java.lang.String r1 = "text/*"
            r0.<init>(r1)
            androidx.compose.foundation.content.MediaType.Text = r0
            androidx.compose.foundation.content.MediaType r0 = new androidx.compose.foundation.content.MediaType
            java.lang.String r1 = "text/plain"
            r0.<init>(r1)
            androidx.compose.foundation.content.MediaType.PlainText = r0
            androidx.compose.foundation.content.MediaType r0 = new androidx.compose.foundation.content.MediaType
            java.lang.String r1 = "text/html"
            r0.<init>(r1)
            androidx.compose.foundation.content.MediaType.HtmlText = r0
            androidx.compose.foundation.content.MediaType r0 = new androidx.compose.foundation.content.MediaType
            java.lang.String r1 = "image/*"
            r0.<init>(r1)
            androidx.compose.foundation.content.MediaType.Image = r0
            androidx.compose.foundation.content.MediaType r0 = new androidx.compose.foundation.content.MediaType
            java.lang.String r1 = "*/*"
            r0.<init>(r1)
            androidx.compose.foundation.content.MediaType.All = r0
            return
    }

    public MediaType(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.representation = r1
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.content.MediaType access$getAll$cp() {
            androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.All
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.content.MediaType access$getHtmlText$cp() {
            androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.HtmlText
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.content.MediaType access$getImage$cp() {
            androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.Image
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.content.MediaType access$getPlainText$cp() {
            androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.PlainText
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.content.MediaType access$getText$cp() {
            androidx.compose.foundation.content.MediaType r0 = androidx.compose.foundation.content.MediaType.Text
            return r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.content.MediaType
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            java.lang.String r0 = r1.representation
            androidx.compose.foundation.content.MediaType r2 = (androidx.compose.foundation.content.MediaType) r2
            java.lang.String r2 = r2.representation
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            return r2
    }

    public final java.lang.String getRepresentation() {
            r1 = this;
            java.lang.String r0 = r1.representation
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.representation
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaType(representation='"
            r0.<init>(r1)
            java.lang.String r1 = r2.representation
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "')"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
