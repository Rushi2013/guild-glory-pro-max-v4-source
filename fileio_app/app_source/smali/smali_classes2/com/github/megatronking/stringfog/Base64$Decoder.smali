.class Lcom/github/megatronking/stringfog/Base64$Decoder;
.super Lcom/github/megatronking/stringfog/Base64$Coder;
.source "Base64.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/github/megatronking/stringfog/Base64;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Decoder"
.end annotation


# static fields
.field private static final DECODE:[I

.field private static final DECODE_WEBSAFE:[I

.field private static final EQUALS:I = -0x2

.field private static final SKIP:I = -0x1


# instance fields
.field private final alphabet:[I

.field private state:I

.field private value:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 173
    const/16 v0, 0x100

    new-array v1, v0, [I

    fill-array-data v1, :array_0

    sput-object v1, Lcom/github/megatronking/stringfog/Base64$Decoder;->DECODE:[I

    .line 196
    new-array v0, v0, [I

    fill-array-data v0, :array_1

    sput-object v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->DECODE_WEBSAFE:[I

    return-void

    nop

    :array_0
    .array-data 4
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        0x3e
        -0x1
        -0x1
        -0x1
        0x3f
        0x34
        0x35
        0x36
        0x37
        0x38
        0x39
        0x3a
        0x3b
        0x3c
        0x3d
        -0x1
        -0x1
        -0x1
        -0x2
        -0x1
        -0x1
        -0x1
        0x0
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x14
        0x15
        0x16
        0x17
        0x18
        0x19
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        0x1a
        0x1b
        0x1c
        0x1d
        0x1e
        0x1f
        0x20
        0x21
        0x22
        0x23
        0x24
        0x25
        0x26
        0x27
        0x28
        0x29
        0x2a
        0x2b
        0x2c
        0x2d
        0x2e
        0x2f
        0x30
        0x31
        0x32
        0x33
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data

    :array_1
    .array-data 4
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        0x3e
        -0x1
        -0x1
        0x34
        0x35
        0x36
        0x37
        0x38
        0x39
        0x3a
        0x3b
        0x3c
        0x3d
        -0x1
        -0x1
        -0x1
        -0x2
        -0x1
        -0x1
        -0x1
        0x0
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x14
        0x15
        0x16
        0x17
        0x18
        0x19
        -0x1
        -0x1
        -0x1
        -0x1
        0x3f
        -0x1
        0x1a
        0x1b
        0x1c
        0x1d
        0x1e
        0x1f
        0x20
        0x21
        0x22
        0x23
        0x24
        0x25
        0x26
        0x27
        0x28
        0x29
        0x2a
        0x2b
        0x2c
        0x2d
        0x2e
        0x2f
        0x30
        0x31
        0x32
        0x33
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
        -0x1
    .end array-data
.end method

.method private constructor <init>(I[B)V
    .locals 1
    .param p1, "flags"    # I
    .param p2, "output"    # [B

    .line 233
    invoke-direct {p0}, Lcom/github/megatronking/stringfog/Base64$Coder;-><init>()V

    .line 234
    iput-object p2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->output:[B

    .line 236
    and-int/lit8 v0, p1, 0x8

    if-nez v0, :cond_0

    sget-object v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->DECODE:[I

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/github/megatronking/stringfog/Base64$Decoder;->DECODE_WEBSAFE:[I

    :goto_0
    iput-object v0, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->alphabet:[I

    .line 237
    const/4 v0, 0x0

    iput v0, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 238
    iput v0, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->value:I

    .line 239
    return-void
.end method

.method synthetic constructor <init>(I[BLcom/github/megatronking/stringfog/Base64$Decoder-IA;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/github/megatronking/stringfog/Base64$Decoder;-><init>(I[B)V

    return-void
.end method


# virtual methods
.method public maxOutputSize(I)I
    .locals 1
    .param p1, "len"    # I

    .line 246
    mul-int/lit8 v0, p1, 0x3

    div-int/lit8 v0, v0, 0x4

    add-int/lit8 v0, v0, 0xa

    return v0
.end method

.method public process([BIIZ)Z
    .locals 11
    .param p1, "input"    # [B
    .param p2, "offset"    # I
    .param p3, "len"    # I
    .param p4, "finish"    # Z

    .line 256
    iget v0, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    const/4 v1, 0x0

    const/4 v2, 0x6

    if-ne v0, v2, :cond_0

    return v1

    .line 258
    :cond_0
    move v0, p2

    .line 259
    .local v0, "p":I
    add-int/2addr p3, p2

    .line 266
    iget v3, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 267
    .local v3, "state":I
    iget v4, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->value:I

    .line 268
    .local v4, "value":I
    const/4 v5, 0x0

    .line 269
    .local v5, "op":I
    iget-object v6, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->output:[B

    .line 270
    .local v6, "output":[B
    iget-object v7, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->alphabet:[I

    .line 272
    .local v7, "alphabet":[I
    :goto_0
    if-ge v0, p3, :cond_b

    .line 287
    if-nez v3, :cond_2

    .line 288
    :goto_1
    add-int/lit8 v8, v0, 0x4

    if-gt v8, p3, :cond_1

    aget-byte v8, p1, v0

    and-int/lit16 v8, v8, 0xff

    aget v8, v7, v8

    shl-int/lit8 v8, v8, 0x12

    add-int/lit8 v9, v0, 0x1

    aget-byte v9, p1, v9

    and-int/lit16 v9, v9, 0xff

    aget v9, v7, v9

    shl-int/lit8 v9, v9, 0xc

    or-int/2addr v8, v9

    add-int/lit8 v9, v0, 0x2

    aget-byte v9, p1, v9

    and-int/lit16 v9, v9, 0xff

    aget v9, v7, v9

    shl-int/2addr v9, v2

    or-int/2addr v8, v9

    add-int/lit8 v9, v0, 0x3

    aget-byte v9, p1, v9

    and-int/lit16 v9, v9, 0xff

    aget v9, v7, v9

    or-int/2addr v8, v9

    move v4, v8

    if-ltz v8, :cond_1

    .line 293
    add-int/lit8 v8, v5, 0x2

    int-to-byte v9, v4

    aput-byte v9, v6, v8

    .line 294
    add-int/lit8 v8, v5, 0x1

    shr-int/lit8 v9, v4, 0x8

    int-to-byte v9, v9

    aput-byte v9, v6, v8

    .line 295
    shr-int/lit8 v8, v4, 0x10

    int-to-byte v8, v8

    aput-byte v8, v6, v5

    .line 296
    add-int/lit8 v5, v5, 0x3

    .line 297
    add-int/lit8 v0, v0, 0x4

    goto :goto_1

    .line 299
    :cond_1
    if-lt v0, p3, :cond_2

    goto/16 :goto_3

    .line 307
    :cond_2
    add-int/lit8 v8, v0, 0x1

    .end local v0    # "p":I
    .local v8, "p":I
    aget-byte v0, p1, v0

    and-int/lit16 v0, v0, 0xff

    aget v0, v7, v0

    .line 309
    .local v0, "d":I
    const/4 v9, -0x2

    const/4 v10, -0x1

    packed-switch v3, :pswitch_data_0

    goto/16 :goto_2

    .line 377
    :pswitch_0
    if-eq v0, v10, :cond_a

    .line 378
    iput v2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 379
    return v1

    .line 368
    :pswitch_1
    if-ne v0, v9, :cond_3

    .line 369
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_2

    .line 370
    :cond_3
    if-eq v0, v10, :cond_a

    .line 371
    iput v2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 372
    return v1

    .line 346
    :pswitch_2
    if-ltz v0, :cond_4

    .line 348
    shl-int/lit8 v9, v4, 0x6

    or-int v4, v9, v0

    .line 349
    add-int/lit8 v9, v5, 0x2

    int-to-byte v10, v4

    aput-byte v10, v6, v9

    .line 350
    add-int/lit8 v9, v5, 0x1

    shr-int/lit8 v10, v4, 0x8

    int-to-byte v10, v10

    aput-byte v10, v6, v9

    .line 351
    shr-int/lit8 v9, v4, 0x10

    int-to-byte v9, v9

    aput-byte v9, v6, v5

    .line 352
    add-int/lit8 v5, v5, 0x3

    .line 353
    const/4 v3, 0x0

    goto :goto_2

    .line 354
    :cond_4
    if-ne v0, v9, :cond_5

    .line 357
    add-int/lit8 v9, v5, 0x1

    shr-int/lit8 v10, v4, 0x2

    int-to-byte v10, v10

    aput-byte v10, v6, v9

    .line 358
    shr-int/lit8 v9, v4, 0xa

    int-to-byte v9, v9

    aput-byte v9, v6, v5

    .line 359
    add-int/lit8 v5, v5, 0x2

    .line 360
    const/4 v3, 0x5

    goto :goto_2

    .line 361
    :cond_5
    if-eq v0, v10, :cond_a

    .line 362
    iput v2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 363
    return v1

    .line 331
    :pswitch_3
    if-ltz v0, :cond_6

    .line 332
    shl-int/lit8 v9, v4, 0x6

    or-int v4, v9, v0

    .line 333
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    .line 334
    :cond_6
    if-ne v0, v9, :cond_7

    .line 337
    add-int/lit8 v9, v5, 0x1

    .end local v5    # "op":I
    .local v9, "op":I
    shr-int/lit8 v10, v4, 0x4

    int-to-byte v10, v10

    aput-byte v10, v6, v5

    .line 338
    const/4 v3, 0x4

    move v5, v9

    goto :goto_2

    .line 339
    .end local v9    # "op":I
    .restart local v5    # "op":I
    :cond_7
    if-eq v0, v10, :cond_a

    .line 340
    iput v2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 341
    return v1

    .line 321
    :pswitch_4
    if-ltz v0, :cond_8

    .line 322
    shl-int/lit8 v9, v4, 0x6

    or-int v4, v9, v0

    .line 323
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    .line 324
    :cond_8
    if-eq v0, v10, :cond_a

    .line 325
    iput v2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 326
    return v1

    .line 311
    :pswitch_5
    if-ltz v0, :cond_9

    .line 312
    move v4, v0

    .line 313
    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    .line 314
    :cond_9
    if-eq v0, v10, :cond_a

    .line 315
    iput v2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 316
    return v1

    .line 383
    .end local v0    # "d":I
    :cond_a
    :goto_2
    move v0, v8

    goto/16 :goto_0

    .line 385
    .end local v8    # "p":I
    .local v0, "p":I
    :cond_b
    :goto_3
    const/4 v8, 0x1

    if-nez p4, :cond_c

    .line 388
    iput v3, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 389
    iput v4, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->value:I

    .line 390
    iput v5, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->op:I

    .line 391
    return v8

    .line 397
    :cond_c
    packed-switch v3, :pswitch_data_1

    goto :goto_4

    .line 419
    :pswitch_6
    iput v2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 420
    return v1

    .line 414
    :pswitch_7
    add-int/lit8 v1, v5, 0x1

    .end local v5    # "op":I
    .local v1, "op":I
    shr-int/lit8 v2, v4, 0xa

    int-to-byte v2, v2

    aput-byte v2, v6, v5

    .line 415
    add-int/lit8 v5, v1, 0x1

    .end local v1    # "op":I
    .restart local v5    # "op":I
    shr-int/lit8 v2, v4, 0x2

    int-to-byte v2, v2

    aput-byte v2, v6, v1

    .line 416
    goto :goto_4

    .line 409
    :pswitch_8
    add-int/lit8 v1, v5, 0x1

    .end local v5    # "op":I
    .restart local v1    # "op":I
    shr-int/lit8 v2, v4, 0x4

    int-to-byte v2, v2

    aput-byte v2, v6, v5

    .line 410
    move v5, v1

    goto :goto_4

    .line 404
    .end local v1    # "op":I
    .restart local v5    # "op":I
    :pswitch_9
    iput v2, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 405
    return v1

    .line 400
    :pswitch_a
    nop

    .line 427
    :goto_4
    iput v3, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->state:I

    .line 428
    iput v5, p0, Lcom/github/megatronking/stringfog/Base64$Decoder;->op:I

    .line 429
    return v8

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch
.end method
