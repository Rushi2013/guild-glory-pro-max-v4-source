.class public final LZ/C;
.super LZ/M;
.source "SourceFile"


# instance fields
.field public final g:Ljava/util/ArrayList;

.field public final h:Ljava/util/ArrayList;

.field public final i:J

.field public final j:J

.field public final k:I


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Ljava/util/ArrayList;JJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ/M;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ/C;->g:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, LZ/C;->h:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-wide p3, p0, LZ/C;->i:J

    .line 9
    .line 10
    iput-wide p5, p0, LZ/C;->j:J

    .line 11
    .line 12
    iput p7, p0, LZ/C;->k:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final G(J)Landroid/graphics/Shader;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v1, v0, LZ/C;->i:J

    .line 4
    .line 5
    invoke-static {v1, v2}, LY/c;->d(J)F

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    const/high16 v4, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 10
    .line 11
    cmpg-float v3, v3, v4

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    invoke-static/range {p1 .. p2}, LY/i;->d(J)F

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-static {v1, v2}, LY/c;->d(J)F

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    :goto_0
    invoke-static {v1, v2}, LY/c;->e(J)F

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    cmpg-float v5, v5, v4

    .line 29
    .line 30
    if-nez v5, :cond_1

    .line 31
    .line 32
    invoke-static/range {p1 .. p2}, LY/i;->b(J)F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-static {v1, v2}, LY/c;->e(J)F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    :goto_1
    iget-wide v5, v0, LZ/C;->j:J

    .line 42
    .line 43
    invoke-static {v5, v6}, LY/c;->d(J)F

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    cmpg-float v2, v2, v4

    .line 48
    .line 49
    if-nez v2, :cond_2

    .line 50
    .line 51
    invoke-static/range {p1 .. p2}, LY/i;->d(J)F

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-static {v5, v6}, LY/c;->d(J)F

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    :goto_2
    invoke-static {v5, v6}, LY/c;->e(J)F

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    cmpg-float v4, v7, v4

    .line 65
    .line 66
    if-nez v4, :cond_3

    .line 67
    .line 68
    invoke-static/range {p1 .. p2}, LY/i;->b(J)F

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    invoke-static {v5, v6}, LY/c;->e(J)F

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    :goto_3
    invoke-static {v3, v1}, LY/d;->z(FF)J

    .line 78
    .line 79
    .line 80
    move-result-wide v5

    .line 81
    invoke-static {v2, v4}, LY/d;->z(FF)J

    .line 82
    .line 83
    .line 84
    move-result-wide v1

    .line 85
    iget-object v3, v0, LZ/C;->g:Ljava/util/ArrayList;

    .line 86
    .line 87
    iget-object v4, v0, LZ/C;->h:Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    if-ne v7, v8, :cond_16

    .line 98
    .line 99
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 100
    .line 101
    const/4 v8, 0x0

    .line 102
    const/4 v9, 0x1

    .line 103
    const/16 v10, 0x1a

    .line 104
    .line 105
    if-lt v7, v10, :cond_4

    .line 106
    .line 107
    const/4 v13, 0x0

    .line 108
    goto :goto_5

    .line 109
    :cond_4
    invoke-static {v3}, Ls1/m;->G(Ljava/util/List;)I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    move v12, v9

    .line 114
    const/4 v13, 0x0

    .line 115
    :goto_4
    if-ge v12, v7, :cond_6

    .line 116
    .line 117
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v14

    .line 121
    check-cast v14, LZ/t;

    .line 122
    .line 123
    iget-wide v14, v14, LZ/t;->a:J

    .line 124
    .line 125
    invoke-static {v14, v15}, LZ/t;->d(J)F

    .line 126
    .line 127
    .line 128
    move-result v14

    .line 129
    cmpg-float v14, v14, v8

    .line 130
    .line 131
    if-nez v14, :cond_5

    .line 132
    .line 133
    add-int/lit8 v13, v13, 0x1

    .line 134
    .line 135
    :cond_5
    add-int/lit8 v12, v12, 0x1

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_6
    :goto_5
    new-instance v7, Landroid/graphics/LinearGradient;

    .line 139
    .line 140
    invoke-static {v5, v6}, LY/c;->d(J)F

    .line 141
    .line 142
    .line 143
    move-result v15

    .line 144
    invoke-static {v5, v6}, LY/c;->e(J)F

    .line 145
    .line 146
    .line 147
    move-result v16

    .line 148
    invoke-static {v1, v2}, LY/c;->d(J)F

    .line 149
    .line 150
    .line 151
    move-result v17

    .line 152
    invoke-static {v1, v2}, LY/c;->e(J)F

    .line 153
    .line 154
    .line 155
    move-result v18

    .line 156
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 157
    .line 158
    if-lt v1, v10, :cond_8

    .line 159
    .line 160
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    new-array v2, v1, [I

    .line 165
    .line 166
    const/4 v5, 0x0

    .line 167
    :goto_6
    if-ge v5, v1, :cond_7

    .line 168
    .line 169
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    check-cast v6, LZ/t;

    .line 174
    .line 175
    iget-wide v11, v6, LZ/t;->a:J

    .line 176
    .line 177
    invoke-static {v11, v12}, LZ/J;->B(J)I

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    aput v6, v2, v5

    .line 182
    .line 183
    add-int/lit8 v5, v5, 0x1

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_7
    move-object/from16 v19, v2

    .line 187
    .line 188
    goto/16 :goto_9

    .line 189
    .line 190
    :cond_8
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    add-int/2addr v1, v13

    .line 195
    new-array v1, v1, [I

    .line 196
    .line 197
    invoke-static {v3}, Ls1/m;->G(Ljava/util/List;)I

    .line 198
    .line 199
    .line 200
    move-result v2

    .line 201
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    const/4 v6, 0x0

    .line 206
    const/4 v10, 0x0

    .line 207
    :goto_7
    if-ge v6, v5, :cond_c

    .line 208
    .line 209
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v11

    .line 213
    check-cast v11, LZ/t;

    .line 214
    .line 215
    iget-wide v11, v11, LZ/t;->a:J

    .line 216
    .line 217
    invoke-static {v11, v12}, LZ/t;->d(J)F

    .line 218
    .line 219
    .line 220
    move-result v14

    .line 221
    cmpg-float v14, v14, v8

    .line 222
    .line 223
    if-nez v14, :cond_b

    .line 224
    .line 225
    if-nez v6, :cond_9

    .line 226
    .line 227
    add-int/lit8 v11, v10, 0x1

    .line 228
    .line 229
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v12

    .line 233
    check-cast v12, LZ/t;

    .line 234
    .line 235
    move v14, v10

    .line 236
    iget-wide v9, v12, LZ/t;->a:J

    .line 237
    .line 238
    invoke-static {v8, v9, v10}, LZ/t;->b(FJ)J

    .line 239
    .line 240
    .line 241
    move-result-wide v9

    .line 242
    invoke-static {v9, v10}, LZ/J;->B(J)I

    .line 243
    .line 244
    .line 245
    move-result v9

    .line 246
    aput v9, v1, v14

    .line 247
    .line 248
    move v10, v11

    .line 249
    goto :goto_8

    .line 250
    :cond_9
    move v14, v10

    .line 251
    if-ne v6, v2, :cond_a

    .line 252
    .line 253
    add-int/lit8 v10, v14, 0x1

    .line 254
    .line 255
    add-int/lit8 v9, v6, -0x1

    .line 256
    .line 257
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v9

    .line 261
    check-cast v9, LZ/t;

    .line 262
    .line 263
    iget-wide v11, v9, LZ/t;->a:J

    .line 264
    .line 265
    invoke-static {v8, v11, v12}, LZ/t;->b(FJ)J

    .line 266
    .line 267
    .line 268
    move-result-wide v11

    .line 269
    invoke-static {v11, v12}, LZ/J;->B(J)I

    .line 270
    .line 271
    .line 272
    move-result v9

    .line 273
    aput v9, v1, v14

    .line 274
    .line 275
    goto :goto_8

    .line 276
    :cond_a
    add-int/lit8 v9, v6, -0x1

    .line 277
    .line 278
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v9

    .line 282
    check-cast v9, LZ/t;

    .line 283
    .line 284
    iget-wide v9, v9, LZ/t;->a:J

    .line 285
    .line 286
    add-int/lit8 v11, v14, 0x1

    .line 287
    .line 288
    invoke-static {v8, v9, v10}, LZ/t;->b(FJ)J

    .line 289
    .line 290
    .line 291
    move-result-wide v9

    .line 292
    invoke-static {v9, v10}, LZ/J;->B(J)I

    .line 293
    .line 294
    .line 295
    move-result v9

    .line 296
    aput v9, v1, v14

    .line 297
    .line 298
    add-int/lit8 v9, v6, 0x1

    .line 299
    .line 300
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v9

    .line 304
    check-cast v9, LZ/t;

    .line 305
    .line 306
    iget-wide v9, v9, LZ/t;->a:J

    .line 307
    .line 308
    add-int/lit8 v12, v14, 0x2

    .line 309
    .line 310
    invoke-static {v8, v9, v10}, LZ/t;->b(FJ)J

    .line 311
    .line 312
    .line 313
    move-result-wide v9

    .line 314
    invoke-static {v9, v10}, LZ/J;->B(J)I

    .line 315
    .line 316
    .line 317
    move-result v9

    .line 318
    aput v9, v1, v11

    .line 319
    .line 320
    move v10, v12

    .line 321
    goto :goto_8

    .line 322
    :cond_b
    move v14, v10

    .line 323
    add-int/lit8 v10, v14, 0x1

    .line 324
    .line 325
    invoke-static {v11, v12}, LZ/J;->B(J)I

    .line 326
    .line 327
    .line 328
    move-result v9

    .line 329
    aput v9, v1, v14

    .line 330
    .line 331
    :goto_8
    add-int/lit8 v6, v6, 0x1

    .line 332
    .line 333
    const/4 v9, 0x1

    .line 334
    goto :goto_7

    .line 335
    :cond_c
    move-object/from16 v19, v1

    .line 336
    .line 337
    :goto_9
    if-nez v13, :cond_e

    .line 338
    .line 339
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 340
    .line 341
    .line 342
    move-result v1

    .line 343
    new-array v1, v1, [F

    .line 344
    .line 345
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    const/4 v3, 0x0

    .line 350
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    if-eqz v4, :cond_d

    .line 355
    .line 356
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v4

    .line 360
    check-cast v4, Ljava/lang/Number;

    .line 361
    .line 362
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 363
    .line 364
    .line 365
    move-result v4

    .line 366
    add-int/lit8 v5, v3, 0x1

    .line 367
    .line 368
    aput v4, v1, v3

    .line 369
    .line 370
    move v3, v5

    .line 371
    goto :goto_a

    .line 372
    :cond_d
    :goto_b
    move-object/from16 v20, v1

    .line 373
    .line 374
    goto :goto_e

    .line 375
    :cond_e
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    add-int/2addr v1, v13

    .line 380
    new-array v1, v1, [F

    .line 381
    .line 382
    const/4 v2, 0x0

    .line 383
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object v5

    .line 387
    check-cast v5, Ljava/lang/Number;

    .line 388
    .line 389
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 390
    .line 391
    .line 392
    move-result v5

    .line 393
    aput v5, v1, v2

    .line 394
    .line 395
    invoke-static {v3}, Ls1/m;->G(Ljava/util/List;)I

    .line 396
    .line 397
    .line 398
    move-result v2

    .line 399
    const/4 v5, 0x1

    .line 400
    const/4 v6, 0x1

    .line 401
    :goto_c
    if-ge v5, v2, :cond_10

    .line 402
    .line 403
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v9

    .line 407
    check-cast v9, LZ/t;

    .line 408
    .line 409
    iget-wide v9, v9, LZ/t;->a:J

    .line 410
    .line 411
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    move-result-object v11

    .line 415
    check-cast v11, Ljava/lang/Number;

    .line 416
    .line 417
    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    .line 418
    .line 419
    .line 420
    move-result v11

    .line 421
    add-int/lit8 v12, v6, 0x1

    .line 422
    .line 423
    aput v11, v1, v6

    .line 424
    .line 425
    invoke-static {v9, v10}, LZ/t;->d(J)F

    .line 426
    .line 427
    .line 428
    move-result v9

    .line 429
    cmpg-float v9, v9, v8

    .line 430
    .line 431
    if-nez v9, :cond_f

    .line 432
    .line 433
    add-int/lit8 v6, v6, 0x2

    .line 434
    .line 435
    aput v11, v1, v12

    .line 436
    .line 437
    goto :goto_d

    .line 438
    :cond_f
    move v6, v12

    .line 439
    :goto_d
    add-int/lit8 v5, v5, 0x1

    .line 440
    .line 441
    goto :goto_c

    .line 442
    :cond_10
    invoke-static {v3}, Ls1/m;->G(Ljava/util/List;)I

    .line 443
    .line 444
    .line 445
    move-result v2

    .line 446
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v2

    .line 450
    check-cast v2, Ljava/lang/Number;

    .line 451
    .line 452
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 453
    .line 454
    .line 455
    move-result v2

    .line 456
    aput v2, v1, v6

    .line 457
    .line 458
    goto :goto_b

    .line 459
    :goto_e
    iget v1, v0, LZ/C;->k:I

    .line 460
    .line 461
    const/4 v2, 0x0

    .line 462
    invoke-static {v1, v2}, LZ/J;->r(II)Z

    .line 463
    .line 464
    .line 465
    move-result v2

    .line 466
    if-eqz v2, :cond_11

    .line 467
    .line 468
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 469
    .line 470
    :goto_f
    move-object/from16 v21, v1

    .line 471
    .line 472
    goto :goto_10

    .line 473
    :cond_11
    const/4 v2, 0x1

    .line 474
    invoke-static {v1, v2}, LZ/J;->r(II)Z

    .line 475
    .line 476
    .line 477
    move-result v2

    .line 478
    if-eqz v2, :cond_12

    .line 479
    .line 480
    sget-object v1, Landroid/graphics/Shader$TileMode;->REPEAT:Landroid/graphics/Shader$TileMode;

    .line 481
    .line 482
    goto :goto_f

    .line 483
    :cond_12
    const/4 v2, 0x2

    .line 484
    invoke-static {v1, v2}, LZ/J;->r(II)Z

    .line 485
    .line 486
    .line 487
    move-result v2

    .line 488
    if-eqz v2, :cond_13

    .line 489
    .line 490
    sget-object v1, Landroid/graphics/Shader$TileMode;->MIRROR:Landroid/graphics/Shader$TileMode;

    .line 491
    .line 492
    goto :goto_f

    .line 493
    :cond_13
    const/4 v2, 0x3

    .line 494
    invoke-static {v1, v2}, LZ/J;->r(II)Z

    .line 495
    .line 496
    .line 497
    move-result v1

    .line 498
    if-eqz v1, :cond_15

    .line 499
    .line 500
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 501
    .line 502
    const/16 v2, 0x1f

    .line 503
    .line 504
    if-lt v1, v2, :cond_14

    .line 505
    .line 506
    sget-object v1, LZ/S;->a:LZ/S;

    .line 507
    .line 508
    invoke-virtual {v1}, LZ/S;->b()Landroid/graphics/Shader$TileMode;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    goto :goto_f

    .line 513
    :cond_14
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 514
    .line 515
    goto :goto_f

    .line 516
    :cond_15
    sget-object v1, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 517
    .line 518
    goto :goto_f

    .line 519
    :goto_10
    move-object v14, v7

    .line 520
    invoke-direct/range {v14 .. v21}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 521
    .line 522
    .line 523
    return-object v7

    .line 524
    :cond_16
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 525
    .line 526
    const-string v2, "colors and colorStops arguments must have equal length."

    .line 527
    .line 528
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    throw v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LZ/C;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, LZ/C;

    .line 12
    .line 13
    iget-object v1, p1, LZ/C;->g:Ljava/util/ArrayList;

    .line 14
    .line 15
    iget-object v3, p0, LZ/C;->g:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, LZ/C;->h:Ljava/util/ArrayList;

    .line 25
    .line 26
    iget-object v3, p1, LZ/C;->h:Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-wide v3, p0, LZ/C;->i:J

    .line 36
    .line 37
    iget-wide v5, p1, LZ/C;->i:J

    .line 38
    .line 39
    invoke-static {v3, v4, v5, v6}, LY/c;->b(JJ)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-wide v3, p0, LZ/C;->j:J

    .line 47
    .line 48
    iget-wide v5, p1, LZ/C;->j:J

    .line 49
    .line 50
    invoke-static {v3, v4, v5, v6}, LY/c;->b(JJ)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget v1, p0, LZ/C;->k:I

    .line 58
    .line 59
    iget p1, p1, LZ/C;->k:I

    .line 60
    .line 61
    invoke-static {v1, p1}, LZ/J;->r(II)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, LZ/C;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, LZ/C;->h:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-wide v3, p0, LZ/C;->i:J

    .line 19
    .line 20
    invoke-static {v2, v1, v3, v4}, LA/m;->b(IIJ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-wide v2, p0, LZ/C;->j:J

    .line 25
    .line 26
    invoke-static {v0, v1, v2, v3}, LA/m;->b(IIJ)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget v1, p0, LZ/C;->k:I

    .line 31
    .line 32
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    add-int/2addr v1, v0

    .line 37
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-wide v0, p0, LZ/C;->i:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LY/d;->Z(J)Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    const-string v3, ""

    .line 8
    .line 9
    const-string v4, ", "

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v5, "start="

    .line 16
    .line 17
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1}, LY/c;->j(J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v0, v3

    .line 36
    :goto_0
    iget-wide v1, p0, LZ/C;->j:J

    .line 37
    .line 38
    invoke-static {v1, v2}, LY/d;->Z(J)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    new-instance v3, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    const-string v5, "end="

    .line 47
    .line 48
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v1, v2}, LY/c;->j(J)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v2, "LinearGradient(colors="

    .line 68
    .line 69
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object v2, p0, LZ/C;->g:Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v2, ", stops="

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, LZ/C;->h:Ljava/util/ArrayList;

    .line 83
    .line 84
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v0, "tileMode="

    .line 97
    .line 98
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget v0, p0, LZ/C;->k:I

    .line 102
    .line 103
    const/4 v2, 0x0

    .line 104
    invoke-static {v0, v2}, LZ/J;->r(II)Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_2

    .line 109
    .line 110
    const-string v0, "Clamp"

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_2
    const/4 v2, 0x1

    .line 114
    invoke-static {v0, v2}, LZ/J;->r(II)Z

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eqz v2, :cond_3

    .line 119
    .line 120
    const-string v0, "Repeated"

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    const/4 v2, 0x2

    .line 124
    invoke-static {v0, v2}, LZ/J;->r(II)Z

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    if-eqz v2, :cond_4

    .line 129
    .line 130
    const-string v0, "Mirror"

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_4
    const/4 v2, 0x3

    .line 134
    invoke-static {v0, v2}, LZ/J;->r(II)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_5

    .line 139
    .line 140
    const-string v0, "Decal"

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_5
    const-string v0, "Unknown"

    .line 144
    .line 145
    :goto_1
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const/16 v0, 0x29

    .line 149
    .line 150
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    return-object v0
.end method
