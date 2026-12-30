.class public final Lz0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LH0/d;

.field public final b:I

.field public final c:J

.field public final d:LA0/H;

.field public final e:Ljava/lang/CharSequence;

.field public final f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LH0/d;IZJ)V
    .locals 23

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v11, p2

    .line 6
    .line 7
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, v10, Lz0/a;->a:LH0/d;

    .line 11
    .line 12
    iput v11, v10, Lz0/a;->b:I

    .line 13
    .line 14
    move-wide/from16 v12, p4

    .line 15
    .line 16
    iput-wide v12, v10, Lz0/a;->c:J

    .line 17
    .line 18
    invoke-static/range {p4 .. p5}, LL0/a;->i(J)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_2a

    .line 23
    .line 24
    invoke-static/range {p4 .. p5}, LL0/a;->j(J)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2a

    .line 29
    .line 30
    const/4 v14, 0x1

    .line 31
    if-lt v11, v14, :cond_29

    .line 32
    .line 33
    const/4 v15, 0x0

    .line 34
    iget-object v9, v0, LH0/d;->b:Lz0/G;

    .line 35
    .line 36
    iget-object v0, v0, LH0/d;->h:Ljava/lang/CharSequence;

    .line 37
    .line 38
    const/4 v1, 0x5

    .line 39
    const/4 v2, 0x4

    .line 40
    if-eqz p3, :cond_2

    .line 41
    .line 42
    iget-object v3, v9, Lz0/G;->a:Lz0/z;

    .line 43
    .line 44
    iget-wide v3, v3, Lz0/z;->h:J

    .line 45
    .line 46
    invoke-static {v15}, LF1/a;->O(I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v5

    .line 50
    invoke-static {v3, v4, v5, v6}, LL0/m;->a(JJ)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_2

    .line 55
    .line 56
    iget-object v3, v9, Lz0/G;->a:Lz0/z;

    .line 57
    .line 58
    iget-wide v3, v3, Lz0/z;->h:J

    .line 59
    .line 60
    sget-wide v5, LL0/m;->c:J

    .line 61
    .line 62
    invoke-static {v3, v4, v5, v6}, LL0/m;->a(JJ)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-nez v3, :cond_2

    .line 67
    .line 68
    iget-object v3, v9, Lz0/G;->b:Lz0/r;

    .line 69
    .line 70
    iget v4, v3, Lz0/r;->a:I

    .line 71
    .line 72
    const/high16 v5, -0x80000000

    .line 73
    .line 74
    invoke-static {v4, v5}, LK0/g;->a(II)Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-nez v4, :cond_2

    .line 79
    .line 80
    iget v3, v3, Lz0/r;->a:I

    .line 81
    .line 82
    invoke-static {v3, v1}, LK0/g;->a(II)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-nez v4, :cond_2

    .line 87
    .line 88
    invoke-static {v3, v2}, LK0/g;->a(II)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    if-nez v3, :cond_2

    .line 93
    .line 94
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-nez v3, :cond_0

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_0
    instance-of v3, v0, Landroid/text/Spannable;

    .line 102
    .line 103
    if-eqz v3, :cond_1

    .line 104
    .line 105
    check-cast v0, Landroid/text/Spannable;

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_1
    new-instance v3, Landroid/text/SpannableString;

    .line 109
    .line 110
    invoke-direct {v3, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 111
    .line 112
    .line 113
    move-object v0, v3

    .line 114
    :goto_0
    new-instance v3, LC0/c;

    .line 115
    .line 116
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    sub-int/2addr v4, v14

    .line 124
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    sub-int/2addr v5, v14

    .line 129
    const/16 v6, 0x21

    .line 130
    .line 131
    invoke-interface {v0, v3, v4, v5, v6}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 132
    .line 133
    .line 134
    :cond_2
    :goto_1
    iput-object v0, v10, Lz0/a;->e:Ljava/lang/CharSequence;

    .line 135
    .line 136
    iget-object v0, v9, Lz0/G;->b:Lz0/r;

    .line 137
    .line 138
    iget v0, v0, Lz0/r;->a:I

    .line 139
    .line 140
    invoke-static {v0, v14}, LK0/g;->a(II)Z

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    const/4 v4, 0x3

    .line 145
    const/4 v5, 0x2

    .line 146
    if-eqz v3, :cond_3

    .line 147
    .line 148
    move v0, v4

    .line 149
    goto :goto_2

    .line 150
    :cond_3
    invoke-static {v0, v5}, LK0/g;->a(II)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_4

    .line 155
    .line 156
    move v0, v2

    .line 157
    goto :goto_2

    .line 158
    :cond_4
    invoke-static {v0, v4}, LK0/g;->a(II)Z

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    if-eqz v3, :cond_5

    .line 163
    .line 164
    move v0, v5

    .line 165
    goto :goto_2

    .line 166
    :cond_5
    invoke-static {v0, v1}, LK0/g;->a(II)Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-eqz v1, :cond_7

    .line 171
    .line 172
    :cond_6
    move v0, v15

    .line 173
    goto :goto_2

    .line 174
    :cond_7
    const/4 v1, 0x6

    .line 175
    invoke-static {v0, v1}, LK0/g;->a(II)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_6

    .line 180
    .line 181
    move v0, v14

    .line 182
    :goto_2
    iget-object v1, v9, Lz0/G;->b:Lz0/r;

    .line 183
    .line 184
    iget v3, v1, Lz0/r;->a:I

    .line 185
    .line 186
    invoke-static {v3, v2}, LK0/g;->a(II)Z

    .line 187
    .line 188
    .line 189
    move-result v16

    .line 190
    iget v3, v1, Lz0/r;->h:I

    .line 191
    .line 192
    invoke-static {v3, v5}, LF1/a;->F(II)Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_9

    .line 197
    .line 198
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 199
    .line 200
    const/16 v6, 0x20

    .line 201
    .line 202
    if-gt v3, v6, :cond_8

    .line 203
    .line 204
    move/from16 v17, v5

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :cond_8
    move/from16 v17, v2

    .line 208
    .line 209
    goto :goto_3

    .line 210
    :cond_9
    move/from16 v17, v15

    .line 211
    .line 212
    :goto_3
    iget v1, v1, Lz0/r;->g:I

    .line 213
    .line 214
    and-int/lit16 v3, v1, 0xff

    .line 215
    .line 216
    invoke-static {v3, v14}, La/a;->y(II)Z

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    if-eqz v6, :cond_b

    .line 221
    .line 222
    :cond_a
    move/from16 v18, v15

    .line 223
    .line 224
    goto :goto_4

    .line 225
    :cond_b
    invoke-static {v3, v5}, La/a;->y(II)Z

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    if-eqz v6, :cond_c

    .line 230
    .line 231
    move/from16 v18, v14

    .line 232
    .line 233
    goto :goto_4

    .line 234
    :cond_c
    invoke-static {v3, v4}, La/a;->y(II)Z

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    if-eqz v3, :cond_a

    .line 239
    .line 240
    move/from16 v18, v5

    .line 241
    .line 242
    :goto_4
    shr-int/lit8 v3, v1, 0x8

    .line 243
    .line 244
    and-int/lit16 v3, v3, 0xff

    .line 245
    .line 246
    invoke-static {v3, v14}, Li0/c;->o(II)Z

    .line 247
    .line 248
    .line 249
    move-result v6

    .line 250
    if-eqz v6, :cond_e

    .line 251
    .line 252
    :cond_d
    move/from16 v19, v15

    .line 253
    .line 254
    goto :goto_5

    .line 255
    :cond_e
    invoke-static {v3, v5}, Li0/c;->o(II)Z

    .line 256
    .line 257
    .line 258
    move-result v6

    .line 259
    if-eqz v6, :cond_f

    .line 260
    .line 261
    move/from16 v19, v14

    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_f
    invoke-static {v3, v4}, Li0/c;->o(II)Z

    .line 265
    .line 266
    .line 267
    move-result v6

    .line 268
    if-eqz v6, :cond_10

    .line 269
    .line 270
    move/from16 v19, v5

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_10
    invoke-static {v3, v2}, Li0/c;->o(II)Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-eqz v2, :cond_d

    .line 278
    .line 279
    move/from16 v19, v4

    .line 280
    .line 281
    :goto_5
    shr-int/lit8 v1, v1, 0x10

    .line 282
    .line 283
    and-int/lit16 v1, v1, 0xff

    .line 284
    .line 285
    if-ne v1, v14, :cond_12

    .line 286
    .line 287
    :cond_11
    move/from16 v20, v15

    .line 288
    .line 289
    goto :goto_6

    .line 290
    :cond_12
    if-ne v1, v5, :cond_11

    .line 291
    .line 292
    move/from16 v20, v14

    .line 293
    .line 294
    :goto_6
    const/16 v21, 0x0

    .line 295
    .line 296
    if-eqz p3, :cond_13

    .line 297
    .line 298
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 299
    .line 300
    move-object/from16 v22, v1

    .line 301
    .line 302
    goto :goto_7

    .line 303
    :cond_13
    move-object/from16 v22, v21

    .line 304
    .line 305
    :goto_7
    move-object/from16 v1, p0

    .line 306
    .line 307
    move v2, v0

    .line 308
    move/from16 v3, v16

    .line 309
    .line 310
    move-object/from16 v4, v22

    .line 311
    .line 312
    move/from16 v5, p2

    .line 313
    .line 314
    move/from16 v6, v17

    .line 315
    .line 316
    move/from16 v7, v18

    .line 317
    .line 318
    move/from16 v8, v19

    .line 319
    .line 320
    move-object v15, v9

    .line 321
    move/from16 v9, v20

    .line 322
    .line 323
    invoke-virtual/range {v1 .. v9}, Lz0/a;->a(IILandroid/text/TextUtils$TruncateAt;IIIII)LA0/H;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    if-eqz p3, :cond_18

    .line 328
    .line 329
    invoke-virtual {v1}, LA0/H;->a()I

    .line 330
    .line 331
    .line 332
    move-result v2

    .line 333
    invoke-static/range {p4 .. p5}, LL0/a;->g(J)I

    .line 334
    .line 335
    .line 336
    move-result v3

    .line 337
    if-le v2, v3, :cond_18

    .line 338
    .line 339
    if-le v11, v14, :cond_18

    .line 340
    .line 341
    invoke-static/range {p4 .. p5}, LL0/a;->g(J)I

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    const/4 v3, 0x0

    .line 346
    :goto_8
    iget v4, v1, LA0/H;->g:I

    .line 347
    .line 348
    if-ge v3, v4, :cond_15

    .line 349
    .line 350
    invoke-virtual {v1, v3}, LA0/H;->e(I)F

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    int-to-float v5, v2

    .line 355
    cmpl-float v4, v4, v5

    .line 356
    .line 357
    if-lez v4, :cond_14

    .line 358
    .line 359
    goto :goto_9

    .line 360
    :cond_14
    add-int/lit8 v3, v3, 0x1

    .line 361
    .line 362
    goto :goto_8

    .line 363
    :cond_15
    move v3, v4

    .line 364
    :goto_9
    if-ltz v3, :cond_17

    .line 365
    .line 366
    iget v2, v10, Lz0/a;->b:I

    .line 367
    .line 368
    if-eq v3, v2, :cond_17

    .line 369
    .line 370
    if-ge v3, v14, :cond_16

    .line 371
    .line 372
    move v5, v14

    .line 373
    goto :goto_a

    .line 374
    :cond_16
    move v5, v3

    .line 375
    :goto_a
    move-object/from16 v1, p0

    .line 376
    .line 377
    move v2, v0

    .line 378
    move/from16 v3, v16

    .line 379
    .line 380
    move-object/from16 v4, v22

    .line 381
    .line 382
    move/from16 v6, v17

    .line 383
    .line 384
    move/from16 v7, v18

    .line 385
    .line 386
    move/from16 v8, v19

    .line 387
    .line 388
    move/from16 v9, v20

    .line 389
    .line 390
    invoke-virtual/range {v1 .. v9}, Lz0/a;->a(IILandroid/text/TextUtils$TruncateAt;IIIII)LA0/H;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    :cond_17
    iput-object v1, v10, Lz0/a;->d:LA0/H;

    .line 395
    .line 396
    goto :goto_b

    .line 397
    :cond_18
    iput-object v1, v10, Lz0/a;->d:LA0/H;

    .line 398
    .line 399
    :goto_b
    iget-object v0, v10, Lz0/a;->a:LH0/d;

    .line 400
    .line 401
    iget-object v1, v15, Lz0/G;->a:Lz0/z;

    .line 402
    .line 403
    iget-object v2, v1, Lz0/z;->a:LK0/k;

    .line 404
    .line 405
    invoke-interface {v2}, LK0/k;->c()LZ/J;

    .line 406
    .line 407
    .line 408
    move-result-object v2

    .line 409
    invoke-virtual/range {p0 .. p0}, Lz0/a;->d()F

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    invoke-virtual/range {p0 .. p0}, Lz0/a;->b()F

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    invoke-static {v3, v4}, LY/d;->E(FF)J

    .line 418
    .line 419
    .line 420
    move-result-wide v3

    .line 421
    iget-object v1, v1, Lz0/z;->a:LK0/k;

    .line 422
    .line 423
    invoke-interface {v1}, LK0/k;->a()F

    .line 424
    .line 425
    .line 426
    move-result v1

    .line 427
    iget-object v0, v0, LH0/d;->g:LH0/f;

    .line 428
    .line 429
    invoke-virtual {v0, v2, v3, v4, v1}, LH0/f;->c(LZ/J;JF)V

    .line 430
    .line 431
    .line 432
    iget-object v0, v10, Lz0/a;->d:LA0/H;

    .line 433
    .line 434
    iget-object v1, v0, LA0/H;->f:Landroid/text/Layout;

    .line 435
    .line 436
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    instance-of v1, v1, Landroid/text/Spanned;

    .line 441
    .line 442
    if-nez v1, :cond_1a

    .line 443
    .line 444
    :cond_19
    move-object/from16 v0, v21

    .line 445
    .line 446
    goto :goto_c

    .line 447
    :cond_1a
    iget-object v0, v0, LA0/H;->f:Landroid/text/Layout;

    .line 448
    .line 449
    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 450
    .line 451
    .line 452
    move-result-object v1

    .line 453
    const-string v2, "null cannot be cast to non-null type android.text.Spanned"

    .line 454
    .line 455
    invoke-static {v1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    check-cast v1, Landroid/text/Spanned;

    .line 459
    .line 460
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 461
    .line 462
    .line 463
    move-result v3

    .line 464
    const/4 v4, -0x1

    .line 465
    const-class v5, LJ0/b;

    .line 466
    .line 467
    invoke-interface {v1, v4, v3, v5}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    .line 468
    .line 469
    .line 470
    move-result v3

    .line 471
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 472
    .line 473
    .line 474
    move-result v1

    .line 475
    if-eq v3, v1, :cond_19

    .line 476
    .line 477
    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 478
    .line 479
    .line 480
    move-result-object v1

    .line 481
    invoke-static {v1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 482
    .line 483
    .line 484
    check-cast v1, Landroid/text/Spanned;

    .line 485
    .line 486
    invoke-virtual {v0}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 491
    .line 492
    .line 493
    move-result v0

    .line 494
    const/4 v2, 0x0

    .line 495
    invoke-interface {v1, v2, v0, v5}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v0

    .line 499
    check-cast v0, [LJ0/b;

    .line 500
    .line 501
    :goto_c
    if-eqz v0, :cond_1c

    .line 502
    .line 503
    const/4 v1, 0x0

    .line 504
    :goto_d
    array-length v2, v0

    .line 505
    if-ge v1, v2, :cond_1b

    .line 506
    .line 507
    move v2, v14

    .line 508
    goto :goto_e

    .line 509
    :cond_1b
    const/4 v2, 0x0

    .line 510
    :goto_e
    if-eqz v2, :cond_1c

    .line 511
    .line 512
    add-int/lit8 v2, v1, 0x1

    .line 513
    .line 514
    :try_start_0
    aget-object v1, v0, v1
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 515
    .line 516
    invoke-virtual/range {p0 .. p0}, Lz0/a;->d()F

    .line 517
    .line 518
    .line 519
    move-result v3

    .line 520
    invoke-virtual/range {p0 .. p0}, Lz0/a;->b()F

    .line 521
    .line 522
    .line 523
    move-result v4

    .line 524
    invoke-static {v3, v4}, LY/d;->E(FF)J

    .line 525
    .line 526
    .line 527
    move-result-wide v3

    .line 528
    iget-object v1, v1, LJ0/b;->c:LG/j0;

    .line 529
    .line 530
    new-instance v5, LY/i;

    .line 531
    .line 532
    invoke-direct {v5, v3, v4}, LY/i;-><init>(J)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v1, v5}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 536
    .line 537
    .line 538
    move v1, v2

    .line 539
    goto :goto_d

    .line 540
    :catch_0
    move-exception v0

    .line 541
    move-object v1, v0

    .line 542
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 543
    .line 544
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v1

    .line 548
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 549
    .line 550
    .line 551
    throw v0

    .line 552
    :cond_1c
    iget-object v0, v10, Lz0/a;->e:Ljava/lang/CharSequence;

    .line 553
    .line 554
    instance-of v1, v0, Landroid/text/Spanned;

    .line 555
    .line 556
    if-nez v1, :cond_1d

    .line 557
    .line 558
    sget-object v0, Ls1/t;->d:Ls1/t;

    .line 559
    .line 560
    goto/16 :goto_17

    .line 561
    .line 562
    :cond_1d
    move-object v1, v0

    .line 563
    check-cast v1, Landroid/text/Spanned;

    .line 564
    .line 565
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 566
    .line 567
    .line 568
    move-result v0

    .line 569
    const-class v2, LC0/h;

    .line 570
    .line 571
    const/4 v3, 0x0

    .line 572
    invoke-interface {v1, v3, v0, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v0

    .line 576
    new-instance v2, Ljava/util/ArrayList;

    .line 577
    .line 578
    array-length v3, v0

    .line 579
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 580
    .line 581
    .line 582
    array-length v3, v0

    .line 583
    const/4 v4, 0x0

    .line 584
    :goto_f
    if-ge v4, v3, :cond_28

    .line 585
    .line 586
    aget-object v5, v0, v4

    .line 587
    .line 588
    check-cast v5, LC0/h;

    .line 589
    .line 590
    invoke-interface {v1, v5}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 591
    .line 592
    .line 593
    move-result v6

    .line 594
    invoke-interface {v1, v5}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 595
    .line 596
    .line 597
    move-result v7

    .line 598
    iget-object v8, v10, Lz0/a;->d:LA0/H;

    .line 599
    .line 600
    iget-object v8, v8, LA0/H;->f:Landroid/text/Layout;

    .line 601
    .line 602
    invoke-virtual {v8, v6}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 603
    .line 604
    .line 605
    move-result v8

    .line 606
    iget v9, v10, Lz0/a;->b:I

    .line 607
    .line 608
    if-lt v8, v9, :cond_1e

    .line 609
    .line 610
    move v9, v14

    .line 611
    goto :goto_10

    .line 612
    :cond_1e
    const/4 v9, 0x0

    .line 613
    :goto_10
    iget-object v11, v10, Lz0/a;->d:LA0/H;

    .line 614
    .line 615
    iget-object v11, v11, LA0/H;->f:Landroid/text/Layout;

    .line 616
    .line 617
    invoke-virtual {v11, v8}, Landroid/text/Layout;->getEllipsisCount(I)I

    .line 618
    .line 619
    .line 620
    move-result v11

    .line 621
    if-lez v11, :cond_1f

    .line 622
    .line 623
    iget-object v11, v10, Lz0/a;->d:LA0/H;

    .line 624
    .line 625
    iget-object v11, v11, LA0/H;->f:Landroid/text/Layout;

    .line 626
    .line 627
    invoke-virtual {v11, v8}, Landroid/text/Layout;->getEllipsisStart(I)I

    .line 628
    .line 629
    .line 630
    move-result v11

    .line 631
    if-le v7, v11, :cond_1f

    .line 632
    .line 633
    move v11, v14

    .line 634
    goto :goto_11

    .line 635
    :cond_1f
    const/4 v11, 0x0

    .line 636
    :goto_11
    iget-object v12, v10, Lz0/a;->d:LA0/H;

    .line 637
    .line 638
    invoke-virtual {v12, v8}, LA0/H;->f(I)I

    .line 639
    .line 640
    .line 641
    move-result v12

    .line 642
    if-le v7, v12, :cond_20

    .line 643
    .line 644
    move v7, v14

    .line 645
    goto :goto_12

    .line 646
    :cond_20
    const/4 v7, 0x0

    .line 647
    :goto_12
    if-nez v11, :cond_21

    .line 648
    .line 649
    if-nez v7, :cond_21

    .line 650
    .line 651
    if-eqz v9, :cond_22

    .line 652
    .line 653
    :cond_21
    const/4 v11, 0x0

    .line 654
    goto :goto_15

    .line 655
    :cond_22
    iget-object v7, v10, Lz0/a;->d:LA0/H;

    .line 656
    .line 657
    iget-object v7, v7, LA0/H;->f:Landroid/text/Layout;

    .line 658
    .line 659
    invoke-virtual {v7, v6}, Landroid/text/Layout;->isRtlCharAt(I)Z

    .line 660
    .line 661
    .line 662
    move-result v7

    .line 663
    if-eqz v7, :cond_23

    .line 664
    .line 665
    sget-object v7, LK0/f;->e:LK0/f;

    .line 666
    .line 667
    goto :goto_13

    .line 668
    :cond_23
    sget-object v7, LK0/f;->d:LK0/f;

    .line 669
    .line 670
    :goto_13
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 671
    .line 672
    .line 673
    move-result v7

    .line 674
    const-string v9, "PlaceholderSpan is not laid out yet."

    .line 675
    .line 676
    if-eqz v7, :cond_26

    .line 677
    .line 678
    if-ne v7, v14, :cond_25

    .line 679
    .line 680
    iget-object v7, v10, Lz0/a;->d:LA0/H;

    .line 681
    .line 682
    const/4 v11, 0x0

    .line 683
    invoke-virtual {v7, v6, v11}, LA0/H;->h(IZ)F

    .line 684
    .line 685
    .line 686
    move-result v6

    .line 687
    iget-boolean v7, v5, LC0/h;->d:Z

    .line 688
    .line 689
    if-eqz v7, :cond_24

    .line 690
    .line 691
    iget v7, v5, LC0/h;->b:I

    .line 692
    .line 693
    int-to-float v7, v7

    .line 694
    sub-float/2addr v6, v7

    .line 695
    const/4 v11, 0x0

    .line 696
    goto :goto_14

    .line 697
    :cond_24
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 698
    .line 699
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 700
    .line 701
    .line 702
    throw v0

    .line 703
    :cond_25
    new-instance v0, LM1/o;

    .line 704
    .line 705
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 706
    .line 707
    .line 708
    throw v0

    .line 709
    :cond_26
    iget-object v7, v10, Lz0/a;->d:LA0/H;

    .line 710
    .line 711
    const/4 v11, 0x0

    .line 712
    invoke-virtual {v7, v6, v11}, LA0/H;->h(IZ)F

    .line 713
    .line 714
    .line 715
    move-result v6

    .line 716
    :goto_14
    iget-boolean v7, v5, LC0/h;->d:Z

    .line 717
    .line 718
    if-eqz v7, :cond_27

    .line 719
    .line 720
    iget v7, v5, LC0/h;->b:I

    .line 721
    .line 722
    int-to-float v7, v7

    .line 723
    add-float/2addr v7, v6

    .line 724
    iget-object v9, v10, Lz0/a;->d:LA0/H;

    .line 725
    .line 726
    invoke-virtual {v9, v8}, LA0/H;->d(I)F

    .line 727
    .line 728
    .line 729
    move-result v8

    .line 730
    invoke-virtual {v5}, LC0/h;->b()I

    .line 731
    .line 732
    .line 733
    move-result v9

    .line 734
    int-to-float v9, v9

    .line 735
    sub-float/2addr v8, v9

    .line 736
    invoke-virtual {v5}, LC0/h;->b()I

    .line 737
    .line 738
    .line 739
    move-result v5

    .line 740
    int-to-float v5, v5

    .line 741
    add-float/2addr v5, v8

    .line 742
    new-instance v9, LY/e;

    .line 743
    .line 744
    invoke-direct {v9, v6, v8, v7, v5}, LY/e;-><init>(FFFF)V

    .line 745
    .line 746
    .line 747
    goto :goto_16

    .line 748
    :cond_27
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 749
    .line 750
    invoke-direct {v0, v9}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 751
    .line 752
    .line 753
    throw v0

    .line 754
    :goto_15
    move-object/from16 v9, v21

    .line 755
    .line 756
    :goto_16
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 757
    .line 758
    .line 759
    add-int/lit8 v4, v4, 0x1

    .line 760
    .line 761
    goto/16 :goto_f

    .line 762
    .line 763
    :cond_28
    move-object v0, v2

    .line 764
    :goto_17
    iput-object v0, v10, Lz0/a;->f:Ljava/lang/Object;

    .line 765
    .line 766
    return-void

    .line 767
    :cond_29
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 768
    .line 769
    const-string v1, "maxLines should be greater than 0"

    .line 770
    .line 771
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 772
    .line 773
    .line 774
    throw v0

    .line 775
    :cond_2a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 776
    .line 777
    const-string v1, "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."

    .line 778
    .line 779
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 780
    .line 781
    .line 782
    throw v0
.end method


# virtual methods
.method public final a(IILandroid/text/TextUtils$TruncateAt;IIIII)LA0/H;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Lz0/a;->d()F

    .line 4
    .line 5
    .line 6
    move-result v3

    .line 7
    iget-object v1, v0, Lz0/a;->a:LH0/d;

    .line 8
    .line 9
    sget-object v2, LH0/b;->a:LH0/a;

    .line 10
    .line 11
    iget-object v2, v1, LH0/d;->b:Lz0/G;

    .line 12
    .line 13
    iget-object v2, v2, Lz0/G;->c:Lz0/u;

    .line 14
    .line 15
    new-instance v16, LA0/H;

    .line 16
    .line 17
    iget-object v2, v0, Lz0/a;->e:Ljava/lang/CharSequence;

    .line 18
    .line 19
    iget-object v4, v1, LH0/d;->g:LH0/f;

    .line 20
    .line 21
    iget v7, v1, LH0/d;->l:I

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    iget-object v15, v1, LH0/d;->i:LA0/u;

    .line 25
    .line 26
    move-object/from16 v1, v16

    .line 27
    .line 28
    move/from16 v5, p1

    .line 29
    .line 30
    move-object/from16 v6, p3

    .line 31
    .line 32
    move/from16 v9, p4

    .line 33
    .line 34
    move/from16 v10, p6

    .line 35
    .line 36
    move/from16 v11, p7

    .line 37
    .line 38
    move/from16 v12, p8

    .line 39
    .line 40
    move/from16 v13, p5

    .line 41
    .line 42
    move/from16 v14, p2

    .line 43
    .line 44
    invoke-direct/range {v1 .. v15}, LA0/H;-><init>(Ljava/lang/CharSequence;FLandroid/text/TextPaint;ILandroid/text/TextUtils$TruncateAt;IZIIIIIILA0/u;)V

    .line 45
    .line 46
    .line 47
    return-object v16
.end method

.method public final b()F
    .locals 1

    .line 1
    iget-object v0, p0, Lz0/a;->d:LA0/H;

    .line 2
    .line 3
    invoke-virtual {v0}, LA0/H;->a()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    return v0
.end method

.method public final c(LY/e;ILA/s;)J
    .locals 21

    .line 1
    move/from16 v0, p2

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, LZ/J;->A(LY/e;)Landroid/graphics/RectF;

    .line 4
    .line 5
    .line 6
    move-result-object v8

    .line 7
    const/4 v9, 0x0

    .line 8
    const/4 v10, 0x1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    move v1, v10

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v9

    .line 14
    :goto_0
    if-eqz v1, :cond_2

    .line 15
    .line 16
    :cond_1
    move v0, v9

    .line 17
    goto :goto_1

    .line 18
    :cond_2
    if-ne v0, v10, :cond_1

    .line 19
    .line 20
    move v0, v10

    .line 21
    :goto_1
    new-instance v11, LD/z;

    .line 22
    .line 23
    const/16 v1, 0xd

    .line 24
    .line 25
    move-object/from16 v2, p3

    .line 26
    .line 27
    invoke-direct {v11, v1, v2}, LD/z;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    const/16 v2, 0x22

    .line 33
    .line 34
    move-object/from16 v12, p0

    .line 35
    .line 36
    iget-object v13, v12, Lz0/a;->d:LA0/H;

    .line 37
    .line 38
    if-lt v1, v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    sget-object v1, LA0/c;->a:LA0/c;

    .line 44
    .line 45
    invoke-virtual {v1, v13, v8, v0, v11}, LA0/c;->a(LA0/H;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    move v1, v10

    .line 50
    goto/16 :goto_8

    .line 51
    .line 52
    :cond_3
    invoke-virtual {v13}, LA0/H;->c()LA0/t;

    .line 53
    .line 54
    .line 55
    move-result-object v14

    .line 56
    iget-object v15, v13, LA0/H;->f:Landroid/text/Layout;

    .line 57
    .line 58
    if-ne v0, v10, :cond_4

    .line 59
    .line 60
    new-instance v0, Ly/s;

    .line 61
    .line 62
    invoke-virtual {v15}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v13}, LA0/H;->j()LB0/f;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const/4 v3, 0x1

    .line 71
    invoke-direct {v0, v1, v3, v2}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    :goto_2
    move-object v7, v0

    .line 75
    goto :goto_4

    .line 76
    :cond_4
    invoke-virtual {v15}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/16 v2, 0x1d

    .line 81
    .line 82
    if-lt v1, v2, :cond_5

    .line 83
    .line 84
    new-instance v1, LB0/c;

    .line 85
    .line 86
    iget-object v2, v13, LA0/H;->a:Landroid/text/TextPaint;

    .line 87
    .line 88
    invoke-direct {v1, v0, v2}, LB0/c;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;)V

    .line 89
    .line 90
    .line 91
    :goto_3
    move-object v0, v1

    .line 92
    goto :goto_2

    .line 93
    :cond_5
    new-instance v1, LB0/d;

    .line 94
    .line 95
    invoke-direct {v1, v0}, LB0/d;-><init>(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    goto :goto_3

    .line 99
    :goto_4
    iget v0, v8, Landroid/graphics/RectF;->top:F

    .line 100
    .line 101
    float-to-int v0, v0

    .line 102
    invoke-virtual {v15, v0}, Landroid/text/Layout;->getLineForVertical(I)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iget v1, v8, Landroid/graphics/RectF;->top:F

    .line 107
    .line 108
    invoke-virtual {v13, v0}, LA0/H;->e(I)F

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    cmpl-float v1, v1, v2

    .line 113
    .line 114
    const/16 v16, 0x0

    .line 115
    .line 116
    if-lez v1, :cond_6

    .line 117
    .line 118
    add-int/lit8 v0, v0, 0x1

    .line 119
    .line 120
    iget v1, v13, LA0/H;->g:I

    .line 121
    .line 122
    if-lt v0, v1, :cond_6

    .line 123
    .line 124
    :goto_5
    move v1, v10

    .line 125
    move-object/from16 v0, v16

    .line 126
    .line 127
    goto/16 :goto_8

    .line 128
    .line 129
    :cond_6
    move/from16 v17, v0

    .line 130
    .line 131
    iget v0, v8, Landroid/graphics/RectF;->bottom:F

    .line 132
    .line 133
    float-to-int v0, v0

    .line 134
    invoke-virtual {v15, v0}, Landroid/text/Layout;->getLineForVertical(I)I

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    if-nez v6, :cond_7

    .line 139
    .line 140
    iget v0, v8, Landroid/graphics/RectF;->bottom:F

    .line 141
    .line 142
    invoke-virtual {v13, v9}, LA0/H;->g(I)F

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    cmpg-float v0, v0, v1

    .line 147
    .line 148
    if-gez v0, :cond_7

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_7
    const/16 v18, 0x1

    .line 152
    .line 153
    move-object v0, v13

    .line 154
    move-object v1, v15

    .line 155
    move-object v2, v14

    .line 156
    move/from16 v3, v17

    .line 157
    .line 158
    move-object v4, v8

    .line 159
    move-object v5, v7

    .line 160
    move v9, v6

    .line 161
    move-object v6, v11

    .line 162
    move-object/from16 p2, v7

    .line 163
    .line 164
    move/from16 v7, v18

    .line 165
    .line 166
    invoke-static/range {v0 .. v7}, LA0/C;->d(LA0/H;Landroid/text/Layout;LA0/t;ILandroid/graphics/RectF;LB0/e;LD/z;Z)I

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    move v7, v0

    .line 171
    :goto_6
    move/from16 v6, v17

    .line 172
    .line 173
    const/4 v5, -0x1

    .line 174
    if-ne v7, v5, :cond_8

    .line 175
    .line 176
    if-ge v6, v9, :cond_8

    .line 177
    .line 178
    add-int/lit8 v17, v6, 0x1

    .line 179
    .line 180
    const/4 v7, 0x1

    .line 181
    move-object v0, v13

    .line 182
    move-object v1, v15

    .line 183
    move-object v2, v14

    .line 184
    move/from16 v3, v17

    .line 185
    .line 186
    move-object v4, v8

    .line 187
    move-object/from16 v5, p2

    .line 188
    .line 189
    move-object v6, v11

    .line 190
    invoke-static/range {v0 .. v7}, LA0/C;->d(LA0/H;Landroid/text/Layout;LA0/t;ILandroid/graphics/RectF;LB0/e;LD/z;Z)I

    .line 191
    .line 192
    .line 193
    move-result v7

    .line 194
    goto :goto_6

    .line 195
    :cond_8
    if-ne v7, v5, :cond_9

    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_9
    const/16 v17, 0x0

    .line 199
    .line 200
    move-object v0, v13

    .line 201
    move-object v1, v15

    .line 202
    move-object v2, v14

    .line 203
    move v3, v9

    .line 204
    move-object v4, v8

    .line 205
    move v10, v5

    .line 206
    move-object/from16 v5, p2

    .line 207
    .line 208
    move/from16 v19, v6

    .line 209
    .line 210
    move-object v6, v11

    .line 211
    move/from16 v20, v7

    .line 212
    .line 213
    move/from16 v7, v17

    .line 214
    .line 215
    invoke-static/range {v0 .. v7}, LA0/C;->d(LA0/H;Landroid/text/Layout;LA0/t;ILandroid/graphics/RectF;LB0/e;LD/z;Z)I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    move v6, v9

    .line 220
    :goto_7
    if-ne v0, v10, :cond_a

    .line 221
    .line 222
    move/from16 v9, v19

    .line 223
    .line 224
    if-ge v9, v6, :cond_a

    .line 225
    .line 226
    add-int/lit8 v17, v6, -0x1

    .line 227
    .line 228
    const/4 v7, 0x0

    .line 229
    move-object v0, v13

    .line 230
    move-object v1, v15

    .line 231
    move-object v2, v14

    .line 232
    move/from16 v3, v17

    .line 233
    .line 234
    move-object v4, v8

    .line 235
    move-object/from16 v5, p2

    .line 236
    .line 237
    move-object v6, v11

    .line 238
    invoke-static/range {v0 .. v7}, LA0/C;->d(LA0/H;Landroid/text/Layout;LA0/t;ILandroid/graphics/RectF;LB0/e;LD/z;Z)I

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    move/from16 v19, v9

    .line 243
    .line 244
    move/from16 v6, v17

    .line 245
    .line 246
    goto :goto_7

    .line 247
    :cond_a
    if-ne v0, v10, :cond_b

    .line 248
    .line 249
    move-object/from16 v0, v16

    .line 250
    .line 251
    const/4 v1, 0x1

    .line 252
    goto :goto_8

    .line 253
    :cond_b
    const/4 v1, 0x1

    .line 254
    add-int/lit8 v7, v20, 0x1

    .line 255
    .line 256
    move-object/from16 v2, p2

    .line 257
    .line 258
    invoke-interface {v2, v7}, LB0/e;->g(I)I

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    sub-int/2addr v0, v1

    .line 263
    invoke-interface {v2, v0}, LB0/e;->j(I)I

    .line 264
    .line 265
    .line 266
    move-result v0

    .line 267
    filled-new-array {v3, v0}, [I

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    :goto_8
    if-nez v0, :cond_c

    .line 272
    .line 273
    sget-wide v0, Lz0/F;->b:J

    .line 274
    .line 275
    return-wide v0

    .line 276
    :cond_c
    const/4 v2, 0x0

    .line 277
    aget v2, v0, v2

    .line 278
    .line 279
    aget v0, v0, v1

    .line 280
    .line 281
    invoke-static {v2, v0}, LY/f;->e(II)J

    .line 282
    .line 283
    .line 284
    move-result-wide v0

    .line 285
    return-wide v0
.end method

.method public final d()F
    .locals 2

    .line 1
    iget-wide v0, p0, Lz0/a;->c:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LL0/a;->h(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    return v0
.end method

.method public final e(LZ/p;)V
    .locals 5

    .line 1
    invoke-static {p1}, LZ/d;->a(LZ/p;)Landroid/graphics/Canvas;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lz0/a;->d:LA0/H;

    .line 6
    .line 7
    iget-boolean v1, v0, LA0/H;->d:Z

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lz0/a;->d()F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p0}, Lz0/a;->b()F

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-virtual {p1, v2, v2, v1, v3}, Landroid/graphics/Canvas;->clipRect(FFFF)Z

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v1, v0, LA0/H;->p:Landroid/graphics/Rect;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget v1, v0, LA0/H;->h:I

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    int-to-float v3, v1

    .line 40
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 41
    .line 42
    .line 43
    :cond_2
    sget-object v3, LA0/I;->a:LA0/G;

    .line 44
    .line 45
    iput-object p1, v3, LA0/G;->a:Landroid/graphics/Canvas;

    .line 46
    .line 47
    iget-object v4, v0, LA0/H;->f:Landroid/text/Layout;

    .line 48
    .line 49
    invoke-virtual {v4, v3}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    .line 50
    .line 51
    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    const/4 v3, -0x1

    .line 55
    int-to-float v3, v3

    .line 56
    int-to-float v1, v1

    .line 57
    mul-float/2addr v3, v1

    .line 58
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_0
    iget-boolean v0, v0, LA0/H;->d:Z

    .line 62
    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 66
    .line 67
    .line 68
    :cond_4
    return-void
.end method

.method public final f(LZ/p;JLZ/N;LK0/h;Lb0/c;I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/a;->a:LH0/d;

    .line 2
    .line 3
    iget-object v1, v0, LH0/d;->g:LH0/f;

    .line 4
    .line 5
    iget v2, v1, LH0/f;->c:I

    .line 6
    .line 7
    invoke-virtual {v1, p2, p3}, LH0/f;->d(J)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p4}, LH0/f;->f(LZ/N;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p5}, LH0/f;->g(LK0/h;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p6}, LH0/f;->e(Lb0/c;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p7}, LH0/f;->b(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lz0/a;->e(LZ/p;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, v0, LH0/d;->g:LH0/f;

    .line 26
    .line 27
    invoke-virtual {p1, v2}, LH0/f;->b(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final g(LZ/p;LZ/J;FLZ/N;LK0/h;Lb0/c;I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lz0/a;->a:LH0/d;

    .line 2
    .line 3
    iget-object v0, v0, LH0/d;->g:LH0/f;

    .line 4
    .line 5
    iget v1, v0, LH0/f;->c:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lz0/a;->d()F

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Lz0/a;->b()F

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-static {v2, v3}, LY/d;->E(FF)J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    invoke-virtual {v0, p2, v2, v3, p3}, LH0/f;->c(LZ/J;JF)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p4}, LH0/f;->f(LZ/N;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p5}, LH0/f;->g(LK0/h;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p6}, LH0/f;->e(Lb0/c;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p7}, LH0/f;->b(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lz0/a;->e(LZ/p;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, LH0/f;->b(I)V

    .line 38
    .line 39
    .line 40
    return-void
.end method
