.class public abstract Landroidx/compose/animation/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Lm/h0;Lkotlin/jvm/functions/Function1;LS/q;Ll/D;Ll/E;Lkotlin/jvm/functions/Function2;LO/o;LG/p;I)V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v3, p2

    .line 6
    .line 7
    move-object/from16 v4, p3

    .line 8
    .line 9
    move-object/from16 v5, p4

    .line 10
    .line 11
    move-object/from16 v6, p5

    .line 12
    .line 13
    move-object/from16 v7, p6

    .line 14
    .line 15
    move-object/from16 v0, p7

    .line 16
    .line 17
    move/from16 v14, p8

    .line 18
    .line 19
    const-string v8, "map"

    .line 20
    .line 21
    const-string v9, "<this>"

    .line 22
    .line 23
    const v12, -0x352a56be    # -7001249.0f

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v12}, LG/p;->W(I)LG/p;

    .line 27
    .line 28
    .line 29
    and-int/lit8 v12, v14, 0x6

    .line 30
    .line 31
    const/4 v13, 0x4

    .line 32
    if-nez v12, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v12

    .line 38
    if-eqz v12, :cond_0

    .line 39
    .line 40
    move v12, v13

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v12, 0x2

    .line 43
    :goto_0
    or-int/2addr v12, v14

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v12, v14

    .line 46
    :goto_1
    and-int/lit8 v15, v14, 0x30

    .line 47
    .line 48
    if-nez v15, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0, v2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v15

    .line 54
    if-eqz v15, :cond_2

    .line 55
    .line 56
    const/16 v15, 0x20

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v15, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr v12, v15

    .line 62
    :cond_3
    and-int/lit16 v15, v14, 0x180

    .line 63
    .line 64
    if-nez v15, :cond_5

    .line 65
    .line 66
    invoke-virtual {v0, v3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v15

    .line 70
    if-eqz v15, :cond_4

    .line 71
    .line 72
    const/16 v15, 0x100

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    const/16 v15, 0x80

    .line 76
    .line 77
    :goto_3
    or-int/2addr v12, v15

    .line 78
    :cond_5
    and-int/lit16 v15, v14, 0xc00

    .line 79
    .line 80
    if-nez v15, :cond_7

    .line 81
    .line 82
    invoke-virtual {v0, v4}, LG/p;->f(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v15

    .line 86
    if-eqz v15, :cond_6

    .line 87
    .line 88
    const/16 v15, 0x800

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_6
    const/16 v15, 0x400

    .line 92
    .line 93
    :goto_4
    or-int/2addr v12, v15

    .line 94
    :cond_7
    and-int/lit16 v15, v14, 0x6000

    .line 95
    .line 96
    if-nez v15, :cond_9

    .line 97
    .line 98
    invoke-virtual {v0, v5}, LG/p;->f(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v15

    .line 102
    if-eqz v15, :cond_8

    .line 103
    .line 104
    const/16 v15, 0x4000

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_8
    const/16 v15, 0x2000

    .line 108
    .line 109
    :goto_5
    or-int/2addr v12, v15

    .line 110
    :cond_9
    const/high16 v15, 0x30000

    .line 111
    .line 112
    and-int/2addr v15, v14

    .line 113
    if-nez v15, :cond_b

    .line 114
    .line 115
    invoke-virtual {v0, v6}, LG/p;->h(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v15

    .line 119
    if-eqz v15, :cond_a

    .line 120
    .line 121
    const/high16 v15, 0x20000

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_a
    const/high16 v15, 0x10000

    .line 125
    .line 126
    :goto_6
    or-int/2addr v12, v15

    .line 127
    :cond_b
    const/high16 v15, 0x180000

    .line 128
    .line 129
    or-int/2addr v12, v15

    .line 130
    const/high16 v15, 0xc00000

    .line 131
    .line 132
    and-int/2addr v15, v14

    .line 133
    if-nez v15, :cond_d

    .line 134
    .line 135
    invoke-virtual {v0, v7}, LG/p;->h(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v15

    .line 139
    if-eqz v15, :cond_c

    .line 140
    .line 141
    const/high16 v15, 0x800000

    .line 142
    .line 143
    goto :goto_7

    .line 144
    :cond_c
    const/high16 v15, 0x400000

    .line 145
    .line 146
    :goto_7
    or-int/2addr v12, v15

    .line 147
    :cond_d
    move v15, v12

    .line 148
    const v12, 0x492493

    .line 149
    .line 150
    .line 151
    and-int/2addr v12, v15

    .line 152
    const v11, 0x492492

    .line 153
    .line 154
    .line 155
    if-ne v12, v11, :cond_f

    .line 156
    .line 157
    invoke-virtual/range {p7 .. p7}, LG/p;->B()Z

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    if-nez v11, :cond_e

    .line 162
    .line 163
    goto :goto_9

    .line 164
    :cond_e
    invoke-virtual/range {p7 .. p7}, LG/p;->P()V

    .line 165
    .line 166
    .line 167
    :goto_8
    move-object v6, v5

    .line 168
    goto/16 :goto_20

    .line 169
    .line 170
    :cond_f
    :goto_9
    iget-object v11, v1, Lm/h0;->d:LG/j0;

    .line 171
    .line 172
    invoke-virtual {v11}, LG/j0;->getValue()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v12

    .line 176
    invoke-interface {v2, v12}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v12

    .line 180
    check-cast v12, Ljava/lang/Boolean;

    .line 181
    .line 182
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 183
    .line 184
    .line 185
    move-result v12

    .line 186
    const/4 v10, 0x0

    .line 187
    if-nez v12, :cond_11

    .line 188
    .line 189
    invoke-virtual/range {p0 .. p0}, Lm/h0;->c()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v12

    .line 193
    invoke-interface {v2, v12}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v12

    .line 197
    check-cast v12, Ljava/lang/Boolean;

    .line 198
    .line 199
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 200
    .line 201
    .line 202
    move-result v12

    .line 203
    if-nez v12, :cond_11

    .line 204
    .line 205
    invoke-virtual/range {p0 .. p0}, Lm/h0;->g()Z

    .line 206
    .line 207
    .line 208
    move-result v12

    .line 209
    if-nez v12, :cond_11

    .line 210
    .line 211
    invoke-virtual/range {p0 .. p0}, Lm/h0;->d()Z

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    if-eqz v12, :cond_10

    .line 216
    .line 217
    goto :goto_a

    .line 218
    :cond_10
    const v8, 0x6ab53bda

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, v8}, LG/p;->U(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, v10}, LG/p;->p(Z)V

    .line 225
    .line 226
    .line 227
    goto :goto_8

    .line 228
    :cond_11
    :goto_a
    const v12, 0x6a9260d1

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0, v12}, LG/p;->U(I)V

    .line 232
    .line 233
    .line 234
    and-int/lit8 v12, v15, 0xe

    .line 235
    .line 236
    or-int/lit8 v16, v12, 0x30

    .line 237
    .line 238
    and-int/lit8 v10, v16, 0xe

    .line 239
    .line 240
    xor-int/lit8 v14, v10, 0x6

    .line 241
    .line 242
    if-le v14, v13, :cond_12

    .line 243
    .line 244
    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v14

    .line 248
    if-nez v14, :cond_13

    .line 249
    .line 250
    :cond_12
    and-int/lit8 v14, v16, 0x6

    .line 251
    .line 252
    if-ne v14, v13, :cond_14

    .line 253
    .line 254
    :cond_13
    const/4 v14, 0x1

    .line 255
    goto :goto_b

    .line 256
    :cond_14
    const/4 v14, 0x0

    .line 257
    :goto_b
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v7

    .line 261
    sget-object v13, LG/l;->a:LG/W;

    .line 262
    .line 263
    if-nez v14, :cond_15

    .line 264
    .line 265
    if-ne v7, v13, :cond_16

    .line 266
    .line 267
    :cond_15
    invoke-virtual/range {p0 .. p0}, Lm/h0;->c()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    invoke-virtual {v0, v7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_16
    invoke-virtual/range {p0 .. p0}, Lm/h0;->g()Z

    .line 275
    .line 276
    .line 277
    move-result v14

    .line 278
    if-eqz v14, :cond_17

    .line 279
    .line 280
    invoke-virtual/range {p0 .. p0}, Lm/h0;->c()Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v7

    .line 284
    :cond_17
    const v14, -0x1bd001fd

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v14}, LG/p;->U(I)V

    .line 288
    .line 289
    .line 290
    invoke-static {v1, v2, v7, v0}, Landroidx/compose/animation/a;->b(Lm/h0;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LG/p;)Ll/u;

    .line 291
    .line 292
    .line 293
    move-result-object v7

    .line 294
    const/4 v14, 0x0

    .line 295
    invoke-virtual {v0, v14}, LG/p;->p(Z)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v11}, LG/j0;->getValue()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v11

    .line 302
    const v14, -0x1bd001fd

    .line 303
    .line 304
    .line 305
    invoke-virtual {v0, v14}, LG/p;->U(I)V

    .line 306
    .line 307
    .line 308
    invoke-static {v1, v2, v11, v0}, Landroidx/compose/animation/a;->b(Lm/h0;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LG/p;)Ll/u;

    .line 309
    .line 310
    .line 311
    move-result-object v11

    .line 312
    const/4 v14, 0x0

    .line 313
    invoke-virtual {v0, v14}, LG/p;->p(Z)V

    .line 314
    .line 315
    .line 316
    or-int/lit16 v10, v10, 0xc00

    .line 317
    .line 318
    sget v14, Lm/l0;->a:I

    .line 319
    .line 320
    and-int/lit8 v14, v10, 0xe

    .line 321
    .line 322
    xor-int/lit8 v14, v14, 0x6

    .line 323
    .line 324
    const/4 v2, 0x4

    .line 325
    if-le v14, v2, :cond_18

    .line 326
    .line 327
    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v17

    .line 331
    if-nez v17, :cond_19

    .line 332
    .line 333
    :cond_18
    move/from16 v18, v15

    .line 334
    .line 335
    goto :goto_c

    .line 336
    :cond_19
    move/from16 v18, v15

    .line 337
    .line 338
    goto :goto_d

    .line 339
    :goto_c
    and-int/lit8 v15, v10, 0x6

    .line 340
    .line 341
    if-ne v15, v2, :cond_1a

    .line 342
    .line 343
    :goto_d
    const/4 v2, 0x1

    .line 344
    goto :goto_e

    .line 345
    :cond_1a
    const/4 v2, 0x0

    .line 346
    :goto_e
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object v15

    .line 350
    if-nez v2, :cond_1b

    .line 351
    .line 352
    if-ne v15, v13, :cond_1c

    .line 353
    .line 354
    :cond_1b
    new-instance v15, Lm/h0;

    .line 355
    .line 356
    new-instance v2, Lm/L;

    .line 357
    .line 358
    invoke-direct {v2, v7}, Lm/L;-><init>(Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    new-instance v3, Ljava/lang/StringBuilder;

    .line 362
    .line 363
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 364
    .line 365
    .line 366
    iget-object v5, v1, Lm/h0;->c:Ljava/lang/String;

    .line 367
    .line 368
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    .line 370
    .line 371
    const-string v5, " > EnterExitTransition"

    .line 372
    .line 373
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v3

    .line 380
    invoke-direct {v15, v2, v1, v3}, Lm/h0;-><init>(Lm/L;Lm/h0;Ljava/lang/String;)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {v0, v15}, LG/p;->e0(Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    :cond_1c
    move-object v2, v15

    .line 387
    check-cast v2, Lm/h0;

    .line 388
    .line 389
    const/4 v3, 0x4

    .line 390
    if-le v14, v3, :cond_1d

    .line 391
    .line 392
    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v5

    .line 396
    if-nez v5, :cond_1e

    .line 397
    .line 398
    :cond_1d
    and-int/lit8 v5, v10, 0x6

    .line 399
    .line 400
    if-ne v5, v3, :cond_1f

    .line 401
    .line 402
    :cond_1e
    const/4 v3, 0x1

    .line 403
    goto :goto_f

    .line 404
    :cond_1f
    const/4 v3, 0x0

    .line 405
    :goto_f
    invoke-virtual {v0, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v5

    .line 409
    or-int/2addr v3, v5

    .line 410
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v5

    .line 414
    if-nez v3, :cond_20

    .line 415
    .line 416
    if-ne v5, v13, :cond_21

    .line 417
    .line 418
    :cond_20
    new-instance v5, LA/y;

    .line 419
    .line 420
    const/16 v3, 0x10

    .line 421
    .line 422
    invoke-direct {v5, v1, v3, v2}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v0, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    :cond_21
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 429
    .line 430
    invoke-static {v2, v5, v0}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 431
    .line 432
    .line 433
    invoke-virtual/range {p0 .. p0}, Lm/h0;->g()Z

    .line 434
    .line 435
    .line 436
    move-result v3

    .line 437
    if-eqz v3, :cond_22

    .line 438
    .line 439
    invoke-virtual {v2, v7, v11}, Lm/h0;->k(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 440
    .line 441
    .line 442
    goto :goto_10

    .line 443
    :cond_22
    invoke-virtual {v2, v11}, Lm/h0;->l(Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 447
    .line 448
    iget-object v5, v2, Lm/h0;->k:LG/j0;

    .line 449
    .line 450
    invoke-virtual {v5, v3}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    :goto_10
    invoke-static {v6, v0}, LG/d;->M(Ljava/lang/Object;LG/p;)LG/c0;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 458
    .line 459
    .line 460
    move-result-object v5

    .line 461
    iget-object v7, v2, Lm/h0;->d:LG/j0;

    .line 462
    .line 463
    invoke-virtual {v7}, LG/j0;->getValue()Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v10

    .line 467
    invoke-interface {v6, v5, v10}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    invoke-virtual {v0, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    move-result v10

    .line 475
    invoke-virtual {v0, v3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 476
    .line 477
    .line 478
    move-result v11

    .line 479
    or-int/2addr v10, v11

    .line 480
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v11

    .line 484
    const/4 v14, 0x0

    .line 485
    if-nez v10, :cond_23

    .line 486
    .line 487
    if-ne v11, v13, :cond_24

    .line 488
    .line 489
    :cond_23
    new-instance v11, Ll/p;

    .line 490
    .line 491
    invoke-direct {v11, v2, v3, v14}, Ll/p;-><init>(Lm/h0;LG/c0;Lv1/d;)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {v0, v11}, LG/p;->e0(Ljava/lang/Object;)V

    .line 495
    .line 496
    .line 497
    :cond_24
    check-cast v11, Lkotlin/jvm/functions/Function2;

    .line 498
    .line 499
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v3

    .line 503
    sget-object v10, LG/W;->i:LG/W;

    .line 504
    .line 505
    if-ne v3, v13, :cond_25

    .line 506
    .line 507
    invoke-static {v5, v10}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 508
    .line 509
    .line 510
    move-result-object v3

    .line 511
    invoke-virtual {v0, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 512
    .line 513
    .line 514
    :cond_25
    check-cast v3, LG/c0;

    .line 515
    .line 516
    sget-object v5, Lr1/m;->a:Lr1/m;

    .line 517
    .line 518
    invoke-virtual {v0, v11}, LG/p;->h(Ljava/lang/Object;)Z

    .line 519
    .line 520
    .line 521
    move-result v15

    .line 522
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v14

    .line 526
    if-nez v15, :cond_26

    .line 527
    .line 528
    if-ne v14, v13, :cond_27

    .line 529
    .line 530
    :cond_26
    new-instance v14, LG/O0;

    .line 531
    .line 532
    const/4 v15, 0x0

    .line 533
    invoke-direct {v14, v11, v3, v15}, LG/O0;-><init>(Lkotlin/jvm/functions/Function2;LG/c0;Lv1/d;)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v0, v14}, LG/p;->e0(Ljava/lang/Object;)V

    .line 537
    .line 538
    .line 539
    :cond_27
    check-cast v14, Lkotlin/jvm/functions/Function2;

    .line 540
    .line 541
    invoke-static {v0, v5, v14}, LG/d;->e(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v5

    .line 548
    sget-object v11, Ll/u;->f:Ll/u;

    .line 549
    .line 550
    if-ne v5, v11, :cond_29

    .line 551
    .line 552
    invoke-virtual {v7}, LG/j0;->getValue()Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object v5

    .line 556
    if-ne v5, v11, :cond_29

    .line 557
    .line 558
    invoke-interface {v3}, LG/S0;->getValue()Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v3

    .line 562
    check-cast v3, Ljava/lang/Boolean;

    .line 563
    .line 564
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 565
    .line 566
    .line 567
    move-result v3

    .line 568
    if-nez v3, :cond_28

    .line 569
    .line 570
    goto :goto_11

    .line 571
    :cond_28
    const v2, 0x6ab5249a

    .line 572
    .line 573
    .line 574
    invoke-virtual {v0, v2}, LG/p;->U(I)V

    .line 575
    .line 576
    .line 577
    const/4 v2, 0x0

    .line 578
    invoke-virtual {v0, v2}, LG/p;->p(Z)V

    .line 579
    .line 580
    .line 581
    move-object/from16 v3, p2

    .line 582
    .line 583
    move-object/from16 v6, p4

    .line 584
    .line 585
    move-object/from16 v7, p6

    .line 586
    .line 587
    const/4 v15, 0x0

    .line 588
    goto/16 :goto_1f

    .line 589
    .line 590
    :cond_29
    :goto_11
    const v3, 0x6a9ffbb7

    .line 591
    .line 592
    .line 593
    invoke-virtual {v0, v3}, LG/p;->U(I)V

    .line 594
    .line 595
    .line 596
    const/4 v3, 0x4

    .line 597
    if-ne v12, v3, :cond_2a

    .line 598
    .line 599
    const/4 v3, 0x1

    .line 600
    goto :goto_12

    .line 601
    :cond_2a
    const/4 v3, 0x0

    .line 602
    :goto_12
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 603
    .line 604
    .line 605
    move-result-object v5

    .line 606
    if-nez v3, :cond_2b

    .line 607
    .line 608
    if-ne v5, v13, :cond_2c

    .line 609
    .line 610
    :cond_2b
    new-instance v5, Ll/r;

    .line 611
    .line 612
    invoke-direct {v5}, Ll/r;-><init>()V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v0, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 616
    .line 617
    .line 618
    :cond_2c
    check-cast v5, Ll/r;

    .line 619
    .line 620
    sget-object v3, Ll/z;->a:Ly/s;

    .line 621
    .line 622
    sget-object v3, Ll/x;->e:Ll/x;

    .line 623
    .line 624
    invoke-virtual {v0, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v11

    .line 628
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v12

    .line 632
    if-nez v11, :cond_2d

    .line 633
    .line 634
    if-ne v12, v13, :cond_2e

    .line 635
    .line 636
    :cond_2d
    invoke-static {v4, v10}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 637
    .line 638
    .line 639
    move-result-object v12

    .line 640
    invoke-virtual {v0, v12}, LG/p;->e0(Ljava/lang/Object;)V

    .line 641
    .line 642
    .line 643
    :cond_2e
    check-cast v12, LG/c0;

    .line 644
    .line 645
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v11

    .line 649
    invoke-virtual {v7}, LG/j0;->getValue()Ljava/lang/Object;

    .line 650
    .line 651
    .line 652
    move-result-object v14

    .line 653
    sget-object v15, Ll/u;->e:Ll/u;

    .line 654
    .line 655
    if-ne v11, v14, :cond_30

    .line 656
    .line 657
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    move-result-object v11

    .line 661
    if-ne v11, v15, :cond_30

    .line 662
    .line 663
    invoke-virtual {v2}, Lm/h0;->g()Z

    .line 664
    .line 665
    .line 666
    move-result v11

    .line 667
    if-eqz v11, :cond_2f

    .line 668
    .line 669
    invoke-interface {v12, v4}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 670
    .line 671
    .line 672
    goto :goto_13

    .line 673
    :cond_2f
    sget-object v11, Ll/D;->b:Ll/D;

    .line 674
    .line 675
    invoke-interface {v12, v11}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 676
    .line 677
    .line 678
    goto :goto_13

    .line 679
    :cond_30
    invoke-virtual {v7}, LG/j0;->getValue()Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v11

    .line 683
    if-ne v11, v15, :cond_32

    .line 684
    .line 685
    invoke-interface {v12}, LG/S0;->getValue()Ljava/lang/Object;

    .line 686
    .line 687
    .line 688
    move-result-object v11

    .line 689
    check-cast v11, Ll/D;

    .line 690
    .line 691
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 692
    .line 693
    .line 694
    const/16 v21, 0x0

    .line 695
    .line 696
    new-instance v14, Ll/D;

    .line 697
    .line 698
    new-instance v1, Ll/L;

    .line 699
    .line 700
    iget-object v6, v4, Ll/D;->a:Ll/L;

    .line 701
    .line 702
    iget-object v11, v11, Ll/D;->a:Ll/L;

    .line 703
    .line 704
    iget-object v4, v6, Ll/L;->a:Ll/F;

    .line 705
    .line 706
    if-nez v4, :cond_31

    .line 707
    .line 708
    iget-object v4, v11, Ll/L;->a:Ll/F;

    .line 709
    .line 710
    :cond_31
    move-object/from16 v20, v4

    .line 711
    .line 712
    iget-object v4, v11, Ll/L;->c:Ljava/util/Map;

    .line 713
    .line 714
    invoke-static {v4, v9}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 715
    .line 716
    .line 717
    iget-object v6, v6, Ll/L;->c:Ljava/util/Map;

    .line 718
    .line 719
    invoke-static {v6, v8}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    new-instance v11, Ljava/util/LinkedHashMap;

    .line 723
    .line 724
    invoke-direct {v11, v4}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v11, v6}, Ljava/util/AbstractMap;->putAll(Ljava/util/Map;)V

    .line 728
    .line 729
    .line 730
    const/16 v24, 0x10

    .line 731
    .line 732
    const/16 v22, 0x0

    .line 733
    .line 734
    move-object/from16 v19, v1

    .line 735
    .line 736
    move-object/from16 v23, v11

    .line 737
    .line 738
    invoke-direct/range {v19 .. v24}, Ll/L;-><init>(Ll/F;LY/f;ZLjava/util/LinkedHashMap;I)V

    .line 739
    .line 740
    .line 741
    invoke-direct {v14, v1}, Ll/D;-><init>(Ll/L;)V

    .line 742
    .line 743
    .line 744
    invoke-interface {v12, v14}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 745
    .line 746
    .line 747
    :cond_32
    :goto_13
    invoke-interface {v12}, LG/S0;->getValue()Ljava/lang/Object;

    .line 748
    .line 749
    .line 750
    move-result-object v1

    .line 751
    check-cast v1, Ll/D;

    .line 752
    .line 753
    invoke-virtual {v0, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 754
    .line 755
    .line 756
    move-result v4

    .line 757
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 758
    .line 759
    .line 760
    move-result-object v6

    .line 761
    if-nez v4, :cond_33

    .line 762
    .line 763
    if-ne v6, v13, :cond_34

    .line 764
    .line 765
    :cond_33
    move-object/from16 v6, p4

    .line 766
    .line 767
    goto :goto_14

    .line 768
    :cond_34
    move-object v4, v6

    .line 769
    move-object/from16 v6, p4

    .line 770
    .line 771
    goto :goto_15

    .line 772
    :goto_14
    invoke-static {v6, v10}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 773
    .line 774
    .line 775
    move-result-object v4

    .line 776
    invoke-virtual {v0, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 777
    .line 778
    .line 779
    :goto_15
    check-cast v4, LG/c0;

    .line 780
    .line 781
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    move-result-object v10

    .line 785
    invoke-virtual {v7}, LG/j0;->getValue()Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    move-result-object v11

    .line 789
    if-ne v10, v11, :cond_36

    .line 790
    .line 791
    invoke-virtual {v2}, Lm/h0;->c()Ljava/lang/Object;

    .line 792
    .line 793
    .line 794
    move-result-object v10

    .line 795
    if-ne v10, v15, :cond_36

    .line 796
    .line 797
    invoke-virtual {v2}, Lm/h0;->g()Z

    .line 798
    .line 799
    .line 800
    move-result v7

    .line 801
    if-eqz v7, :cond_35

    .line 802
    .line 803
    invoke-interface {v4, v6}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 804
    .line 805
    .line 806
    goto :goto_18

    .line 807
    :cond_35
    sget-object v7, Ll/E;->b:Ll/E;

    .line 808
    .line 809
    invoke-interface {v4, v7}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 810
    .line 811
    .line 812
    goto :goto_18

    .line 813
    :cond_36
    invoke-virtual {v7}, LG/j0;->getValue()Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v7

    .line 817
    if-eq v7, v15, :cond_3a

    .line 818
    .line 819
    invoke-interface {v4}, LG/S0;->getValue()Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v7

    .line 823
    check-cast v7, Ll/E;

    .line 824
    .line 825
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 826
    .line 827
    .line 828
    new-instance v10, Ll/E;

    .line 829
    .line 830
    new-instance v11, Ll/L;

    .line 831
    .line 832
    iget-object v12, v6, Ll/E;->a:Ll/L;

    .line 833
    .line 834
    iget-object v7, v7, Ll/E;->a:Ll/L;

    .line 835
    .line 836
    iget-object v14, v12, Ll/L;->a:Ll/F;

    .line 837
    .line 838
    if-nez v14, :cond_37

    .line 839
    .line 840
    iget-object v14, v7, Ll/L;->a:Ll/F;

    .line 841
    .line 842
    :cond_37
    iget-boolean v15, v12, Ll/L;->b:Z

    .line 843
    .line 844
    if-nez v15, :cond_39

    .line 845
    .line 846
    iget-boolean v15, v7, Ll/L;->b:Z

    .line 847
    .line 848
    if-eqz v15, :cond_38

    .line 849
    .line 850
    goto :goto_16

    .line 851
    :cond_38
    const/4 v15, 0x0

    .line 852
    goto :goto_17

    .line 853
    :cond_39
    :goto_16
    const/4 v15, 0x1

    .line 854
    :goto_17
    iget-object v7, v7, Ll/L;->c:Ljava/util/Map;

    .line 855
    .line 856
    invoke-static {v7, v9}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 857
    .line 858
    .line 859
    iget-object v9, v12, Ll/L;->c:Ljava/util/Map;

    .line 860
    .line 861
    invoke-static {v9, v8}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 862
    .line 863
    .line 864
    new-instance v8, Ljava/util/LinkedHashMap;

    .line 865
    .line 866
    invoke-direct {v8, v7}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    .line 867
    .line 868
    .line 869
    invoke-virtual {v8, v9}, Ljava/util/AbstractMap;->putAll(Ljava/util/Map;)V

    .line 870
    .line 871
    .line 872
    const/4 v7, 0x0

    .line 873
    invoke-direct {v11, v14, v7, v15, v8}, Ll/L;-><init>(Ll/F;LY/f;ZLjava/util/Map;)V

    .line 874
    .line 875
    .line 876
    invoke-direct {v10, v11}, Ll/E;-><init>(Ll/L;)V

    .line 877
    .line 878
    .line 879
    invoke-interface {v4, v10}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 880
    .line 881
    .line 882
    :cond_3a
    :goto_18
    invoke-interface {v4}, LG/S0;->getValue()Ljava/lang/Object;

    .line 883
    .line 884
    .line 885
    move-result-object v4

    .line 886
    check-cast v4, Ll/E;

    .line 887
    .line 888
    iget-object v7, v1, Ll/D;->a:Ll/L;

    .line 889
    .line 890
    iget-object v8, v4, Ll/E;->a:Ll/L;

    .line 891
    .line 892
    const v9, -0x30f3b590

    .line 893
    .line 894
    .line 895
    invoke-virtual {v0, v9}, LG/p;->U(I)V

    .line 896
    .line 897
    .line 898
    const/4 v10, 0x0

    .line 899
    invoke-virtual {v0, v10}, LG/p;->p(Z)V

    .line 900
    .line 901
    .line 902
    const v9, -0x30f0fa21

    .line 903
    .line 904
    .line 905
    invoke-virtual {v0, v9}, LG/p;->U(I)V

    .line 906
    .line 907
    .line 908
    invoke-virtual {v0, v10}, LG/p;->p(Z)V

    .line 909
    .line 910
    .line 911
    const v9, -0x30edb141

    .line 912
    .line 913
    .line 914
    invoke-virtual {v0, v9}, LG/p;->U(I)V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v0, v10}, LG/p;->p(Z)V

    .line 918
    .line 919
    .line 920
    iget-object v7, v7, Ll/L;->a:Ll/F;

    .line 921
    .line 922
    if-nez v7, :cond_3c

    .line 923
    .line 924
    iget-object v7, v8, Ll/L;->a:Ll/F;

    .line 925
    .line 926
    if-eqz v7, :cond_3b

    .line 927
    .line 928
    goto :goto_19

    .line 929
    :cond_3b
    move v7, v10

    .line 930
    goto :goto_1a

    .line 931
    :cond_3c
    :goto_19
    const/4 v7, 0x1

    .line 932
    :goto_1a
    if-eqz v7, :cond_3e

    .line 933
    .line 934
    const v7, -0x28419f14

    .line 935
    .line 936
    .line 937
    invoke-virtual {v0, v7}, LG/p;->U(I)V

    .line 938
    .line 939
    .line 940
    sget-object v9, Lm/n0;->a:Ly/s;

    .line 941
    .line 942
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 943
    .line 944
    .line 945
    move-result-object v7

    .line 946
    if-ne v7, v13, :cond_3d

    .line 947
    .line 948
    const-string v7, "Built-in alpha"

    .line 949
    .line 950
    invoke-virtual {v0, v7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 951
    .line 952
    .line 953
    :cond_3d
    check-cast v7, Ljava/lang/String;

    .line 954
    .line 955
    const/16 v12, 0x180

    .line 956
    .line 957
    const/4 v14, 0x0

    .line 958
    move-object v8, v2

    .line 959
    move v15, v10

    .line 960
    move-object v10, v7

    .line 961
    move-object/from16 v11, p7

    .line 962
    .line 963
    move-object v7, v13

    .line 964
    move v13, v14

    .line 965
    invoke-static/range {v8 .. v13}, Lm/l0;->a(Lm/h0;Ly/s;Ljava/lang/String;LG/p;II)Lm/a0;

    .line 966
    .line 967
    .line 968
    move-result-object v8

    .line 969
    invoke-virtual {v0, v15}, LG/p;->p(Z)V

    .line 970
    .line 971
    .line 972
    goto :goto_1b

    .line 973
    :cond_3e
    move v15, v10

    .line 974
    move-object v7, v13

    .line 975
    const v8, -0x283f88d1

    .line 976
    .line 977
    .line 978
    invoke-virtual {v0, v8}, LG/p;->U(I)V

    .line 979
    .line 980
    .line 981
    invoke-virtual {v0, v15}, LG/p;->p(Z)V

    .line 982
    .line 983
    .line 984
    const/4 v8, 0x0

    .line 985
    :goto_1b
    const v9, -0x283c8d71

    .line 986
    .line 987
    .line 988
    invoke-virtual {v0, v9}, LG/p;->U(I)V

    .line 989
    .line 990
    .line 991
    invoke-virtual {v0, v15}, LG/p;->p(Z)V

    .line 992
    .line 993
    .line 994
    const v9, -0x28392d51

    .line 995
    .line 996
    .line 997
    invoke-virtual {v0, v9}, LG/p;->U(I)V

    .line 998
    .line 999
    .line 1000
    invoke-virtual {v0, v15}, LG/p;->p(Z)V

    .line 1001
    .line 1002
    .line 1003
    invoke-virtual {v0, v8}, LG/p;->h(Ljava/lang/Object;)Z

    .line 1004
    .line 1005
    .line 1006
    move-result v9

    .line 1007
    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 1008
    .line 1009
    .line 1010
    move-result v10

    .line 1011
    or-int/2addr v9, v10

    .line 1012
    invoke-virtual {v0, v4}, LG/p;->f(Ljava/lang/Object;)Z

    .line 1013
    .line 1014
    .line 1015
    move-result v10

    .line 1016
    or-int/2addr v9, v10

    .line 1017
    const/4 v10, 0x0

    .line 1018
    invoke-virtual {v0, v10}, LG/p;->h(Ljava/lang/Object;)Z

    .line 1019
    .line 1020
    .line 1021
    move-result v11

    .line 1022
    or-int/2addr v9, v11

    .line 1023
    invoke-virtual {v0, v2}, LG/p;->f(Ljava/lang/Object;)Z

    .line 1024
    .line 1025
    .line 1026
    move-result v11

    .line 1027
    or-int/2addr v9, v11

    .line 1028
    invoke-virtual {v0, v10}, LG/p;->h(Ljava/lang/Object;)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v11

    .line 1032
    or-int/2addr v9, v11

    .line 1033
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 1034
    .line 1035
    .line 1036
    move-result-object v11

    .line 1037
    if-nez v9, :cond_3f

    .line 1038
    .line 1039
    if-ne v11, v7, :cond_40

    .line 1040
    .line 1041
    :cond_3f
    new-instance v11, Ll/v;

    .line 1042
    .line 1043
    move-object/from16 v19, v11

    .line 1044
    .line 1045
    move-object/from16 v20, v8

    .line 1046
    .line 1047
    move-object/from16 v21, v10

    .line 1048
    .line 1049
    move-object/from16 v22, v2

    .line 1050
    .line 1051
    move-object/from16 v23, v1

    .line 1052
    .line 1053
    move-object/from16 v24, v4

    .line 1054
    .line 1055
    move-object/from16 v25, v10

    .line 1056
    .line 1057
    invoke-direct/range {v19 .. v25}, Ll/v;-><init>(Lm/a0;Lm/a0;Lm/h0;Ll/D;Ll/E;Lm/a0;)V

    .line 1058
    .line 1059
    .line 1060
    invoke-virtual {v0, v11}, LG/p;->e0(Ljava/lang/Object;)V

    .line 1061
    .line 1062
    .line 1063
    :cond_40
    move-object/from16 v24, v11

    .line 1064
    .line 1065
    check-cast v24, Ll/v;

    .line 1066
    .line 1067
    sget-object v8, LS/n;->a:LS/n;

    .line 1068
    .line 1069
    const/4 v9, 0x1

    .line 1070
    invoke-virtual {v0, v9}, LG/p;->g(Z)Z

    .line 1071
    .line 1072
    .line 1073
    move-result v10

    .line 1074
    invoke-virtual {v0, v3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 1075
    .line 1076
    .line 1077
    move-result v9

    .line 1078
    or-int/2addr v9, v10

    .line 1079
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v10

    .line 1083
    if-nez v9, :cond_42

    .line 1084
    .line 1085
    if-ne v10, v7, :cond_41

    .line 1086
    .line 1087
    goto :goto_1c

    .line 1088
    :cond_41
    const/4 v9, 0x1

    .line 1089
    goto :goto_1d

    .line 1090
    :cond_42
    :goto_1c
    new-instance v10, Ll/y;

    .line 1091
    .line 1092
    const/4 v9, 0x1

    .line 1093
    invoke-direct {v10, v3, v9}, Ll/y;-><init>(Lkotlin/jvm/functions/Function0;Z)V

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v0, v10}, LG/p;->e0(Ljava/lang/Object;)V

    .line 1097
    .line 1098
    .line 1099
    :goto_1d
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 1100
    .line 1101
    invoke-static {v10}, Landroidx/compose/ui/graphics/a;->a(Lkotlin/jvm/functions/Function1;)LS/q;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v10

    .line 1105
    new-instance v11, Landroidx/compose/animation/EnterExitTransitionElement;

    .line 1106
    .line 1107
    move-object/from16 v19, v11

    .line 1108
    .line 1109
    move-object/from16 v20, v2

    .line 1110
    .line 1111
    move-object/from16 v21, v1

    .line 1112
    .line 1113
    move-object/from16 v22, v4

    .line 1114
    .line 1115
    move-object/from16 v23, v3

    .line 1116
    .line 1117
    invoke-direct/range {v19 .. v24}, Landroidx/compose/animation/EnterExitTransitionElement;-><init>(Lm/h0;Ll/D;Ll/E;Lkotlin/jvm/functions/Function0;Ll/v;)V

    .line 1118
    .line 1119
    .line 1120
    invoke-interface {v10, v11}, LS/q;->i(LS/q;)LS/q;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v1

    .line 1124
    const v2, 0x5e47d710    # 3.599999E18f

    .line 1125
    .line 1126
    .line 1127
    invoke-virtual {v0, v2}, LG/p;->U(I)V

    .line 1128
    .line 1129
    .line 1130
    invoke-virtual {v0, v15}, LG/p;->p(Z)V

    .line 1131
    .line 1132
    .line 1133
    invoke-interface {v1, v8}, LS/q;->i(LS/q;)LS/q;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v1

    .line 1137
    move-object/from16 v3, p2

    .line 1138
    .line 1139
    invoke-interface {v3, v1}, LS/q;->i(LS/q;)LS/q;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v1

    .line 1143
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 1144
    .line 1145
    .line 1146
    move-result-object v2

    .line 1147
    if-ne v2, v7, :cond_43

    .line 1148
    .line 1149
    new-instance v2, Ll/n;

    .line 1150
    .line 1151
    invoke-direct {v2, v5}, Ll/n;-><init>(Ll/r;)V

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v0, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 1155
    .line 1156
    .line 1157
    :cond_43
    check-cast v2, Ll/n;

    .line 1158
    .line 1159
    iget v4, v0, LG/p;->P:I

    .line 1160
    .line 1161
    invoke-virtual/range {p7 .. p7}, LG/p;->m()LG/n0;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v7

    .line 1165
    invoke-static {v0, v1}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v1

    .line 1169
    sget-object v8, Lq0/j;->c:Lq0/i;

    .line 1170
    .line 1171
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1172
    .line 1173
    .line 1174
    sget-object v8, Lq0/i;->b:Lq0/n;

    .line 1175
    .line 1176
    invoke-virtual/range {p7 .. p7}, LG/p;->Y()V

    .line 1177
    .line 1178
    .line 1179
    iget-boolean v10, v0, LG/p;->O:Z

    .line 1180
    .line 1181
    if-eqz v10, :cond_44

    .line 1182
    .line 1183
    invoke-virtual {v0, v8}, LG/p;->l(Lq0/n;)V

    .line 1184
    .line 1185
    .line 1186
    goto :goto_1e

    .line 1187
    :cond_44
    invoke-virtual/range {p7 .. p7}, LG/p;->h0()V

    .line 1188
    .line 1189
    .line 1190
    :goto_1e
    sget-object v8, Lq0/i;->e:Lq0/h;

    .line 1191
    .line 1192
    invoke-static {v0, v2, v8}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1193
    .line 1194
    .line 1195
    sget-object v2, Lq0/i;->d:Lq0/h;

    .line 1196
    .line 1197
    invoke-static {v0, v7, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1198
    .line 1199
    .line 1200
    sget-object v2, Lq0/i;->f:Lq0/h;

    .line 1201
    .line 1202
    iget-boolean v7, v0, LG/p;->O:Z

    .line 1203
    .line 1204
    if-nez v7, :cond_45

    .line 1205
    .line 1206
    invoke-virtual/range {p7 .. p7}, LG/p;->K()Ljava/lang/Object;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v7

    .line 1210
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v8

    .line 1214
    invoke-static {v7, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1215
    .line 1216
    .line 1217
    move-result v7

    .line 1218
    if-nez v7, :cond_46

    .line 1219
    .line 1220
    :cond_45
    invoke-static {v4, v0, v4, v2}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 1221
    .line 1222
    .line 1223
    :cond_46
    sget-object v2, Lq0/i;->c:Lq0/h;

    .line 1224
    .line 1225
    invoke-static {v0, v1, v2}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 1226
    .line 1227
    .line 1228
    shr-int/lit8 v1, v18, 0x12

    .line 1229
    .line 1230
    and-int/lit8 v1, v1, 0x70

    .line 1231
    .line 1232
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v1

    .line 1236
    move-object/from16 v7, p6

    .line 1237
    .line 1238
    move v2, v9

    .line 1239
    invoke-virtual {v7, v5, v0, v1}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1240
    .line 1241
    .line 1242
    invoke-virtual {v0, v2}, LG/p;->p(Z)V

    .line 1243
    .line 1244
    .line 1245
    invoke-virtual {v0, v15}, LG/p;->p(Z)V

    .line 1246
    .line 1247
    .line 1248
    :goto_1f
    invoke-virtual {v0, v15}, LG/p;->p(Z)V

    .line 1249
    .line 1250
    .line 1251
    :goto_20
    invoke-virtual/range {p7 .. p7}, LG/p;->t()LG/s0;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v10

    .line 1255
    if-eqz v10, :cond_47

    .line 1256
    .line 1257
    new-instance v11, LO/k;

    .line 1258
    .line 1259
    const/4 v9, 0x2

    .line 1260
    move-object v0, v11

    .line 1261
    move-object/from16 v1, p0

    .line 1262
    .line 1263
    move-object/from16 v2, p1

    .line 1264
    .line 1265
    move-object/from16 v3, p2

    .line 1266
    .line 1267
    move-object/from16 v4, p3

    .line 1268
    .line 1269
    move-object/from16 v5, p4

    .line 1270
    .line 1271
    move-object/from16 v6, p5

    .line 1272
    .line 1273
    move-object/from16 v7, p6

    .line 1274
    .line 1275
    move/from16 v8, p8

    .line 1276
    .line 1277
    invoke-direct/range {v0 .. v9}, LO/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lr1/c;LO/o;II)V

    .line 1278
    .line 1279
    .line 1280
    iput-object v11, v10, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 1281
    .line 1282
    :cond_47
    return-void
.end method

.method public static final b(Lm/h0;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LG/p;)Ll/u;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, -0x35c429c8

    .line 3
    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p3, v1, v2, p0, v0}, LG/p;->Q(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lm/h0;->g()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sget-object v1, Ll/u;->d:Ll/u;

    .line 14
    .line 15
    sget-object v3, Ll/u;->f:Ll/u;

    .line 16
    .line 17
    sget-object v4, Ll/u;->e:Ll/u;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const v0, 0x7d3f3e2b

    .line 22
    .line 23
    .line 24
    invoke-virtual {p3, v0}, LG/p;->U(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3, v2}, LG/p;->p(Z)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_0

    .line 41
    .line 42
    move-object v1, v4

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {p0}, Lm/h0;->c()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-eqz p0, :cond_6

    .line 59
    .line 60
    move-object v1, v3

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    const v0, 0x7d42cf94

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3, v0}, LG/p;->U(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p3}, LG/p;->K()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    sget-object v5, LG/l;->a:LG/W;

    .line 73
    .line 74
    if-ne v0, v5, :cond_2

    .line 75
    .line 76
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 77
    .line 78
    sget-object v5, LG/W;->i:LG/W;

    .line 79
    .line 80
    invoke-static {v0, v5}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p3, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    check-cast v0, LG/c0;

    .line 88
    .line 89
    invoke-virtual {p0}, Lm/h0;->c()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    check-cast p0, Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_3

    .line 104
    .line 105
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-interface {v0, p0}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_3
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    check-cast p0, Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-eqz p0, :cond_4

    .line 121
    .line 122
    move-object v1, v4

    .line 123
    goto :goto_0

    .line 124
    :cond_4
    invoke-interface {v0}, LG/S0;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    check-cast p0, Ljava/lang/Boolean;

    .line 129
    .line 130
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 131
    .line 132
    .line 133
    move-result p0

    .line 134
    if-eqz p0, :cond_5

    .line 135
    .line 136
    move-object v1, v3

    .line 137
    :cond_5
    :goto_0
    invoke-virtual {p3, v2}, LG/p;->p(Z)V

    .line 138
    .line 139
    .line 140
    :cond_6
    :goto_1
    invoke-virtual {p3, v2}, LG/p;->p(Z)V

    .line 141
    .line 142
    .line 143
    return-object v1
.end method
