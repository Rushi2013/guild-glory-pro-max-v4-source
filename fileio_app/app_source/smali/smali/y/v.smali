.class public final Ly/v;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ly/c;

.field public final b:Ly/s;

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

.field public m:LY/e;

.field public n:LY/e;

.field public final o:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

.field public final p:[F

.field public final q:Landroid/graphics/Matrix;


# direct methods
.method public constructor <init>(Ly/c;Ly/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly/v;->a:Ly/c;

    .line 5
    .line 6
    iput-object p2, p0, Ly/v;->b:Ly/s;

    .line 7
    .line 8
    new-instance p1, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Ly/v;->c:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance p1, Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 16
    .line 17
    invoke-direct {p1}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Ly/v;->o:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 21
    .line 22
    invoke-static {}, LZ/D;->a()[F

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Ly/v;->p:[F

    .line 27
    .line 28
    new-instance p1, Landroid/graphics/Matrix;

    .line 29
    .line 30
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Ly/v;->q:Landroid/graphics/Matrix;

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ly/v;->b:Ly/s;

    .line 4
    .line 5
    invoke-virtual {v1}, Ly/s;->t()Landroid/view/inputmethod/InputMethodManager;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, v1, Ly/s;->e:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Landroid/view/inputmethod/InputMethodManager;->isActive(Landroid/view/View;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_17

    .line 18
    .line 19
    iget-object v2, v0, Ly/v;->j:LF0/y;

    .line 20
    .line 21
    if-eqz v2, :cond_17

    .line 22
    .line 23
    iget-object v2, v0, Ly/v;->l:LD/N;

    .line 24
    .line 25
    if-eqz v2, :cond_17

    .line 26
    .line 27
    iget-object v2, v0, Ly/v;->k:Lz0/D;

    .line 28
    .line 29
    if-eqz v2, :cond_17

    .line 30
    .line 31
    iget-object v2, v0, Ly/v;->m:LY/e;

    .line 32
    .line 33
    if-eqz v2, :cond_17

    .line 34
    .line 35
    iget-object v2, v0, Ly/v;->n:LY/e;

    .line 36
    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    goto/16 :goto_f

    .line 40
    .line 41
    :cond_0
    iget-object v2, v0, Ly/v;->p:[F

    .line 42
    .line 43
    invoke-static {v2}, LZ/D;->d([F)V

    .line 44
    .line 45
    .line 46
    iget-object v4, v0, Ly/v;->a:Ly/c;

    .line 47
    .line 48
    iget-object v4, v4, Ly/c;->l:Ly/u;

    .line 49
    .line 50
    iget-object v4, v4, Ly/u;->t:LG/j0;

    .line 51
    .line 52
    invoke-virtual {v4}, LG/j0;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Lo0/p;

    .line 57
    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    invoke-interface {v4}, Lo0/p;->r()Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const/4 v4, 0x0

    .line 68
    :goto_0
    if-nez v4, :cond_2

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    invoke-interface {v4, v2}, Lo0/p;->w([F)V

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_1
    iget-object v4, v0, Ly/v;->n:LY/e;

    .line 75
    .line 76
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget v4, v4, LY/e;->a:F

    .line 80
    .line 81
    neg-float v4, v4

    .line 82
    iget-object v5, v0, Ly/v;->n:LY/e;

    .line 83
    .line 84
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iget v5, v5, LY/e;->b:F

    .line 88
    .line 89
    neg-float v5, v5

    .line 90
    const/4 v6, 0x0

    .line 91
    invoke-static {v2, v4, v5, v6}, LZ/D;->h([FFFF)V

    .line 92
    .line 93
    .line 94
    iget-object v4, v0, Ly/v;->q:Landroid/graphics/Matrix;

    .line 95
    .line 96
    invoke-static {v4, v2}, LZ/J;->v(Landroid/graphics/Matrix;[F)V

    .line 97
    .line 98
    .line 99
    iget-object v2, v0, Ly/v;->j:LF0/y;

    .line 100
    .line 101
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object v5, v0, Ly/v;->l:LD/N;

    .line 105
    .line 106
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object v7, v0, Ly/v;->k:Lz0/D;

    .line 110
    .line 111
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object v8, v0, Ly/v;->m:LY/e;

    .line 115
    .line 116
    invoke-static {v8}, LD1/i;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    iget-object v9, v0, Ly/v;->n:LY/e;

    .line 120
    .line 121
    invoke-static {v9}, LD1/i;->b(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-boolean v10, v0, Ly/v;->f:Z

    .line 125
    .line 126
    iget-boolean v11, v0, Ly/v;->g:Z

    .line 127
    .line 128
    iget-boolean v12, v0, Ly/v;->h:Z

    .line 129
    .line 130
    iget-boolean v13, v0, Ly/v;->i:Z

    .line 131
    .line 132
    iget-object v15, v0, Ly/v;->o:Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 133
    .line 134
    invoke-virtual {v15}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->reset()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v15, v4}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setMatrix(Landroid/graphics/Matrix;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 138
    .line 139
    .line 140
    move-object/from16 v21, v7

    .line 141
    .line 142
    iget-wide v6, v2, LF0/y;->b:J

    .line 143
    .line 144
    invoke-static {v6, v7}, Lz0/F;->e(J)I

    .line 145
    .line 146
    .line 147
    move-result v14

    .line 148
    invoke-static {v6, v7}, Lz0/F;->d(J)I

    .line 149
    .line 150
    .line 151
    move-result v6

    .line 152
    invoke-virtual {v15, v14, v6}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setSelectionRange(II)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 153
    .line 154
    .line 155
    sget-object v6, LK0/f;->e:LK0/f;

    .line 156
    .line 157
    if-eqz v10, :cond_b

    .line 158
    .line 159
    if-gez v14, :cond_4

    .line 160
    .line 161
    goto :goto_6

    .line 162
    :cond_4
    invoke-virtual {v5, v14}, LD/N;->a(I)I

    .line 163
    .line 164
    .line 165
    move-object/from16 v10, v21

    .line 166
    .line 167
    invoke-virtual {v10, v14}, Lz0/D;->c(I)LY/e;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    const/16 v17, 0x20

    .line 172
    .line 173
    move-object/from16 v22, v5

    .line 174
    .line 175
    iget-wide v4, v10, Lz0/D;->c:J

    .line 176
    .line 177
    shr-long v4, v4, v17

    .line 178
    .line 179
    long-to-int v4, v4

    .line 180
    int-to-float v4, v4

    .line 181
    iget v5, v7, LY/e;->a:F

    .line 182
    .line 183
    const/4 v0, 0x0

    .line 184
    invoke-static {v5, v0, v4}, La/a;->t(FFF)F

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    iget v4, v7, LY/e;->b:F

    .line 189
    .line 190
    invoke-static {v8, v0, v4}, LY/f;->n(LY/e;FF)Z

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    iget v5, v7, LY/e;->d:F

    .line 195
    .line 196
    invoke-static {v8, v0, v5}, LY/f;->n(LY/e;FF)Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    invoke-virtual {v10, v14}, Lz0/D;->a(I)LK0/f;

    .line 201
    .line 202
    .line 203
    move-result-object v14

    .line 204
    if-ne v14, v6, :cond_5

    .line 205
    .line 206
    const/4 v14, 0x1

    .line 207
    goto :goto_2

    .line 208
    :cond_5
    const/4 v14, 0x0

    .line 209
    :goto_2
    if-nez v4, :cond_7

    .line 210
    .line 211
    if-eqz v5, :cond_6

    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_6
    const/16 v16, 0x0

    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_7
    :goto_3
    const/16 v16, 0x1

    .line 218
    .line 219
    :goto_4
    if-eqz v4, :cond_8

    .line 220
    .line 221
    if-nez v5, :cond_9

    .line 222
    .line 223
    :cond_8
    or-int/lit8 v16, v16, 0x2

    .line 224
    .line 225
    :cond_9
    if-eqz v14, :cond_a

    .line 226
    .line 227
    or-int/lit8 v4, v16, 0x4

    .line 228
    .line 229
    move/from16 v19, v4

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_a
    move/from16 v19, v16

    .line 233
    .line 234
    :goto_5
    iget v4, v7, LY/e;->b:F

    .line 235
    .line 236
    iget v5, v7, LY/e;->d:F

    .line 237
    .line 238
    move-object v14, v15

    .line 239
    move-object v7, v15

    .line 240
    move v15, v0

    .line 241
    move/from16 v16, v4

    .line 242
    .line 243
    move/from16 v17, v5

    .line 244
    .line 245
    move/from16 v18, v5

    .line 246
    .line 247
    invoke-virtual/range {v14 .. v19}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setInsertionMarkerLocation(FFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 248
    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_b
    :goto_6
    move-object/from16 v22, v5

    .line 252
    .line 253
    move-object v7, v15

    .line 254
    move-object/from16 v10, v21

    .line 255
    .line 256
    :goto_7
    if-eqz v11, :cond_14

    .line 257
    .line 258
    const/4 v0, -0x1

    .line 259
    iget-object v4, v2, LF0/y;->c:Lz0/F;

    .line 260
    .line 261
    if-eqz v4, :cond_c

    .line 262
    .line 263
    iget-wide v14, v4, Lz0/F;->a:J

    .line 264
    .line 265
    invoke-static {v14, v15}, Lz0/F;->e(J)I

    .line 266
    .line 267
    .line 268
    move-result v5

    .line 269
    goto :goto_8

    .line 270
    :cond_c
    move v5, v0

    .line 271
    :goto_8
    if-eqz v4, :cond_d

    .line 272
    .line 273
    iget-wide v14, v4, Lz0/F;->a:J

    .line 274
    .line 275
    invoke-static {v14, v15}, Lz0/F;->d(J)I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    :cond_d
    if-ltz v5, :cond_14

    .line 280
    .line 281
    if-ge v5, v0, :cond_14

    .line 282
    .line 283
    iget-object v2, v2, LF0/y;->a:Lz0/f;

    .line 284
    .line 285
    iget-object v2, v2, Lz0/f;->a:Ljava/lang/String;

    .line 286
    .line 287
    invoke-virtual {v2, v5, v0}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {v7, v5, v2}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->setComposingText(ILjava/lang/CharSequence;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 292
    .line 293
    .line 294
    move-object/from16 v2, v22

    .line 295
    .line 296
    invoke-virtual {v2, v5}, LD/N;->a(I)I

    .line 297
    .line 298
    .line 299
    invoke-virtual {v2, v0}, LD/N;->a(I)I

    .line 300
    .line 301
    .line 302
    sub-int v4, v0, v5

    .line 303
    .line 304
    mul-int/lit8 v4, v4, 0x4

    .line 305
    .line 306
    new-array v4, v4, [F

    .line 307
    .line 308
    invoke-static {v5, v0}, LY/f;->e(II)J

    .line 309
    .line 310
    .line 311
    move-result-wide v14

    .line 312
    iget-object v11, v10, Lz0/D;->b:Lz0/m;

    .line 313
    .line 314
    invoke-virtual {v11, v14, v15, v4}, Lz0/m;->a(J[F)V

    .line 315
    .line 316
    .line 317
    move v11, v5

    .line 318
    :goto_9
    if-ge v11, v0, :cond_14

    .line 319
    .line 320
    invoke-virtual {v2, v11}, LD/N;->a(I)I

    .line 321
    .line 322
    .line 323
    sub-int v14, v11, v5

    .line 324
    .line 325
    mul-int/lit8 v14, v14, 0x4

    .line 326
    .line 327
    aget v15, v4, v14

    .line 328
    .line 329
    add-int/lit8 v16, v14, 0x1

    .line 330
    .line 331
    move/from16 v22, v0

    .line 332
    .line 333
    aget v0, v4, v16

    .line 334
    .line 335
    add-int/lit8 v16, v14, 0x2

    .line 336
    .line 337
    move-object/from16 v23, v2

    .line 338
    .line 339
    aget v2, v4, v16

    .line 340
    .line 341
    add-int/lit8 v14, v14, 0x3

    .line 342
    .line 343
    aget v14, v4, v14

    .line 344
    .line 345
    move-object/from16 v24, v4

    .line 346
    .line 347
    iget v4, v8, LY/e;->c:F

    .line 348
    .line 349
    cmpg-float v4, v4, v15

    .line 350
    .line 351
    if-lez v4, :cond_10

    .line 352
    .line 353
    iget v4, v8, LY/e;->a:F

    .line 354
    .line 355
    cmpg-float v4, v2, v4

    .line 356
    .line 357
    if-gtz v4, :cond_e

    .line 358
    .line 359
    goto :goto_a

    .line 360
    :cond_e
    iget v4, v8, LY/e;->d:F

    .line 361
    .line 362
    cmpg-float v4, v4, v0

    .line 363
    .line 364
    if-lez v4, :cond_10

    .line 365
    .line 366
    iget v4, v8, LY/e;->b:F

    .line 367
    .line 368
    cmpg-float v4, v14, v4

    .line 369
    .line 370
    if-gtz v4, :cond_f

    .line 371
    .line 372
    goto :goto_a

    .line 373
    :cond_f
    const/4 v4, 0x1

    .line 374
    goto :goto_b

    .line 375
    :cond_10
    :goto_a
    const/4 v4, 0x0

    .line 376
    :goto_b
    invoke-static {v8, v15, v0}, LY/f;->n(LY/e;FF)Z

    .line 377
    .line 378
    .line 379
    move-result v16

    .line 380
    if-eqz v16, :cond_12

    .line 381
    .line 382
    invoke-static {v8, v2, v14}, LY/f;->n(LY/e;FF)Z

    .line 383
    .line 384
    .line 385
    move-result v16

    .line 386
    if-nez v16, :cond_11

    .line 387
    .line 388
    goto :goto_d

    .line 389
    :cond_11
    :goto_c
    move/from16 v25, v5

    .line 390
    .line 391
    goto :goto_e

    .line 392
    :cond_12
    :goto_d
    or-int/lit8 v4, v4, 0x2

    .line 393
    .line 394
    goto :goto_c

    .line 395
    :goto_e
    invoke-virtual {v10, v11}, Lz0/D;->a(I)LK0/f;

    .line 396
    .line 397
    .line 398
    move-result-object v5

    .line 399
    if-ne v5, v6, :cond_13

    .line 400
    .line 401
    or-int/lit8 v4, v4, 0x4

    .line 402
    .line 403
    :cond_13
    move/from16 v20, v4

    .line 404
    .line 405
    move v4, v14

    .line 406
    move-object v14, v7

    .line 407
    move v5, v15

    .line 408
    move v15, v11

    .line 409
    move/from16 v16, v5

    .line 410
    .line 411
    move/from16 v17, v0

    .line 412
    .line 413
    move/from16 v18, v2

    .line 414
    .line 415
    move/from16 v19, v4

    .line 416
    .line 417
    invoke-virtual/range {v14 .. v20}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->addCharacterBounds(IFFFFI)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 418
    .line 419
    .line 420
    add-int/lit8 v11, v11, 0x1

    .line 421
    .line 422
    move/from16 v0, v22

    .line 423
    .line 424
    move-object/from16 v2, v23

    .line 425
    .line 426
    move-object/from16 v4, v24

    .line 427
    .line 428
    move/from16 v5, v25

    .line 429
    .line 430
    goto :goto_9

    .line 431
    :cond_14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 432
    .line 433
    const/16 v2, 0x21

    .line 434
    .line 435
    if-lt v0, v2, :cond_15

    .line 436
    .line 437
    if-eqz v12, :cond_15

    .line 438
    .line 439
    invoke-static {v7, v9}, Ly/i;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;LY/e;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 440
    .line 441
    .line 442
    :cond_15
    const/16 v2, 0x22

    .line 443
    .line 444
    if-lt v0, v2, :cond_16

    .line 445
    .line 446
    if-eqz v13, :cond_16

    .line 447
    .line 448
    invoke-static {v7, v10, v8}, Ly/j;->a(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lz0/D;LY/e;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;

    .line 449
    .line 450
    .line 451
    :cond_16
    invoke-virtual {v7}, Landroid/view/inputmethod/CursorAnchorInfo$Builder;->build()Landroid/view/inputmethod/CursorAnchorInfo;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    invoke-virtual {v1}, Ly/s;->t()Landroid/view/inputmethod/InputMethodManager;

    .line 456
    .line 457
    .line 458
    move-result-object v1

    .line 459
    invoke-virtual {v1, v3, v0}, Landroid/view/inputmethod/InputMethodManager;->updateCursorAnchorInfo(Landroid/view/View;Landroid/view/inputmethod/CursorAnchorInfo;)V

    .line 460
    .line 461
    .line 462
    const/4 v1, 0x0

    .line 463
    move-object/from16 v0, p0

    .line 464
    .line 465
    iput-boolean v1, v0, Ly/v;->e:Z

    .line 466
    .line 467
    :cond_17
    :goto_f
    return-void
.end method
