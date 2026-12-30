package com.android.apksig.internal.asn1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class Asn1BerParser {

    /* renamed from: com.android.apksig.internal.asn1.Asn1BerParser$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$asn1$Asn1Type = null;

        static {
                com.android.apksig.internal.asn1.Asn1Type[] r0 = com.android.apksig.internal.asn1.Asn1Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type = r0
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.CHOICE     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r0 = move-exception
            L16:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r0 = move-exception
            L23:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L2f
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.UNENCODED_CONTAINER     // Catch: java.lang.NoSuchFieldError -> L2f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2f
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2f
                goto L30
            L2f:
                r0 = move-exception
            L30:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L3c
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.SET_OF     // Catch: java.lang.NoSuchFieldError -> L3c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3c
                goto L3d
            L3c:
                r0 = move-exception
            L3d:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L49
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE_OF     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
                goto L4a
            L49:
                r0 = move-exception
            L4a:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L56
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.INTEGER     // Catch: java.lang.NoSuchFieldError -> L56
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L56
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L56
                goto L57
            L56:
                r0 = move-exception
            L57:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L63
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.OBJECT_IDENTIFIER     // Catch: java.lang.NoSuchFieldError -> L63
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L63
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L63
                goto L64
            L63:
                r0 = move-exception
            L64:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L71
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.UTC_TIME     // Catch: java.lang.NoSuchFieldError -> L71
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L71
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L71
                goto L72
            L71:
                r0 = move-exception
            L72:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L7f
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.GENERALIZED_TIME     // Catch: java.lang.NoSuchFieldError -> L7f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7f
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L7f
                goto L80
            L7f:
                r0 = move-exception
            L80:
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.NoSuchFieldError -> L8d
                com.android.apksig.internal.asn1.Asn1Type r1 = com.android.apksig.internal.asn1.Asn1Type.BOOLEAN     // Catch: java.lang.NoSuchFieldError -> L8d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8d
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8d
                goto L8e
            L8d:
                r0 = move-exception
            L8e:
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class AnnotatedField {
        private final com.android.apksig.internal.asn1.Asn1Field mAnnotation;
        private final int mBerTagClass;
        private final int mBerTagNumber;
        private final com.android.apksig.internal.asn1.Asn1Type mDataType;
        private final java.lang.reflect.Field mField;
        private final boolean mOptional;
        private final com.android.apksig.internal.asn1.Asn1TagClass mTagClass;
        private final com.android.apksig.internal.asn1.Asn1Tagging mTagging;

        public AnnotatedField(java.lang.reflect.Field r6, com.android.apksig.internal.asn1.Asn1Field r7) throws com.android.apksig.internal.asn1.Asn1DecodingException {
                r5 = this;
                r5.<init>()
                r5.mField = r6
                r5.mAnnotation = r7
                com.android.apksig.internal.asn1.Asn1Type r0 = r7.type()
                r5.mDataType = r0
                com.android.apksig.internal.asn1.Asn1TagClass r0 = r7.cls()
                com.android.apksig.internal.asn1.Asn1TagClass r1 = com.android.apksig.internal.asn1.Asn1TagClass.AUTOMATIC
                r2 = -1
                if (r0 != r1) goto L21
                int r1 = r7.tagNumber()
                if (r1 == r2) goto L1f
                com.android.apksig.internal.asn1.Asn1TagClass r0 = com.android.apksig.internal.asn1.Asn1TagClass.CONTEXT_SPECIFIC
                goto L21
            L1f:
                com.android.apksig.internal.asn1.Asn1TagClass r0 = com.android.apksig.internal.asn1.Asn1TagClass.UNIVERSAL
            L21:
                r5.mTagClass = r0
                com.android.apksig.internal.asn1.Asn1TagClass r1 = r5.mTagClass
                int r1 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagClass(r1)
                r5.mBerTagClass = r1
                int r1 = r7.tagNumber()
                if (r1 == r2) goto L36
                int r1 = r7.tagNumber()
                goto L4b
            L36:
                com.android.apksig.internal.asn1.Asn1Type r1 = r5.mDataType
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.CHOICE
                if (r1 == r3) goto L4a
                com.android.apksig.internal.asn1.Asn1Type r1 = r5.mDataType
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.ANY
                if (r1 != r3) goto L43
                goto L4a
            L43:
                com.android.apksig.internal.asn1.Asn1Type r1 = r5.mDataType
                int r1 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagNumber(r1)
                goto L4b
            L4a:
                r1 = -1
            L4b:
                r5.mBerTagNumber = r1
                com.android.apksig.internal.asn1.Asn1Tagging r3 = r7.tagging()
                r5.mTagging = r3
                com.android.apksig.internal.asn1.Asn1Tagging r3 = r5.mTagging
                com.android.apksig.internal.asn1.Asn1Tagging r4 = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT
                if (r3 == r4) goto L5f
                com.android.apksig.internal.asn1.Asn1Tagging r3 = r5.mTagging
                com.android.apksig.internal.asn1.Asn1Tagging r4 = com.android.apksig.internal.asn1.Asn1Tagging.IMPLICIT
                if (r3 != r4) goto L65
            L5f:
                int r3 = r7.tagNumber()
                if (r3 == r2) goto L6c
            L65:
                boolean r2 = r7.optional()
                r5.mOptional = r2
                return
            L6c:
                com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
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

        public int getBerTagClass() {
                r1 = this;
                int r0 = r1.mBerTagClass
                return r0
        }

        public int getBerTagNumber() {
                r1 = this;
                int r0 = r1.mBerTagNumber
                return r0
        }

        public java.lang.reflect.Field getField() {
                r1 = this;
                java.lang.reflect.Field r0 = r1.mField
                return r0
        }

        public boolean isOptional() {
                r1 = this;
                boolean r0 = r1.mOptional
                return r0
        }

        public void setValueFrom(com.android.apksig.internal.asn1.ber.BerDataValue r8, java.lang.Object r9) throws com.android.apksig.internal.asn1.Asn1DecodingException {
                r7 = this;
                int r0 = r8.getTagClass()
                int r1 = r7.mBerTagNumber
                r2 = -1
                java.lang.String r3 = ", but found "
                if (r1 == r2) goto L45
                int r1 = r8.getTagNumber()
                int r2 = r7.mBerTagClass
                if (r0 != r2) goto L18
                int r2 = r7.mBerTagNumber
                if (r1 != r2) goto L18
                goto L49
            L18:
                com.android.apksig.internal.asn1.Asn1BerParser$Asn1UnexpectedTagException r2 = new com.android.apksig.internal.asn1.Asn1BerParser$Asn1UnexpectedTagException
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Tag mismatch. Expected: "
                java.lang.StringBuilder r4 = r4.append(r5)
                int r5 = r7.mBerTagClass
                int r6 = r7.mBerTagNumber
                java.lang.String r5 = com.android.apksig.internal.asn1.ber.BerEncoding.tagClassAndNumberToString(r5, r6)
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.StringBuilder r3 = r4.append(r3)
                java.lang.String r4 = com.android.apksig.internal.asn1.ber.BerEncoding.tagClassAndNumberToString(r0, r1)
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
            L45:
                int r1 = r7.mBerTagClass
                if (r0 != r1) goto L6a
            L49:
                com.android.apksig.internal.asn1.Asn1Tagging r1 = r7.mTagging
                com.android.apksig.internal.asn1.Asn1Tagging r2 = com.android.apksig.internal.asn1.Asn1Tagging.EXPLICIT
                if (r1 != r2) goto L62
                com.android.apksig.internal.asn1.ber.BerDataValueReader r1 = r8.contentsReader()     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L59
                com.android.apksig.internal.asn1.ber.BerDataValue r1 = r1.readDataValue()     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L59
                r8 = r1
                goto L62
            L59:
                r1 = move-exception
                com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
                java.lang.String r3 = "Failed to read contents of EXPLICIT data value"
                r2.<init>(r3, r1)
                throw r2
            L62:
                java.lang.reflect.Field r1 = r7.mField
                com.android.apksig.internal.asn1.Asn1Type r2 = r7.mDataType
                com.android.apksig.internal.asn1.Asn1BerParser.BerToJavaConverter.setFieldValue(r9, r1, r2, r8)
                return
            L6a:
                com.android.apksig.internal.asn1.Asn1BerParser$Asn1UnexpectedTagException r1 = new com.android.apksig.internal.asn1.Asn1BerParser$Asn1UnexpectedTagException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r4 = "Tag mismatch. Expected class: "
                java.lang.StringBuilder r2 = r2.append(r4)
                int r4 = r7.mBerTagClass
                java.lang.String r4 = com.android.apksig.internal.asn1.ber.BerEncoding.tagClassToString(r4)
                java.lang.StringBuilder r2 = r2.append(r4)
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r3 = com.android.apksig.internal.asn1.ber.BerEncoding.tagClassToString(r0)
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static class Asn1UnexpectedTagException extends com.android.apksig.internal.asn1.Asn1DecodingException {
        private static final long serialVersionUID = 1;

        public Asn1UnexpectedTagException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    private static final class BerToJavaConverter {
        private static final byte[] EMPTY_BYTE_ARRAY = null;

        static {
                r0 = 0
                byte[] r0 = new byte[r0]
                com.android.apksig.internal.asn1.Asn1BerParser.BerToJavaConverter.EMPTY_BYTE_ARRAY = r0
                return
        }

        private BerToJavaConverter() {
                r0 = this;
                r0.<init>()
                return
        }

        public static <T> T convert(com.android.apksig.internal.asn1.Asn1Type r4, com.android.apksig.internal.asn1.ber.BerDataValue r5, java.lang.Class<T> r6) throws com.android.apksig.internal.asn1.Asn1DecodingException {
                java.lang.Class<java.nio.ByteBuffer> r0 = java.nio.ByteBuffer.class
                boolean r0 = r0.equals(r6)
                if (r0 == 0) goto Ld
                java.nio.ByteBuffer r0 = r5.getEncodedContents()
                return r0
            Ld:
                java.lang.Class<byte[]> r0 = byte[].class
                boolean r0 = r0.equals(r6)
                if (r0 == 0) goto L2c
                java.nio.ByteBuffer r0 = r5.getEncodedContents()
                boolean r1 = r0.hasRemaining()
                if (r1 != 0) goto L22
                byte[] r1 = com.android.apksig.internal.asn1.Asn1BerParser.BerToJavaConverter.EMPTY_BYTE_ARRAY
                return r1
            L22:
                int r1 = r0.remaining()
                byte[] r1 = new byte[r1]
                r0.get(r1)
                return r1
            L2c:
                java.lang.Class<com.android.apksig.internal.asn1.Asn1OpaqueObject> r0 = com.android.apksig.internal.asn1.Asn1OpaqueObject.class
                boolean r0 = r0.equals(r6)
                if (r0 == 0) goto L3e
                com.android.apksig.internal.asn1.Asn1OpaqueObject r0 = new com.android.apksig.internal.asn1.Asn1OpaqueObject
                java.nio.ByteBuffer r1 = r5.getEncoded()
                r0.<init>(r1)
                return r0
            L3e:
                java.nio.ByteBuffer r0 = r5.getEncodedContents()
                int[] r1 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type
                int r2 = r4.ordinal()
                r1 = r1[r2]
                switch(r1) {
                    case 1: goto L101;
                    case 2: goto Lea;
                    case 3: goto L4d;
                    case 4: goto L4d;
                    case 5: goto L4d;
                    case 6: goto La9;
                    case 7: goto L9c;
                    case 8: goto L8a;
                    case 9: goto L8a;
                    case 10: goto L4f;
                    default: goto L4d;
                }
            L4d:
                goto L118
            L4f:
                java.lang.Class r1 = java.lang.Boolean.TYPE
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto L118
                int r1 = r0.remaining()
                r2 = 1
                if (r1 != r2) goto L6d
                byte r1 = r0.get()
                if (r1 != 0) goto L66
                r1 = 0
                goto L67
            L66:
                r1 = 1
            L67:
                java.lang.Boolean r2 = new java.lang.Boolean
                r2.<init>(r1)
                return r2
            L6d:
                com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Incorrect encoded size of boolean value: "
                java.lang.StringBuilder r2 = r2.append(r3)
                int r3 = r0.remaining()
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            L8a:
                java.lang.Class<java.lang.String> r1 = java.lang.String.class
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto L118
                java.lang.String r1 = new java.lang.String
                byte[] r2 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r0)
                r1.<init>(r2)
                return r1
            L9c:
                java.lang.Class<java.lang.String> r1 = java.lang.String.class
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto L118
                java.lang.String r1 = com.android.apksig.internal.asn1.Asn1BerParser.access$500(r0)
                return r1
            La9:
                java.lang.Class r1 = java.lang.Integer.TYPE
                boolean r1 = r1.equals(r6)
                if (r1 != 0) goto Le1
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto Lba
                goto Le1
            Lba:
                java.lang.Class r1 = java.lang.Long.TYPE
                boolean r1 = r1.equals(r6)
                if (r1 != 0) goto Ld8
                java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto Lcb
                goto Ld8
            Lcb:
                java.lang.Class<java.math.BigInteger> r1 = java.math.BigInteger.class
                boolean r1 = r1.equals(r6)
                if (r1 == 0) goto L118
                java.math.BigInteger r1 = com.android.apksig.internal.asn1.Asn1BerParser.access$400(r0)
                return r1
            Ld8:
                long r1 = com.android.apksig.internal.asn1.Asn1BerParser.access$300(r0)
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                return r1
            Le1:
                int r1 = com.android.apksig.internal.asn1.Asn1BerParser.access$200(r0)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
            Lea:
                java.lang.Class<com.android.apksig.internal.asn1.Asn1Class> r1 = com.android.apksig.internal.asn1.Asn1Class.class
                java.lang.annotation.Annotation r1 = r6.getDeclaredAnnotation(r1)
                com.android.apksig.internal.asn1.Asn1Class r1 = (com.android.apksig.internal.asn1.Asn1Class) r1
                if (r1 == 0) goto L118
                com.android.apksig.internal.asn1.Asn1Type r2 = r1.type()
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE
                if (r2 != r3) goto L118
                java.lang.Object r2 = com.android.apksig.internal.asn1.Asn1BerParser.access$600(r5, r6)
                return r2
            L101:
                java.lang.Class<com.android.apksig.internal.asn1.Asn1Class> r1 = com.android.apksig.internal.asn1.Asn1Class.class
                java.lang.annotation.Annotation r1 = r6.getDeclaredAnnotation(r1)
                com.android.apksig.internal.asn1.Asn1Class r1 = (com.android.apksig.internal.asn1.Asn1Class) r1
                if (r1 == 0) goto L118
                com.android.apksig.internal.asn1.Asn1Type r2 = r1.type()
                com.android.apksig.internal.asn1.Asn1Type r3 = com.android.apksig.internal.asn1.Asn1Type.CHOICE
                if (r2 != r3) goto L118
                java.lang.Object r2 = com.android.apksig.internal.asn1.Asn1BerParser.access$700(r5, r6)
                return r2
            L118:
                com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Unsupported conversion: ASN.1 "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r2 = r2.append(r4)
                java.lang.String r3 = " to "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r3 = r6.getName()
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
        }

        public static void setFieldValue(java.lang.Object r4, java.lang.reflect.Field r5, com.android.apksig.internal.asn1.Asn1Type r6, com.android.apksig.internal.asn1.ber.BerDataValue r7) throws com.android.apksig.internal.asn1.Asn1DecodingException {
                int[] r0 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type     // Catch: java.lang.ReflectiveOperationException -> L3d
                int r1 = r6.ordinal()     // Catch: java.lang.ReflectiveOperationException -> L3d
                r0 = r0[r1]     // Catch: java.lang.ReflectiveOperationException -> L3d
                switch(r0) {
                    case 4: goto L10;
                    case 5: goto L10;
                    default: goto Lb;
                }     // Catch: java.lang.ReflectiveOperationException -> L3d
            Lb:
                java.lang.Class r0 = r5.getType()     // Catch: java.lang.ReflectiveOperationException -> L3d
                goto L34
            L10:
                java.lang.Class<com.android.apksig.internal.asn1.Asn1OpaqueObject> r0 = com.android.apksig.internal.asn1.Asn1OpaqueObject.class
                java.lang.Class r1 = r5.getType()     // Catch: java.lang.ReflectiveOperationException -> L3d
                boolean r0 = r0.equals(r1)     // Catch: java.lang.ReflectiveOperationException -> L3d
                if (r0 == 0) goto L28
                java.lang.Class r0 = r5.getType()     // Catch: java.lang.ReflectiveOperationException -> L3d
                java.lang.Object r0 = convert(r6, r7, r0)     // Catch: java.lang.ReflectiveOperationException -> L3d
                r5.set(r4, r0)     // Catch: java.lang.ReflectiveOperationException -> L3d
                goto L33
            L28:
                java.lang.Class r0 = com.android.apksig.internal.asn1.Asn1BerParser.access$000(r5)     // Catch: java.lang.ReflectiveOperationException -> L3d
                java.util.List r0 = com.android.apksig.internal.asn1.Asn1BerParser.access$100(r7, r0)     // Catch: java.lang.ReflectiveOperationException -> L3d
                r5.set(r4, r0)     // Catch: java.lang.ReflectiveOperationException -> L3d
            L33:
                return
            L34:
                java.lang.Object r0 = convert(r6, r7, r0)     // Catch: java.lang.ReflectiveOperationException -> L3d
                r5.set(r4, r0)     // Catch: java.lang.ReflectiveOperationException -> L3d
                return
            L3d:
                r0 = move-exception
                com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "Failed to set value of "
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
    }

    private Asn1BerParser() {
            r0 = this;
            r0.<init>()
            return
    }

    static /* synthetic */ java.lang.Class access$000(java.lang.reflect.Field r1) throws com.android.apksig.internal.asn1.Asn1DecodingException, java.lang.ClassNotFoundException {
            java.lang.Class r0 = getElementType(r1)
            return r0
    }

    static /* synthetic */ java.util.List access$100(com.android.apksig.internal.asn1.ber.BerDataValue r1, java.lang.Class r2) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.util.List r0 = parseSetOf(r1, r2)
            return r0
    }

    static /* synthetic */ int access$200(java.nio.ByteBuffer r1) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            int r0 = integerToInt(r1)
            return r0
    }

    static /* synthetic */ long access$300(java.nio.ByteBuffer r2) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            long r0 = integerToLong(r2)
            return r0
    }

    static /* synthetic */ java.math.BigInteger access$400(java.nio.ByteBuffer r1) {
            java.math.BigInteger r0 = integerToBigInteger(r1)
            return r0
    }

    static /* synthetic */ java.lang.String access$500(java.nio.ByteBuffer r1) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.lang.String r0 = oidToString(r1)
            return r0
    }

    static /* synthetic */ java.lang.Object access$600(com.android.apksig.internal.asn1.ber.BerDataValue r1, java.lang.Class r2) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.lang.Object r0 = parseSequence(r1, r2)
            return r0
    }

    static /* synthetic */ java.lang.Object access$700(com.android.apksig.internal.asn1.ber.BerDataValue r1, java.lang.Class r2) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.lang.Object r0 = parseChoice(r1, r2)
            return r0
    }

    private static long decodeBase128UnsignedLong(java.nio.ByteBuffer r5) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            boolean r0 = r5.hasRemaining()
            if (r0 != 0) goto L9
            r0 = 0
            return r0
        L9:
            r0 = 0
        Lb:
            boolean r2 = r5.hasRemaining()
            if (r2 == 0) goto L34
            r2 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L2c
            byte r2 = r5.get()
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 7
            long r0 = r0 << r3
            r3 = r2 & 127(0x7f, float:1.78E-43)
            long r3 = (long) r3
            long r0 = r0 | r3
            r3 = r2 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto L2b
            return r0
        L2b:
            goto Lb
        L2c:
            com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r3 = "Base-128 number too large"
            r2.<init>(r3)
            throw r2
        L34:
            com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r3 = "Truncated base-128 encoded input: missing terminating byte, with highest bit not set"
            r2.<init>(r3)
            throw r2
    }

    private static java.util.List<com.android.apksig.internal.asn1.Asn1BerParser.AnnotatedField> getAnnotatedFields(java.lang.Class<?> r9) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.lang.reflect.Field[] r0 = r9.getDeclaredFields()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.length
            r1.<init>(r2)
            int r2 = r0.length
            r3 = 0
        Lc:
            if (r3 >= r2) goto L90
            r4 = r0[r3]
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Field> r5 = com.android.apksig.internal.asn1.Asn1Field.class
            java.lang.annotation.Annotation r5 = r4.getDeclaredAnnotation(r5)
            com.android.apksig.internal.asn1.Asn1Field r5 = (com.android.apksig.internal.asn1.Asn1Field) r5
            if (r5 != 0) goto L1b
            goto L30
        L1b:
            int r6 = r4.getModifiers()
            boolean r6 = java.lang.reflect.Modifier.isStatic(r6)
            java.lang.String r7 = "."
            if (r6 != 0) goto L5d
            com.android.apksig.internal.asn1.Asn1BerParser$AnnotatedField r6 = new com.android.apksig.internal.asn1.Asn1BerParser$AnnotatedField     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L33
            r6.<init>(r4, r5)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> L33
            r1.add(r6)
        L30:
            int r3 = r3 + 1
            goto Lc
        L33:
            r2 = move-exception
            com.android.apksig.internal.asn1.Asn1DecodingException r3 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "Invalid ASN.1 annotation on "
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r8 = r9.getName()
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = r4.getName()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r3.<init>(r6, r2)
            throw r3
        L5d:
            com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Field> r6 = com.android.apksig.internal.asn1.Asn1Field.class
            java.lang.String r6 = r6.getName()
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r6 = " used on a static field: "
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r6 = r9.getName()
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.String r6 = r4.getName()
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L90:
            return r1
    }

    private static com.android.apksig.internal.asn1.Asn1Type getContainerAsn1Type(java.lang.Class<?> r4) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Class> r0 = com.android.apksig.internal.asn1.Asn1Class.class
            java.lang.annotation.Annotation r0 = r4.getDeclaredAnnotation(r0)
            com.android.apksig.internal.asn1.Asn1Class r0 = (com.android.apksig.internal.asn1.Asn1Class) r0
            if (r0 == 0) goto L3b
            int[] r1 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type
            com.android.apksig.internal.asn1.Asn1Type r2 = r0.type()
            int r2 = r2.ordinal()
            r1 = r1[r2]
            switch(r1) {
                case 1: goto L36;
                case 2: goto L36;
                case 3: goto L36;
                default: goto L19;
            }
        L19:
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unsupported ASN.1 container annotation type: "
            java.lang.StringBuilder r2 = r2.append(r3)
            com.android.apksig.internal.asn1.Asn1Type r3 = r0.type()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L36:
            com.android.apksig.internal.asn1.Asn1Type r1 = r0.type()
            return r1
        L3b:
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r4.getName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " is not annotated with "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Class> r3 = com.android.apksig.internal.asn1.Asn1Class.class
            java.lang.String r3 = r3.getName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    private static java.lang.Class<?> getElementType(java.lang.reflect.Field r7) throws com.android.apksig.internal.asn1.Asn1DecodingException, java.lang.ClassNotFoundException {
            java.lang.reflect.Type r0 = r7.getGenericType()
            java.lang.String r0 = r0.getTypeName()
            r1 = 60
            int r1 = r0.indexOf(r1)
            java.lang.String r2 = "Not a container type: "
            r3 = -1
            if (r1 == r3) goto L41
            int r4 = r1 + 1
            r5 = 62
            int r5 = r0.indexOf(r5, r4)
            if (r5 == r3) goto L26
            java.lang.String r2 = r0.substring(r4, r5)
            java.lang.Class r3 = java.lang.Class.forName(r2)
            return r3
        L26:
            com.android.apksig.internal.asn1.Asn1DecodingException r3 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r2 = r6.append(r2)
            java.lang.reflect.Type r6 = r7.getGenericType()
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L41:
            com.android.apksig.internal.asn1.Asn1DecodingException r3 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.reflect.Type r4 = r7.getGenericType()
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    private static java.math.BigInteger integerToBigInteger(java.nio.ByteBuffer r2) {
            boolean r0 = r2.hasRemaining()
            if (r0 != 0) goto L9
            java.math.BigInteger r0 = java.math.BigInteger.ZERO
            return r0
        L9:
            java.math.BigInteger r0 = new java.math.BigInteger
            byte[] r1 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r2)
            r0.<init>(r1)
            return r0
    }

    private static int integerToInt(java.nio.ByteBuffer r4) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.math.BigInteger r0 = integerToBigInteger(r4)
            r1 = -2147483648(0xffffffff80000000, double:NaN)
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            int r1 = r0.compareTo(r1)
            if (r1 < 0) goto L23
            r1 = 2147483647(0x7fffffff, double:1.060997895E-314)
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            int r1 = r0.compareTo(r1)
            if (r1 > 0) goto L23
            int r1 = r0.intValue()
            return r1
        L23:
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.Object[] r2 = new java.lang.Object[]{r0}
            java.lang.String r3 = "INTEGER cannot be represented as int: %1$d (0x%1$x)"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r1.<init>(r2)
            throw r1
    }

    private static long integerToLong(java.nio.ByteBuffer r4) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.math.BigInteger r0 = integerToBigInteger(r4)
            r1 = -9223372036854775808
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            int r1 = r0.compareTo(r1)
            if (r1 < 0) goto L24
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            int r1 = r0.compareTo(r1)
            if (r1 > 0) goto L24
            long r1 = r0.longValue()
            return r1
        L24:
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.Object[] r2 = new java.lang.Object[]{r0}
            java.lang.String r3 = "INTEGER cannot be represented as long: %1$d (0x%1$x)"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r1.<init>(r2)
            throw r1
    }

    static /* synthetic */ int lambda$parseSequence$0(com.android.apksig.internal.asn1.Asn1BerParser.AnnotatedField r2, com.android.apksig.internal.asn1.Asn1BerParser.AnnotatedField r3) {
            com.android.apksig.internal.asn1.Asn1Field r0 = r2.getAnnotation()
            int r0 = r0.index()
            com.android.apksig.internal.asn1.Asn1Field r1 = r3.getAnnotation()
            int r1 = r1.index()
            int r0 = r0 - r1
            return r0
    }

    private static java.lang.String oidToString(java.nio.ByteBuffer r11) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            boolean r0 = r11.hasRemaining()
            if (r0 == 0) goto L50
            long r0 = decodeBase128UnsignedLong(r11)
            r2 = 40
            long r2 = r0 / r2
            r4 = 2
            long r2 = java.lang.Math.min(r2, r4)
            int r2 = (int) r2
            int r3 = r2 * 40
            long r3 = (long) r3
            long r3 = r0 - r3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            long r6 = (long) r2
            java.lang.String r6 = java.lang.Long.toString(r6)
            java.lang.StringBuilder r6 = r5.append(r6)
            r7 = 46
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r8 = java.lang.Long.toString(r3)
            r6.append(r8)
        L35:
            boolean r6 = r11.hasRemaining()
            if (r6 == 0) goto L4b
            long r8 = decodeBase128UnsignedLong(r11)
            java.lang.StringBuilder r6 = r5.append(r7)
            java.lang.String r10 = java.lang.Long.toString(r8)
            r6.append(r10)
            goto L35
        L4b:
            java.lang.String r6 = r5.toString()
            return r6
        L50:
            com.android.apksig.internal.asn1.Asn1DecodingException r0 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r1 = "Empty OBJECT IDENTIFIER"
            r0.<init>(r1)
            throw r0
    }

    private static <T> T parse(com.android.apksig.internal.asn1.ber.BerDataValue r7, java.lang.Class<T> r8) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            if (r7 == 0) goto L9c
            if (r8 == 0) goto L94
            com.android.apksig.internal.asn1.Asn1Type r0 = getContainerAsn1Type(r8)
            int[] r1 = com.android.apksig.internal.asn1.Asn1BerParser.AnonymousClass1.$SwitchMap$com$android$apksig$internal$asn1$Asn1Type
            int r2 = r0.ordinal()
            r1 = r1[r2]
            switch(r1) {
                case 1: goto L8f;
                case 2: goto L38;
                case 3: goto L32;
                default: goto L13;
            }
        L13:
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Parsing container "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = " not supported"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L32:
            r1 = 1
            java.lang.Object r1 = parseSequence(r7, r8, r1)
            return r1
        L38:
            r1 = 0
            int r2 = com.android.apksig.internal.asn1.ber.BerEncoding.getTagNumber(r0)
            int r3 = r7.getTagClass()
            if (r3 != r1) goto L4e
            int r3 = r7.getTagNumber()
            if (r3 != r2) goto L4e
            java.lang.Object r3 = parseSequence(r7, r8)
            return r3
        L4e:
            com.android.apksig.internal.asn1.Asn1BerParser$Asn1UnexpectedTagException r3 = new com.android.apksig.internal.asn1.Asn1BerParser$Asn1UnexpectedTagException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unexpected data value read as "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = r8.getName()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ". Expected "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = com.android.apksig.internal.asn1.ber.BerEncoding.tagClassAndNumberToString(r1, r2)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ", but read: "
            java.lang.StringBuilder r4 = r4.append(r5)
            int r5 = r7.getTagClass()
            int r6 = r7.getTagNumber()
            java.lang.String r5 = com.android.apksig.internal.asn1.ber.BerEncoding.tagClassAndNumberToString(r5, r6)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L8f:
            java.lang.Object r1 = parseChoice(r7, r8)
            return r1
        L94:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "containerClass == null"
            r0.<init>(r1)
            throw r0
        L9c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "container == null"
            r0.<init>(r1)
            throw r0
    }

    public static <T> T parse(java.nio.ByteBuffer r3, java.lang.Class<T> r4) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            com.android.apksig.internal.asn1.ber.ByteBufferBerDataValueReader r0 = new com.android.apksig.internal.asn1.ber.ByteBufferBerDataValueReader     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L19
            r0.<init>(r3)     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L19
            com.android.apksig.internal.asn1.ber.BerDataValue r0 = r0.readDataValue()     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L19
            if (r0 == 0) goto L11
            java.lang.Object r1 = parse(r0, r4)
            return r1
        L11:
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r2 = "Empty input"
            r1.<init>(r2)
            throw r1
        L19:
            r0 = move-exception
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r2 = "Failed to decode top-level data value"
            r1.<init>(r2, r0)
            throw r1
    }

    private static <T> T parseChoice(com.android.apksig.internal.asn1.ber.BerDataValue r12, java.lang.Class<T> r13) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.util.List r0 = getAnnotatedFields(r13)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto Lea
            r1 = 0
        Lb:
            int r2 = r0.size()
            int r2 = r2 + (-1)
            if (r1 >= r2) goto L83
            java.lang.Object r2 = r0.get(r1)
            com.android.apksig.internal.asn1.Asn1BerParser$AnnotatedField r2 = (com.android.apksig.internal.asn1.Asn1BerParser.AnnotatedField) r2
            int r3 = r2.getBerTagNumber()
            int r4 = r2.getBerTagClass()
            int r5 = r1 + 1
        L23:
            int r6 = r0.size()
            if (r5 >= r6) goto L80
            java.lang.Object r6 = r0.get(r5)
            com.android.apksig.internal.asn1.Asn1BerParser$AnnotatedField r6 = (com.android.apksig.internal.asn1.Asn1BerParser.AnnotatedField) r6
            int r7 = r6.getBerTagNumber()
            int r8 = r6.getBerTagClass()
            if (r3 != r7) goto L7d
            if (r4 == r8) goto L3c
            goto L7d
        L3c:
            com.android.apksig.internal.asn1.Asn1DecodingException r9 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "CHOICE fields are indistinguishable because they have the same tag class and number: "
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r11 = r13.getName()
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r11 = "."
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.reflect.Field r11 = r2.getField()
            java.lang.String r11 = r11.getName()
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r11 = " and ."
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.reflect.Field r11 = r6.getField()
            java.lang.String r11 = r11.getName()
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L7d:
            int r5 = r5 + 1
            goto L23
        L80:
            int r1 = r1 + 1
            goto Lb
        L83:
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.ReflectiveOperationException -> Lca java.lang.IllegalArgumentException -> Lcc
            java.lang.reflect.Constructor r2 = r13.getConstructor(r2)     // Catch: java.lang.ReflectiveOperationException -> Lca java.lang.IllegalArgumentException -> Lcc
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.ReflectiveOperationException -> Lca java.lang.IllegalArgumentException -> Lcc
            java.lang.Object r1 = r2.newInstance(r1)     // Catch: java.lang.ReflectiveOperationException -> Lca java.lang.IllegalArgumentException -> Lcc
            java.util.Iterator r2 = r0.iterator()
        L95:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto La7
            java.lang.Object r3 = r2.next()
            com.android.apksig.internal.asn1.Asn1BerParser$AnnotatedField r3 = (com.android.apksig.internal.asn1.Asn1BerParser.AnnotatedField) r3
            r3.setValueFrom(r12, r1)     // Catch: com.android.apksig.internal.asn1.Asn1BerParser.Asn1UnexpectedTagException -> La5
            return r1
        La5:
            r4 = move-exception
            goto L95
        La7:
            com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "No options of CHOICE "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r13.getName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = " matched"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        Lca:
            r1 = move-exception
            goto Lcd
        Lcc:
            r1 = move-exception
        Lcd:
            com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Failed to instantiate "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r13.getName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3, r1)
            throw r2
        Lea:
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "No fields annotated with "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.Class<com.android.apksig.internal.asn1.Asn1Field> r3 = com.android.apksig.internal.asn1.Asn1Field.class
            java.lang.String r3 = r3.getName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = " in CHOICE class "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = r13.getName()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static <T> java.util.List<T> parseImplicitSetOf(java.nio.ByteBuffer r3, java.lang.Class<T> r4) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            com.android.apksig.internal.asn1.ber.ByteBufferBerDataValueReader r0 = new com.android.apksig.internal.asn1.ber.ByteBufferBerDataValueReader     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L19
            r0.<init>(r3)     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L19
            com.android.apksig.internal.asn1.ber.BerDataValue r0 = r0.readDataValue()     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L19
            if (r0 == 0) goto L11
            java.util.List r1 = parseSetOf(r0, r4)
            return r1
        L11:
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r2 = "Empty input"
            r1.<init>(r2)
            throw r1
        L19:
            r0 = move-exception
            com.android.apksig.internal.asn1.Asn1DecodingException r1 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r2 = "Failed to decode top-level data value"
            r1.<init>(r2, r0)
            throw r1
    }

    private static <T> T parseSequence(com.android.apksig.internal.asn1.ber.BerDataValue r1, java.lang.Class<T> r2) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            r0 = 0
            java.lang.Object r0 = parseSequence(r1, r2, r0)
            return r0
    }

    private static <T> T parseSequence(com.android.apksig.internal.asn1.ber.BerDataValue r12, java.lang.Class<T> r13, boolean r14) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.util.List r0 = getAnnotatedFields(r13)
            com.android.apksig.internal.asn1.Asn1BerParser$$ExternalSyntheticLambda0 r1 = new com.android.apksig.internal.asn1.Asn1BerParser$$ExternalSyntheticLambda0
            r1.<init>()
            java.util.Collections.sort(r0, r1)
            int r1 = r0.size()
            r2 = 1
            java.lang.String r3 = "."
            if (r1 <= r2) goto L7c
            r1 = 0
            java.util.Iterator r2 = r0.iterator()
        L1a:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L7c
            java.lang.Object r4 = r2.next()
            com.android.apksig.internal.asn1.Asn1BerParser$AnnotatedField r4 = (com.android.apksig.internal.asn1.Asn1BerParser.AnnotatedField) r4
            if (r1 == 0) goto L7a
            com.android.apksig.internal.asn1.Asn1Field r5 = r1.getAnnotation()
            int r5 = r5.index()
            com.android.apksig.internal.asn1.Asn1Field r6 = r4.getAnnotation()
            int r6 = r6.index()
            if (r5 == r6) goto L3b
            goto L7a
        L3b:
            com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Fields have the same index: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = r13.getName()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.reflect.Field r5 = r1.getField()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r5 = " and ."
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.reflect.Field r5 = r4.getField()
            java.lang.String r5 = r5.getName()
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L7a:
            r1 = r4
            goto L1a
        L7c:
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.ReflectiveOperationException -> L100 java.lang.IllegalArgumentException -> L102
            java.lang.reflect.Constructor r2 = r13.getConstructor(r2)     // Catch: java.lang.ReflectiveOperationException -> L100 java.lang.IllegalArgumentException -> L102
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.ReflectiveOperationException -> L100 java.lang.IllegalArgumentException -> L102
            java.lang.Object r1 = r2.newInstance(r1)     // Catch: java.lang.ReflectiveOperationException -> L100 java.lang.IllegalArgumentException -> L102
            r2 = 0
            com.android.apksig.internal.asn1.ber.BerDataValueReader r4 = r12.contentsReader()
        L8f:
            int r5 = r0.size()
            if (r2 >= r5) goto Lff
            if (r14 == 0) goto L9b
            if (r2 != 0) goto L9b
            r5 = r12
            goto L9f
        L9b:
            com.android.apksig.internal.asn1.ber.BerDataValue r5 = r4.readDataValue()     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> Lf6
        L9f:
            if (r5 != 0) goto La3
            goto Lff
        La3:
            r6 = r2
        La4:
            int r7 = r0.size()
            if (r6 >= r7) goto Lf5
            java.lang.Object r7 = r0.get(r6)
            com.android.apksig.internal.asn1.Asn1BerParser$AnnotatedField r7 = (com.android.apksig.internal.asn1.Asn1BerParser.AnnotatedField) r7
            boolean r8 = r7.isOptional()     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> Lc7
            if (r8 == 0) goto Lc1
            r7.setValueFrom(r5, r1)     // Catch: com.android.apksig.internal.asn1.Asn1BerParser.Asn1UnexpectedTagException -> Lbc com.android.apksig.internal.asn1.Asn1DecodingException -> Lc7
            int r2 = r6 + 1
            goto Lf5
        Lbc:
            r8 = move-exception
            int r6 = r6 + 1
            goto La4
        Lc1:
            r7.setValueFrom(r5, r1)     // Catch: com.android.apksig.internal.asn1.Asn1DecodingException -> Lc7
            int r2 = r6 + 1
            goto Lf5
        Lc7:
            r8 = move-exception
            com.android.apksig.internal.asn1.Asn1DecodingException r9 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Failed to parse "
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r11 = r13.getName()
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.StringBuilder r3 = r10.append(r3)
            java.lang.reflect.Field r10 = r7.getField()
            java.lang.String r10 = r10.getName()
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.String r3 = r3.toString()
            r9.<init>(r3, r8)
            throw r9
        Lf5:
            goto L8f
        Lf6:
            r3 = move-exception
            com.android.apksig.internal.asn1.Asn1DecodingException r5 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r6 = "Malformed data value"
            r5.<init>(r6, r3)
            throw r5
        Lff:
            return r1
        L100:
            r1 = move-exception
            goto L103
        L102:
            r1 = move-exception
        L103:
            com.android.apksig.internal.asn1.Asn1DecodingException r2 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Failed to instantiate "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = r13.getName()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3, r1)
            throw r2
    }

    private static <T> java.util.List<T> parseSetOf(com.android.apksig.internal.asn1.ber.BerDataValue r5, java.lang.Class<T> r6) throws com.android.apksig.internal.asn1.Asn1DecodingException {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.android.apksig.internal.asn1.ber.BerDataValueReader r1 = r5.contentsReader()
        L9:
            com.android.apksig.internal.asn1.ber.BerDataValue r2 = r1.readDataValue()     // Catch: com.android.apksig.internal.asn1.ber.BerDataValueFormatException -> L39
            if (r2 != 0) goto L12
        L11:
            return r0
        L12:
            java.lang.Class<java.nio.ByteBuffer> r3 = java.nio.ByteBuffer.class
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L1f
            java.nio.ByteBuffer r3 = r2.getEncodedContents()
            goto L35
        L1f:
            java.lang.Class<com.android.apksig.internal.asn1.Asn1OpaqueObject> r3 = com.android.apksig.internal.asn1.Asn1OpaqueObject.class
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L31
            com.android.apksig.internal.asn1.Asn1OpaqueObject r3 = new com.android.apksig.internal.asn1.Asn1OpaqueObject
            java.nio.ByteBuffer r4 = r2.getEncoded()
            r3.<init>(r4)
            goto L35
        L31:
            java.lang.Object r3 = parse(r2, r6)
        L35:
            r0.add(r3)
            goto L9
        L39:
            r2 = move-exception
            com.android.apksig.internal.asn1.Asn1DecodingException r3 = new com.android.apksig.internal.asn1.Asn1DecodingException
            java.lang.String r4 = "Malformed data value"
            r3.<init>(r4, r2)
            throw r3
    }
}
