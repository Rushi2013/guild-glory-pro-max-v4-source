.class public abstract LO0/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LG/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, LO0/e;->g:LO0/e;

    .line 2
    .line 3
    sget-object v1, LG/W;->i:LG/W;

    .line 4
    .line 5
    new-instance v2, LG/z;

    .line 6
    .line 7
    invoke-direct {v2, v1, v0}, LG/z;-><init>(LG/M0;Lkotlin/jvm/functions/Function0;)V

    .line 8
    .line 9
    .line 10
    sput-object v2, LO0/o;->a:LG/z;

    .line 11
    .line 12
    return-void
.end method

.method public static final a(LO0/E;Lkotlin/jvm/functions/Function0;LO0/F;LO/o;LG/p;II)V
    .locals 27

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v9, p4

    .line 4
    .line 5
    move/from16 v10, p5

    .line 6
    .line 7
    const v0, -0x317c909c

    .line 8
    .line 9
    .line 10
    invoke-virtual {v9, v0}, LG/p;->W(I)LG/p;

    .line 11
    .line 12
    .line 13
    and-int/lit8 v0, v10, 0x6

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v9, v8}, LG/p;->f(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x2

    .line 26
    :goto_0
    or-int/2addr v0, v10

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v0, v10

    .line 29
    :goto_1
    and-int/lit8 v1, p6, 0x2

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    or-int/lit8 v0, v0, 0x30

    .line 34
    .line 35
    :cond_2
    move-object/from16 v2, p1

    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v2, v10, 0x30

    .line 39
    .line 40
    if-nez v2, :cond_2

    .line 41
    .line 42
    move-object/from16 v2, p1

    .line 43
    .line 44
    invoke-virtual {v9, v2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_4

    .line 49
    .line 50
    const/16 v3, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_4
    const/16 v3, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v3

    .line 56
    :goto_3
    and-int/lit16 v3, v10, 0x180

    .line 57
    .line 58
    move-object/from16 v15, p2

    .line 59
    .line 60
    if-nez v3, :cond_6

    .line 61
    .line 62
    invoke-virtual {v9, v15}, LG/p;->f(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_5

    .line 67
    .line 68
    const/16 v3, 0x100

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_5
    const/16 v3, 0x80

    .line 72
    .line 73
    :goto_4
    or-int/2addr v0, v3

    .line 74
    :cond_6
    and-int/lit16 v3, v10, 0xc00

    .line 75
    .line 76
    move-object/from16 v14, p3

    .line 77
    .line 78
    if-nez v3, :cond_8

    .line 79
    .line 80
    invoke-virtual {v9, v14}, LG/p;->h(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_7

    .line 85
    .line 86
    const/16 v3, 0x800

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_7
    const/16 v3, 0x400

    .line 90
    .line 91
    :goto_5
    or-int/2addr v0, v3

    .line 92
    :cond_8
    move v7, v0

    .line 93
    and-int/lit16 v0, v7, 0x493

    .line 94
    .line 95
    const/16 v3, 0x492

    .line 96
    .line 97
    if-ne v0, v3, :cond_a

    .line 98
    .line 99
    invoke-virtual/range {p4 .. p4}, LG/p;->B()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-nez v0, :cond_9

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_9
    invoke-virtual/range {p4 .. p4}, LG/p;->P()V

    .line 107
    .line 108
    .line 109
    goto/16 :goto_f

    .line 110
    .line 111
    :cond_a
    :goto_6
    const/4 v6, 0x0

    .line 112
    if-eqz v1, :cond_b

    .line 113
    .line 114
    move-object/from16 v21, v6

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_b
    move-object/from16 v21, v2

    .line 118
    .line 119
    :goto_7
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LG/T0;

    .line 120
    .line 121
    invoke-virtual {v9, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    move-object/from16 v16, v0

    .line 126
    .line 127
    check-cast v16, Landroid/view/View;

    .line 128
    .line 129
    sget-object v0, Lr0/m0;->f:LG/T0;

    .line 130
    .line 131
    invoke-virtual {v9, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    move-object/from16 v17, v0

    .line 136
    .line 137
    check-cast v17, LL0/b;

    .line 138
    .line 139
    sget-object v0, LO0/o;->a:LG/z;

    .line 140
    .line 141
    invoke-virtual {v9, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    move-object v5, v0

    .line 146
    check-cast v5, Ljava/lang/String;

    .line 147
    .line 148
    sget-object v0, Lr0/m0;->l:LG/T0;

    .line 149
    .line 150
    invoke-virtual {v9, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    move-object v4, v0

    .line 155
    check-cast v4, LL0/k;

    .line 156
    .line 157
    invoke-static/range {p4 .. p4}, LG/d;->L(LG/p;)LG/n;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    invoke-static/range {p3 .. p4}, LG/d;->M(Ljava/lang/Object;LG/p;)LG/c0;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    const/4 v1, 0x0

    .line 166
    new-array v0, v1, [Ljava/lang/Object;

    .line 167
    .line 168
    sget-object v18, LO0/e;->h:LO0/e;

    .line 169
    .line 170
    const/16 v19, 0x6

    .line 171
    .line 172
    const/16 v20, 0x0

    .line 173
    .line 174
    const/16 v22, 0xc00

    .line 175
    .line 176
    move/from16 v23, v1

    .line 177
    .line 178
    move-object/from16 v1, v20

    .line 179
    .line 180
    move-object v11, v2

    .line 181
    move-object/from16 v2, v18

    .line 182
    .line 183
    move-object v13, v3

    .line 184
    move-object/from16 v3, p4

    .line 185
    .line 186
    move-object/from16 v24, v4

    .line 187
    .line 188
    move/from16 v4, v22

    .line 189
    .line 190
    move-object/from16 p1, v5

    .line 191
    .line 192
    move/from16 v5, v19

    .line 193
    .line 194
    invoke-static/range {v0 .. v5}, Li0/c;->G([Ljava/lang/Object;Ly/s;Lkotlin/jvm/functions/Function0;LG/p;II)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    move-object/from16 v18, v0

    .line 199
    .line 200
    check-cast v18, Ljava/util/UUID;

    .line 201
    .line 202
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    sget-object v5, LG/l;->a:LG/W;

    .line 207
    .line 208
    const/4 v4, 0x1

    .line 209
    if-ne v0, v5, :cond_c

    .line 210
    .line 211
    new-instance v3, LO0/B;

    .line 212
    .line 213
    move-object v0, v3

    .line 214
    move-object/from16 v1, v21

    .line 215
    .line 216
    move-object/from16 v2, p2

    .line 217
    .line 218
    move-object v12, v3

    .line 219
    move-object/from16 v3, p1

    .line 220
    .line 221
    move v10, v4

    .line 222
    move-object/from16 v4, v16

    .line 223
    .line 224
    move-object/from16 v25, v5

    .line 225
    .line 226
    move-object/from16 v5, v17

    .line 227
    .line 228
    move-object/from16 v6, p0

    .line 229
    .line 230
    move/from16 v26, v7

    .line 231
    .line 232
    move-object/from16 v7, v18

    .line 233
    .line 234
    invoke-direct/range {v0 .. v7}, LO0/B;-><init>(Lkotlin/jvm/functions/Function0;LO0/F;Ljava/lang/String;Landroid/view/View;LL0/b;LO0/E;Ljava/util/UUID;)V

    .line 235
    .line 236
    .line 237
    new-instance v0, LD/c;

    .line 238
    .line 239
    const/4 v1, 0x2

    .line 240
    invoke-direct {v0, v12, v1, v11}, LD/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    new-instance v1, LO/o;

    .line 244
    .line 245
    const v2, 0x4da88f2f    # 3.534945E8f

    .line 246
    .line 247
    .line 248
    invoke-direct {v1, v2, v0, v10}, LO/o;-><init>(ILjava/lang/Object;Z)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v12, v13, v1}, LO0/B;->h(LG/r;Lkotlin/jvm/functions/Function2;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v9, v12}, LG/p;->e0(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    move-object v0, v12

    .line 258
    goto :goto_8

    .line 259
    :cond_c
    move v10, v4

    .line 260
    move-object/from16 v25, v5

    .line 261
    .line 262
    move/from16 v26, v7

    .line 263
    .line 264
    :goto_8
    check-cast v0, LO0/B;

    .line 265
    .line 266
    invoke-virtual {v9, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    move/from16 v2, v26

    .line 271
    .line 272
    and-int/lit8 v3, v2, 0x70

    .line 273
    .line 274
    const/16 v4, 0x20

    .line 275
    .line 276
    if-ne v3, v4, :cond_d

    .line 277
    .line 278
    move v4, v10

    .line 279
    goto :goto_9

    .line 280
    :cond_d
    move/from16 v4, v23

    .line 281
    .line 282
    :goto_9
    or-int/2addr v1, v4

    .line 283
    and-int/lit16 v4, v2, 0x380

    .line 284
    .line 285
    const/16 v5, 0x100

    .line 286
    .line 287
    if-ne v4, v5, :cond_e

    .line 288
    .line 289
    move v5, v10

    .line 290
    goto :goto_a

    .line 291
    :cond_e
    move/from16 v5, v23

    .line 292
    .line 293
    :goto_a
    or-int/2addr v1, v5

    .line 294
    move-object/from16 v5, p1

    .line 295
    .line 296
    invoke-virtual {v9, v5}, LG/p;->f(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    or-int/2addr v1, v6

    .line 301
    move-object/from16 v6, v24

    .line 302
    .line 303
    invoke-virtual {v9, v6}, LG/p;->f(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v7

    .line 307
    or-int/2addr v1, v7

    .line 308
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v7

    .line 312
    if-nez v1, :cond_f

    .line 313
    .line 314
    move-object/from16 v1, v25

    .line 315
    .line 316
    if-ne v7, v1, :cond_10

    .line 317
    .line 318
    goto :goto_b

    .line 319
    :cond_f
    move-object/from16 v1, v25

    .line 320
    .line 321
    :goto_b
    new-instance v7, LO0/g;

    .line 322
    .line 323
    const/16 v20, 0x0

    .line 324
    .line 325
    move-object v14, v7

    .line 326
    move-object v15, v0

    .line 327
    move-object/from16 v16, v21

    .line 328
    .line 329
    move-object/from16 v17, p2

    .line 330
    .line 331
    move-object/from16 v18, v5

    .line 332
    .line 333
    move-object/from16 v19, v6

    .line 334
    .line 335
    invoke-direct/range {v14 .. v20}, LO0/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v9, v7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 339
    .line 340
    .line 341
    :cond_10
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 342
    .line 343
    invoke-static {v0, v7, v9}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v9, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v7

    .line 350
    const/16 v11, 0x20

    .line 351
    .line 352
    if-ne v3, v11, :cond_11

    .line 353
    .line 354
    move v3, v10

    .line 355
    goto :goto_c

    .line 356
    :cond_11
    move/from16 v3, v23

    .line 357
    .line 358
    :goto_c
    or-int/2addr v3, v7

    .line 359
    const/16 v7, 0x100

    .line 360
    .line 361
    if-ne v4, v7, :cond_12

    .line 362
    .line 363
    move v4, v10

    .line 364
    goto :goto_d

    .line 365
    :cond_12
    move/from16 v4, v23

    .line 366
    .line 367
    :goto_d
    or-int/2addr v3, v4

    .line 368
    invoke-virtual {v9, v5}, LG/p;->f(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v4

    .line 372
    or-int/2addr v3, v4

    .line 373
    invoke-virtual {v9, v6}, LG/p;->f(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v4

    .line 377
    or-int/2addr v3, v4

    .line 378
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    if-nez v3, :cond_13

    .line 383
    .line 384
    if-ne v4, v1, :cond_14

    .line 385
    .line 386
    :cond_13
    new-instance v4, LO0/h;

    .line 387
    .line 388
    move-object v14, v4

    .line 389
    move-object v15, v0

    .line 390
    move-object/from16 v16, v21

    .line 391
    .line 392
    move-object/from16 v17, p2

    .line 393
    .line 394
    move-object/from16 v18, v5

    .line 395
    .line 396
    move-object/from16 v19, v6

    .line 397
    .line 398
    invoke-direct/range {v14 .. v19}, LO0/h;-><init>(LO0/B;Lkotlin/jvm/functions/Function0;LO0/F;Ljava/lang/String;LL0/k;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v9, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 402
    .line 403
    .line 404
    :cond_14
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 405
    .line 406
    invoke-static {v4, v9}, LG/d;->g(Lkotlin/jvm/functions/Function0;LG/p;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v9, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    and-int/lit8 v2, v2, 0xe

    .line 414
    .line 415
    const/4 v4, 0x4

    .line 416
    if-ne v2, v4, :cond_15

    .line 417
    .line 418
    move/from16 v23, v10

    .line 419
    .line 420
    :cond_15
    or-int v2, v3, v23

    .line 421
    .line 422
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v3

    .line 426
    if-nez v2, :cond_16

    .line 427
    .line 428
    if-ne v3, v1, :cond_17

    .line 429
    .line 430
    :cond_16
    new-instance v3, LA/y;

    .line 431
    .line 432
    const/16 v2, 0x9

    .line 433
    .line 434
    invoke-direct {v3, v0, v2, v8}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v9, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    :cond_17
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 441
    .line 442
    invoke-static {v8, v3, v9}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 443
    .line 444
    .line 445
    invoke-virtual {v9, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    if-nez v2, :cond_18

    .line 454
    .line 455
    if-ne v3, v1, :cond_19

    .line 456
    .line 457
    :cond_18
    new-instance v3, LO0/j;

    .line 458
    .line 459
    const/4 v2, 0x0

    .line 460
    invoke-direct {v3, v0, v2}, LO0/j;-><init>(LO0/B;Lv1/d;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v9, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    :cond_19
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 467
    .line 468
    invoke-static {v9, v0, v3}, LG/d;->e(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 469
    .line 470
    .line 471
    sget-object v2, LS/n;->a:LS/n;

    .line 472
    .line 473
    invoke-virtual {v9, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    move-result v3

    .line 477
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v4

    .line 481
    if-nez v3, :cond_1a

    .line 482
    .line 483
    if-ne v4, v1, :cond_1b

    .line 484
    .line 485
    :cond_1a
    new-instance v4, LO0/k;

    .line 486
    .line 487
    const/4 v3, 0x0

    .line 488
    invoke-direct {v4, v0, v3}, LO0/k;-><init>(LO0/B;I)V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v9, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 492
    .line 493
    .line 494
    :cond_1b
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 495
    .line 496
    invoke-static {v2, v4}, Landroidx/compose/ui/layout/a;->b(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 497
    .line 498
    .line 499
    move-result-object v2

    .line 500
    invoke-virtual {v9, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    invoke-virtual {v9, v6}, LG/p;->f(Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result v4

    .line 508
    or-int/2addr v3, v4

    .line 509
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 510
    .line 511
    .line 512
    move-result-object v4

    .line 513
    if-nez v3, :cond_1c

    .line 514
    .line 515
    if-ne v4, v1, :cond_1d

    .line 516
    .line 517
    :cond_1c
    new-instance v4, LO0/l;

    .line 518
    .line 519
    invoke-direct {v4, v0, v6}, LO0/l;-><init>(LO0/B;LL0/k;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v9, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    :cond_1d
    check-cast v4, Lo0/E;

    .line 526
    .line 527
    iget v0, v9, LG/p;->P:I

    .line 528
    .line 529
    invoke-virtual/range {p4 .. p4}, LG/p;->m()LG/n0;

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    invoke-static {v9, v2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 534
    .line 535
    .line 536
    move-result-object v2

    .line 537
    sget-object v3, Lq0/j;->c:Lq0/i;

    .line 538
    .line 539
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 540
    .line 541
    .line 542
    sget-object v3, Lq0/i;->b:Lq0/n;

    .line 543
    .line 544
    invoke-virtual/range {p4 .. p4}, LG/p;->Y()V

    .line 545
    .line 546
    .line 547
    iget-boolean v5, v9, LG/p;->O:Z

    .line 548
    .line 549
    if-eqz v5, :cond_1e

    .line 550
    .line 551
    invoke-virtual {v9, v3}, LG/p;->l(Lq0/n;)V

    .line 552
    .line 553
    .line 554
    goto :goto_e

    .line 555
    :cond_1e
    invoke-virtual/range {p4 .. p4}, LG/p;->h0()V

    .line 556
    .line 557
    .line 558
    :goto_e
    sget-object v3, Lq0/i;->e:Lq0/h;

    .line 559
    .line 560
    invoke-static {v9, v4, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 561
    .line 562
    .line 563
    sget-object v3, Lq0/i;->d:Lq0/h;

    .line 564
    .line 565
    invoke-static {v9, v1, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 566
    .line 567
    .line 568
    sget-object v1, Lq0/i;->f:Lq0/h;

    .line 569
    .line 570
    iget-boolean v3, v9, LG/p;->O:Z

    .line 571
    .line 572
    if-nez v3, :cond_1f

    .line 573
    .line 574
    invoke-virtual/range {p4 .. p4}, LG/p;->K()Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v3

    .line 578
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 579
    .line 580
    .line 581
    move-result-object v4

    .line 582
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v3

    .line 586
    if-nez v3, :cond_20

    .line 587
    .line 588
    :cond_1f
    invoke-static {v0, v9, v0, v1}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 589
    .line 590
    .line 591
    :cond_20
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 592
    .line 593
    invoke-static {v9, v2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 594
    .line 595
    .line 596
    invoke-virtual {v9, v10}, LG/p;->p(Z)V

    .line 597
    .line 598
    .line 599
    move-object/from16 v2, v21

    .line 600
    .line 601
    :goto_f
    invoke-virtual/range {p4 .. p4}, LG/p;->t()LG/s0;

    .line 602
    .line 603
    .line 604
    move-result-object v7

    .line 605
    if-eqz v7, :cond_21

    .line 606
    .line 607
    new-instance v9, LO0/m;

    .line 608
    .line 609
    move-object v0, v9

    .line 610
    move-object/from16 v1, p0

    .line 611
    .line 612
    move-object/from16 v3, p2

    .line 613
    .line 614
    move-object/from16 v4, p3

    .line 615
    .line 616
    move/from16 v5, p5

    .line 617
    .line 618
    move/from16 v6, p6

    .line 619
    .line 620
    invoke-direct/range {v0 .. v6}, LO0/m;-><init>(LO0/E;Lkotlin/jvm/functions/Function0;LO0/F;LO/o;II)V

    .line 621
    .line 622
    .line 623
    iput-object v9, v7, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 624
    .line 625
    :cond_21
    return-void
.end method

.method public static final b(Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    instance-of v0, p0, Landroid/view/WindowManager$LayoutParams;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    check-cast p0, Landroid/view/WindowManager$LayoutParams;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    const/4 v0, 0x0

    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    iget p0, p0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 21
    .line 22
    and-int/lit16 p0, p0, 0x2000

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    :cond_1
    return v0
.end method
