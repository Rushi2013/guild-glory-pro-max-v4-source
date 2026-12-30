.class public final LD/f;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LG/F;LO/p;Lj/w;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LD/f;->e:I

    .line 1
    iput-object p1, p0, LD/f;->g:Ljava/lang/Object;

    iput-object p2, p0, LD/f;->h:Ljava/lang/Object;

    iput-object p3, p0, LD/f;->i:Ljava/lang/Object;

    iput p4, p0, LD/f;->f:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;ILjava/io/Serializable;I)V
    .locals 0

    .line 2
    iput p5, p0, LD/f;->e:I

    iput-object p1, p0, LD/f;->g:Ljava/lang/Object;

    iput-object p2, p0, LD/f;->h:Ljava/lang/Object;

    iput p3, p0, LD/f;->f:I

    iput-object p4, p0, LD/f;->i:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Lo0/G;ILjava/util/ArrayList;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LD/f;->e:I

    sget v0, LD/n;->a:F

    .line 3
    iput-object p1, p0, LD/f;->g:Ljava/lang/Object;

    iput-object p2, p0, LD/f;->i:Ljava/lang/Object;

    iput p3, p0, LD/f;->f:I

    iput-object p4, p0, LD/f;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Lo0/G;Lo0/q;Lo0/M;II)V
    .locals 0

    .line 4
    iput p5, p0, LD/f;->e:I

    iput-object p1, p0, LD/f;->i:Ljava/lang/Object;

    iput-object p2, p0, LD/f;->g:Ljava/lang/Object;

    iput-object p3, p0, LD/f;->h:Ljava/lang/Object;

    iput p4, p0, LD/f;->f:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, LD/f;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lo0/L;

    .line 7
    .line 8
    iget-object v0, p0, LD/f;->g:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lw/r0;

    .line 11
    .line 12
    iget v2, v0, Lw/r0;->b:I

    .line 13
    .line 14
    iget-object v1, v0, Lw/r0;->d:Lkotlin/jvm/functions/Function0;

    .line 15
    .line 16
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lw/p0;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    iget-object v1, v1, Lw/p0;->a:Lz0/D;

    .line 25
    .line 26
    :goto_0
    move-object v4, v1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 v1, 0x0

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    iget-object v1, p0, LD/f;->h:Ljava/lang/Object;

    .line 31
    .line 32
    move-object v7, v1

    .line 33
    check-cast v7, Lo0/M;

    .line 34
    .line 35
    iget v6, v7, Lo0/M;->d:I

    .line 36
    .line 37
    iget-object v1, p0, LD/f;->i:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Lo0/G;

    .line 40
    .line 41
    iget-object v3, v0, Lw/r0;->c:LF0/F;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-static/range {v1 .. v6}, Lw/N;->h(LL0/b;ILF0/F;Lz0/D;ZI)LY/e;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    sget-object v2, Lp/N;->d:Lp/N;

    .line 49
    .line 50
    iget v3, v7, Lo0/M;->e:I

    .line 51
    .line 52
    iget-object v0, v0, Lw/r0;->a:Lw/n0;

    .line 53
    .line 54
    iget v4, p0, LD/f;->f:I

    .line 55
    .line 56
    invoke-virtual {v0, v2, v1, v4, v3}, Lw/n0;->a(Lp/N;LY/e;II)V

    .line 57
    .line 58
    .line 59
    iget-object v0, v0, Lw/n0;->a:LG/f0;

    .line 60
    .line 61
    invoke-virtual {v0}, LG/f0;->g()F

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    neg-float v0, v0

    .line 66
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const/4 v1, 0x0

    .line 71
    invoke-static {p1, v7, v1, v0}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 72
    .line 73
    .line 74
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 75
    .line 76
    return-object p1

    .line 77
    :pswitch_0
    check-cast p1, Lo0/L;

    .line 78
    .line 79
    iget-object v0, p0, LD/f;->g:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, Lw/I;

    .line 82
    .line 83
    iget v2, v0, Lw/I;->b:I

    .line 84
    .line 85
    iget-object v1, v0, Lw/I;->d:Lkotlin/jvm/functions/Function0;

    .line 86
    .line 87
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Lw/p0;

    .line 92
    .line 93
    if-eqz v1, :cond_1

    .line 94
    .line 95
    iget-object v1, v1, Lw/p0;->a:Lz0/D;

    .line 96
    .line 97
    :goto_2
    move-object v4, v1

    .line 98
    goto :goto_3

    .line 99
    :cond_1
    const/4 v1, 0x0

    .line 100
    goto :goto_2

    .line 101
    :goto_3
    iget-object v1, p0, LD/f;->i:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v1, Lo0/G;

    .line 104
    .line 105
    invoke-interface {v1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    sget-object v5, LL0/k;->e:LL0/k;

    .line 110
    .line 111
    const/4 v7, 0x0

    .line 112
    if-ne v3, v5, :cond_2

    .line 113
    .line 114
    const/4 v3, 0x1

    .line 115
    move v5, v3

    .line 116
    goto :goto_4

    .line 117
    :cond_2
    move v5, v7

    .line 118
    :goto_4
    iget-object v3, p0, LD/f;->h:Ljava/lang/Object;

    .line 119
    .line 120
    move-object v8, v3

    .line 121
    check-cast v8, Lo0/M;

    .line 122
    .line 123
    iget v6, v8, Lo0/M;->d:I

    .line 124
    .line 125
    iget-object v3, v0, Lw/I;->c:LF0/F;

    .line 126
    .line 127
    invoke-static/range {v1 .. v6}, Lw/N;->h(LL0/b;ILF0/F;Lz0/D;ZI)LY/e;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    sget-object v2, Lp/N;->e:Lp/N;

    .line 132
    .line 133
    iget v3, v8, Lo0/M;->d:I

    .line 134
    .line 135
    iget-object v0, v0, Lw/I;->a:Lw/n0;

    .line 136
    .line 137
    iget v4, p0, LD/f;->f:I

    .line 138
    .line 139
    invoke-virtual {v0, v2, v1, v4, v3}, Lw/n0;->a(Lp/N;LY/e;II)V

    .line 140
    .line 141
    .line 142
    iget-object v0, v0, Lw/n0;->a:LG/f0;

    .line 143
    .line 144
    invoke-virtual {v0}, LG/f0;->g()F

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    neg-float v0, v0

    .line 149
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    invoke-static {p1, v8, v0, v7}, Lo0/L;->f(Lo0/L;Lo0/M;II)V

    .line 154
    .line 155
    .line 156
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 157
    .line 158
    return-object p1

    .line 159
    :pswitch_1
    check-cast p1, Lo0/L;

    .line 160
    .line 161
    iget-object v0, p0, LD/f;->g:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v0, [Lo0/M;

    .line 164
    .line 165
    array-length v1, v0

    .line 166
    const/4 v2, 0x0

    .line 167
    move v3, v2

    .line 168
    move v4, v3

    .line 169
    :goto_5
    if-ge v3, v1, :cond_6

    .line 170
    .line 171
    aget-object v5, v0, v3

    .line 172
    .line 173
    add-int/lit8 v6, v4, 0x1

    .line 174
    .line 175
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v5}, Lo0/M;->t()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    instance-of v8, v7, Lr/K;

    .line 183
    .line 184
    const/4 v9, 0x0

    .line 185
    if-eqz v8, :cond_3

    .line 186
    .line 187
    check-cast v7, Lr/K;

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_3
    move-object v7, v9

    .line 191
    :goto_6
    iget-object v8, p0, LD/f;->h:Ljava/lang/Object;

    .line 192
    .line 193
    check-cast v8, Lr/M;

    .line 194
    .line 195
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    if-eqz v7, :cond_4

    .line 199
    .line 200
    iget-object v9, v7, Lr/K;->c:Lr/w;

    .line 201
    .line 202
    :cond_4
    iget v7, p0, LD/f;->f:I

    .line 203
    .line 204
    if-eqz v9, :cond_5

    .line 205
    .line 206
    iget v8, v5, Lo0/M;->e:I

    .line 207
    .line 208
    sub-int/2addr v7, v8

    .line 209
    sget-object v8, LL0/k;->d:LL0/k;

    .line 210
    .line 211
    invoke-virtual {v9, v7, v8}, Lr/w;->a(ILL0/k;)I

    .line 212
    .line 213
    .line 214
    move-result v7

    .line 215
    goto :goto_7

    .line 216
    :cond_5
    iget v9, v5, Lo0/M;->e:I

    .line 217
    .line 218
    sub-int/2addr v7, v9

    .line 219
    iget-object v8, v8, Lr/M;->b:LS/h;

    .line 220
    .line 221
    invoke-virtual {v8, v2, v7}, LS/h;->a(II)I

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    :goto_7
    iget-object v8, p0, LD/f;->i:Ljava/lang/Object;

    .line 226
    .line 227
    check-cast v8, [I

    .line 228
    .line 229
    aget v4, v8, v4

    .line 230
    .line 231
    invoke-static {p1, v5, v4, v7}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 232
    .line 233
    .line 234
    add-int/lit8 v3, v3, 0x1

    .line 235
    .line 236
    move v4, v6

    .line 237
    goto :goto_5

    .line 238
    :cond_6
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 239
    .line 240
    return-object p1

    .line 241
    :pswitch_2
    check-cast p1, Lo0/d;

    .line 242
    .line 243
    iget-object v0, p0, LD/f;->i:Ljava/lang/Object;

    .line 244
    .line 245
    check-cast v0, LP/h;

    .line 246
    .line 247
    iget-object v1, p0, LD/f;->g:Ljava/lang/Object;

    .line 248
    .line 249
    check-cast v1, LX/t;

    .line 250
    .line 251
    iget-object v2, p0, LD/f;->h:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v2, LY/e;

    .line 254
    .line 255
    iget v3, p0, LD/f;->f:I

    .line 256
    .line 257
    invoke-static {v3, v0, v1, v2}, LX/d;->H(ILP/h;LX/t;LY/e;)Z

    .line 258
    .line 259
    .line 260
    move-result v0

    .line 261
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    if-nez v0, :cond_8

    .line 266
    .line 267
    invoke-interface {p1}, Lo0/d;->a()Z

    .line 268
    .line 269
    .line 270
    move-result p1

    .line 271
    if-nez p1, :cond_7

    .line 272
    .line 273
    goto :goto_8

    .line 274
    :cond_7
    const/4 v1, 0x0

    .line 275
    :cond_8
    :goto_8
    return-object v1

    .line 276
    :pswitch_3
    check-cast p1, Lo0/d;

    .line 277
    .line 278
    iget-object v0, p0, LD/f;->i:Ljava/lang/Object;

    .line 279
    .line 280
    check-cast v0, LP/h;

    .line 281
    .line 282
    iget-object v1, p0, LD/f;->g:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v1, LX/t;

    .line 285
    .line 286
    iget-object v2, p0, LD/f;->h:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast v2, LX/t;

    .line 289
    .line 290
    iget v3, p0, LD/f;->f:I

    .line 291
    .line 292
    invoke-static {v1, v2, v3, v0}, LX/d;->I(LX/t;LX/t;ILP/h;)Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    if-nez v0, :cond_a

    .line 301
    .line 302
    invoke-interface {p1}, Lo0/d;->a()Z

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    if-nez p1, :cond_9

    .line 307
    .line 308
    goto :goto_9

    .line 309
    :cond_9
    const/4 v1, 0x0

    .line 310
    :cond_a
    :goto_9
    return-object v1

    .line 311
    :pswitch_4
    iget-object v0, p0, LD/f;->g:Ljava/lang/Object;

    .line 312
    .line 313
    check-cast v0, LG/F;

    .line 314
    .line 315
    if-eq p1, v0, :cond_d

    .line 316
    .line 317
    instance-of v0, p1, LQ/x;

    .line 318
    .line 319
    if-eqz v0, :cond_c

    .line 320
    .line 321
    iget-object v0, p0, LD/f;->h:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v0, LO/p;

    .line 324
    .line 325
    iget v0, v0, LO/p;->a:I

    .line 326
    .line 327
    iget v1, p0, LD/f;->f:I

    .line 328
    .line 329
    sub-int/2addr v0, v1

    .line 330
    iget-object v1, p0, LD/f;->i:Ljava/lang/Object;

    .line 331
    .line 332
    check-cast v1, Lj/w;

    .line 333
    .line 334
    invoke-virtual {v1, p1}, Lj/w;->c(Ljava/lang/Object;)I

    .line 335
    .line 336
    .line 337
    move-result v2

    .line 338
    if-ltz v2, :cond_b

    .line 339
    .line 340
    iget-object v3, v1, Lj/w;->c:[I

    .line 341
    .line 342
    aget v2, v3, v2

    .line 343
    .line 344
    goto :goto_a

    .line 345
    :cond_b
    const v2, 0x7fffffff

    .line 346
    .line 347
    .line 348
    :goto_a
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 349
    .line 350
    .line 351
    move-result v0

    .line 352
    invoke-virtual {v1, v0, p1}, Lj/w;->f(ILjava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :cond_c
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 356
    .line 357
    return-object p1

    .line 358
    :cond_d
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 359
    .line 360
    const-string v0, "A derived state calculation cannot read itself"

    .line 361
    .line 362
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    throw p1

    .line 366
    :pswitch_5
    check-cast p1, Lo0/L;

    .line 367
    .line 368
    iget-object v0, p0, LD/f;->g:Ljava/lang/Object;

    .line 369
    .line 370
    check-cast v0, Ljava/util/ArrayList;

    .line 371
    .line 372
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 373
    .line 374
    .line 375
    move-result v1

    .line 376
    const/4 v2, 0x0

    .line 377
    move v3, v2

    .line 378
    :goto_b
    if-ge v3, v1, :cond_12

    .line 379
    .line 380
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    check-cast v4, Ljava/util/List;

    .line 385
    .line 386
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 387
    .line 388
    .line 389
    move-result v5

    .line 390
    new-array v9, v5, [I

    .line 391
    .line 392
    move v6, v2

    .line 393
    :goto_c
    iget-object v7, p0, LD/f;->i:Ljava/lang/Object;

    .line 394
    .line 395
    check-cast v7, Lo0/G;

    .line 396
    .line 397
    if-ge v6, v5, :cond_f

    .line 398
    .line 399
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    move-result-object v8

    .line 403
    check-cast v8, Lo0/M;

    .line 404
    .line 405
    iget v8, v8, Lo0/M;->d:I

    .line 406
    .line 407
    invoke-static {v4}, Ls1/m;->G(Ljava/util/List;)I

    .line 408
    .line 409
    .line 410
    move-result v10

    .line 411
    if-ge v6, v10, :cond_e

    .line 412
    .line 413
    sget v10, LD/n;->c:F

    .line 414
    .line 415
    invoke-interface {v7, v10}, LL0/b;->k(F)I

    .line 416
    .line 417
    .line 418
    move-result v7

    .line 419
    goto :goto_d

    .line 420
    :cond_e
    move v7, v2

    .line 421
    :goto_d
    add-int/2addr v8, v7

    .line 422
    aput v8, v9, v6

    .line 423
    .line 424
    add-int/lit8 v6, v6, 0x1

    .line 425
    .line 426
    goto :goto_c

    .line 427
    :cond_f
    sget-object v6, Lr/j;->b:Lr/b;

    .line 428
    .line 429
    new-array v12, v5, [I

    .line 430
    .line 431
    move v8, v2

    .line 432
    :goto_e
    if-ge v8, v5, :cond_10

    .line 433
    .line 434
    aput v2, v12, v8

    .line 435
    .line 436
    add-int/lit8 v8, v8, 0x1

    .line 437
    .line 438
    goto :goto_e

    .line 439
    :cond_10
    invoke-interface {v7}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 440
    .line 441
    .line 442
    move-result-object v10

    .line 443
    iget v8, p0, LD/f;->f:I

    .line 444
    .line 445
    move-object v11, v12

    .line 446
    invoke-virtual/range {v6 .. v11}, Lr/b;->b(LL0/b;I[ILL0/k;[I)V

    .line 447
    .line 448
    .line 449
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 450
    .line 451
    .line 452
    move-result v5

    .line 453
    move v6, v2

    .line 454
    :goto_f
    if-ge v6, v5, :cond_11

    .line 455
    .line 456
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v7

    .line 460
    check-cast v7, Lo0/M;

    .line 461
    .line 462
    aget v8, v12, v6

    .line 463
    .line 464
    iget-object v9, p0, LD/f;->h:Ljava/lang/Object;

    .line 465
    .line 466
    check-cast v9, Ljava/util/ArrayList;

    .line 467
    .line 468
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 469
    .line 470
    .line 471
    move-result-object v9

    .line 472
    check-cast v9, Ljava/lang/Number;

    .line 473
    .line 474
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 475
    .line 476
    .line 477
    move-result v9

    .line 478
    invoke-static {p1, v7, v8, v9}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 479
    .line 480
    .line 481
    add-int/lit8 v6, v6, 0x1

    .line 482
    .line 483
    goto :goto_f

    .line 484
    :cond_11
    add-int/lit8 v3, v3, 0x1

    .line 485
    .line 486
    goto :goto_b

    .line 487
    :cond_12
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 488
    .line 489
    return-object p1

    .line 490
    nop

    .line 491
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
