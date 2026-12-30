.class public final Lz0/l;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:J

.field public final synthetic f:[F

.field public final synthetic g:LD1/r;

.field public final synthetic h:LD1/q;


# direct methods
.method public constructor <init>(J[FLD1/r;LD1/q;)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lz0/l;->e:J

    .line 2
    .line 3
    iput-object p3, p0, Lz0/l;->f:[F

    .line 4
    .line 5
    iput-object p4, p0, Lz0/l;->g:LD1/r;

    .line 6
    .line 7
    iput-object p5, p0, Lz0/l;->h:LD1/q;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz0/o;

    .line 6
    .line 7
    iget v2, v1, Lz0/o;->b:I

    .line 8
    .line 9
    iget-wide v3, v0, Lz0/l;->e:J

    .line 10
    .line 11
    invoke-static {v3, v4}, Lz0/F;->e(J)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    if-le v2, v5, :cond_0

    .line 16
    .line 17
    iget v2, v1, Lz0/o;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {v3, v4}, Lz0/F;->e(J)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_0
    invoke-static {v3, v4}, Lz0/F;->d(J)I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    iget v6, v1, Lz0/o;->c:I

    .line 29
    .line 30
    if-ge v6, v5, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-static {v3, v4}, Lz0/F;->d(J)I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    :goto_1
    invoke-virtual {v1, v2}, Lz0/o;->b(I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-virtual {v1, v6}, Lz0/o;->b(I)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-static {v2, v3}, LY/f;->e(II)J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    iget-object v4, v0, Lz0/l;->g:LD1/r;

    .line 50
    .line 51
    iget v5, v4, LD1/r;->d:I

    .line 52
    .line 53
    iget-object v1, v1, Lz0/o;->a:Lz0/a;

    .line 54
    .line 55
    invoke-static {v2, v3}, Lz0/F;->e(J)I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    invoke-static {v2, v3}, Lz0/F;->d(J)I

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    iget-object v8, v1, Lz0/a;->d:LA0/H;

    .line 64
    .line 65
    iget-object v9, v8, LA0/H;->f:Landroid/text/Layout;

    .line 66
    .line 67
    invoke-virtual {v9}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 68
    .line 69
    .line 70
    move-result-object v10

    .line 71
    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    if-ltz v6, :cond_d

    .line 76
    .line 77
    if-ge v6, v10, :cond_c

    .line 78
    .line 79
    if-le v7, v6, :cond_b

    .line 80
    .line 81
    if-gt v7, v10, :cond_a

    .line 82
    .line 83
    sub-int v10, v7, v6

    .line 84
    .line 85
    mul-int/lit8 v10, v10, 0x4

    .line 86
    .line 87
    iget-object v11, v0, Lz0/l;->f:[F

    .line 88
    .line 89
    array-length v12, v11

    .line 90
    sub-int/2addr v12, v5

    .line 91
    if-lt v12, v10, :cond_9

    .line 92
    .line 93
    invoke-virtual {v9, v6}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 94
    .line 95
    .line 96
    move-result v10

    .line 97
    add-int/lit8 v12, v7, -0x1

    .line 98
    .line 99
    invoke-virtual {v9, v12}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 100
    .line 101
    .line 102
    move-result v12

    .line 103
    new-instance v13, LA0/q;

    .line 104
    .line 105
    invoke-direct {v13, v8}, LA0/q;-><init>(LA0/H;)V

    .line 106
    .line 107
    .line 108
    if-gt v10, v12, :cond_7

    .line 109
    .line 110
    :goto_2
    invoke-virtual {v9, v10}, Landroid/text/Layout;->getLineStart(I)I

    .line 111
    .line 112
    .line 113
    move-result v14

    .line 114
    invoke-virtual {v8, v10}, LA0/H;->f(I)I

    .line 115
    .line 116
    .line 117
    move-result v15

    .line 118
    invoke-static {v6, v14}, Ljava/lang/Math;->max(II)I

    .line 119
    .line 120
    .line 121
    move-result v14

    .line 122
    invoke-static {v7, v15}, Ljava/lang/Math;->min(II)I

    .line 123
    .line 124
    .line 125
    move-result v15

    .line 126
    invoke-virtual {v8, v10}, LA0/H;->g(I)F

    .line 127
    .line 128
    .line 129
    move-result v16

    .line 130
    invoke-virtual {v8, v10}, LA0/H;->e(I)F

    .line 131
    .line 132
    .line 133
    move-result v17

    .line 134
    move/from16 p1, v5

    .line 135
    .line 136
    invoke-virtual {v9, v10}, Landroid/text/Layout;->getParagraphDirection(I)I

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    move/from16 v18, v6

    .line 141
    .line 142
    const/4 v6, 0x1

    .line 143
    move/from16 v19, v7

    .line 144
    .line 145
    const/4 v7, 0x0

    .line 146
    if-ne v5, v6, :cond_2

    .line 147
    .line 148
    move v5, v6

    .line 149
    goto :goto_3

    .line 150
    :cond_2
    move v5, v7

    .line 151
    :goto_3
    move v6, v14

    .line 152
    move/from16 v14, p1

    .line 153
    .line 154
    :goto_4
    if-ge v6, v15, :cond_6

    .line 155
    .line 156
    invoke-virtual {v9, v6}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 157
    .line 158
    .line 159
    move-result v20

    .line 160
    if-eqz v5, :cond_3

    .line 161
    .line 162
    if-nez v20, :cond_3

    .line 163
    .line 164
    move-object/from16 v21, v8

    .line 165
    .line 166
    const/4 v8, 0x1

    .line 167
    invoke-virtual {v13, v6, v7, v7, v8}, LA0/q;->a(IZZZ)F

    .line 168
    .line 169
    .line 170
    move-result v20

    .line 171
    add-int/lit8 v7, v6, 0x1

    .line 172
    .line 173
    invoke-virtual {v13, v7, v8, v8, v8}, LA0/q;->a(IZZZ)F

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    move v8, v7

    .line 178
    move-object/from16 v22, v9

    .line 179
    .line 180
    const/4 v7, 0x0

    .line 181
    const/4 v9, 0x1

    .line 182
    goto :goto_5

    .line 183
    :cond_3
    move-object/from16 v21, v8

    .line 184
    .line 185
    if-eqz v5, :cond_4

    .line 186
    .line 187
    if-eqz v20, :cond_4

    .line 188
    .line 189
    const/4 v7, 0x0

    .line 190
    invoke-virtual {v13, v6, v7, v7, v7}, LA0/q;->a(IZZZ)F

    .line 191
    .line 192
    .line 193
    move-result v8

    .line 194
    move/from16 v20, v8

    .line 195
    .line 196
    add-int/lit8 v8, v6, 0x1

    .line 197
    .line 198
    move-object/from16 v22, v9

    .line 199
    .line 200
    const/4 v9, 0x1

    .line 201
    invoke-virtual {v13, v8, v9, v9, v7}, LA0/q;->a(IZZZ)F

    .line 202
    .line 203
    .line 204
    move-result v8

    .line 205
    move/from16 v23, v20

    .line 206
    .line 207
    move/from16 v20, v8

    .line 208
    .line 209
    move/from16 v8, v23

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_4
    move-object/from16 v22, v9

    .line 213
    .line 214
    const/4 v7, 0x0

    .line 215
    const/4 v9, 0x1

    .line 216
    if-nez v5, :cond_5

    .line 217
    .line 218
    if-eqz v20, :cond_5

    .line 219
    .line 220
    invoke-virtual {v13, v6, v7, v7, v9}, LA0/q;->a(IZZZ)F

    .line 221
    .line 222
    .line 223
    move-result v8

    .line 224
    add-int/lit8 v7, v6, 0x1

    .line 225
    .line 226
    invoke-virtual {v13, v7, v9, v9, v9}, LA0/q;->a(IZZZ)F

    .line 227
    .line 228
    .line 229
    move-result v7

    .line 230
    move/from16 v20, v7

    .line 231
    .line 232
    const/4 v7, 0x0

    .line 233
    goto :goto_5

    .line 234
    :cond_5
    invoke-virtual {v13, v6, v7, v7, v7}, LA0/q;->a(IZZZ)F

    .line 235
    .line 236
    .line 237
    move-result v20

    .line 238
    add-int/lit8 v8, v6, 0x1

    .line 239
    .line 240
    invoke-virtual {v13, v8, v9, v9, v7}, LA0/q;->a(IZZZ)F

    .line 241
    .line 242
    .line 243
    move-result v8

    .line 244
    :goto_5
    aput v20, v11, v14

    .line 245
    .line 246
    add-int/lit8 v20, v14, 0x1

    .line 247
    .line 248
    aput v16, v11, v20

    .line 249
    .line 250
    add-int/lit8 v20, v14, 0x2

    .line 251
    .line 252
    aput v8, v11, v20

    .line 253
    .line 254
    add-int/lit8 v8, v14, 0x3

    .line 255
    .line 256
    aput v17, v11, v8

    .line 257
    .line 258
    add-int/lit8 v14, v14, 0x4

    .line 259
    .line 260
    add-int/lit8 v6, v6, 0x1

    .line 261
    .line 262
    move-object/from16 v8, v21

    .line 263
    .line 264
    move-object/from16 v9, v22

    .line 265
    .line 266
    goto :goto_4

    .line 267
    :cond_6
    move-object/from16 v21, v8

    .line 268
    .line 269
    move-object/from16 v22, v9

    .line 270
    .line 271
    if-eq v10, v12, :cond_7

    .line 272
    .line 273
    add-int/lit8 v10, v10, 0x1

    .line 274
    .line 275
    move v5, v14

    .line 276
    move/from16 v6, v18

    .line 277
    .line 278
    move/from16 v7, v19

    .line 279
    .line 280
    move-object/from16 v8, v21

    .line 281
    .line 282
    move-object/from16 v9, v22

    .line 283
    .line 284
    goto/16 :goto_2

    .line 285
    .line 286
    :cond_7
    iget v5, v4, LD1/r;->d:I

    .line 287
    .line 288
    invoke-static {v2, v3}, Lz0/F;->c(J)I

    .line 289
    .line 290
    .line 291
    move-result v2

    .line 292
    mul-int/lit8 v2, v2, 0x4

    .line 293
    .line 294
    add-int/2addr v2, v5

    .line 295
    iget v3, v4, LD1/r;->d:I

    .line 296
    .line 297
    :goto_6
    iget-object v5, v0, Lz0/l;->h:LD1/q;

    .line 298
    .line 299
    if-ge v3, v2, :cond_8

    .line 300
    .line 301
    add-int/lit8 v6, v3, 0x1

    .line 302
    .line 303
    aget v7, v11, v6

    .line 304
    .line 305
    iget v5, v5, LD1/q;->d:F

    .line 306
    .line 307
    add-float/2addr v7, v5

    .line 308
    aput v7, v11, v6

    .line 309
    .line 310
    add-int/lit8 v6, v3, 0x3

    .line 311
    .line 312
    aget v7, v11, v6

    .line 313
    .line 314
    add-float/2addr v7, v5

    .line 315
    aput v7, v11, v6

    .line 316
    .line 317
    add-int/lit8 v3, v3, 0x4

    .line 318
    .line 319
    goto :goto_6

    .line 320
    :cond_8
    iput v2, v4, LD1/r;->d:I

    .line 321
    .line 322
    iget v2, v5, LD1/q;->d:F

    .line 323
    .line 324
    invoke-virtual {v1}, Lz0/a;->b()F

    .line 325
    .line 326
    .line 327
    move-result v1

    .line 328
    add-float/2addr v1, v2

    .line 329
    iput v1, v5, LD1/q;->d:F

    .line 330
    .line 331
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 332
    .line 333
    return-object v1

    .line 334
    :cond_9
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 335
    .line 336
    const-string v2, "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4"

    .line 337
    .line 338
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    throw v1

    .line 342
    :cond_a
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 343
    .line 344
    const-string v2, "endOffset must be smaller or equal to text length"

    .line 345
    .line 346
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw v1

    .line 350
    :cond_b
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 351
    .line 352
    const-string v2, "endOffset must be greater than startOffset"

    .line 353
    .line 354
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    throw v1

    .line 358
    :cond_c
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 359
    .line 360
    const-string v2, "startOffset must be less than text length"

    .line 361
    .line 362
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    throw v1

    .line 366
    :cond_d
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 367
    .line 368
    const-string v2, "startOffset must be > 0"

    .line 369
    .line 370
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    throw v1
.end method
