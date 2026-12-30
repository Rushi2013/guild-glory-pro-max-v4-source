.class public final synthetic Lo1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lq1/f;

.field public final synthetic f:LG/c0;

.field public final synthetic g:LG/c0;


# direct methods
.method public synthetic constructor <init>(Lq1/f;LG/c0;LG/c0;I)V
    .locals 0

    .line 1
    iput p4, p0, Lo1/g;->d:I

    iput-object p1, p0, Lo1/g;->e:Lq1/f;

    iput-object p2, p0, Lo1/g;->f:LG/c0;

    iput-object p3, p0, Lo1/g;->g:LG/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lo1/g;->d:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lo1/g;->f:LG/c0;

    .line 9
    .line 10
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-interface {v1, v2}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lp1/r;->g()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iget-object v2, v0, Lo1/g;->e:Lq1/f;

    .line 20
    .line 21
    if-eqz v1, :cond_5

    .line 22
    .line 23
    invoke-static {}, Lp1/r;->i()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_5

    .line 28
    .line 29
    invoke-static {}, Lp1/k;->v()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_5

    .line 34
    .line 35
    iget-object v1, v0, Lo1/g;->g:LG/c0;

    .line 36
    .line 37
    invoke-interface {v1}, LG/S0;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Ljava/lang/Number;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-static {}, Lp1/r;->g()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-eqz v3, :cond_6

    .line 52
    .line 53
    invoke-static {}, Lp1/r;->i()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_0

    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :cond_0
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    iget-boolean v3, v3, Lq1/i;->a:Z

    .line 66
    .line 67
    if-nez v3, :cond_6

    .line 68
    .line 69
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    iget-boolean v3, v3, Lq1/i;->b:Z

    .line 74
    .line 75
    if-eqz v3, :cond_1

    .line 76
    .line 77
    goto/16 :goto_0

    .line 78
    .line 79
    :cond_1
    invoke-static {}, Lp1/k;->v()Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_2

    .line 84
    .line 85
    goto/16 :goto_0

    .line 86
    .line 87
    :cond_2
    invoke-static {v1}, Lq1/g;->b(I)I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    move/from16 v18, v1

    .line 92
    .line 93
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    const/16 v23, 0x0

    .line 98
    .line 99
    const v26, 0x1fdfff

    .line 100
    .line 101
    .line 102
    const/4 v5, 0x0

    .line 103
    const/4 v6, 0x0

    .line 104
    const/4 v7, 0x0

    .line 105
    const/4 v8, 0x0

    .line 106
    const/4 v9, 0x0

    .line 107
    const/4 v10, 0x0

    .line 108
    const/4 v11, 0x0

    .line 109
    const/4 v12, 0x0

    .line 110
    const/4 v13, 0x0

    .line 111
    const/4 v14, 0x0

    .line 112
    const/4 v15, 0x0

    .line 113
    const/16 v16, 0x0

    .line 114
    .line 115
    const/16 v17, 0x0

    .line 116
    .line 117
    const/16 v19, 0x0

    .line 118
    .line 119
    const/16 v20, 0x0

    .line 120
    .line 121
    const/16 v21, 0x0

    .line 122
    .line 123
    const/16 v22, 0x0

    .line 124
    .line 125
    const/16 v24, 0x0

    .line 126
    .line 127
    const/16 v25, 0x0

    .line 128
    .line 129
    invoke-static/range {v4 .. v26}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v2, v3}, Lq1/f;->l(Lq1/i;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2}, Lq1/f;->j()V

    .line 137
    .line 138
    .line 139
    invoke-static {}, Lp1/r;->i()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-eqz v3, :cond_3

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_3
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    iget-object v3, v3, Lq1/i;->r:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    iget-object v4, v4, Lq1/i;->q:Ljava/lang/String;

    .line 157
    .line 158
    iget-object v2, v2, Lq1/f;->c:Lp1/u;

    .line 159
    .line 160
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 161
    .line 162
    .line 163
    const-string v5, "region"

    .line 164
    .line 165
    invoke-static {v3, v5}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    const-string v5, "guildId"

    .line 169
    .line 170
    invoke-static {v4, v5}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-static {}, Lp1/r;->j()Z

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    if-eqz v5, :cond_6

    .line 178
    .line 179
    invoke-static {}, Lp1/r;->g()Z

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    if-nez v5, :cond_4

    .line 184
    .line 185
    goto :goto_0

    .line 186
    :cond_4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    const-string v5, "DBS_"

    .line 191
    .line 192
    filled-new-array {v1, v5, v3, v4}, [Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    new-instance v3, Lp1/t;

    .line 197
    .line 198
    const/4 v4, 0x1

    .line 199
    const-string v5, "generate"

    .line 200
    .line 201
    invoke-direct {v3, v4, v2, v5, v1}, Lp1/t;-><init>(ZLp1/u;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    iget-object v1, v2, Lp1/u;->a:Ljava/util/concurrent/ExecutorService;

    .line 205
    .line 206
    invoke-interface {v1, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 207
    .line 208
    .line 209
    goto :goto_0

    .line 210
    :cond_5
    invoke-virtual {v2}, Lq1/f;->g()V

    .line 211
    .line 212
    .line 213
    :cond_6
    :goto_0
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 214
    .line 215
    return-object v1

    .line 216
    :pswitch_0
    iget-object v1, v0, Lo1/g;->f:LG/c0;

    .line 217
    .line 218
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 219
    .line 220
    invoke-interface {v1, v2}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    invoke-static {}, Lp1/r;->g()Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    iget-object v2, v0, Lo1/g;->e:Lq1/f;

    .line 228
    .line 229
    if-eqz v1, :cond_11

    .line 230
    .line 231
    invoke-static {}, Lp1/r;->j()Z

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-eqz v1, :cond_11

    .line 236
    .line 237
    invoke-static {}, Lp1/k;->v()Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    if-eqz v1, :cond_11

    .line 242
    .line 243
    invoke-static {}, Lp1/r;->i()I

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-nez v1, :cond_11

    .line 248
    .line 249
    iget-object v1, v0, Lo1/g;->g:LG/c0;

    .line 250
    .line 251
    invoke-interface {v1}, LG/S0;->getValue()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    check-cast v1, Ljava/lang/String;

    .line 256
    .line 257
    const-string v3, "mode"

    .line 258
    .line 259
    invoke-static {v1, v3}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 263
    .line 264
    .line 265
    move-result-object v3

    .line 266
    iget-object v3, v3, Lq1/i;->q:Ljava/lang/String;

    .line 267
    .line 268
    invoke-static {v3}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    invoke-static {v1}, Lq1/g;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    invoke-static {}, Lp1/r;->j()Z

    .line 281
    .line 282
    .line 283
    move-result v4

    .line 284
    if-eqz v4, :cond_12

    .line 285
    .line 286
    invoke-static {}, Lp1/r;->g()Z

    .line 287
    .line 288
    .line 289
    move-result v4

    .line 290
    if-nez v4, :cond_7

    .line 291
    .line 292
    goto/16 :goto_3

    .line 293
    .line 294
    :cond_7
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    iget-boolean v4, v4, Lq1/i;->a:Z

    .line 299
    .line 300
    if-nez v4, :cond_12

    .line 301
    .line 302
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    iget-boolean v4, v4, Lq1/i;->b:Z

    .line 307
    .line 308
    if-eqz v4, :cond_8

    .line 309
    .line 310
    goto/16 :goto_3

    .line 311
    .line 312
    :cond_8
    invoke-static {v3}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 313
    .line 314
    .line 315
    move-result v4

    .line 316
    if-nez v4, :cond_12

    .line 317
    .line 318
    const/4 v15, 0x0

    .line 319
    move v4, v15

    .line 320
    :goto_1
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 321
    .line 322
    .line 323
    move-result v5

    .line 324
    if-ge v4, v5, :cond_a

    .line 325
    .line 326
    invoke-virtual {v3, v4}, Ljava/lang/String;->charAt(I)C

    .line 327
    .line 328
    .line 329
    move-result v5

    .line 330
    invoke-static {v5}, Ljava/lang/Character;->isDigit(C)Z

    .line 331
    .line 332
    .line 333
    move-result v5

    .line 334
    if-nez v5, :cond_9

    .line 335
    .line 336
    goto/16 :goto_3

    .line 337
    .line 338
    :cond_9
    add-int/lit8 v4, v4, 0x1

    .line 339
    .line 340
    goto :goto_1

    .line 341
    :cond_a
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    iget v4, v4, Lq1/i;->m:I

    .line 346
    .line 347
    if-gtz v4, :cond_b

    .line 348
    .line 349
    goto/16 :goto_3

    .line 350
    .line 351
    :cond_b
    invoke-static {}, Lp1/k;->v()Z

    .line 352
    .line 353
    .line 354
    move-result v4

    .line 355
    if-nez v4, :cond_c

    .line 356
    .line 357
    goto/16 :goto_3

    .line 358
    .line 359
    :cond_c
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    const/16 v22, 0x0

    .line 364
    .line 365
    const v26, 0x1bffff

    .line 366
    .line 367
    .line 368
    const/4 v5, 0x0

    .line 369
    const/4 v6, 0x0

    .line 370
    const/4 v7, 0x0

    .line 371
    const/4 v8, 0x0

    .line 372
    const/4 v9, 0x0

    .line 373
    const/4 v10, 0x0

    .line 374
    const/4 v11, 0x0

    .line 375
    const/4 v12, 0x0

    .line 376
    const/4 v13, 0x0

    .line 377
    const/4 v14, 0x0

    .line 378
    const/16 v16, 0x0

    .line 379
    .line 380
    move-object/from16 v15, v16

    .line 381
    .line 382
    const/16 v17, 0x0

    .line 383
    .line 384
    const/16 v18, 0x0

    .line 385
    .line 386
    const/16 v19, 0x0

    .line 387
    .line 388
    const/16 v20, 0x0

    .line 389
    .line 390
    const/16 v21, 0x0

    .line 391
    .line 392
    const/16 v24, 0x0

    .line 393
    .line 394
    const/16 v25, 0x0

    .line 395
    .line 396
    move-object/from16 v23, v1

    .line 397
    .line 398
    invoke-static/range {v4 .. v26}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    invoke-virtual {v2, v4}, Lq1/f;->l(Lq1/i;)V

    .line 403
    .line 404
    .line 405
    invoke-virtual {v2}, Lq1/f;->j()V

    .line 406
    .line 407
    .line 408
    const/4 v4, 0x0

    .line 409
    iput-boolean v4, v2, Lq1/f;->g:Z

    .line 410
    .line 411
    iget-object v4, v2, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 412
    .line 413
    invoke-virtual {v4, v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->start(Ljava/lang/String;)Z

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    if-nez v1, :cond_d

    .line 418
    .line 419
    invoke-virtual {v2}, Lq1/f;->k()V

    .line 420
    .line 421
    .line 422
    goto :goto_3

    .line 423
    :cond_d
    sget-object v1, Lcom/guild/glory/updated/dbs3/engine/BotService;->Companion:Lp1/g;

    .line 424
    .line 425
    invoke-virtual {v2}, Landroidx/lifecycle/a;->d()Landroid/app/Application;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 430
    .line 431
    .line 432
    move-result-object v5

    .line 433
    iget-object v5, v5, Lq1/i;->r:Ljava/lang/String;

    .line 434
    .line 435
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 436
    .line 437
    .line 438
    const-string v1, "region"

    .line 439
    .line 440
    invoke-static {v5, v1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getRunning$cp()Z

    .line 444
    .line 445
    .line 446
    move-result v6

    .line 447
    if-nez v6, :cond_10

    .line 448
    .line 449
    invoke-static {}, Lp1/r;->g()Z

    .line 450
    .line 451
    .line 452
    move-result v6

    .line 453
    if-eqz v6, :cond_10

    .line 454
    .line 455
    invoke-static {}, Lp1/r;->j()Z

    .line 456
    .line 457
    .line 458
    move-result v6

    .line 459
    if-nez v6, :cond_e

    .line 460
    .line 461
    goto :goto_2

    .line 462
    :cond_e
    new-instance v6, Landroid/content/Intent;

    .line 463
    .line 464
    const-class v7, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 465
    .line 466
    invoke-direct {v6, v4, v7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 467
    .line 468
    .line 469
    const-string v7, "com.devlopby.sureshv4.action.START"

    .line 470
    .line 471
    invoke-virtual {v6, v7}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 472
    .line 473
    .line 474
    move-result-object v6

    .line 475
    const-string v7, "guild_id"

    .line 476
    .line 477
    invoke-virtual {v6, v7, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 478
    .line 479
    .line 480
    move-result-object v3

    .line 481
    invoke-virtual {v3, v1, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 486
    .line 487
    const/16 v5, 0x1a

    .line 488
    .line 489
    if-lt v3, v5, :cond_f

    .line 490
    .line 491
    invoke-static {v4, v1}, LQ0/e;->j(Landroid/app/Application;Landroid/content/Intent;)V

    .line 492
    .line 493
    .line 494
    goto :goto_2

    .line 495
    :cond_f
    invoke-virtual {v4, v1}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;

    .line 496
    .line 497
    .line 498
    :cond_10
    :goto_2
    invoke-static {}, Lp1/r;->i()I

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    if-eqz v1, :cond_12

    .line 503
    .line 504
    invoke-virtual {v2}, Lq1/f;->g()V

    .line 505
    .line 506
    .line 507
    goto :goto_3

    .line 508
    :cond_11
    invoke-virtual {v2}, Lq1/f;->g()V

    .line 509
    .line 510
    .line 511
    :cond_12
    :goto_3
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 512
    .line 513
    return-object v1

    .line 514
    nop

    .line 515
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
