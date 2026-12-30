.class public final LA/J;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LA/J;->e:I

    iput-object p1, p0, LA/J;->f:Ljava/lang/Object;

    iput-object p3, p0, LA/J;->g:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lq/i;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, LA/J;->e:I

    .line 2
    iput-object p1, p0, LA/J;->g:Ljava/lang/Object;

    iput-object p2, p0, LA/J;->f:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LA/J;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LS/q;

    .line 7
    .line 8
    check-cast p2, LG/p;

    .line 9
    .line 10
    check-cast p3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    const p1, -0x620472b

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object p3, LG/l;->a:LG/W;

    .line 26
    .line 27
    if-ne p1, p3, :cond_0

    .line 28
    .line 29
    invoke-static {p2}, LG/d;->x(LG/p;)LR1/d;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v0, LG/y;

    .line 34
    .line 35
    invoke-direct {v0, p1}, LG/y;-><init>(LR1/d;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    move-object p1, v0

    .line 42
    :cond_0
    check-cast p1, LG/y;

    .line 43
    .line 44
    iget-object v1, p1, LG/y;->d:LR1/d;

    .line 45
    .line 46
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, p3, :cond_1

    .line 51
    .line 52
    sget-object p1, LG/W;->i:LG/W;

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    invoke-static {v0, p1}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p2, p1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    move-object v2, p1

    .line 63
    check-cast v2, LG/c0;

    .line 64
    .line 65
    iget-object p1, p0, LA/J;->g:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 68
    .line 69
    invoke-static {p1, p2}, LG/d;->M(Ljava/lang/Object;LG/p;)LG/c0;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    iget-object p1, p0, LA/J;->f:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p1, Lq/i;

    .line 76
    .line 77
    invoke-virtual {p2, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    if-nez v0, :cond_2

    .line 86
    .line 87
    if-ne v3, p3, :cond_3

    .line 88
    .line 89
    :cond_2
    new-instance v3, Lr0/c0;

    .line 90
    .line 91
    const/4 v0, 0x6

    .line 92
    invoke-direct {v3, v2, v0, p1}, Lr0/c0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 99
    .line 100
    invoke-static {p1, v3, p2}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 101
    .line 102
    .line 103
    sget-object v6, LS/n;->a:LS/n;

    .line 104
    .line 105
    invoke-virtual {p2, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    invoke-virtual {p2, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    or-int/2addr v0, v3

    .line 114
    invoke-virtual {p2, v4}, LG/p;->f(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    or-int/2addr v0, v3

    .line 119
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    if-nez v0, :cond_4

    .line 124
    .line 125
    if-ne v3, p3, :cond_5

    .line 126
    .line 127
    :cond_4
    new-instance p3, Lw/i0;

    .line 128
    .line 129
    const/4 v5, 0x0

    .line 130
    iget-object v0, p0, LA/J;->f:Ljava/lang/Object;

    .line 131
    .line 132
    move-object v3, v0

    .line 133
    check-cast v3, Lq/i;

    .line 134
    .line 135
    move-object v0, p3

    .line 136
    invoke-direct/range {v0 .. v5}, Lw/i0;-><init>(LR1/d;LG/c0;Lq/i;LG/c0;Lv1/d;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2, p3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    move-object v3, p3

    .line 143
    :cond_5
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 144
    .line 145
    invoke-static {v6, p1, v3}, Lk0/w;->a(LS/q;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)LS/q;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    const/4 p3, 0x0

    .line 150
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 151
    .line 152
    .line 153
    return-object p1

    .line 154
    :pswitch_0
    check-cast p1, Lk0/s;

    .line 155
    .line 156
    check-cast p2, Lk0/s;

    .line 157
    .line 158
    check-cast p3, LY/c;

    .line 159
    .line 160
    iget-wide v0, p3, LY/c;->a:J

    .line 161
    .line 162
    iget-object p3, p0, LA/J;->f:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast p3, Lp/l0;

    .line 165
    .line 166
    iget-object v2, p3, Lp/l0;->t:Lp/e;

    .line 167
    .line 168
    invoke-virtual {v2, p1}, Lp/e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    check-cast v2, Ljava/lang/Boolean;

    .line 173
    .line 174
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 175
    .line 176
    .line 177
    move-result v2

    .line 178
    if-eqz v2, :cond_8

    .line 179
    .line 180
    iget-boolean v2, p3, Lp/l0;->y:Z

    .line 181
    .line 182
    if-nez v2, :cond_7

    .line 183
    .line 184
    iget-object v2, p3, Lp/l0;->w:LO1/b;

    .line 185
    .line 186
    const/4 v3, 0x0

    .line 187
    if-nez v2, :cond_6

    .line 188
    .line 189
    const v2, 0x7fffffff

    .line 190
    .line 191
    .line 192
    const/4 v4, 0x6

    .line 193
    invoke-static {v2, v3, v4}, LO1/i;->a(III)LO1/b;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    iput-object v2, p3, Lp/l0;->w:LO1/b;

    .line 198
    .line 199
    :cond_6
    const/4 v2, 0x1

    .line 200
    iput-boolean v2, p3, Lp/l0;->y:Z

    .line 201
    .line 202
    invoke-virtual {p3}, LS/p;->k0()LM1/w;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    new-instance v4, Lp/K;

    .line 207
    .line 208
    const/4 v5, 0x0

    .line 209
    invoke-direct {v4, p3, v5}, Lp/K;-><init>(Lp/l0;Lv1/d;)V

    .line 210
    .line 211
    .line 212
    const/4 v6, 0x3

    .line 213
    invoke-static {v2, v5, v3, v4, v6}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 214
    .line 215
    .line 216
    :cond_7
    iget-object v2, p0, LA/J;->g:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v2, Ll0/c;

    .line 219
    .line 220
    invoke-static {v2, p1}, LY/h;->g(Ll0/c;Lk0/s;)V

    .line 221
    .line 222
    .line 223
    iget-wide p1, p2, Lk0/s;->c:J

    .line 224
    .line 225
    invoke-static {p1, p2, v0, v1}, LY/c;->g(JJ)J

    .line 226
    .line 227
    .line 228
    move-result-wide p1

    .line 229
    iget-object p3, p3, Lp/l0;->w:LO1/b;

    .line 230
    .line 231
    if-eqz p3, :cond_8

    .line 232
    .line 233
    new-instance v0, Lp/t;

    .line 234
    .line 235
    invoke-direct {v0, p1, p2}, Lp/t;-><init>(J)V

    .line 236
    .line 237
    .line 238
    invoke-interface {p3, v0}, LO1/q;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    :cond_8
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 242
    .line 243
    return-object p1

    .line 244
    :pswitch_1
    check-cast p1, Lr/u;

    .line 245
    .line 246
    check-cast p2, LG/p;

    .line 247
    .line 248
    check-cast p3, Ljava/lang/Number;

    .line 249
    .line 250
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 251
    .line 252
    .line 253
    move-result p1

    .line 254
    and-int/lit8 p1, p1, 0x11

    .line 255
    .line 256
    const/16 p3, 0x10

    .line 257
    .line 258
    if-ne p1, p3, :cond_a

    .line 259
    .line 260
    invoke-virtual {p2}, LG/p;->B()Z

    .line 261
    .line 262
    .line 263
    move-result p1

    .line 264
    if-nez p1, :cond_9

    .line 265
    .line 266
    goto :goto_0

    .line 267
    :cond_9
    invoke-virtual {p2}, LG/p;->P()V

    .line 268
    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_a
    :goto_0
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    sget-object p3, LG/l;->a:LG/W;

    .line 276
    .line 277
    if-ne p1, p3, :cond_b

    .line 278
    .line 279
    new-instance p1, Lo/j;

    .line 280
    .line 281
    invoke-direct {p1}, Lo/j;-><init>()V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p2, p1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    :cond_b
    check-cast p1, Lo/j;

    .line 288
    .line 289
    iget-object p3, p1, Lo/j;->a:LQ/s;

    .line 290
    .line 291
    invoke-virtual {p3}, LQ/s;->clear()V

    .line 292
    .line 293
    .line 294
    iget-object p3, p0, LA/J;->f:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast p3, LA/y;

    .line 297
    .line 298
    invoke-virtual {p3, p1}, LA/y;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    const/4 p3, 0x0

    .line 302
    iget-object v0, p0, LA/J;->g:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v0, Lo/c;

    .line 305
    .line 306
    invoke-virtual {p1, v0, p2, p3}, Lo/j;->a(Lo/c;LG/p;I)V

    .line 307
    .line 308
    .line 309
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 310
    .line 311
    return-object p1

    .line 312
    :pswitch_2
    check-cast p1, LS/q;

    .line 313
    .line 314
    check-cast p2, LG/p;

    .line 315
    .line 316
    check-cast p3, Ljava/lang/Number;

    .line 317
    .line 318
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 319
    .line 320
    .line 321
    const p1, -0x15193045

    .line 322
    .line 323
    .line 324
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 325
    .line 326
    .line 327
    iget-object p1, p0, LA/J;->f:Ljava/lang/Object;

    .line 328
    .line 329
    check-cast p1, Ln/J;

    .line 330
    .line 331
    iget-object p3, p0, LA/J;->g:Ljava/lang/Object;

    .line 332
    .line 333
    check-cast p3, Lq/i;

    .line 334
    .line 335
    invoke-interface {p1, p3, p2}, Ln/J;->b(Lq/i;LG/p;)Ln/K;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    invoke-virtual {p2, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result p3

    .line 343
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    if-nez p3, :cond_c

    .line 348
    .line 349
    sget-object p3, LG/l;->a:LG/W;

    .line 350
    .line 351
    if-ne v0, p3, :cond_d

    .line 352
    .line 353
    :cond_c
    new-instance v0, Ln/M;

    .line 354
    .line 355
    invoke-direct {v0, p1}, Ln/M;-><init>(Ln/K;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {p2, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    :cond_d
    check-cast v0, Ln/M;

    .line 362
    .line 363
    const/4 p1, 0x0

    .line 364
    invoke-virtual {p2, p1}, LG/p;->p(Z)V

    .line 365
    .line 366
    .line 367
    return-object v0

    .line 368
    :pswitch_3
    check-cast p1, Lz0/z;

    .line 369
    .line 370
    check-cast p2, Ljava/lang/Number;

    .line 371
    .line 372
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 373
    .line 374
    .line 375
    move-result p2

    .line 376
    check-cast p3, Ljava/lang/Number;

    .line 377
    .line 378
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 379
    .line 380
    .line 381
    move-result p3

    .line 382
    new-instance v0, LC0/b;

    .line 383
    .line 384
    iget-object v1, p1, Lz0/z;->f:LE0/r;

    .line 385
    .line 386
    iget-object v2, p1, Lz0/z;->c:LE0/l;

    .line 387
    .line 388
    if-nez v2, :cond_e

    .line 389
    .line 390
    sget-object v2, LE0/l;->f:LE0/l;

    .line 391
    .line 392
    :cond_e
    iget-object v3, p1, Lz0/z;->d:LE0/j;

    .line 393
    .line 394
    if-eqz v3, :cond_f

    .line 395
    .line 396
    iget v3, v3, LE0/j;->a:I

    .line 397
    .line 398
    goto :goto_2

    .line 399
    :cond_f
    const/4 v3, 0x0

    .line 400
    :goto_2
    iget-object p1, p1, Lz0/z;->e:LE0/k;

    .line 401
    .line 402
    if-eqz p1, :cond_10

    .line 403
    .line 404
    iget p1, p1, LE0/k;->a:I

    .line 405
    .line 406
    goto :goto_3

    .line 407
    :cond_10
    const/4 p1, 0x1

    .line 408
    :goto_3
    iget-object v4, p0, LA/J;->g:Ljava/lang/Object;

    .line 409
    .line 410
    check-cast v4, LH0/c;

    .line 411
    .line 412
    iget-object v4, v4, LH0/c;->f:Ljava/lang/Object;

    .line 413
    .line 414
    check-cast v4, LH0/d;

    .line 415
    .line 416
    iget-object v5, v4, LH0/d;->e:LE0/e;

    .line 417
    .line 418
    check-cast v5, LE0/f;

    .line 419
    .line 420
    invoke-virtual {v5, v1, v2, v3, p1}, LE0/f;->b(LE0/r;LE0/l;II)LE0/t;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    instance-of v1, p1, LE0/t;

    .line 425
    .line 426
    const-string v2, "null cannot be cast to non-null type android.graphics.Typeface"

    .line 427
    .line 428
    if-nez v1, :cond_11

    .line 429
    .line 430
    new-instance v1, LF0/n;

    .line 431
    .line 432
    iget-object v3, v4, LH0/d;->j:LF0/n;

    .line 433
    .line 434
    invoke-direct {v1, p1, v3}, LF0/n;-><init>(LE0/t;LF0/n;)V

    .line 435
    .line 436
    .line 437
    iput-object v1, v4, LH0/d;->j:LF0/n;

    .line 438
    .line 439
    iget-object p1, v1, LF0/n;->a:Ljava/lang/Object;

    .line 440
    .line 441
    invoke-static {p1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    check-cast p1, Landroid/graphics/Typeface;

    .line 445
    .line 446
    goto :goto_4

    .line 447
    :cond_11
    iget-object p1, p1, LE0/t;->d:Ljava/lang/Object;

    .line 448
    .line 449
    invoke-static {p1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    check-cast p1, Landroid/graphics/Typeface;

    .line 453
    .line 454
    :goto_4
    const/4 v1, 0x1

    .line 455
    invoke-direct {v0, v1, p1}, LC0/b;-><init>(ILjava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    const/16 p1, 0x21

    .line 459
    .line 460
    iget-object v1, p0, LA/J;->f:Ljava/lang/Object;

    .line 461
    .line 462
    check-cast v1, Landroid/text/Spannable;

    .line 463
    .line 464
    invoke-interface {v1, v0, p2, p3, p1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 465
    .line 466
    .line 467
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 468
    .line 469
    return-object p1

    .line 470
    :pswitch_4
    check-cast p1, LS/q;

    .line 471
    .line 472
    check-cast p2, LG/p;

    .line 473
    .line 474
    check-cast p3, Ljava/lang/Number;

    .line 475
    .line 476
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 477
    .line 478
    .line 479
    const p1, 0x2d4acc1b

    .line 480
    .line 481
    .line 482
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 486
    .line 487
    .line 488
    move-result-object p1

    .line 489
    sget-object p3, LG/l;->a:LG/W;

    .line 490
    .line 491
    if-ne p1, p3, :cond_12

    .line 492
    .line 493
    iget-object p1, p0, LA/J;->f:Ljava/lang/Object;

    .line 494
    .line 495
    check-cast p1, Lkotlin/jvm/functions/Function0;

    .line 496
    .line 497
    invoke-static {p1}, LG/d;->B(Lkotlin/jvm/functions/Function0;)LG/F;

    .line 498
    .line 499
    .line 500
    move-result-object p1

    .line 501
    invoke-virtual {p2, p1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 502
    .line 503
    .line 504
    :cond_12
    check-cast p1, LG/S0;

    .line 505
    .line 506
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v0

    .line 510
    if-ne v0, p3, :cond_13

    .line 511
    .line 512
    new-instance v0, Lm/d;

    .line 513
    .line 514
    invoke-interface {p1}, LG/S0;->getValue()Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v1

    .line 518
    check-cast v1, LY/c;

    .line 519
    .line 520
    iget-wide v1, v1, LY/c;->a:J

    .line 521
    .line 522
    new-instance v3, LY/c;

    .line 523
    .line 524
    invoke-direct {v3, v1, v2}, LY/c;-><init>(J)V

    .line 525
    .line 526
    .line 527
    new-instance v1, LY/c;

    .line 528
    .line 529
    sget-wide v4, LA/O;->c:J

    .line 530
    .line 531
    invoke-direct {v1, v4, v5}, LY/c;-><init>(J)V

    .line 532
    .line 533
    .line 534
    sget-object v2, LA/O;->b:Ly/s;

    .line 535
    .line 536
    const/16 v4, 0x8

    .line 537
    .line 538
    invoke-direct {v0, v3, v2, v1, v4}, Lm/d;-><init>(Ljava/lang/Object;Ly/s;Ljava/lang/Object;I)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {p2, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 542
    .line 543
    .line 544
    :cond_13
    check-cast v0, Lm/d;

    .line 545
    .line 546
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 547
    .line 548
    invoke-virtual {p2, v0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 549
    .line 550
    .line 551
    move-result v2

    .line 552
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object v3

    .line 556
    if-nez v2, :cond_14

    .line 557
    .line 558
    if-ne v3, p3, :cond_15

    .line 559
    .line 560
    :cond_14
    new-instance v3, LA/N;

    .line 561
    .line 562
    const/4 v2, 0x0

    .line 563
    invoke-direct {v3, p1, v0, v2}, LA/N;-><init>(LG/S0;Lm/d;Lv1/d;)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {p2, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 567
    .line 568
    .line 569
    :cond_15
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 570
    .line 571
    invoke-static {p2, v1, v3}, LG/d;->e(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 572
    .line 573
    .line 574
    iget-object p1, v0, Lm/d;->c:Lm/j;

    .line 575
    .line 576
    invoke-virtual {p2, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    move-result v0

    .line 580
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 581
    .line 582
    .line 583
    move-result-object v1

    .line 584
    if-nez v0, :cond_16

    .line 585
    .line 586
    if-ne v1, p3, :cond_17

    .line 587
    .line 588
    :cond_16
    new-instance v1, LA/I;

    .line 589
    .line 590
    const/4 p3, 0x0

    .line 591
    invoke-direct {v1, p1, p3}, LA/I;-><init>(Lm/j;I)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {p2, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 595
    .line 596
    .line 597
    :cond_17
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 598
    .line 599
    iget-object p1, p0, LA/J;->g:Ljava/lang/Object;

    .line 600
    .line 601
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 602
    .line 603
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 604
    .line 605
    .line 606
    move-result-object p1

    .line 607
    check-cast p1, LS/q;

    .line 608
    .line 609
    const/4 p3, 0x0

    .line 610
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 611
    .line 612
    .line 613
    return-object p1

    .line 614
    nop

    .line 615
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
