package androidx.compose.foundation.text;
/* compiled from: StringHelpers.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¨\u0006\u0007"}, d2 = {"getEmojiCompatIfLoaded", "Landroidx/emoji2/text/EmojiCompat;", "findFollowingBreak", "", "", "index", "findPrecedingBreak", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StringHelpers_androidKt {
    public static final int findFollowingBreak(java.lang.String r4, int r5) {
            androidx.emoji2.text.EmojiCompat r0 = getEmojiCompatIfLoaded()
            r1 = 0
            if (r0 == 0) goto L1e
            r2 = r4
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r0 = r0.getEmojiEnd(r2, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r0
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = -1
            if (r2 != r3) goto L1d
            goto L1e
        L1d:
            r1 = r0
        L1e:
            if (r1 == 0) goto L25
            int r4 = r1.intValue()
            return r4
        L25:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r4)
            int r4 = r0.following(r5)
            return r4
    }

    public static final int findPrecedingBreak(java.lang.String r5, int r6) {
            androidx.emoji2.text.EmojiCompat r0 = getEmojiCompatIfLoaded()
            r1 = 0
            if (r0 == 0) goto L25
            r2 = r5
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r3 = r6 + (-1)
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
            int r0 = r0.getEmojiStart(r2, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r0
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = -1
            if (r2 != r3) goto L24
            goto L25
        L24:
            r1 = r0
        L25:
            if (r1 == 0) goto L2c
            int r5 = r1.intValue()
            return r5
        L2c:
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            r0.setText(r5)
            int r5 = r0.preceding(r6)
            return r5
    }

    private static final androidx.emoji2.text.EmojiCompat getEmojiCompatIfLoaded() {
            boolean r0 = androidx.emoji2.text.EmojiCompat.isConfigured()
            r1 = 0
            if (r0 == 0) goto L13
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.get()
            int r2 = r0.getLoadState()
            r3 = 1
            if (r2 != r3) goto L13
            r1 = r0
        L13:
            return r1
    }
}
