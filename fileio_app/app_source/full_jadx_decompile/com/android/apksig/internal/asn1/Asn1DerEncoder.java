package com.android.apksig.internal.asn1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class Asn1DerEncoder {
    public static final com.android.apksig.internal.asn1.Asn1OpaqueObject ASN1_DER_NULL = null;

    /* renamed from: com.android.apksig.internal.asn1.Asn1DerEncoder$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$asn1$Asn1Tagging = null;
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$asn1$Asn1Type = null;

        static {
                com.android.apksig.internal.asn1.Asn1Tagging[] r0 = com.android.apksig.internal.asn1.Asn1Tagging.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Tagging = r0
                r0 = 1
                int[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Tagging     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.internal.asn1.Asn1Tagging r2 = com.android.apksig.internal.asn1.Asn1Tagging.NORMAL     // Catch: java.lang.NoSuchFieldError -> L15
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r1[r2] = r0     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r1 = move-exception
            L16:
                r1 = 2
                int[] r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Tagging     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.internal.asn1.Asn1Tagging r3 = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r2 = move-exception
            L23:
                r2 = 3
                int[] r3 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Tagging     // Catch: java.lang.NoSuchFieldError -> L2f
                com.android.apksig.internal.asn1.Asn1Tagging r4 = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT     // Catch: java.lang.NoSuchFieldError -> L2f
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2f
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L2f
                goto L30
            L2f:
                r3 = move-exception
            L30:
                com.android.apksig.internal.asn1.Asn1Type[] r3 = com.android.apksig.internal.asn1.Asn1Type.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type = r3
                int[] r3 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L44
                com.android.apksig.internal.asn1.Asn1Type r4 = com.android.apksig.internal.asn1.Asn1Type.CHOICE     // Catch: java.lang.NoSuchFieldError -> L44
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r3[r4] = r0     // Catch: java.lang.NoSuchFieldError -> L44
                goto L45
            L44:
                r0 = move-exception
            L45:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L50
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE     // Catch: java.lang.NoSuchFieldError -> L50
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L50
                goto L51
            L50:
                r0 = move-exception
            L51:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L5c
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.UNENCODED_CONTAINER     // Catch: java.lang.NoSuchFieldError -> L5c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5c
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5c
                goto L5d
            L5c:
                r0 = move-exception
            L5d:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L69
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.OCTET_STRING     // Catch: java.lang.NoSuchFieldError -> L69
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L69
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L69
                goto L6a
            L69:
                r0 = move-exception
            L6a:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L76
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.BIT_STRING     // Catch: java.lang.NoSuchFieldError -> L76
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L76
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L76
                goto L77
            L76:
                r0 = move-exception
            L77:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L83
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.INTEGER     // Catch: java.lang.NoSuchFieldError -> L83
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L83
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L83
                goto L84
            L83:
                r0 = move-exception
            L84:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L90
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> L90
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L90
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L90
                goto L91
            L90:
                r0 = move-exception
            L91:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L9e
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.UTC_TIME     // Catch: java.lang.NoSuchFieldError -> L9e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L9e
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L9e
                goto L9f
            L9e:
                r0 = move-exception
            L9f:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> Lac
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.GENERALIZED_TIME     // Catch: java.lang.NoSuchFieldError -> Lac
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lac
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lac
                goto Lad
            Lac:
                r0 = move-exception
            Lad:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> Lba
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER     // Catch: java.lang.NoSuchFieldError -> Lba
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lba
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lba
                goto Lbb
            Lba:
                r0 = move-exception
            Lbb:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> Lc8
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.SET_OF     // Catch: java.lang.NoSuchFieldError -> Lc8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc8
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc8
                goto Lc9
            Lc8:
                r0 = move-exception
            Lc9:
                int[] r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> Ld6
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE_OF     // Catch: java.lang.NoSuchFieldError -> Ld6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld6
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ld6
                goto Ld7
            Ld6:
                r0 = move-exception
            Ld7:
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class AnnotatedField {
        private final com.android.apksig.internal.asn1.Asn1Field mAnnotation;
        private final com.android.apksig.internal.asn1.Asn1Type mDataType;
        private final int mDerTagClass;
        private final int mDerTagNumber;
        private final com.android.apksig.internal.asn1.Asn1Type mElementDataType;
        private final java.lang.reflect.Field mField;
        private final java.lang.Object mObject;
        private final boolean mOptional;
        private final com.android.apksig.internal.asn1.Asn1TagClass mTagClass;
        private final com.android.apksig.internal.asn1.Asn1Tagging mTagging;

        public AnnotatedField(java.lang.Object r6, java.lang.reflect.Field r7, com.android.apksig.internal.asn1.Asn1Field r8) throws com.android.apksig.internal.asn1.Asn1EncodingException {
                r5 = this;
                r5.<init>()
                r5.mObject = r6
                r5.mField = r7
                r5.mAnnotation = r8
                com.android.apksig.internal.asn1.Asn1Type r0 = r8.type()
                r5.mDataType = r0
                com.android.apksig.internal.asn1.Asn1Type r0 = r8.elementType()
                r5.mElementDataType = r0
                com.android.apksig.internal.asn1.Asn1TagClass r0 = r8.cls()
                com.android.apksig.internal.asn1.Asn1TagClass r1 = com.android.apksig.internal.asn1.Asn1TagClass.AUTOMATIC
                r2 = -1
                if (r0 != r1) goto L29
                int r1 = r8.tagNumber()
                if (r1 == r2) goto L27
                com.android.apksig.internal.asn1.Asn1TagClass r0 = com.android.apksig.internal.asn1.Asn1TagClass.CONTEXT_SPECIFIC
                goto L29
            L27:
                com.android.apksig.internal.asn1.Asn1TagClass r0 = com.android.apksig.internal.asn1.Asn1TagClass.UNIVERSAL
            L29:
                r5.mTagClass = r0
                com.android.apksig.internal.asn1.Asn1TagClass r1 = r5.mTagClass
                int r1 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagClass(r1)
                r5.mDerTagClass = r1
                int r1 = r8.tagNumber()
                if (r1 == r2) goto L3e
                int r1 = r8.tagNumber()
                goto L53
            L3e:
                com.android.apksig.internal.asn1.Asn1Type r1 = r5.mDataType
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.CHOICE
                if (r1 == r3) goto L52
                com.android.apksig.internal.asn1.Asn1Type r1 = r5.mDataType
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.ANY
                if (r1 != r3) goto L4b
                goto L52
            L4b:
                com.android.apksig.internal.asn1.Asn1Type r1 = r5.mDataType
                int r1 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagNumber(r1)
                goto L53
            L52:
                r1 = -1
            L53:
                r5.mDerTagNumber = r1
                com.android.apksig.internal.asn1.Asn1Tagging r3 = r8.tagging()
                r5.mTagging = r3
                com.android.apksig.internal.asn1.Asn1Tagging r3 = r5.mTagging
                com.android.apksig.internal.asn1.Asn1Tagging r4 = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT
                if (r3 == r4) goto L67
                com.android.apksig.internal.asn1.Asn1Tagging r3 = r5.mTagging
                com.android.apksig.internal.asn1.Asn1Tagging r4 = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT
                if (r3 != r4) goto L6d
            L67:
                int r3 = r8.tagNumber()
                if (r3 == r2) goto L74
            L6d:
                boolean r2 = r8.optional()
                r5.mOptional = r2
                return
            L74:
                com.android.apksig.internal.asn1.Asn1EncodingException r2 = new com.android.apksig.internal.asn1.Asn1EncodingException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "Tag number must be specified when tagging mode is "
                java.lang.StringBuilder r3 = r3.append(r4)
                com.android.apksig.internal.asn1.Asn1Tagging r4 = r5.mTagging
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
        }

        public com.android.apksig.internal.asn1.Asn1Field getAnnotation() {
                r1 = this;
                com.android.apksig.internal.asn1.Asn1Field r0 = r1.mAnnotation
                return r0
        }

        public java.lang.reflect.Field getField() {
                r1 = this;
                java.lang.reflect.Field r0 = r1.mField
                return r0
        }

        public byte[] toDer() throws com.android.apksig.internal.asn1.Asn1EncodingException {
                r7 = this;
                java.lang.Object r0 = r7.mObject
                java.lang.reflect.Field r1 = r7.mField
                java.lang.Object r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$100(r0, r1)
                if (r0 != 0) goto L18
                boolean r1 = r7.mOptional
                if (r1 == 0) goto L10
                r1 = 0
                return r1
            L10:
                com.android.apksig.internal.asn1.Asn1EncodingException r1 = new com.android.apksig.internal.asn1.Asn1EncodingException
                java.lang.String r2 = "Required field not set"
                r1.<init>(r2)
                throw r1
            L18:
                com.android.apksig.internal.asn1.Asn1Type r1 = r7.mDataType
                com.android.apksig.internal.asn1.Asn1Type r2 = r7.mElementDataType
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.JavaToDerConverter.toDer(r0, r1, r2)
                int[] r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Tagging
                com.android.apksig.internal.asn1.Asn1Tagging r3 = r7.mTagging
                int r3 = r3.ordinal()
                r2 = r2[r3]
                r3 = 0
                switch(r2) {
                    case 1: goto L9d;
                    case 2: goto L8f;
                    case 3: goto L49;
                    default: goto L2e;
                }
            L2e:
                java.lang.RuntimeException r2 = new java.lang.RuntimeException
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "Unknown tagging mode: "
                java.lang.StringBuilder r3 = r3.append(r4)
                com.android.apksig.internal.asn1.Asn1Tagging r4 = r7.mTagging
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            L49:
                r2 = r1[r3]
                int r2 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagNumber(r2)
                r4 = 31
                if (r2 == r4) goto L87
                int r5 = r7.mDerTagNumber
                if (r5 >= r4) goto L6c
                r4 = r1[r3]
                int r5 = r7.mDerTagNumber
                byte r4 = com.android.apksig.internal.asn1.ber.BerEncoding.setTagNumber(r4, r5)
                r1[r3] = r4
                r4 = r1[r3]
                int r5 = r7.mDerTagClass
                byte r4 = com.android.apksig.internal.asn1.ber.BerEncoding.setTagClass(r4, r5)
                r1[r3] = r4
                return r1
            L6c:
                com.android.apksig.internal.asn1.Asn1EncodingException r3 = new com.android.apksig.internal.asn1.Asn1EncodingException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Unsupported high tag number: "
                java.lang.StringBuilder r4 = r4.append(r5)
                int r5 = r7.mDerTagNumber
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                throw r3
            L87:
                com.android.apksig.internal.asn1.Asn1EncodingException r3 = new com.android.apksig.internal.asn1.Asn1EncodingException
                java.lang.String r4 = "High-tag-number form not supported"
                r3.<init>(r4)
                throw r3
            L8f:
                int r2 = r7.mDerTagClass
                int r4 = r7.mDerTagNumber
                r5 = 1
                byte[][] r6 = new byte[r5]
                r6[r3] = r1
                byte[] r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$200(r2, r5, r4, r6)
                return r2
            L9d:
                return r1
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class ByteArrayLexicographicComparator implements java.util.Comparator<byte[]> {
        private static final com.android.apksig.internal.asn1.Asn1DerEncoder.ByteArrayLexicographicComparator INSTANCE = null;

        static {
                com.android.apksig.internal.asn1.Asn1DerEncoder$ByteArrayLexicographicComparator r0 = new com.android.apksig.internal.asn1.Asn1DerEncoder$ByteArrayLexicographicComparator
                r0.<init>()
                com.android.apksig.internal.asn1.Asn1DerEncoder.ByteArrayLexicographicComparator.INSTANCE = r0
                return
        }

        private ByteArrayLexicographicComparator() {
                r0 = this;
                r0.<init>()
                return
        }

        static /* synthetic */ com.android.apksig.internal.asn1.Asn1DerEncoder.ByteArrayLexicographicComparator access$000() {
                com.android.apksig.internal.asn1.Asn1DerEncoder$ByteArrayLexicographicComparator r0 = com.android.apksig.internal.asn1.Asn1DerEncoder.ByteArrayLexicographicComparator.INSTANCE
                return r0
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(byte[] r1, byte[] r2) {
                r0 = this;
                byte[] r1 = (byte[]) r1
                byte[] r2 = (byte[]) r2
                int r1 = r0.compare2(r1, r2)
                return r1
        }

        /* renamed from: compare  reason: avoid collision after fix types in other method */
        public int compare2(byte[] r5, byte[] r6) {
                r4 = this;
                int r0 = r5.length
                int r1 = r6.length
                int r0 = java.lang.Math.min(r0, r1)
                r1 = 0
            L7:
                if (r1 >= r0) goto L18
                r2 = r5[r1]
                r2 = r2 & 255(0xff, float:3.57E-43)
                r3 = r6[r1]
                r3 = r3 & 255(0xff, float:3.57E-43)
                int r2 = r2 - r3
                if (r2 == 0) goto L15
                return r2
            L15:
                int r1 = r1 + 1
                goto L7
            L18:
                int r1 = r5.length
                int r2 = r6.length
                int r1 = r1 - r2
                return r1
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class JavaToDerConverter {
        private JavaToDerConverter() {
                r0 = this;
                r0.<init>()
                return
        }

        public static byte[] toDer(java.lang.Object r6, com.android.apksig.internal.asn1.Asn1Type r7, com.android.apksig.internal.asn1.Asn1Type r8) throws com.android.apksig.internal.asn1.Asn1EncodingException {
                java.lang.Class r0 = r6.getClass()
                java.lang.Class<com.android.apksig.internal.asn1.Asn1OpaqueObject> r1 = com.android.apksig.internal.asn1.Asn1OpaqueObject.class
                boolean r1 = r1.equals(r0)
                if (r1 == 0) goto L1d
                r1 = r6
                com.android.apksig.internal.asn1.Asn1OpaqueObject r1 = (com.android.apksig.internal.asn1.Asn1OpaqueObject) r1
                java.nio.ByteBuffer r1 = r1.getEncoded()
                int r2 = r1.remaining()
                byte[] r2 = new byte[r2]
                r1.get(r2)
                return r2
            L1d:
                if (r7 == 0) goto L129
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.ANY
                if (r7 != r1) goto L25
                goto L129
            L25:
                int[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type
                int r2 = r7.ordinal()
                r1 = r1[r2]
                r2 = 1
                r3 = 0
                switch(r1) {
                    case 1: goto Leb;
                    case 2: goto Ld4;
                    case 3: goto L32;
                    case 4: goto La5;
                    case 5: goto La5;
                    case 6: goto L79;
                    case 7: goto L69;
                    case 8: goto L50;
                    case 9: goto L50;
                    case 10: goto L44;
                    case 11: goto L3c;
                    case 12: goto L34;
                    default: goto L32;
                }
            L32:
                goto L102
            L34:
                r1 = r6
                java.util.Collection r1 = (java.util.Collection) r1
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$1100(r1, r8)
                return r1
            L3c:
                r1 = r6
                java.util.Collection r1 = (java.util.Collection) r1
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$1000(r1, r8)
                return r1
            L44:
                boolean r1 = r6 instanceof java.lang.String
                if (r1 == 0) goto L102
                r1 = r6
                java.lang.String r1 = (java.lang.String) r1
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$700(r1)
                return r1
            L50:
                boolean r1 = r6 instanceof java.lang.String
                if (r1 == 0) goto L102
            L55:
                int r1 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagNumber(r7)
                byte[][] r2 = new byte[r2]
                r4 = r6
                java.lang.String r4 = (java.lang.String) r4
                byte[] r4 = r4.getBytes()
                r2[r3] = r4
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$200(r3, r3, r1, r2)
                return r1
            L69:
                boolean r1 = r6 instanceof java.lang.Boolean
                if (r1 == 0) goto L102
                r1 = r6
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$600(r1)
                return r1
            L79:
                boolean r1 = r6 instanceof java.lang.Integer
                if (r1 == 0) goto L89
                r1 = r6
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r1 = r1.intValue()
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$300(r1)
                return r1
            L89:
                boolean r1 = r6 instanceof java.lang.Long
                if (r1 == 0) goto L99
                r1 = r6
                java.lang.Long r1 = (java.lang.Long) r1
                long r1 = r1.longValue()
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$400(r1)
                return r1
            L99:
                boolean r1 = r6 instanceof java.math.BigInteger
                if (r1 == 0) goto L102
                r1 = r6
                java.math.BigInteger r1 = (java.math.BigInteger) r1
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$500(r1)
                return r1
            La5:
                r1 = 0
                boolean r4 = r6 instanceof java.nio.ByteBuffer
                if (r4 == 0) goto Lbb
                r4 = r6
                java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
                int r5 = r4.remaining()
                byte[] r1 = new byte[r5]
                java.nio.ByteBuffer r5 = r4.slice()
                r5.get(r1)
                goto Lc3
            Lbb:
                boolean r4 = r6 instanceof byte[]
                if (r4 == 0) goto Lc3
                r1 = r6
                byte[] r1 = (byte[]) r1
                goto Lc4
            Lc3:
            Lc4:
                if (r1 == 0) goto L102
            Lc7:
                int r4 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagNumber(r7)
                byte[][] r2 = new byte[r2]
                r2[r3] = r1
                byte[] r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$200(r3, r3, r4, r2)
                return r2
            Ld4:
                java.lang.Class<com.android.apksig.internal.asn1.Asn1Class> r1 = com.android.apksig.internal.asn1.Asn1Class.class
                java.lang.annotation.Annotation r1 = r0.getDeclaredAnnotation(r1)
                com.android.apksig.internal.asn1.Asn1Class r1 = (com.android.apksig.internal.asn1.Asn1Class) r1
                if (r1 == 0) goto L102
                com.android.apksig.internal.asn1.Asn1Type r2 = r1.type()
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE
                if (r2 != r3) goto L102
                byte[] r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$800(r6)
                return r2
            Leb:
                java.lang.Class<com.android.apksig.internal.asn1.Asn1Class> r1 = com.android.apksig.internal.asn1.Asn1Class.class
                java.lang.annotation.Annotation r1 = r0.getDeclaredAnnotation(r1)
                com.android.apksig.internal.asn1.Asn1Class r1 = (com.android.apksig.internal.asn1.Asn1Class) r1
                if (r1 == 0) goto L102
                com.android.apksig.internal.asn1.Asn1Type r2 = r1.type()
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.CHOICE
                if (r2 != r3) goto L102
                byte[] r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.access$900(r6)
                return r2
            L102:
                com.android.apksig.internal.asn1.Asn1EncodingException r1 = new com.android.apksig.internal.asn1.Asn1EncodingException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Unsupported conversion: "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r3 = r0.getName()
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r3 = " to ASN.1 "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r2 = r2.append(r7)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            L129:
                byte[] r1 = com.android.apksig.internal.asn1.Asn1DerEncoder.encode(r6)
                return r1
        }
    }

    static {
            com.android.apksig.internal.asn1.Asn1OpaqueObject r0 = new com.android.apksig.internal.asn1.Asn1OpaqueObject
            r1 = 2
            byte[] r1 = new byte[r1]
            r1 = {x000e: FILL_ARRAY_DATA  , data: [5, 0} // fill-array
            r0.<init>(r1)
            com.android.apksig.internal.asn1.Asn1DerEncoder.ASN1_DER_NULL = r0
            return
    }

    private Asn1DerEncoder() {
            r0 = this;
            r0.<init>()
            return
    }

    static /* synthetic */ java.lang.Object access$100(java.lang.Object r1, java.lang.reflect.Field r2) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            java.lang.Object r0 = getMemberFieldValue(r1, r2)
            return r0
    }

    static /* synthetic */ byte[] access$1000(java.util.Collection r1, com.android.apksig.internal.asn1.Asn1Type r2) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            byte[] r0 = toSetOf(r1, r2)
            return r0
    }

    static /* synthetic */ byte[] access$1100(java.util.Collection r1, com.android.apksig.internal.asn1.Asn1Type r2) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            byte[] r0 = toSequenceOf(r1, r2)
            return r0
    }

    static /* synthetic */ byte[] access$200(int r1, boolean r2, int r3, byte[][] r4) {
            byte[] r0 = createTag(r1, r2, r3, r4)
            return r0
    }

    static /* synthetic */ byte[] access$300(int r1) {
            byte[] r0 = toInteger(r1)
            return r0
    }

    static /* synthetic */ byte[] access$400(long r1) {
            byte[] r0 = toInteger(r1)
            return r0
    }

    static /* synthetic */ byte[] access$500(java.math.BigInteger r1) {
            byte[] r0 = toInteger(r1)
            return r0
    }

    static /* synthetic */ byte[] access$600(boolean r1) {
            byte[] r0 = toBoolean(r1)
            return r0
    }

    static /* synthetic */ byte[] access$700(java.lang.String r1) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            byte[] r0 = toOid(r1)
            return r0
    }

    static /* synthetic */ byte[] access$800(java.lang.Object r1) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            byte[] r0 = toSequence(r1)
            return r0
    }

    static /* synthetic */ byte[] access$900(java.lang.Object r1) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            byte[] r0 = toChoice(r1)
            return r0
    }

    private static byte[] createTag(int r11, boolean r12, int r13, byte[]... r14) {
            r0 = 31
            if (r13 >= r0) goto Lb3
            int r0 = r11 << 6
            r1 = 0
            if (r12 == 0) goto Lc
            r2 = 32
            goto Ld
        Lc:
            r2 = r1
        Ld:
            r0 = r0 | r2
            r0 = r0 | r13
            byte r0 = (byte) r0
            r2 = 0
            int r3 = r14.length
            r4 = r1
        L13:
            if (r4 >= r3) goto L1c
            r5 = r14[r4]
            int r6 = r5.length
            int r2 = r2 + r6
            int r4 = r4 + 1
            goto L13
        L1c:
            r3 = 128(0x80, float:1.8E-43)
            r4 = 1
            if (r2 >= r3) goto L2d
            r3 = 2
            int r5 = r3 + r2
            byte[] r5 = new byte[r5]
            r5[r1] = r0
            byte r6 = (byte) r2
            r5[r4] = r6
            goto La3
        L2d:
            r3 = 2
            r5 = 255(0xff, float:3.57E-43)
            if (r2 > r5) goto L41
            r5 = 3
            int r6 = r5 + r2
            byte[] r6 = new byte[r6]
            r7 = -127(0xffffffffffffff81, float:NaN)
            r6[r4] = r7
            byte r4 = (byte) r2
            r6[r3] = r4
            r3 = r5
            r5 = r6
            goto La1
        L41:
            r6 = 65535(0xffff, float:9.1834E-41)
            r7 = 3
            if (r2 > r6) goto L5d
            r5 = 4
            int r6 = r5 + r2
            byte[] r6 = new byte[r6]
            r8 = -126(0xffffffffffffff82, float:NaN)
            r6[r4] = r8
            int r4 = r2 >> 8
            byte r4 = (byte) r4
            r6[r3] = r4
            r3 = r2 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r6[r7] = r3
            r3 = r5
            r5 = r6
            goto La1
        L5d:
            r6 = 16777215(0xffffff, float:2.3509886E-38)
            r8 = 4
            if (r2 > r6) goto L7f
            r6 = 5
            int r9 = r6 + r2
            byte[] r9 = new byte[r9]
            r10 = -125(0xffffffffffffff83, float:NaN)
            r9[r4] = r10
            int r4 = r2 >> 16
            byte r4 = (byte) r4
            r9[r3] = r4
            int r3 = r2 >> 8
            r3 = r3 & r5
            byte r3 = (byte) r3
            r9[r7] = r3
            r3 = r2 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r9[r8] = r3
            r3 = r6
            r5 = r9
            goto La1
        L7f:
            r6 = 6
            int r9 = r6 + r2
            byte[] r9 = new byte[r9]
            r10 = -124(0xffffffffffffff84, float:NaN)
            r9[r4] = r10
            int r4 = r2 >> 24
            byte r4 = (byte) r4
            r9[r3] = r4
            int r3 = r2 >> 16
            r3 = r3 & r5
            byte r3 = (byte) r3
            r9[r7] = r3
            int r3 = r2 >> 8
            r3 = r3 & r5
            byte r3 = (byte) r3
            r9[r8] = r3
            r3 = r2 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r4 = 5
            r9[r4] = r3
            r3 = r6
            r5 = r9
        La1:
            r5[r1] = r0
        La3:
            int r4 = r14.length
            r6 = r1
        La5:
            if (r6 >= r4) goto Lb2
            r7 = r14[r6]
            int r8 = r7.length
            java.lang.System.arraycopy(r7, r1, r5, r3, r8)
            int r8 = r7.length
            int r3 = r3 + r8
            int r6 = r6 + 1
            goto La5
        Lb2:
            return r5
        Lb3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "High tag numbers not supported: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r13)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static byte[] encode(java.lang.Object r6) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            java.lang.Class r0 = r6.getClass()
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Class> r1 = com.android.apksig.internal.asn1.Asn1Class.class
            java.lang.annotation.Annotation r1 = r0.getDeclaredAnnotation(r1)
            com.android.apksig.internal.asn1.Asn1Class r1 = (com.android.apksig.internal.asn1.Asn1Class) r1
            if (r1 == 0) goto L46
            com.android.apksig.internal.asn1.Asn1Type r2 = r1.type()
            int[] r3 = com.android.apksig.internal.asn1.Asn1DerEncoder.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type
            int r4 = r2.ordinal()
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L41;
                case 2: goto L3c;
                case 3: goto L36;
                default: goto L1d;
            }
        L1d:
            com.android.apksig.internal.asn1.Asn1EncodingException r3 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unsupported container type: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L36:
            r3 = 1
            byte[] r3 = toSequence(r6, r3)
            return r3
        L3c:
            byte[] r3 = toSequence(r6)
            return r3
        L41:
            byte[] r3 = toChoice(r6)
            return r3
        L46:
            com.android.apksig.internal.asn1.Asn1EncodingException r2 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r0.getName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = " not annotated with "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Class> r4 = com.android.apksig.internal.asn1.Asn1Class.class
            java.lang.String r4 = r4.getName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    private static java.util.List<com.android.apksig.internal.asn1.Asn1DerEncoder.AnnotatedField> getAnnotatedFields(java.lang.Object r10) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            java.lang.Class r0 = r10.getClass()
            java.lang.reflect.Field[] r1 = r0.getDeclaredFields()
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.length
            r2.<init>(r3)
            int r3 = r1.length
            r4 = 0
        L10:
            if (r4 >= r3) goto L94
            r5 = r1[r4]
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Field> r6 = com.android.apksig.internal.asn1.Asn1Field.class
            java.lang.annotation.Annotation r6 = r5.getDeclaredAnnotation(r6)
            com.android.apksig.internal.asn1.Asn1Field r6 = (com.android.apksig.internal.asn1.Asn1Field) r6
            if (r6 != 0) goto L1f
            goto L34
        L1f:
            int r7 = r5.getModifiers()
            boolean r7 = java.lang.reflect.Modifier.isStatic(r7)
            java.lang.String r8 = "."
            if (r7 != 0) goto L61
            com.android.apksig.internal.asn1.Asn1DerEncoder$AnnotatedField r7 = new com.android.apksig.internal.asn1.Asn1DerEncoder$AnnotatedField     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L37
            r7.<init>(r10, r5, r6)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L37
            r2.add(r7)
        L34:
            int r4 = r4 + 1
            goto L10
        L37:
            r3 = move-exception
            com.android.apksig.internal.asn1.Asn1EncodingException r4 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "Invalid ASN.1 annotation on "
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.String r9 = r0.getName()
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = r5.getName()
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r4.<init>(r7, r3)
            throw r4
        L61:
            com.android.apksig.internal.asn1.Asn1EncodingException r3 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Field> r7 = com.android.apksig.internal.asn1.Asn1Field.class
            java.lang.String r7 = r7.getName()
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r7 = " used on a static field: "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r7 = r0.getName()
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.String r7 = r5.getName()
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L94:
            return r2
    }

    private static java.lang.Object getMemberFieldValue(java.lang.Object r4, java.lang.reflect.Field r5) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            java.lang.Object r0 = r5.get(r4)     // Catch: java.lang.ReflectiveOperationException -> L5
            return r0
        L5:
            r0 = move-exception
            com.android.apksig.internal.asn1.Asn1EncodingException r1 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Failed to read "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.Class r3 = r4.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "."
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = r5.getName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
    }

    static /* synthetic */ int lambda$toSequence$0(com.android.apksig.internal.asn1.Asn1DerEncoder.AnnotatedField r2, com.android.apksig.internal.asn1.Asn1DerEncoder.AnnotatedField r3) {
            com.android.apksig.internal.asn1.Asn1Field r0 = r2.getAnnotation()
            int r0 = r0.index()
            com.android.apksig.internal.asn1.Asn1Field r1 = r3.getAnnotation()
            int r1 = r1.index()
            int r0 = r0 - r1
            return r0
    }

    private static byte[] toBoolean(boolean r4) {
            r0 = 1
            byte[] r1 = new byte[r0]
            r2 = 0
            if (r4 != 0) goto L9
            r1[r2] = r2
            goto Lb
        L9:
            r1[r2] = r0
        Lb:
            byte[][] r3 = new byte[r0]
            r3[r2] = r1
            byte[] r0 = createTag(r2, r2, r0, r3)
            return r0
    }

    private static byte[] toChoice(java.lang.Object r8) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            java.lang.Class r0 = r8.getClass()
            java.util.List r1 = getAnnotatedFields(r8)
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L93
            r2 = 0
            java.util.Iterator r3 = r1.iterator()
        L13:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L6f
            java.lang.Object r4 = r3.next()
            com.android.apksig.internal.asn1.Asn1DerEncoder$AnnotatedField r4 = (com.android.apksig.internal.asn1.Asn1DerEncoder.AnnotatedField) r4
            java.lang.reflect.Field r5 = r4.getField()
            java.lang.Object r5 = getMemberFieldValue(r8, r5)
            if (r5 == 0) goto L6e
            if (r2 != 0) goto L2d
            r2 = r4
            goto L6e
        L2d:
            com.android.apksig.internal.asn1.Asn1EncodingException r3 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Multiple non-null fields in CHOICE class "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = r0.getName()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = ": "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.reflect.Field r7 = r2.getField()
            java.lang.String r7 = r7.getName()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = ", "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.reflect.Field r7 = r4.getField()
            java.lang.String r7 = r7.getName()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r3.<init>(r6)
            throw r3
        L6e:
            goto L13
        L6f:
            if (r2 == 0) goto L76
            byte[] r3 = r2.toDer()
            return r3
        L76:
            com.android.apksig.internal.asn1.Asn1EncodingException r3 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "No non-null fields in CHOICE class "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = r0.getName()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L93:
            com.android.apksig.internal.asn1.Asn1EncodingException r2 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "No fields annotated with "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Field> r4 = com.android.apksig.internal.asn1.Asn1Field.class
            java.lang.String r4 = r4.getName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = " in CHOICE class "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r0.getName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    private static byte[] toInteger(int r2) {
            long r0 = (long) r2
            byte[] r0 = toInteger(r0)
            return r0
    }

    private static byte[] toInteger(long r1) {
            java.math.BigInteger r0 = java.math.BigInteger.valueOf(r1)
            byte[] r0 = toInteger(r0)
            return r0
    }

    private static byte[] toInteger(java.math.BigInteger r3) {
            r0 = 1
            byte[][] r0 = new byte[r0]
            byte[] r1 = r3.toByteArray()
            r2 = 0
            r0[r2] = r1
            r1 = 2
            byte[] r0 = createTag(r2, r2, r1, r0)
            return r0
    }

    private static byte[] toOid(java.lang.String r14) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            java.lang.String r0 = "Node #"
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            java.lang.String r2 = "\\."
            java.lang.String[] r2 = r14.split(r2)
            int r3 = r2.length
            r4 = 2
            if (r3 < r4) goto L17e
            r3 = 0
            r4 = r2[r3]     // Catch: java.lang.NumberFormatException -> L162
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L162
            r5 = 6
            if (r4 > r5) goto L149
            if (r4 < 0) goto L149
            r6 = 1
            r7 = r2[r6]     // Catch: java.lang.NumberFormatException -> L12d
            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.NumberFormatException -> L12d
            r8 = 40
            if (r7 >= r8) goto L114
            if (r7 < 0) goto L114
            int r8 = r4 * 40
            int r8 = r8 + r7
            r9 = 255(0xff, float:3.57E-43)
            if (r8 > r9) goto Lf1
            r1.write(r8)
            r9 = 2
        L37:
            int r10 = r2.length
            if (r9 >= r10) goto Le4
            r10 = r2[r9]
            int r11 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.NumberFormatException -> Lc0
            if (r11 < 0) goto L9b
            r12 = 127(0x7f, float:1.78E-43)
            if (r11 > r12) goto L4b
            r1.write(r11)
            goto L75
        L4b:
            r13 = 16384(0x4000, float:2.2959E-41)
            if (r11 >= r13) goto L5c
            int r12 = r11 >> 7
            r12 = r12 | 128(0x80, float:1.8E-43)
            r1.write(r12)
            r12 = r11 & 127(0x7f, float:1.78E-43)
            r1.write(r12)
            goto L75
        L5c:
            r13 = 2097152(0x200000, float:2.938736E-39)
            if (r11 >= r13) goto L78
            int r13 = r11 >> 14
            r13 = r13 | 128(0x80, float:1.8E-43)
            r1.write(r13)
            int r13 = r11 >> 7
            r12 = r12 & r13
            r12 = r12 | 128(0x80, float:1.8E-43)
            r1.write(r12)
            r12 = r11 & 127(0x7f, float:1.78E-43)
            r1.write(r12)
        L75:
            int r9 = r9 + 1
            goto L37
        L78:
            com.android.apksig.internal.asn1.Asn1EncodingException r3 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r0 = r5.append(r0)
            int r5 = r9 + 1
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = " too large: "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
        L9b:
            com.android.apksig.internal.asn1.Asn1EncodingException r0 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Invalid value for node #"
            java.lang.StringBuilder r3 = r3.append(r5)
            int r5 = r9 + 1
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r5 = ": "
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r11)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        Lc0:
            r3 = move-exception
            com.android.apksig.internal.asn1.Asn1EncodingException r5 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r0 = r6.append(r0)
            int r6 = r9 + 1
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r6 = " not numeric: "
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        Le4:
            byte[][] r0 = new byte[r6]
            byte[] r6 = r1.toByteArray()
            r0[r3] = r6
            byte[] r0 = createTag(r3, r3, r5, r0)
            return r0
        Lf1:
            com.android.apksig.internal.asn1.Asn1EncodingException r0 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "First two nodes out of range: "
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r5 = "."
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L114:
            com.android.apksig.internal.asn1.Asn1EncodingException r0 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Invalid value for node #2: "
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L12d:
            r0 = move-exception
            com.android.apksig.internal.asn1.Asn1EncodingException r3 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "Node #2 not numeric: "
            java.lang.StringBuilder r5 = r5.append(r7)
            r6 = r2[r6]
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r3.<init>(r5)
            throw r3
        L149:
            com.android.apksig.internal.asn1.Asn1EncodingException r0 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Invalid value for node #1: "
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L162:
            r0 = move-exception
            com.android.apksig.internal.asn1.Asn1EncodingException r4 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Node #1 not numeric: "
            java.lang.StringBuilder r5 = r5.append(r6)
            r3 = r2[r3]
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L17e:
            com.android.apksig.internal.asn1.Asn1EncodingException r0 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "OBJECT IDENTIFIER must contain at least two nodes: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r14)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private static byte[] toSequence(java.lang.Object r1) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            r0 = 0
            byte[] r0 = toSequence(r1, r0)
            return r0
    }

    private static byte[] toSequence(java.lang.Object r10, boolean r11) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            java.lang.Class r0 = r10.getClass()
            java.util.List r1 = getAnnotatedFields(r10)
            com.android.apksig.internal.asn1.Asn1DerEncoder$$ExternalSyntheticLambda0 r2 = new com.android.apksig.internal.asn1.Asn1DerEncoder$$ExternalSyntheticLambda0
            r2.<init>()
            java.util.Collections.sort(r1, r2)
            int r2 = r1.size()
            java.lang.String r3 = "."
            r4 = 1
            if (r2 <= r4) goto L80
            r2 = 0
            java.util.Iterator r5 = r1.iterator()
        L1e:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L80
            java.lang.Object r6 = r5.next()
            com.android.apksig.internal.asn1.Asn1DerEncoder$AnnotatedField r6 = (com.android.apksig.internal.asn1.Asn1DerEncoder.AnnotatedField) r6
            if (r2 == 0) goto L7e
            com.android.apksig.internal.asn1.Asn1Field r7 = r2.getAnnotation()
            int r7 = r7.index()
            com.android.apksig.internal.asn1.Asn1Field r8 = r6.getAnnotation()
            int r8 = r8.index()
            if (r7 == r8) goto L3f
            goto L7e
        L3f:
            com.android.apksig.internal.asn1.Asn1EncodingException r4 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "Fields have the same index: "
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.String r7 = r0.getName()
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.reflect.Field r5 = r2.getField()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r5 = " and ."
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.reflect.Field r5 = r6.getField()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L7e:
            r2 = r6
            goto L1e
        L80:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r5 = r1.size()
            r2.<init>(r5)
            r5 = 0
            java.util.Iterator r6 = r1.iterator()
        L8e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Ld5
            java.lang.Object r7 = r6.next()
            com.android.apksig.internal.asn1.Asn1DerEncoder$AnnotatedField r7 = (com.android.apksig.internal.asn1.Asn1DerEncoder.AnnotatedField) r7
            byte[] r8 = r7.toDer()     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> La7
            if (r8 == 0) goto La6
            r2.add(r8)
            int r9 = r8.length
            int r5 = r5 + r9
        La6:
            goto L8e
        La7:
            r4 = move-exception
            com.android.apksig.internal.asn1.Asn1EncodingException r6 = new com.android.apksig.internal.asn1.Asn1EncodingException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Failed to encode "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r9 = r0.getName()
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r3 = r8.append(r3)
            java.lang.reflect.Field r8 = r7.getField()
            java.lang.String r8 = r8.getName()
            java.lang.StringBuilder r3 = r3.append(r8)
            java.lang.String r3 = r3.toString()
            r6.<init>(r3, r4)
            throw r6
        Ld5:
            r3 = 0
            if (r11 == 0) goto Lf3
            byte[] r4 = new byte[r5]
            r6 = 0
            java.util.Iterator r7 = r2.iterator()
        Ldf:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lf2
            java.lang.Object r8 = r7.next()
            byte[] r8 = (byte[]) r8
            int r9 = r8.length
            java.lang.System.arraycopy(r8, r3, r4, r6, r9)
            int r9 = r8.length
            int r6 = r6 + r9
            goto Ldf
        Lf2:
            return r4
        Lf3:
            byte[][] r6 = new byte[r3]
            java.lang.Object[] r6 = r2.toArray(r6)
            byte[][] r6 = (byte[][]) r6
            r7 = 16
            byte[] r3 = createTag(r3, r4, r7, r6)
            return r3
    }

    private static byte[] toSequenceOf(java.util.Collection<?> r1, com.android.apksig.internal.asn1.Asn1Type r2) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            r0 = 0
            byte[] r0 = toSequenceOrSetOf(r1, r2, r0)
            return r0
    }

    private static byte[] toSequenceOrSetOf(java.util.Collection<?> r5, com.android.apksig.internal.asn1.Asn1Type r6, boolean r7) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.size()
            r0.<init>(r1)
            java.util.Iterator r1 = r5.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r1.next()
            r3 = 0
            byte[] r3 = com.android.apksig.internal.asn1.Asn1DerEncoder.JavaToDerConverter.toDer(r2, r6, r3)
            r0.add(r3)
            goto Ld
        L20:
            r1 = 1
            if (r7 == 0) goto L33
            int r2 = r0.size()
            if (r2 <= r1) goto L30
            com.android.apksig.internal.asn1.Asn1DerEncoder$ByteArrayLexicographicComparator r2 = com.android.apksig.internal.asn1.Asn1DerEncoder.ByteArrayLexicographicComparator.access$000()
            java.util.Collections.sort(r0, r2)
        L30:
            r2 = 17
            goto L35
        L33:
            r2 = 16
        L35:
            r3 = 0
            byte[][] r4 = new byte[r3]
            java.lang.Object[] r4 = r0.toArray(r4)
            byte[][] r4 = (byte[][]) r4
            byte[] r1 = createTag(r3, r1, r2, r4)
            return r1
    }

    private static byte[] toSetOf(java.util.Collection<?> r1, com.android.apksig.internal.asn1.Asn1Type r2) throws com.android.apksig.internal.asn1.Asn1EncodingException {
            r0 = 1
            byte[] r0 = toSequenceOrSetOf(r1, r2, r0)
            return r0
    }
}
