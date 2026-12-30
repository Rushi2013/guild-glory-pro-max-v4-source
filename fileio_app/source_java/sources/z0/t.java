package z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t {
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof z0.t
            if (r1 != 0) goto La
            r3 = 0
            return r3
        La:
            z0.t r3 = (z0.t) r3
            r3.getClass()
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            int r1 = java.lang.Boolean.hashCode(r0)
            int r1 = r1 * 31
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "PlatformParagraphStyle(includeFontPadding=false, emojiSupportMatch=EmojiSupportMatch.Default)"
            return r0
    }
}
