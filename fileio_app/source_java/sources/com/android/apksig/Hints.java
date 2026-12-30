package com.android.apksig;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class Hints {
    public static final java.lang.String PIN_BYTE_RANGE_ZIP_ENTRY_NAME = "pinlist.meta";
    public static final java.lang.String PIN_HINT_ASSET_ZIP_ENTRY_NAME = "assets/com.android.hints.pins.txt";

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static final class ByteRange {
        final long end;
        final long start;

        public ByteRange(long r1, long r3) {
                r0 = this;
                r0.<init>()
                r0.start = r1
                r0.end = r3
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static final class PatternWithRange {
        final long offset;
        final java.util.regex.Pattern pattern;
        final long size;

        public PatternWithRange(java.lang.String r3) {
                r2 = this;
                r2.<init>()
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r3)
                r2.pattern = r0
                r0 = 0
                r2.offset = r0
                r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r2.size = r0
                return
        }

        public PatternWithRange(java.lang.String r2, long r3, long r5) {
                r1 = this;
                r1.<init>()
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r2)
                r1.pattern = r0
                r1.offset = r3
                r1.size = r5
                return
        }

        public com.android.apksig.Hints.ByteRange ClampToAbsoluteByteRange(com.android.apksig.Hints.ByteRange r8) {
                r7 = this;
                long r0 = r8.end
                long r2 = r8.start
                long r0 = r0 - r2
                long r2 = r7.offset
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 >= 0) goto Ld
                r0 = 0
                return r0
            Ld:
                long r0 = r8.start
                long r2 = r7.offset
                long r0 = r0 + r2
                long r2 = r8.end
                long r2 = r2 - r0
                long r4 = r7.size
                long r2 = java.lang.Math.min(r2, r4)
                com.android.apksig.Hints$ByteRange r4 = new com.android.apksig.Hints$ByteRange
                long r5 = r0 + r2
                r4.<init>(r0, r5)
                return r4
        }

        public java.util.regex.Matcher matcher(java.lang.CharSequence r2) {
                r1 = this;
                java.util.regex.Pattern r0 = r1.pattern
                java.util.regex.Matcher r0 = r0.matcher(r2)
                return r0
        }
    }

    public Hints() {
            r0 = this;
            r0.<init>()
            return
    }

    private static int clampToInt(long r4) {
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r0 = java.lang.Math.min(r4, r0)
            r2 = 0
            long r0 = java.lang.Math.max(r2, r0)
            int r0 = (int) r0
            return r0
    }

    public static byte[] encodeByteRangeList(java.util.List<com.android.apksig.Hints.ByteRange> r8) {
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            int r1 = r8.size()
            int r1 = r1 * 8
            r0.<init>(r1)
            java.io.DataOutputStream r1 = new java.io.DataOutputStream
            r1.<init>(r0)
            java.util.Iterator r2 = r8.iterator()     // Catch: java.io.IOException -> L3c
        L14:
            boolean r3 = r2.hasNext()     // Catch: java.io.IOException -> L3c
            if (r3 == 0) goto L36
            java.lang.Object r3 = r2.next()     // Catch: java.io.IOException -> L3c
            com.android.apksig.Hints$ByteRange r3 = (com.android.apksig.Hints.ByteRange) r3     // Catch: java.io.IOException -> L3c
            long r4 = r3.start     // Catch: java.io.IOException -> L3c
            int r4 = clampToInt(r4)     // Catch: java.io.IOException -> L3c
            r1.writeInt(r4)     // Catch: java.io.IOException -> L3c
            long r4 = r3.end     // Catch: java.io.IOException -> L3c
            long r6 = r3.start     // Catch: java.io.IOException -> L3c
            long r4 = r4 - r6
            int r4 = clampToInt(r4)     // Catch: java.io.IOException -> L3c
            r1.writeInt(r4)     // Catch: java.io.IOException -> L3c
            goto L14
        L36:
            byte[] r2 = r0.toByteArray()
            return r2
        L3c:
            r2 = move-exception
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.String r4 = "impossible"
            r3.<init>(r4, r2)
            throw r3
    }

    public static java.util.ArrayList<com.android.apksig.Hints.PatternWithRange> parsePinPatterns(byte[] r21) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r0
            java.lang.String r0 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L7f
            java.lang.String r2 = "UTF-8"
            r3 = r21
            r0.<init>(r3, r2)     // Catch: java.io.UnsupportedEncodingException -> L7d
            java.lang.String r2 = "\n"
            java.lang.String[] r0 = r0.split(r2)     // Catch: java.io.UnsupportedEncodingException -> L7d
            int r2 = r0.length     // Catch: java.io.UnsupportedEncodingException -> L7d
            r4 = 0
            r5 = r4
        L18:
            if (r5 >= r2) goto L7b
            r6 = r0[r5]     // Catch: java.io.UnsupportedEncodingException -> L7d
            java.lang.String r7 = "#.*"
            java.lang.String r8 = ""
            java.lang.String r7 = r6.replaceFirst(r7, r8)     // Catch: java.io.UnsupportedEncodingException -> L7d
            java.lang.String r8 = " "
            java.lang.String[] r8 = r7.split(r8)     // Catch: java.io.UnsupportedEncodingException -> L7d
            int r9 = r8.length     // Catch: java.io.UnsupportedEncodingException -> L7d
            r10 = 1
            if (r9 != r10) goto L39
            com.android.apksig.Hints$PatternWithRange r9 = new com.android.apksig.Hints$PatternWithRange     // Catch: java.io.UnsupportedEncodingException -> L7d
            r10 = r8[r4]     // Catch: java.io.UnsupportedEncodingException -> L7d
            r9.<init>(r10)     // Catch: java.io.UnsupportedEncodingException -> L7d
            r1.add(r9)     // Catch: java.io.UnsupportedEncodingException -> L7d
            goto L5e
        L39:
            int r9 = r8.length     // Catch: java.io.UnsupportedEncodingException -> L7d
            r11 = 3
            if (r9 != r11) goto L62
            r9 = r8[r10]     // Catch: java.io.UnsupportedEncodingException -> L7d
            long r9 = java.lang.Long.parseLong(r9)     // Catch: java.io.UnsupportedEncodingException -> L7d
            r11 = 2
            r11 = r8[r11]     // Catch: java.io.UnsupportedEncodingException -> L7d
            long r11 = java.lang.Long.parseLong(r11)     // Catch: java.io.UnsupportedEncodingException -> L7d
            r17 = r11
            com.android.apksig.Hints$PatternWithRange r15 = new com.android.apksig.Hints$PatternWithRange     // Catch: java.io.UnsupportedEncodingException -> L7d
            r12 = r8[r4]     // Catch: java.io.UnsupportedEncodingException -> L7d
            long r19 = r17 - r9
            r11 = r15
            r13 = r9
            r4 = r15
            r15 = r19
            r11.<init>(r12, r13, r15)     // Catch: java.io.UnsupportedEncodingException -> L7d
            r1.add(r4)     // Catch: java.io.UnsupportedEncodingException -> L7d
        L5e:
            int r5 = r5 + 1
            r4 = 0
            goto L18
        L62:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.io.UnsupportedEncodingException -> L7d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.UnsupportedEncodingException -> L7d
            r2.<init>()     // Catch: java.io.UnsupportedEncodingException -> L7d
            java.lang.String r4 = "bad pin pattern line "
            java.lang.StringBuilder r2 = r2.append(r4)     // Catch: java.io.UnsupportedEncodingException -> L7d
            java.lang.StringBuilder r2 = r2.append(r7)     // Catch: java.io.UnsupportedEncodingException -> L7d
            java.lang.String r2 = r2.toString()     // Catch: java.io.UnsupportedEncodingException -> L7d
            r0.<init>(r2)     // Catch: java.io.UnsupportedEncodingException -> L7d
            throw r0     // Catch: java.io.UnsupportedEncodingException -> L7d
        L7b:
            return r1
        L7d:
            r0 = move-exception
            goto L82
        L7f:
            r0 = move-exception
            r3 = r21
        L82:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r4 = "UTF-8 must be supported"
            r2.<init>(r4, r0)
            throw r2
    }
}
