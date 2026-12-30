package com.android.apksig.internal.apk.v1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public enum DigestAlgorithm extends java.lang.Enum<com.android.apksig.internal.apk.v1.DigestAlgorithm> {
    private static final /* synthetic */ com.android.apksig.internal.apk.v1.DigestAlgorithm[] $VALUES = null;
    public static java.util.Comparator<com.android.apksig.internal.apk.v1.DigestAlgorithm> BY_STRENGTH_COMPARATOR;
    public static final com.android.apksig.internal.apk.v1.DigestAlgorithm SHA1 = null;
    public static final com.android.apksig.internal.apk.v1.DigestAlgorithm SHA256 = null;
    private final java.lang.String mJcaMessageDigestAlgorithm;

    /* renamed from: com.android.apksig.internal.apk.v1.DigestAlgorithm$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm = null;

        static {
                com.android.apksig.internal.apk.v1.DigestAlgorithm[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.internal.apk.v1.DigestAlgorithm.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm = r0
                int[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA1     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r0 = move-exception
            L16:
                int[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA256     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r0 = move-exception
            L23:
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class StrengthComparator implements java.util.Comparator<com.android.apksig.internal.apk.v1.DigestAlgorithm> {
        private StrengthComparator() {
                r0 = this;
                r0.<init>()
                return
        }

        /* synthetic */ StrengthComparator(com.android.apksig.internal.apk.v1.DigestAlgorithm.AnonymousClass1 r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: compare  reason: avoid collision after fix types in other method */
        public int compare2(com.android.apksig.internal.apk.v1.DigestAlgorithm r5, com.android.apksig.internal.apk.v1.DigestAlgorithm r6) {
                r4 = this;
                int[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm
                int r1 = r5.ordinal()
                r0 = r0[r1]
                r1 = 0
                java.lang.String r2 = "Unsupported algorithm: "
                switch(r0) {
                    case 1: goto L4a;
                    case 2: goto L25;
                    default: goto Le;
                }
            Le:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r1 = r1.append(r5)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L25:
                int[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm
                int r3 = r6.ordinal()
                r0 = r0[r3]
                switch(r0) {
                    case 1: goto L48;
                    case 2: goto L47;
                    default: goto L30;
                }
            L30:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r1 = r1.append(r6)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L47:
                return r1
            L48:
                r0 = 1
                return r0
            L4a:
                int[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$v1$DigestAlgorithm
                int r3 = r6.ordinal()
                r0 = r0[r3]
                switch(r0) {
                    case 1: goto L6e;
                    case 2: goto L6c;
                    default: goto L55;
                }
            L55:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r1 = r1.append(r6)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L6c:
                r0 = -1
                return r0
            L6e:
                return r1
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.android.apksig.internal.apk.v1.DigestAlgorithm r1, com.android.apksig.internal.apk.v1.DigestAlgorithm r2) {
                r0 = this;
                com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = (com.android.apksig.internal.apk.v1.DigestAlgorithm) r1
                com.android.apksig.internal.apk.v1.DigestAlgorithm r2 = (com.android.apksig.internal.apk.v1.DigestAlgorithm) r2
                int r1 = r0.compare2(r1, r2)
                return r1
        }
    }

    private static /* synthetic */ com.android.apksig.internal.apk.v1.DigestAlgorithm[] $values() {
            com.android.apksig.internal.apk.v1.DigestAlgorithm r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA1
            com.android.apksig.internal.apk.v1.DigestAlgorithm r1 = com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA256
            com.android.apksig.internal.apk.v1.DigestAlgorithm[] r0 = new com.android.apksig.internal.apk.v1.DigestAlgorithm[]{r0, r1}
            return r0
    }

    static {
            com.android.apksig.internal.apk.v1.DigestAlgorithm r0 = new com.android.apksig.internal.apk.v1.DigestAlgorithm
            r1 = 0
            java.lang.String r2 = "SHA-1"
            java.lang.String r3 = "SHA1"
            r0.<init>(r3, r1, r2)
            com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA1 = r0
            com.android.apksig.internal.apk.v1.DigestAlgorithm r0 = new com.android.apksig.internal.apk.v1.DigestAlgorithm
            r1 = 1
            java.lang.String r2 = "SHA-256"
            java.lang.String r3 = "SHA256"
            r0.<init>(r3, r1, r2)
            com.android.apksig.internal.apk.v1.DigestAlgorithm.SHA256 = r0
            com.android.apksig.internal.apk.v1.DigestAlgorithm[] r0 = $values()
            com.android.apksig.internal.apk.v1.DigestAlgorithm.$VALUES = r0
            com.android.apksig.internal.apk.v1.DigestAlgorithm$StrengthComparator r0 = new com.android.apksig.internal.apk.v1.DigestAlgorithm$StrengthComparator
            r1 = 0
            r0.<init>(r1)
            com.android.apksig.internal.apk.v1.DigestAlgorithm.BY_STRENGTH_COMPARATOR = r0
            return
    }

    DigestAlgorithm(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.mJcaMessageDigestAlgorithm = r3
            return
    }

    public static com.android.apksig.internal.apk.v1.DigestAlgorithm valueOf(java.lang.String r1) {
            java.lang.Class<com.android.apksig.internal.apk.v1.DigestAlgorithm> r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.class
            java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
            com.android.apksig.internal.apk.v1.DigestAlgorithm r0 = (com.android.apksig.internal.apk.v1.DigestAlgorithm) r0
            return r0
    }

    public static com.android.apksig.internal.apk.v1.DigestAlgorithm[] values() {
            com.android.apksig.internal.apk.v1.DigestAlgorithm[] r0 = com.android.apksig.internal.apk.v1.DigestAlgorithm.$VALUES
            java.lang.Object r0 = r0.clone()
            com.android.apksig.internal.apk.v1.DigestAlgorithm[] r0 = (com.android.apksig.internal.apk.v1.DigestAlgorithm[]) r0
            return r0
    }

    java.lang.String getJcaMessageDigestAlgorithm() {
            r1 = this;
            java.lang.String r0 = r1.mJcaMessageDigestAlgorithm
            return r0
    }
}
