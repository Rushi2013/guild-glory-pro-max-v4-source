.class public final LA/y;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LA/y;->e:I

    iput-object p1, p0, LA/y;->f:Ljava/lang/Object;

    iput-object p3, p0, LA/y;->g:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x4

    .line 2
    const-wide/16 v1, 0x0

    .line 3
    .line 4
    const/4 v3, 0x7

    .line 5
    const/4 v4, 0x3

    .line 6
    const/4 v5, 0x2

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v9, 0x1

    .line 11
    iget v10, p0, LA/y;->e:I

    .line 12
    .line 13
    packed-switch v10, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    check-cast p1, Ljava/lang/Throwable;

    .line 17
    .line 18
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p1, Lr0/y0;

    .line 21
    .line 22
    iget-object v0, p1, Lr0/y0;->c:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter v0

    .line 25
    :try_start_0
    iput-boolean v9, p1, Lr0/y0;->e:Z

    .line 26
    .line 27
    iget-object v1, p1, Lr0/y0;->d:LI/d;

    .line 28
    .line 29
    iget v2, v1, LI/d;->f:I

    .line 30
    .line 31
    if-lez v2, :cond_2

    .line 32
    .line 33
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 34
    .line 35
    :cond_0
    aget-object v3, v1, v8

    .line 36
    .line 37
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, LF0/q;

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    iget-object v4, v3, LF0/q;->b:Ly/A;

    .line 48
    .line 49
    if-eqz v4, :cond_1

    .line 50
    .line 51
    invoke-virtual {v3, v4}, LF0/q;->a(Ly/A;)V

    .line 52
    .line 53
    .line 54
    iput-object v7, v3, LF0/q;->b:Ly/A;

    .line 55
    .line 56
    :cond_1
    add-int/2addr v8, v9

    .line 57
    if-lt v8, v2, :cond_0

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception p1

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    :goto_0
    iget-object p1, p1, Lr0/y0;->d:LI/d;

    .line 63
    .line 64
    invoke-virtual {p1}, LI/d;->g()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    .line 66
    .line 67
    monitor-exit v0

    .line 68
    iget-object p1, p0, LA/y;->g:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, Lr0/X;

    .line 71
    .line 72
    iget-object p1, p1, Lr0/X;->e:LF0/z;

    .line 73
    .line 74
    iget-object p1, p1, LF0/z;->a:LF0/t;

    .line 75
    .line 76
    invoke-interface {p1}, LF0/t;->f()V

    .line 77
    .line 78
    .line 79
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 80
    .line 81
    return-object p1

    .line 82
    :goto_1
    monitor-exit v0

    .line 83
    throw p1

    .line 84
    :pswitch_0
    check-cast p1, LM1/w;

    .line 85
    .line 86
    new-instance p1, Lr0/y0;

    .line 87
    .line 88
    new-instance v0, LA/K;

    .line 89
    .line 90
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v1, Lr0/X;

    .line 93
    .line 94
    const/16 v2, 0x1b

    .line 95
    .line 96
    invoke-direct {v0, v2, v1}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, LA/y;->f:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v1, Ly/y;

    .line 102
    .line 103
    invoke-direct {p1, v1, v0}, Lr0/y0;-><init>(Ly/y;LA/K;)V

    .line 104
    .line 105
    .line 106
    return-object p1

    .line 107
    :pswitch_1
    check-cast p1, LG/I;

    .line 108
    .line 109
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p1, Landroid/content/Context;

    .line 112
    .line 113
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v1, Lr0/U;

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 122
    .line 123
    .line 124
    new-instance v0, Lm/H;

    .line 125
    .line 126
    invoke-direct {v0, p1, v3, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    return-object v0

    .line 130
    :pswitch_2
    check-cast p1, LG/I;

    .line 131
    .line 132
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p1, Landroid/content/Context;

    .line 135
    .line 136
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 141
    .line 142
    check-cast v1, Lr0/T;

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Landroid/content/Context;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    .line 145
    .line 146
    .line 147
    new-instance v0, Lm/H;

    .line 148
    .line 149
    const/4 v2, 0x6

    .line 150
    invoke-direct {v0, p1, v2, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    return-object v0

    .line 154
    :pswitch_3
    check-cast p1, LG/I;

    .line 155
    .line 156
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast p1, Lr/U;

    .line 159
    .line 160
    iget v0, p1, Lr/U;->s:I

    .line 161
    .line 162
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v1, Landroid/view/View;

    .line 165
    .line 166
    if-nez v0, :cond_4

    .line 167
    .line 168
    sget v0, LY0/u;->a:I

    .line 169
    .line 170
    iget-object v0, p1, Lr/U;->t:Lr/B;

    .line 171
    .line 172
    invoke-static {v1, v0}, LY0/p;->b(Landroid/view/View;LY0/j;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    if-eqz v2, :cond_3

    .line 180
    .line 181
    invoke-virtual {v1}, Landroid/view/View;->requestApplyInsets()V

    .line 182
    .line 183
    .line 184
    :cond_3
    invoke-virtual {v1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 185
    .line 186
    .line 187
    invoke-static {v1, v0}, LY0/u;->a(Landroid/view/View;Lr/B;)V

    .line 188
    .line 189
    .line 190
    :cond_4
    iget v0, p1, Lr/U;->s:I

    .line 191
    .line 192
    add-int/2addr v0, v9

    .line 193
    iput v0, p1, Lr/U;->s:I

    .line 194
    .line 195
    new-instance v0, Lm/H;

    .line 196
    .line 197
    const/4 v2, 0x5

    .line 198
    invoke-direct {v0, p1, v2, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    return-object v0

    .line 202
    :pswitch_4
    check-cast p1, Ljava/lang/Number;

    .line 203
    .line 204
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 205
    .line 206
    .line 207
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast p1, Lp/Y0;

    .line 210
    .line 211
    iget v0, p1, Lp/Y0;->e:F

    .line 212
    .line 213
    iput v6, p1, Lp/Y0;->e:F

    .line 214
    .line 215
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 220
    .line 221
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 222
    .line 223
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 227
    .line 228
    return-object p1

    .line 229
    :pswitch_5
    check-cast p1, Lp/s;

    .line 230
    .line 231
    iget-wide v0, p1, Lp/s;->a:J

    .line 232
    .line 233
    iget-object p1, p0, LA/y;->g:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast p1, Lp/u0;

    .line 236
    .line 237
    iget-object p1, p1, Lp/u0;->d:Lp/N;

    .line 238
    .line 239
    sget-object v2, Lp/N;->e:Lp/N;

    .line 240
    .line 241
    if-ne p1, v2, :cond_5

    .line 242
    .line 243
    invoke-static {v0, v1, v6, v9}, LY/c;->a(JFI)J

    .line 244
    .line 245
    .line 246
    move-result-wide v0

    .line 247
    goto :goto_2

    .line 248
    :cond_5
    invoke-static {v0, v1, v6, v5}, LY/c;->a(JFI)J

    .line 249
    .line 250
    .line 251
    move-result-wide v0

    .line 252
    :goto_2
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast p1, Lp/r0;

    .line 255
    .line 256
    iget-object p1, p1, Lp/r0;->a:Lp/u0;

    .line 257
    .line 258
    iput v9, p1, Lp/u0;->g:I

    .line 259
    .line 260
    iget-object v2, p1, Lp/u0;->b:Ln/c0;

    .line 261
    .line 262
    if-eqz v2, :cond_7

    .line 263
    .line 264
    iget-object v3, p1, Lp/u0;->a:Lp/m0;

    .line 265
    .line 266
    invoke-interface {v3}, Lp/m0;->a()Z

    .line 267
    .line 268
    .line 269
    move-result v3

    .line 270
    if-nez v3, :cond_6

    .line 271
    .line 272
    iget-object v3, p1, Lp/u0;->a:Lp/m0;

    .line 273
    .line 274
    invoke-interface {v3}, Lp/m0;->d()Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-eqz v3, :cond_7

    .line 279
    .line 280
    :cond_6
    iget v3, p1, Lp/u0;->g:I

    .line 281
    .line 282
    iget-object p1, p1, Lp/u0;->j:LA/h0;

    .line 283
    .line 284
    invoke-interface {v2, v0, v1, v3, p1}, Ln/c0;->f(JILA/h0;)J

    .line 285
    .line 286
    .line 287
    goto :goto_3

    .line 288
    :cond_7
    iget-object v2, p1, Lp/u0;->h:Lp/U;

    .line 289
    .line 290
    invoke-static {p1, v2, v0, v1, v9}, Lp/u0;->a(Lp/u0;Lp/U;JI)J

    .line 291
    .line 292
    .line 293
    :goto_3
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 294
    .line 295
    return-object p1

    .line 296
    :pswitch_6
    check-cast p1, Lk0/s;

    .line 297
    .line 298
    iget-object v0, p0, LA/y;->f:Ljava/lang/Object;

    .line 299
    .line 300
    check-cast v0, Ll0/c;

    .line 301
    .line 302
    invoke-static {v0, p1}, LY/h;->g(Ll0/c;Lk0/s;)V

    .line 303
    .line 304
    .line 305
    sget-object p1, Lr0/m0;->q:LG/T0;

    .line 306
    .line 307
    iget-object v3, p0, LA/y;->g:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v3, Lp/l0;

    .line 310
    .line 311
    invoke-static {v3, p1}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    check-cast p1, Lr0/W0;

    .line 316
    .line 317
    invoke-interface {p1}, Lr0/W0;->d()F

    .line 318
    .line 319
    .line 320
    move-result p1

    .line 321
    invoke-static {p1, p1}, La/a;->f(FF)J

    .line 322
    .line 323
    .line 324
    move-result-wide v4

    .line 325
    invoke-static {v4, v5}, LL0/o;->b(J)F

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    cmpl-float p1, p1, v6

    .line 330
    .line 331
    if-lez p1, :cond_b

    .line 332
    .line 333
    invoke-static {v4, v5}, LL0/o;->c(J)F

    .line 334
    .line 335
    .line 336
    move-result p1

    .line 337
    cmpl-float p1, p1, v6

    .line 338
    .line 339
    if-lez p1, :cond_b

    .line 340
    .line 341
    invoke-static {v4, v5}, LL0/o;->b(J)F

    .line 342
    .line 343
    .line 344
    move-result p1

    .line 345
    iget-object v7, v0, Ll0/c;->a:Ll0/b;

    .line 346
    .line 347
    invoke-virtual {v7, p1}, Ll0/b;->b(F)F

    .line 348
    .line 349
    .line 350
    move-result p1

    .line 351
    invoke-static {v4, v5}, LL0/o;->c(J)F

    .line 352
    .line 353
    .line 354
    move-result v4

    .line 355
    iget-object v5, v0, Ll0/c;->b:Ll0/b;

    .line 356
    .line 357
    invoke-virtual {v5, v4}, Ll0/b;->b(F)F

    .line 358
    .line 359
    .line 360
    move-result v4

    .line 361
    invoke-static {p1, v4}, La/a;->f(FF)J

    .line 362
    .line 363
    .line 364
    move-result-wide v9

    .line 365
    iget-object p1, v7, Ll0/b;->d:[Ll0/a;

    .line 366
    .line 367
    array-length v4, p1

    .line 368
    invoke-static {p1, v8, v4}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 369
    .line 370
    .line 371
    iput v8, v7, Ll0/b;->e:I

    .line 372
    .line 373
    iget-object p1, v5, Ll0/b;->d:[Ll0/a;

    .line 374
    .line 375
    array-length v4, p1

    .line 376
    invoke-static {p1, v8, v4}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 377
    .line 378
    .line 379
    iput v8, v5, Ll0/b;->e:I

    .line 380
    .line 381
    iput-wide v1, v0, Ll0/c;->c:J

    .line 382
    .line 383
    iget-object p1, v3, Lp/l0;->w:LO1/b;

    .line 384
    .line 385
    if-eqz p1, :cond_a

    .line 386
    .line 387
    new-instance v0, Lp/u;

    .line 388
    .line 389
    invoke-static {v9, v10}, LL0/o;->b(J)F

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    if-eqz v1, :cond_8

    .line 398
    .line 399
    move v1, v6

    .line 400
    goto :goto_4

    .line 401
    :cond_8
    invoke-static {v9, v10}, LL0/o;->b(J)F

    .line 402
    .line 403
    .line 404
    move-result v1

    .line 405
    :goto_4
    invoke-static {v9, v10}, LL0/o;->c(J)F

    .line 406
    .line 407
    .line 408
    move-result v2

    .line 409
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 410
    .line 411
    .line 412
    move-result v2

    .line 413
    if-eqz v2, :cond_9

    .line 414
    .line 415
    goto :goto_5

    .line 416
    :cond_9
    invoke-static {v9, v10}, LL0/o;->c(J)F

    .line 417
    .line 418
    .line 419
    move-result v6

    .line 420
    :goto_5
    invoke-static {v1, v6}, La/a;->f(FF)J

    .line 421
    .line 422
    .line 423
    move-result-wide v1

    .line 424
    invoke-direct {v0, v1, v2}, Lp/u;-><init>(J)V

    .line 425
    .line 426
    .line 427
    invoke-interface {p1, v0}, LO1/q;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 428
    .line 429
    .line 430
    :cond_a
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 431
    .line 432
    return-object p1

    .line 433
    :cond_b
    new-instance p1, Ljava/lang/StringBuilder;

    .line 434
    .line 435
    const-string v0, "maximumVelocity should be a positive value. You specified="

    .line 436
    .line 437
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    invoke-static {v4, v5}, LL0/o;->f(J)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object p1

    .line 451
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    throw v7

    .line 455
    :pswitch_7
    check-cast p1, Ljava/lang/Throwable;

    .line 456
    .line 457
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast p1, Lk0/h;

    .line 460
    .line 461
    iget-object p1, p1, Lk0/h;->a:LI/d;

    .line 462
    .line 463
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 464
    .line 465
    check-cast v0, Lp/h;

    .line 466
    .line 467
    invoke-virtual {p1, v0}, LI/d;->m(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 471
    .line 472
    return-object p1

    .line 473
    :pswitch_8
    check-cast p1, Ljava/lang/Number;

    .line 474
    .line 475
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 476
    .line 477
    .line 478
    move-result p1

    .line 479
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 484
    .line 485
    check-cast v1, Ljava/util/List;

    .line 486
    .line 487
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object p1

    .line 491
    iget-object v1, p0, LA/y;->f:Ljava/lang/Object;

    .line 492
    .line 493
    check-cast v1, Lo1/H;

    .line 494
    .line 495
    invoke-virtual {v1, v0, p1}, Lo1/H;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object p1

    .line 499
    return-object p1

    .line 500
    :pswitch_9
    check-cast p1, Ljava/lang/Throwable;

    .line 501
    .line 502
    iget-object p1, p0, LA/y;->g:Ljava/lang/Object;

    .line 503
    .line 504
    check-cast p1, Lq/h;

    .line 505
    .line 506
    iget-object v0, p0, LA/y;->f:Ljava/lang/Object;

    .line 507
    .line 508
    check-cast v0, Lq/i;

    .line 509
    .line 510
    invoke-virtual {v0, p1}, Lq/i;->b(Lq/h;)V

    .line 511
    .line 512
    .line 513
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 514
    .line 515
    return-object p1

    .line 516
    :pswitch_a
    check-cast p1, LG/I;

    .line 517
    .line 518
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 519
    .line 520
    check-cast p1, Lm/h0;

    .line 521
    .line 522
    iget-object v0, p1, Lm/h0;->i:LQ/s;

    .line 523
    .line 524
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 525
    .line 526
    check-cast v1, Lm/d0;

    .line 527
    .line 528
    invoke-virtual {v0, v1}, LQ/s;->add(Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    new-instance v0, Lm/H;

    .line 532
    .line 533
    invoke-direct {v0, p1, v4, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 534
    .line 535
    .line 536
    return-object v0

    .line 537
    :pswitch_b
    check-cast p1, LG/I;

    .line 538
    .line 539
    new-instance p1, Lm/H;

    .line 540
    .line 541
    iget-object v0, p0, LA/y;->f:Ljava/lang/Object;

    .line 542
    .line 543
    check-cast v0, Lm/h0;

    .line 544
    .line 545
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 546
    .line 547
    check-cast v1, Lm/a0;

    .line 548
    .line 549
    invoke-direct {p1, v0, v5, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 550
    .line 551
    .line 552
    return-object p1

    .line 553
    :pswitch_c
    check-cast p1, LG/I;

    .line 554
    .line 555
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 556
    .line 557
    check-cast p1, Lm/h0;

    .line 558
    .line 559
    iget-object v0, p1, Lm/h0;->j:LQ/s;

    .line 560
    .line 561
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 562
    .line 563
    check-cast v1, Lm/h0;

    .line 564
    .line 565
    invoke-virtual {v0, v1}, LQ/s;->add(Ljava/lang/Object;)Z

    .line 566
    .line 567
    .line 568
    new-instance v0, Lm/H;

    .line 569
    .line 570
    invoke-direct {v0, p1, v9, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 571
    .line 572
    .line 573
    return-object v0

    .line 574
    :pswitch_d
    check-cast p1, LG/I;

    .line 575
    .line 576
    new-instance p1, Lm/f0;

    .line 577
    .line 578
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 579
    .line 580
    check-cast v1, Lm/h0;

    .line 581
    .line 582
    invoke-direct {p1, v1, v7}, Lm/f0;-><init>(Lm/h0;Lv1/d;)V

    .line 583
    .line 584
    .line 585
    iget-object v1, p0, LA/y;->f:Ljava/lang/Object;

    .line 586
    .line 587
    check-cast v1, LR1/d;

    .line 588
    .line 589
    invoke-static {v1, v7, v0, p1, v9}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 590
    .line 591
    .line 592
    new-instance p1, Lm/g0;

    .line 593
    .line 594
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 595
    .line 596
    .line 597
    return-object p1

    .line 598
    :pswitch_e
    check-cast p1, LG/I;

    .line 599
    .line 600
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 601
    .line 602
    check-cast p1, Lm/G;

    .line 603
    .line 604
    iget-object v0, p1, Lm/G;->a:LI/d;

    .line 605
    .line 606
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 607
    .line 608
    check-cast v1, Lm/D;

    .line 609
    .line 610
    invoke-virtual {v0, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 611
    .line 612
    .line 613
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 614
    .line 615
    iget-object v2, p1, Lm/G;->b:LG/j0;

    .line 616
    .line 617
    invoke-virtual {v2, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 618
    .line 619
    .line 620
    new-instance v0, Lm/H;

    .line 621
    .line 622
    invoke-direct {v0, p1, v8, v1}, Lm/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 623
    .line 624
    .line 625
    return-object v0

    .line 626
    :pswitch_f
    check-cast p1, Lm/b0;

    .line 627
    .line 628
    iget-object v0, p0, LA/y;->f:Ljava/lang/Object;

    .line 629
    .line 630
    check-cast v0, Ll/m;

    .line 631
    .line 632
    invoke-interface {p1}, Lm/b0;->b()Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v4

    .line 636
    iget-object v0, v0, Ll/m;->d:Lj/z;

    .line 637
    .line 638
    invoke-virtual {v0, v4}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v4

    .line 642
    check-cast v4, LG/S0;

    .line 643
    .line 644
    if-eqz v4, :cond_c

    .line 645
    .line 646
    invoke-interface {v4}, LG/S0;->getValue()Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v4

    .line 650
    check-cast v4, LL0/j;

    .line 651
    .line 652
    iget-wide v4, v4, LL0/j;->a:J

    .line 653
    .line 654
    goto :goto_6

    .line 655
    :cond_c
    move-wide v4, v1

    .line 656
    :goto_6
    invoke-interface {p1}, Lm/b0;->c()Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object p1

    .line 660
    invoke-virtual {v0, p1}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 661
    .line 662
    .line 663
    move-result-object p1

    .line 664
    check-cast p1, LG/S0;

    .line 665
    .line 666
    if-eqz p1, :cond_d

    .line 667
    .line 668
    invoke-interface {p1}, LG/S0;->getValue()Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object p1

    .line 672
    check-cast p1, LL0/j;

    .line 673
    .line 674
    iget-wide v1, p1, LL0/j;->a:J

    .line 675
    .line 676
    :cond_d
    iget-object p1, p0, LA/y;->g:Ljava/lang/Object;

    .line 677
    .line 678
    check-cast p1, Ll/l;

    .line 679
    .line 680
    iget-object p1, p1, Ll/l;->b:LG/c0;

    .line 681
    .line 682
    invoke-interface {p1}, LG/S0;->getValue()Ljava/lang/Object;

    .line 683
    .line 684
    .line 685
    move-result-object p1

    .line 686
    check-cast p1, Ll/J;

    .line 687
    .line 688
    if-eqz p1, :cond_e

    .line 689
    .line 690
    new-instance v0, LL0/j;

    .line 691
    .line 692
    invoke-direct {v0, v4, v5}, LL0/j;-><init>(J)V

    .line 693
    .line 694
    .line 695
    new-instance v4, LL0/j;

    .line 696
    .line 697
    invoke-direct {v4, v1, v2}, LL0/j;-><init>(J)V

    .line 698
    .line 699
    .line 700
    iget-object p1, p1, Ll/J;->b:Lkotlin/jvm/functions/Function2;

    .line 701
    .line 702
    invoke-interface {p1, v0, v4}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 703
    .line 704
    .line 705
    move-result-object p1

    .line 706
    check-cast p1, Lm/y;

    .line 707
    .line 708
    if-nez p1, :cond_f

    .line 709
    .line 710
    :cond_e
    invoke-static {v6, v7, v3}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 711
    .line 712
    .line 713
    move-result-object p1

    .line 714
    :cond_f
    return-object p1

    .line 715
    :pswitch_10
    check-cast p1, Lo0/L;

    .line 716
    .line 717
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 718
    .line 719
    check-cast v0, Ll/t;

    .line 720
    .line 721
    iget-object v0, v0, Ll/t;->c:LG/f0;

    .line 722
    .line 723
    invoke-virtual {v0}, LG/f0;->g()F

    .line 724
    .line 725
    .line 726
    move-result v0

    .line 727
    iget-object v1, p0, LA/y;->f:Ljava/lang/Object;

    .line 728
    .line 729
    check-cast v1, Lo0/M;

    .line 730
    .line 731
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 732
    .line 733
    .line 734
    invoke-static {v8, v8}, La/a;->d(II)J

    .line 735
    .line 736
    .line 737
    move-result-wide v2

    .line 738
    invoke-static {p1, v1}, Lo0/L;->a(Lo0/L;Lo0/M;)V

    .line 739
    .line 740
    .line 741
    iget-wide v4, v1, Lo0/M;->h:J

    .line 742
    .line 743
    invoke-static {v2, v3, v4, v5}, LL0/h;->c(JJ)J

    .line 744
    .line 745
    .line 746
    move-result-wide v2

    .line 747
    invoke-virtual {v1, v2, v3, v0, v7}, Lo0/M;->c0(JFLkotlin/jvm/functions/Function1;)V

    .line 748
    .line 749
    .line 750
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 751
    .line 752
    return-object p1

    .line 753
    :pswitch_11
    check-cast p1, Lo0/L;

    .line 754
    .line 755
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 756
    .line 757
    check-cast v0, LZ/P;

    .line 758
    .line 759
    iget-object v0, v0, LZ/P;->G:LA/h0;

    .line 760
    .line 761
    iget-object v1, p0, LA/y;->f:Ljava/lang/Object;

    .line 762
    .line 763
    check-cast v1, Lo0/M;

    .line 764
    .line 765
    invoke-static {p1, v1, v0}, Lo0/L;->h(Lo0/L;Lo0/M;Lkotlin/jvm/functions/Function1;)V

    .line 766
    .line 767
    .line 768
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 769
    .line 770
    return-object p1

    .line 771
    :pswitch_12
    check-cast p1, Lo0/L;

    .line 772
    .line 773
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 774
    .line 775
    check-cast v0, LZ/n;

    .line 776
    .line 777
    iget-object v0, v0, LZ/n;->q:Lkotlin/jvm/functions/Function1;

    .line 778
    .line 779
    iget-object v1, p0, LA/y;->f:Ljava/lang/Object;

    .line 780
    .line 781
    check-cast v1, Lo0/M;

    .line 782
    .line 783
    invoke-static {p1, v1, v0}, Lo0/L;->h(Lo0/L;Lo0/M;Lkotlin/jvm/functions/Function1;)V

    .line 784
    .line 785
    .line 786
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 787
    .line 788
    return-object p1

    .line 789
    :pswitch_13
    check-cast p1, LG/I;

    .line 790
    .line 791
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 792
    .line 793
    check-cast p1, LO0/B;

    .line 794
    .line 795
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 796
    .line 797
    check-cast v0, LO0/E;

    .line 798
    .line 799
    invoke-virtual {p1, v0}, LO0/B;->setPositionProvider(LO0/E;)V

    .line 800
    .line 801
    .line 802
    invoke-virtual {p1}, LO0/B;->l()V

    .line 803
    .line 804
    .line 805
    new-instance p1, LO0/i;

    .line 806
    .line 807
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 808
    .line 809
    .line 810
    return-object p1

    .line 811
    :pswitch_14
    check-cast p1, Ljava/lang/Throwable;

    .line 812
    .line 813
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 814
    .line 815
    check-cast p1, LN1/d;

    .line 816
    .line 817
    iget-object p1, p1, LN1/d;->f:Landroid/os/Handler;

    .line 818
    .line 819
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 820
    .line 821
    check-cast v0, LN1/c;

    .line 822
    .line 823
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 824
    .line 825
    .line 826
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 827
    .line 828
    return-object p1

    .line 829
    :pswitch_15
    iget-object v0, p0, LA/y;->f:Ljava/lang/Object;

    .line 830
    .line 831
    check-cast v0, LG/u;

    .line 832
    .line 833
    invoke-virtual {v0, p1}, LG/u;->x(Ljava/lang/Object;)V

    .line 834
    .line 835
    .line 836
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 837
    .line 838
    check-cast v0, Lj/C;

    .line 839
    .line 840
    if-eqz v0, :cond_10

    .line 841
    .line 842
    invoke-virtual {v0, p1}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 843
    .line 844
    .line 845
    :cond_10
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 846
    .line 847
    return-object p1

    .line 848
    :pswitch_16
    check-cast p1, Ljava/lang/Throwable;

    .line 849
    .line 850
    iget-object v0, p0, LA/y;->f:Ljava/lang/Object;

    .line 851
    .line 852
    check-cast v0, LG/z0;

    .line 853
    .line 854
    iget-object v1, v0, LG/z0;->b:Ljava/lang/Object;

    .line 855
    .line 856
    iget-object v2, p0, LA/y;->g:Ljava/lang/Object;

    .line 857
    .line 858
    check-cast v2, Ljava/lang/Throwable;

    .line 859
    .line 860
    monitor-enter v1

    .line 861
    if-eqz v2, :cond_12

    .line 862
    .line 863
    if-eqz p1, :cond_13

    .line 864
    .line 865
    :try_start_1
    instance-of v3, p1, Ljava/util/concurrent/CancellationException;

    .line 866
    .line 867
    if-nez v3, :cond_11

    .line 868
    .line 869
    goto :goto_7

    .line 870
    :cond_11
    move-object p1, v7

    .line 871
    :goto_7
    if-eqz p1, :cond_13

    .line 872
    .line 873
    invoke-static {v2, p1}, LY/f;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 874
    .line 875
    .line 876
    goto :goto_8

    .line 877
    :catchall_1
    move-exception p1

    .line 878
    goto :goto_9

    .line 879
    :cond_12
    move-object v2, v7

    .line 880
    :cond_13
    :goto_8
    iput-object v2, v0, LG/z0;->d:Ljava/lang/Throwable;

    .line 881
    .line 882
    iget-object p1, v0, LG/z0;->r:LP1/G;

    .line 883
    .line 884
    sget-object v0, LG/t0;->d:LG/t0;

    .line 885
    .line 886
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 887
    .line 888
    .line 889
    invoke-virtual {p1, v7, v0}, LP1/G;->g(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 890
    .line 891
    .line 892
    monitor-exit v1

    .line 893
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 894
    .line 895
    return-object p1

    .line 896
    :goto_9
    monitor-exit v1

    .line 897
    throw p1

    .line 898
    :pswitch_17
    check-cast p1, Ljava/lang/Throwable;

    .line 899
    .line 900
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 901
    .line 902
    check-cast p1, LG/S;

    .line 903
    .line 904
    iget-object v0, p1, LG/S;->a:Ljava/lang/Object;

    .line 905
    .line 906
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 907
    .line 908
    check-cast v1, LM1/f;

    .line 909
    .line 910
    monitor-enter v0

    .line 911
    :try_start_2
    iget-object p1, p1, LG/S;->b:Ljava/util/ArrayList;

    .line 912
    .line 913
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 914
    .line 915
    .line 916
    monitor-exit v0

    .line 917
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 918
    .line 919
    return-object p1

    .line 920
    :catchall_2
    move-exception p1

    .line 921
    monitor-exit v0

    .line 922
    throw p1

    .line 923
    :pswitch_18
    check-cast p1, Ljava/lang/Throwable;

    .line 924
    .line 925
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 926
    .line 927
    check-cast p1, LG/g;

    .line 928
    .line 929
    iget-object v0, p1, LG/g;->e:Ljava/lang/Object;

    .line 930
    .line 931
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 932
    .line 933
    check-cast v1, LG/f;

    .line 934
    .line 935
    monitor-enter v0

    .line 936
    :try_start_3
    iget-object v2, p1, LG/g;->g:Ljava/util/ArrayList;

    .line 937
    .line 938
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 939
    .line 940
    .line 941
    iget-object v1, p1, LG/g;->g:Ljava/util/ArrayList;

    .line 942
    .line 943
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 944
    .line 945
    .line 946
    move-result v1

    .line 947
    if-eqz v1, :cond_14

    .line 948
    .line 949
    iget-object p1, p1, LG/g;->i:LG/e;

    .line 950
    .line 951
    invoke-virtual {p1, v8}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 952
    .line 953
    .line 954
    goto :goto_a

    .line 955
    :catchall_3
    move-exception p1

    .line 956
    goto :goto_b

    .line 957
    :cond_14
    :goto_a
    monitor-exit v0

    .line 958
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 959
    .line 960
    return-object p1

    .line 961
    :goto_b
    monitor-exit v0

    .line 962
    throw p1

    .line 963
    :pswitch_19
    check-cast p1, LF0/i;

    .line 964
    .line 965
    iget-object v0, p0, LA/y;->f:Ljava/lang/Object;

    .line 966
    .line 967
    check-cast v0, LF0/i;

    .line 968
    .line 969
    if-ne v0, p1, :cond_15

    .line 970
    .line 971
    const-string v0, " > "

    .line 972
    .line 973
    goto :goto_c

    .line 974
    :cond_15
    const-string v0, "   "

    .line 975
    .line 976
    :goto_c
    new-instance v1, Ljava/lang/StringBuilder;

    .line 977
    .line 978
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 979
    .line 980
    .line 981
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 982
    .line 983
    .line 984
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 985
    .line 986
    check-cast v0, Ly/s;

    .line 987
    .line 988
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 989
    .line 990
    .line 991
    instance-of v0, p1, LF0/a;

    .line 992
    .line 993
    const/16 v2, 0x29

    .line 994
    .line 995
    const-string v3, ", newCursorPosition="

    .line 996
    .line 997
    if-eqz v0, :cond_16

    .line 998
    .line 999
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1000
    .line 1001
    const-string v4, "CommitTextCommand(text.length="

    .line 1002
    .line 1003
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1004
    .line 1005
    .line 1006
    check-cast p1, LF0/a;

    .line 1007
    .line 1008
    iget-object v4, p1, LF0/a;->a:Lz0/f;

    .line 1009
    .line 1010
    iget-object v4, v4, Lz0/f;->a:Ljava/lang/String;

    .line 1011
    .line 1012
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1013
    .line 1014
    .line 1015
    move-result v4

    .line 1016
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1017
    .line 1018
    .line 1019
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1020
    .line 1021
    .line 1022
    iget p1, p1, LF0/a;->b:I

    .line 1023
    .line 1024
    invoke-static {v0, p1, v2}, LA/m;->g(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 1025
    .line 1026
    .line 1027
    move-result-object p1

    .line 1028
    goto/16 :goto_d

    .line 1029
    .line 1030
    :cond_16
    instance-of v0, p1, LF0/w;

    .line 1031
    .line 1032
    if-eqz v0, :cond_17

    .line 1033
    .line 1034
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1035
    .line 1036
    const-string v4, "SetComposingTextCommand(text.length="

    .line 1037
    .line 1038
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1039
    .line 1040
    .line 1041
    check-cast p1, LF0/w;

    .line 1042
    .line 1043
    iget-object v4, p1, LF0/w;->a:Lz0/f;

    .line 1044
    .line 1045
    iget-object v4, v4, Lz0/f;->a:Ljava/lang/String;

    .line 1046
    .line 1047
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1048
    .line 1049
    .line 1050
    move-result v4

    .line 1051
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1055
    .line 1056
    .line 1057
    iget p1, p1, LF0/w;->b:I

    .line 1058
    .line 1059
    invoke-static {v0, p1, v2}, LA/m;->g(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object p1

    .line 1063
    goto :goto_d

    .line 1064
    :cond_17
    instance-of v0, p1, LF0/v;

    .line 1065
    .line 1066
    if-eqz v0, :cond_18

    .line 1067
    .line 1068
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1069
    .line 1070
    .line 1071
    move-result-object p1

    .line 1072
    goto :goto_d

    .line 1073
    :cond_18
    instance-of v0, p1, LF0/g;

    .line 1074
    .line 1075
    if-eqz v0, :cond_19

    .line 1076
    .line 1077
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1078
    .line 1079
    .line 1080
    move-result-object p1

    .line 1081
    goto :goto_d

    .line 1082
    :cond_19
    instance-of v0, p1, LF0/h;

    .line 1083
    .line 1084
    if-eqz v0, :cond_1a

    .line 1085
    .line 1086
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1087
    .line 1088
    .line 1089
    move-result-object p1

    .line 1090
    goto :goto_d

    .line 1091
    :cond_1a
    instance-of v0, p1, LF0/x;

    .line 1092
    .line 1093
    if-eqz v0, :cond_1b

    .line 1094
    .line 1095
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1096
    .line 1097
    .line 1098
    move-result-object p1

    .line 1099
    goto :goto_d

    .line 1100
    :cond_1b
    instance-of v0, p1, LF0/k;

    .line 1101
    .line 1102
    if-eqz v0, :cond_1c

    .line 1103
    .line 1104
    check-cast p1, LF0/k;

    .line 1105
    .line 1106
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1107
    .line 1108
    .line 1109
    const-string p1, "FinishComposingTextCommand()"

    .line 1110
    .line 1111
    goto :goto_d

    .line 1112
    :cond_1c
    instance-of v0, p1, LF0/f;

    .line 1113
    .line 1114
    if-eqz v0, :cond_1d

    .line 1115
    .line 1116
    check-cast p1, LF0/f;

    .line 1117
    .line 1118
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1119
    .line 1120
    .line 1121
    const-string p1, "DeleteAllCommand()"

    .line 1122
    .line 1123
    goto :goto_d

    .line 1124
    :cond_1d
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1125
    .line 1126
    .line 1127
    move-result-object p1

    .line 1128
    invoke-static {p1}, LD1/u;->a(Ljava/lang/Class;)LD1/e;

    .line 1129
    .line 1130
    .line 1131
    move-result-object p1

    .line 1132
    invoke-virtual {p1}, LD1/e;->b()Ljava/lang/String;

    .line 1133
    .line 1134
    .line 1135
    move-result-object p1

    .line 1136
    if-nez p1, :cond_1e

    .line 1137
    .line 1138
    const-string p1, "{anonymous EditCommand}"

    .line 1139
    .line 1140
    :cond_1e
    const-string v0, "Unknown EditCommand: "

    .line 1141
    .line 1142
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1143
    .line 1144
    .line 1145
    move-result-object p1

    .line 1146
    :goto_d
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1147
    .line 1148
    .line 1149
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1150
    .line 1151
    .line 1152
    move-result-object p1

    .line 1153
    return-object p1

    .line 1154
    :pswitch_1a
    check-cast p1, Lr/T;

    .line 1155
    .line 1156
    new-instance v0, Lr/x;

    .line 1157
    .line 1158
    iget-object v1, p0, LA/y;->g:Ljava/lang/Object;

    .line 1159
    .line 1160
    check-cast v1, Lr/T;

    .line 1161
    .line 1162
    invoke-direct {v0, v1, p1}, Lr/x;-><init>(Lr/T;Lr/T;)V

    .line 1163
    .line 1164
    .line 1165
    iget-object p1, p0, LA/y;->f:Ljava/lang/Object;

    .line 1166
    .line 1167
    check-cast p1, LE/h;

    .line 1168
    .line 1169
    iget-object p1, p1, LE/h;->a:LG/j0;

    .line 1170
    .line 1171
    invoke-virtual {p1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 1172
    .line 1173
    .line 1174
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 1175
    .line 1176
    return-object p1

    .line 1177
    :pswitch_1b
    check-cast p1, Lo/j;

    .line 1178
    .line 1179
    iget-object v1, p0, LA/y;->f:Ljava/lang/Object;

    .line 1180
    .line 1181
    check-cast v1, LA/b0;

    .line 1182
    .line 1183
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v2

    .line 1187
    iget-wide v2, v2, LF0/y;->b:J

    .line 1188
    .line 1189
    invoke-static {v2, v3}, Lz0/F;->b(J)Z

    .line 1190
    .line 1191
    .line 1192
    move-result v2

    .line 1193
    iget-object v3, v1, LA/b0;->j:LG/j0;

    .line 1194
    .line 1195
    if-nez v2, :cond_1f

    .line 1196
    .line 1197
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 1198
    .line 1199
    .line 1200
    move-result-object v6

    .line 1201
    check-cast v6, Ljava/lang/Boolean;

    .line 1202
    .line 1203
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1204
    .line 1205
    .line 1206
    move-result v6

    .line 1207
    if-eqz v6, :cond_1f

    .line 1208
    .line 1209
    move v6, v9

    .line 1210
    goto :goto_e

    .line 1211
    :cond_1f
    move v6, v8

    .line 1212
    :goto_e
    new-instance v7, Lw/j;

    .line 1213
    .line 1214
    invoke-direct {v7, v9}, Lw/j;-><init>(I)V

    .line 1215
    .line 1216
    .line 1217
    new-instance v10, LA/f0;

    .line 1218
    .line 1219
    iget-object v11, p0, LA/y;->g:Ljava/lang/Object;

    .line 1220
    .line 1221
    check-cast v11, Lo/o;

    .line 1222
    .line 1223
    invoke-direct {v10, v11, v1, v8}, LA/f0;-><init>(Lo/o;LA/b0;I)V

    .line 1224
    .line 1225
    .line 1226
    invoke-static {p1, v7, v6, v10}, Lo/j;->b(Lo/j;Lw/j;ZLkotlin/jvm/functions/Function0;)V

    .line 1227
    .line 1228
    .line 1229
    xor-int/2addr v2, v9

    .line 1230
    new-instance v6, Lw/j;

    .line 1231
    .line 1232
    invoke-direct {v6, v5}, Lw/j;-><init>(I)V

    .line 1233
    .line 1234
    .line 1235
    new-instance v7, LA/f0;

    .line 1236
    .line 1237
    invoke-direct {v7, v11, v1, v9}, LA/f0;-><init>(Lo/o;LA/b0;I)V

    .line 1238
    .line 1239
    .line 1240
    invoke-static {p1, v6, v2, v7}, Lo/j;->b(Lo/j;Lw/j;ZLkotlin/jvm/functions/Function0;)V

    .line 1241
    .line 1242
    .line 1243
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v2

    .line 1247
    check-cast v2, Ljava/lang/Boolean;

    .line 1248
    .line 1249
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1250
    .line 1251
    .line 1252
    move-result v2

    .line 1253
    if-eqz v2, :cond_21

    .line 1254
    .line 1255
    iget-object v2, v1, LA/b0;->f:Lr0/j0;

    .line 1256
    .line 1257
    if-eqz v2, :cond_21

    .line 1258
    .line 1259
    check-cast v2, Lr0/h;

    .line 1260
    .line 1261
    iget-object v2, v2, Lr0/h;->a:Landroid/content/ClipboardManager;

    .line 1262
    .line 1263
    invoke-virtual {v2}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v2

    .line 1267
    if-eqz v2, :cond_20

    .line 1268
    .line 1269
    const-string v3, "text/*"

    .line 1270
    .line 1271
    invoke-virtual {v2, v3}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 1272
    .line 1273
    .line 1274
    move-result v2

    .line 1275
    goto :goto_f

    .line 1276
    :cond_20
    move v2, v8

    .line 1277
    :goto_f
    if-ne v2, v9, :cond_21

    .line 1278
    .line 1279
    move v2, v9

    .line 1280
    goto :goto_10

    .line 1281
    :cond_21
    move v2, v8

    .line 1282
    :goto_10
    new-instance v3, Lw/j;

    .line 1283
    .line 1284
    invoke-direct {v3, v4}, Lw/j;-><init>(I)V

    .line 1285
    .line 1286
    .line 1287
    new-instance v6, LA/f0;

    .line 1288
    .line 1289
    invoke-direct {v6, v11, v1, v5}, LA/f0;-><init>(Lo/o;LA/b0;I)V

    .line 1290
    .line 1291
    .line 1292
    invoke-static {p1, v3, v2, v6}, Lo/j;->b(Lo/j;Lw/j;ZLkotlin/jvm/functions/Function0;)V

    .line 1293
    .line 1294
    .line 1295
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 1296
    .line 1297
    .line 1298
    move-result-object v2

    .line 1299
    iget-wide v2, v2, LF0/y;->b:J

    .line 1300
    .line 1301
    invoke-static {v2, v3}, Lz0/F;->c(J)I

    .line 1302
    .line 1303
    .line 1304
    move-result v2

    .line 1305
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v3

    .line 1309
    iget-object v3, v3, LF0/y;->a:Lz0/f;

    .line 1310
    .line 1311
    iget-object v3, v3, Lz0/f;->a:Ljava/lang/String;

    .line 1312
    .line 1313
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 1314
    .line 1315
    .line 1316
    move-result v3

    .line 1317
    if-eq v2, v3, :cond_22

    .line 1318
    .line 1319
    move v8, v9

    .line 1320
    :cond_22
    new-instance v2, Lw/j;

    .line 1321
    .line 1322
    invoke-direct {v2, v0}, Lw/j;-><init>(I)V

    .line 1323
    .line 1324
    .line 1325
    new-instance v0, LA/f0;

    .line 1326
    .line 1327
    invoke-direct {v0, v11, v1, v4}, LA/f0;-><init>(Lo/o;LA/b0;I)V

    .line 1328
    .line 1329
    .line 1330
    invoke-static {p1, v2, v8, v0}, Lo/j;->b(Lo/j;Lw/j;ZLkotlin/jvm/functions/Function0;)V

    .line 1331
    .line 1332
    .line 1333
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 1334
    .line 1335
    return-object p1

    .line 1336
    :pswitch_1c
    check-cast p1, Lk0/s;

    .line 1337
    .line 1338
    iget-wide v2, p1, Lk0/s;->c:J

    .line 1339
    .line 1340
    iget-object v0, p0, LA/y;->g:Ljava/lang/Object;

    .line 1341
    .line 1342
    move-object v5, v0

    .line 1343
    check-cast v5, LA/s;

    .line 1344
    .line 1345
    iget-object v0, p0, LA/y;->f:Ljava/lang/Object;

    .line 1346
    .line 1347
    check-cast v0, LA/Z;

    .line 1348
    .line 1349
    iget-object v1, v0, LA/Z;->e:Ljava/lang/Object;

    .line 1350
    .line 1351
    check-cast v1, LA/b0;

    .line 1352
    .line 1353
    invoke-virtual {v1}, LA/b0;->h()Z

    .line 1354
    .line 1355
    .line 1356
    move-result v4

    .line 1357
    if-eqz v4, :cond_25

    .line 1358
    .line 1359
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 1360
    .line 1361
    .line 1362
    move-result-object v4

    .line 1363
    iget-object v4, v4, LF0/y;->a:Lz0/f;

    .line 1364
    .line 1365
    iget-object v4, v4, Lz0/f;->a:Ljava/lang/String;

    .line 1366
    .line 1367
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1368
    .line 1369
    .line 1370
    move-result v4

    .line 1371
    if-nez v4, :cond_23

    .line 1372
    .line 1373
    goto :goto_11

    .line 1374
    :cond_23
    iget-object v4, v1, LA/b0;->d:Lw/Q;

    .line 1375
    .line 1376
    if-eqz v4, :cond_25

    .line 1377
    .line 1378
    invoke-virtual {v4}, Lw/Q;->d()Lw/p0;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v4

    .line 1382
    if-nez v4, :cond_24

    .line 1383
    .line 1384
    goto :goto_11

    .line 1385
    :cond_24
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 1386
    .line 1387
    .line 1388
    move-result-object v1

    .line 1389
    const/4 v4, 0x0

    .line 1390
    invoke-virtual/range {v0 .. v5}, LA/Z;->D(LF0/y;JZLA/s;)V

    .line 1391
    .line 1392
    .line 1393
    move v8, v9

    .line 1394
    :cond_25
    :goto_11
    if-eqz v8, :cond_26

    .line 1395
    .line 1396
    invoke-virtual {p1}, Lk0/s;->a()V

    .line 1397
    .line 1398
    .line 1399
    :cond_26
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 1400
    .line 1401
    return-object p1

    .line 1402
    nop

    .line 1403
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
