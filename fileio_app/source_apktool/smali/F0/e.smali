.class public final LF0/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lr0/w;

.field public final b:LF0/n;

.field public final c:Ljava/lang/Object;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:LF0/y;

.field public k:Lz0/D;

.field public l:LD/N;

.field public m:LD1/j;

.field public n:LY/e;

.field public o:LY/e;

.field public final p:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

.field public final q:[F

.field public final r:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Lr0/w;LF0/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF0/e;->a:Lr0/w;

    .line 5
    .line 6
    iput-object p2, p0, LF0/e;->b:LF0/n;

    .line 7
    .line 8
    new-instance p1, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LF0/e;->c:Ljava/lang/Object;

    .line 14
    .line 15
    sget-object p1, LF0/d;->g:LF0/d;

    .line 16
    .line 17
    iput-object p1, p0, LF0/e;->m:LD1/j;

    .line 18
    .line 19
    new-instance p1, Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 20
    .line 21
    invoke-direct {p1}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, LF0/e;->p:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 25
    .line 26
    invoke-static {}, LZ/D;->a()[F

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, LF0/e;->q:[F

    .line 31
    .line 32
    new-instance p1, Landroid/graphics/Matrix;

    .line 33
    .line 34
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LF0/e;->r:Landroid/graphics/Matrix;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LF0/e;->b:LF0/n;

    .line 4
    .line 5
    iget-object v2, v1, LF0/n;->a:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-interface {v2}, Lr1/d;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    check-cast v3, Landroid/view/inputmethod/InputMethodManager;

    .line 12
    .line 13
    iget-object v1, v1, LF0/n;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {v3, v1}, Landroid/view/inputmethod/InputMethodManager;->isActive(Landroid/view/View;)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v3, v0, LF0/e;->m:LD1/j;

    .line 25
    .line 26
    new-instance v4, LZ/D;

    .line 27
    .line 28
    iget-object v5, v0, LF0/e;->q:[F

    .line 29
    .line 30
    invoke-direct {v4, v5}, LZ/D;-><init>([F)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    iget-object v3, v0, LF0/e;->a:Lr0/w;

    .line 37
    .line 38
    invoke-virtual {v3}, Lr0/w;->C()V

    .line 39
    .line 40
    .line 41
    iget-object v4, v3, Lr0/w;->O:[F

    .line 42
    .line 43
    invoke-static {v5, v4}, LZ/D;->g([F[F)V

    .line 44
    .line 45
    .line 46
    iget-wide v6, v3, Lr0/w;->S:J

    .line 47
    .line 48
    invoke-static {v6, v7}, LY/c;->d(J)F

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    iget-wide v6, v3, Lr0/w;->S:J

    .line 53
    .line 54
    invoke-static {v6, v7}, LY/c;->e(J)F

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    iget-object v3, v3, Lr0/w;->N:[F

    .line 59
    .line 60
    invoke-static {v3}, LZ/D;->d([F)V

    .line 61
    .line 62
    .line 63
    invoke-static {v3, v4, v6}, LZ/D;->i([FFF)V

    .line 64
    .line 65
    .line 66
    invoke-static {v5, v3}, Lr0/Q;->n([F[F)V

    .line 67
    .line 68
    .line 69
    iget-object v3, v0, LF0/e;->r:Landroid/graphics/Matrix;

    .line 70
    .line 71
    invoke-static {v3, v5}, LZ/J;->v(Landroid/graphics/Matrix;[F)V

    .line 72
    .line 73
    .line 74
    iget-object v4, v0, LF0/e;->j:LF0/y;

    .line 75
    .line 76
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v5, v0, LF0/e;->l:LD/N;

    .line 80
    .line 81
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    iget-object v6, v0, LF0/e;->k:Lz0/D;

    .line 85
    .line 86
    invoke-static {v6}, LD1/i;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v7, v0, LF0/e;->n:LY/e;

    .line 90
    .line 91
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object v8, v0, LF0/e;->o:LY/e;

    .line 95
    .line 96
    invoke-static {v8}, LD1/i;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-boolean v9, v0, LF0/e;->f:Z

    .line 100
    .line 101
    iget-boolean v10, v0, LF0/e;->g:Z

    .line 102
    .line 103
    iget-boolean v11, v0, LF0/e;->h:Z

    .line 104
    .line 105
    iget-boolean v12, v0, LF0/e;->i:Z

    .line 106
    .line 107
    iget-object v15, v0, LF0/e;->p:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 108
    .line 109
    invoke-virtual {v15}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->reset()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v15, v3}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setMatrix(Landroid/graphics/Matrix;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 113
    .line 114
    .line 115
    iget-wide v13, v4, LF0/y;->b:J

    .line 116
    .line 117
    invoke-static {v13, v14}, Lz0/F;->e(J)I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    invoke-static {v13, v14}, Lz0/F;->d(J)I

    .line 122
    .line 123
    .line 124
    move-result v13

    .line 125
    invoke-virtual {v15, v3, v13}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setSelectionRange(II)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 126
    .line 127
    .line 128
    sget-object v14, LK0/f;->e:LK0/f;

    .line 129
    .line 130
    const/16 v20, 0x1

    .line 131
    .line 132
    if-eqz v9, :cond_8

    .line 133
    .line 134
    if-gez v3, :cond_1

    .line 135
    .line 136
    goto/16 :goto_4

    .line 137
    .line 138
    :cond_1
    invoke-virtual {v5, v3}, LD/N;->a(I)I

    .line 139
    .line 140
    .line 141
    invoke-virtual {v6, v3}, Lz0/D;->c(I)LY/e;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    const/16 v16, 0x20

    .line 146
    .line 147
    move-object/from16 v17, v14

    .line 148
    .line 149
    iget-wide v13, v6, Lz0/D;->c:J

    .line 150
    .line 151
    shr-long v13, v13, v16

    .line 152
    .line 153
    long-to-int v13, v13

    .line 154
    int-to-float v13, v13

    .line 155
    iget v14, v9, LY/e;->a:F

    .line 156
    .line 157
    const/4 v0, 0x0

    .line 158
    invoke-static {v14, v0, v13}, La/a;->t(FFF)F

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    iget v0, v9, LY/e;->b:F

    .line 163
    .line 164
    invoke-static {v7, v14, v0}, Li0/c;->k(LY/e;FF)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    iget v13, v9, LY/e;->d:F

    .line 169
    .line 170
    invoke-static {v7, v14, v13}, Li0/c;->k(LY/e;FF)Z

    .line 171
    .line 172
    .line 173
    move-result v13

    .line 174
    invoke-virtual {v6, v3}, Lz0/D;->a(I)LK0/f;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    move-object/from16 v21, v1

    .line 179
    .line 180
    move-object/from16 v1, v17

    .line 181
    .line 182
    if-ne v3, v1, :cond_2

    .line 183
    .line 184
    move/from16 v3, v20

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_2
    const/4 v3, 0x0

    .line 188
    :goto_0
    if-nez v0, :cond_4

    .line 189
    .line 190
    if-eqz v13, :cond_3

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_3
    const/16 v16, 0x0

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_4
    :goto_1
    move/from16 v16, v20

    .line 197
    .line 198
    :goto_2
    if-eqz v0, :cond_5

    .line 199
    .line 200
    if-nez v13, :cond_6

    .line 201
    .line 202
    :cond_5
    or-int/lit8 v16, v16, 0x2

    .line 203
    .line 204
    :cond_6
    if-eqz v3, :cond_7

    .line 205
    .line 206
    or-int/lit8 v0, v16, 0x4

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_7
    move/from16 v0, v16

    .line 210
    .line 211
    :goto_3
    iget v3, v9, LY/e;->b:F

    .line 212
    .line 213
    iget v9, v9, LY/e;->d:F

    .line 214
    .line 215
    move-object/from16 v17, v1

    .line 216
    .line 217
    const/4 v1, 0x0

    .line 218
    move-object v13, v15

    .line 219
    move-object/from16 v1, v17

    .line 220
    .line 221
    move-object/from16 v22, v2

    .line 222
    .line 223
    move-object v2, v15

    .line 224
    move v15, v3

    .line 225
    move/from16 v16, v9

    .line 226
    .line 227
    move/from16 v17, v9

    .line 228
    .line 229
    move/from16 v18, v0

    .line 230
    .line 231
    invoke-virtual/range {v13 .. v18}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setInsertionMarkerLocation(FFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 232
    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_8
    :goto_4
    move-object/from16 v21, v1

    .line 236
    .line 237
    move-object/from16 v22, v2

    .line 238
    .line 239
    move-object v1, v14

    .line 240
    move-object v2, v15

    .line 241
    :goto_5
    if-eqz v10, :cond_11

    .line 242
    .line 243
    const/4 v0, -0x1

    .line 244
    iget-object v3, v4, LF0/y;->c:Lz0/F;

    .line 245
    .line 246
    if-eqz v3, :cond_9

    .line 247
    .line 248
    iget-wide v9, v3, Lz0/F;->a:J

    .line 249
    .line 250
    invoke-static {v9, v10}, Lz0/F;->e(J)I

    .line 251
    .line 252
    .line 253
    move-result v9

    .line 254
    goto :goto_6

    .line 255
    :cond_9
    move v9, v0

    .line 256
    :goto_6
    if-eqz v3, :cond_a

    .line 257
    .line 258
    iget-wide v13, v3, Lz0/F;->a:J

    .line 259
    .line 260
    invoke-static {v13, v14}, Lz0/F;->d(J)I

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    :cond_a
    if-ltz v9, :cond_11

    .line 265
    .line 266
    if-ge v9, v0, :cond_11

    .line 267
    .line 268
    iget-object v3, v4, LF0/y;->a:Lz0/f;

    .line 269
    .line 270
    iget-object v3, v3, Lz0/f;->a:Ljava/lang/String;

    .line 271
    .line 272
    invoke-virtual {v3, v9, v0}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    invoke-virtual {v2, v9, v3}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setComposingText(ILjava/lang/CharSequence;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 277
    .line 278
    .line 279
    invoke-virtual {v5, v9}, LD/N;->a(I)I

    .line 280
    .line 281
    .line 282
    invoke-virtual {v5, v0}, LD/N;->a(I)I

    .line 283
    .line 284
    .line 285
    sub-int v3, v0, v9

    .line 286
    .line 287
    mul-int/lit8 v3, v3, 0x4

    .line 288
    .line 289
    new-array v3, v3, [F

    .line 290
    .line 291
    invoke-static {v9, v0}, LY/f;->e(II)J

    .line 292
    .line 293
    .line 294
    move-result-wide v13

    .line 295
    iget-object v4, v6, Lz0/D;->b:Lz0/m;

    .line 296
    .line 297
    invoke-virtual {v4, v13, v14, v3}, Lz0/m;->a(J[F)V

    .line 298
    .line 299
    .line 300
    move v4, v9

    .line 301
    :goto_7
    if-ge v4, v0, :cond_11

    .line 302
    .line 303
    invoke-virtual {v5, v4}, LD/N;->a(I)I

    .line 304
    .line 305
    .line 306
    sub-int v10, v4, v9

    .line 307
    .line 308
    mul-int/lit8 v10, v10, 0x4

    .line 309
    .line 310
    aget v15, v3, v10

    .line 311
    .line 312
    add-int/lit8 v13, v10, 0x1

    .line 313
    .line 314
    aget v14, v3, v13

    .line 315
    .line 316
    add-int/lit8 v13, v10, 0x2

    .line 317
    .line 318
    aget v13, v3, v13

    .line 319
    .line 320
    add-int/lit8 v10, v10, 0x3

    .line 321
    .line 322
    aget v10, v3, v10

    .line 323
    .line 324
    move/from16 v23, v0

    .line 325
    .line 326
    iget v0, v7, LY/e;->c:F

    .line 327
    .line 328
    cmpg-float v0, v0, v15

    .line 329
    .line 330
    if-lez v0, :cond_d

    .line 331
    .line 332
    iget v0, v7, LY/e;->a:F

    .line 333
    .line 334
    cmpg-float v0, v13, v0

    .line 335
    .line 336
    if-gtz v0, :cond_b

    .line 337
    .line 338
    goto :goto_8

    .line 339
    :cond_b
    iget v0, v7, LY/e;->d:F

    .line 340
    .line 341
    cmpg-float v0, v0, v14

    .line 342
    .line 343
    if-lez v0, :cond_d

    .line 344
    .line 345
    iget v0, v7, LY/e;->b:F

    .line 346
    .line 347
    cmpg-float v0, v10, v0

    .line 348
    .line 349
    if-gtz v0, :cond_c

    .line 350
    .line 351
    goto :goto_8

    .line 352
    :cond_c
    move/from16 v0, v20

    .line 353
    .line 354
    goto :goto_9

    .line 355
    :cond_d
    :goto_8
    const/4 v0, 0x0

    .line 356
    :goto_9
    invoke-static {v7, v15, v14}, Li0/c;->k(LY/e;FF)Z

    .line 357
    .line 358
    .line 359
    move-result v16

    .line 360
    if-eqz v16, :cond_f

    .line 361
    .line 362
    invoke-static {v7, v13, v10}, Li0/c;->k(LY/e;FF)Z

    .line 363
    .line 364
    .line 365
    move-result v16

    .line 366
    if-nez v16, :cond_e

    .line 367
    .line 368
    goto :goto_b

    .line 369
    :cond_e
    :goto_a
    move-object/from16 v24, v3

    .line 370
    .line 371
    goto :goto_c

    .line 372
    :cond_f
    :goto_b
    or-int/lit8 v0, v0, 0x2

    .line 373
    .line 374
    goto :goto_a

    .line 375
    :goto_c
    invoke-virtual {v6, v4}, Lz0/D;->a(I)LK0/f;

    .line 376
    .line 377
    .line 378
    move-result-object v3

    .line 379
    if-ne v3, v1, :cond_10

    .line 380
    .line 381
    or-int/lit8 v0, v0, 0x4

    .line 382
    .line 383
    :cond_10
    move/from16 v19, v0

    .line 384
    .line 385
    move v0, v13

    .line 386
    move-object v13, v2

    .line 387
    move v3, v14

    .line 388
    move v14, v4

    .line 389
    move/from16 v16, v3

    .line 390
    .line 391
    move/from16 v17, v0

    .line 392
    .line 393
    move/from16 v18, v10

    .line 394
    .line 395
    invoke-virtual/range {v13 .. v19}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->addCharacterBounds(IFFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 396
    .line 397
    .line 398
    add-int/lit8 v4, v4, 0x1

    .line 399
    .line 400
    move/from16 v0, v23

    .line 401
    .line 402
    move-object/from16 v3, v24

    .line 403
    .line 404
    goto :goto_7

    .line 405
    :cond_11
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 406
    .line 407
    const/16 v1, 0x21

    .line 408
    .line 409
    if-lt v0, v1, :cond_12

    .line 410
    .line 411
    if-eqz v11, :cond_12

    .line 412
    .line 413
    invoke-static {v2, v8}, LF0/b;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;LY/e;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 414
    .line 415
    .line 416
    :cond_12
    const/16 v1, 0x22

    .line 417
    .line 418
    if-lt v0, v1, :cond_13

    .line 419
    .line 420
    if-eqz v12, :cond_13

    .line 421
    .line 422
    invoke-static {v2, v6, v7}, LF0/c;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lz0/D;LY/e;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 423
    .line 424
    .line 425
    :cond_13
    invoke-virtual {v2}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->build()Landroid/view/inputmethod/CursorAnchorInfo;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    invoke-interface/range {v22 .. v22}, Lr1/d;->getValue()Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 434
    .line 435
    move-object/from16 v2, v21

    .line 436
    .line 437
    invoke-virtual {v1, v2, v0}, Landroid/view/inputmethod/InputMethodManager;->updateCursorAnchorInfo(Landroid/view/View;Landroid/view/inputmethod/CursorAnchorInfo;)V

    .line 438
    .line 439
    .line 440
    const/4 v1, 0x0

    .line 441
    move-object/from16 v0, p0

    .line 442
    .line 443
    iput-boolean v1, v0, LF0/e;->e:Z

    .line 444
    .line 445
    return-void
.end method
