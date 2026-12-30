.class public final LD/A0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LD/A0;->e:I

    iput-object p3, p0, LD/A0;->h:Ljava/lang/Object;

    iput-object p4, p0, LD/A0;->f:Ljava/lang/Object;

    iput p1, p0, LD/A0;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/Object;Ls/h;)V
    .locals 1

    const/16 v0, 0x9

    iput v0, p0, LD/A0;->e:I

    .line 2
    iput-object p3, p0, LD/A0;->h:Ljava/lang/Object;

    iput p1, p0, LD/A0;->g:I

    iput-object p2, p0, LD/A0;->f:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LO/o;Ljava/lang/Object;I)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LD/A0;->e:I

    .line 3
    iput-object p1, p0, LD/A0;->f:Ljava/lang/Object;

    iput-object p2, p0, LD/A0;->h:Ljava/lang/Object;

    iput p3, p0, LD/A0;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LD/A0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/p;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Number;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    iget p2, p0, LD/A0;->g:I

    .line 14
    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 16
    .line 17
    invoke-static {p2}, LG/d;->T(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, LD/A0;->h:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, LA/b0;

    .line 24
    .line 25
    iget-object v1, p0, LD/A0;->f:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, LO/o;

    .line 28
    .line 29
    invoke-static {v0, v1, p1, p2}, Lw/N;->b(LA/b0;LO/o;LG/p;I)V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 33
    .line 34
    return-object p1

    .line 35
    :pswitch_0
    check-cast p1, LG/p;

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Number;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    and-int/lit8 p2, p2, 0x3

    .line 44
    .line 45
    const/4 v0, 0x2

    .line 46
    if-ne p2, v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p1}, LG/p;->B()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-nez p2, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {p1}, LG/p;->P()V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    :goto_0
    iget-object p2, p0, LD/A0;->h:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p2, Ls/h;

    .line 62
    .line 63
    iget-object v0, p0, LD/A0;->f:Ljava/lang/Object;

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    iget v2, p0, LD/A0;->g:I

    .line 67
    .line 68
    invoke-virtual {p2, v2, v0, p1, v1}, Ls/h;->a(ILjava/lang/Object;LG/p;I)V

    .line 69
    .line 70
    .line 71
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 72
    .line 73
    return-object p1

    .line 74
    :pswitch_1
    check-cast p1, LG/p;

    .line 75
    .line 76
    check-cast p2, Ljava/lang/Number;

    .line 77
    .line 78
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 79
    .line 80
    .line 81
    iget p2, p0, LD/A0;->g:I

    .line 82
    .line 83
    or-int/lit8 p2, p2, 0x1

    .line 84
    .line 85
    invoke-static {p2}, LG/d;->T(I)I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    iget-object v0, p0, LD/A0;->h:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v0, Lr0/w;

    .line 92
    .line 93
    iget-object v1, p0, LD/A0;->f:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v1, LO/o;

    .line 96
    .line 97
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a(Lr0/w;LO/o;LG/p;I)V

    .line 98
    .line 99
    .line 100
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 101
    .line 102
    return-object p1

    .line 103
    :pswitch_2
    check-cast p1, LG/p;

    .line 104
    .line 105
    check-cast p2, Ljava/lang/Number;

    .line 106
    .line 107
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 108
    .line 109
    .line 110
    iget p2, p0, LD/A0;->g:I

    .line 111
    .line 112
    or-int/lit8 p2, p2, 0x1

    .line 113
    .line 114
    invoke-static {p2}, LG/d;->T(I)I

    .line 115
    .line 116
    .line 117
    move-result p2

    .line 118
    iget-object v0, p0, LD/A0;->h:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, LS/q;

    .line 121
    .line 122
    iget-object v1, p0, LD/A0;->f:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v1, Lkotlin/jvm/functions/Function2;

    .line 125
    .line 126
    invoke-static {v0, v1, p1, p2}, Lo0/S;->b(LS/q;Lkotlin/jvm/functions/Function2;LG/p;I)V

    .line 127
    .line 128
    .line 129
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 130
    .line 131
    return-object p1

    .line 132
    :pswitch_3
    check-cast p1, LG/p;

    .line 133
    .line 134
    check-cast p2, Ljava/lang/Number;

    .line 135
    .line 136
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 137
    .line 138
    .line 139
    iget p2, p0, LD/A0;->g:I

    .line 140
    .line 141
    or-int/lit8 p2, p2, 0x1

    .line 142
    .line 143
    invoke-static {p2}, LG/d;->T(I)I

    .line 144
    .line 145
    .line 146
    move-result p2

    .line 147
    iget-object v0, p0, LD/A0;->h:Ljava/lang/Object;

    .line 148
    .line 149
    check-cast v0, Lo/j;

    .line 150
    .line 151
    iget-object v1, p0, LD/A0;->f:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v1, Lo/c;

    .line 154
    .line 155
    invoke-virtual {v0, v1, p1, p2}, Lo/j;->a(Lo/c;LG/p;I)V

    .line 156
    .line 157
    .line 158
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 159
    .line 160
    return-object p1

    .line 161
    :pswitch_4
    check-cast p1, LG/p;

    .line 162
    .line 163
    check-cast p2, Ljava/lang/Number;

    .line 164
    .line 165
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 166
    .line 167
    .line 168
    iget p2, p0, LD/A0;->g:I

    .line 169
    .line 170
    or-int/lit8 p2, p2, 0x1

    .line 171
    .line 172
    invoke-static {p2}, LG/d;->T(I)I

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    iget-object v0, p0, LD/A0;->h:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast v0, LS/q;

    .line 179
    .line 180
    iget-object v1, p0, LD/A0;->f:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 183
    .line 184
    invoke-static {v0, v1, p1, p2}, LY/f;->b(LS/q;Lkotlin/jvm/functions/Function1;LG/p;I)V

    .line 185
    .line 186
    .line 187
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 188
    .line 189
    return-object p1

    .line 190
    :pswitch_5
    check-cast p1, LG/p;

    .line 191
    .line 192
    check-cast p2, Ljava/lang/Number;

    .line 193
    .line 194
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 195
    .line 196
    .line 197
    iget p2, p0, LD/A0;->g:I

    .line 198
    .line 199
    or-int/lit8 p2, p2, 0x1

    .line 200
    .line 201
    invoke-static {p2}, LG/d;->T(I)I

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    iget-object v0, p0, LD/A0;->h:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Lm/h0;

    .line 208
    .line 209
    iget-object v1, p0, LD/A0;->f:Ljava/lang/Object;

    .line 210
    .line 211
    invoke-virtual {v0, v1, p1, p2}, Lm/h0;->a(Ljava/lang/Object;LG/p;I)V

    .line 212
    .line 213
    .line 214
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 215
    .line 216
    return-object p1

    .line 217
    :pswitch_6
    check-cast p1, LG/p;

    .line 218
    .line 219
    check-cast p2, Ljava/lang/Number;

    .line 220
    .line 221
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 222
    .line 223
    .line 224
    iget p2, p0, LD/A0;->g:I

    .line 225
    .line 226
    invoke-static {p2}, LG/d;->T(I)I

    .line 227
    .line 228
    .line 229
    move-result p2

    .line 230
    or-int/lit8 p2, p2, 0x1

    .line 231
    .line 232
    iget-object v0, p0, LD/A0;->f:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v0, LO/o;

    .line 235
    .line 236
    iget-object v1, p0, LD/A0;->h:Ljava/lang/Object;

    .line 237
    .line 238
    invoke-virtual {v0, v1, p1, p2}, LO/o;->a(Ljava/lang/Object;LG/p;I)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 242
    .line 243
    return-object p1

    .line 244
    :pswitch_7
    check-cast p1, LG/p;

    .line 245
    .line 246
    check-cast p2, Ljava/lang/Number;

    .line 247
    .line 248
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 249
    .line 250
    .line 251
    iget p2, p0, LD/A0;->g:I

    .line 252
    .line 253
    or-int/lit8 p2, p2, 0x1

    .line 254
    .line 255
    invoke-static {p2}, LG/d;->T(I)I

    .line 256
    .line 257
    .line 258
    move-result p2

    .line 259
    iget-object v0, p0, LD/A0;->f:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v0, LO/o;

    .line 262
    .line 263
    iget-object v1, p0, LD/A0;->h:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v1, LG/q0;

    .line 266
    .line 267
    invoke-static {v1, v0, p1, p2}, LG/d;->a(LG/q0;LO/o;LG/p;I)V

    .line 268
    .line 269
    .line 270
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 271
    .line 272
    return-object p1

    .line 273
    :pswitch_8
    check-cast p1, LG/p;

    .line 274
    .line 275
    check-cast p2, Ljava/lang/Number;

    .line 276
    .line 277
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 278
    .line 279
    .line 280
    iget-object p2, p0, LD/A0;->h:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast p2, [LG/q0;

    .line 283
    .line 284
    array-length v0, p2

    .line 285
    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    check-cast p2, [LG/q0;

    .line 290
    .line 291
    iget v0, p0, LD/A0;->g:I

    .line 292
    .line 293
    or-int/lit8 v0, v0, 0x1

    .line 294
    .line 295
    invoke-static {v0}, LG/d;->T(I)I

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    iget-object v1, p0, LD/A0;->f:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v1, LO/o;

    .line 302
    .line 303
    invoke-static {p2, v1, p1, v0}, LG/d;->b([LG/q0;LO/o;LG/p;I)V

    .line 304
    .line 305
    .line 306
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 307
    .line 308
    return-object p1

    .line 309
    :pswitch_9
    check-cast p1, LG/p;

    .line 310
    .line 311
    check-cast p2, Ljava/lang/Number;

    .line 312
    .line 313
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 314
    .line 315
    .line 316
    iget p2, p0, LD/A0;->g:I

    .line 317
    .line 318
    or-int/lit8 p2, p2, 0x1

    .line 319
    .line 320
    invoke-static {p2}, LG/d;->T(I)I

    .line 321
    .line 322
    .line 323
    move-result p2

    .line 324
    iget-object v0, p0, LD/A0;->f:Ljava/lang/Object;

    .line 325
    .line 326
    check-cast v0, LO/o;

    .line 327
    .line 328
    iget-object v1, p0, LD/A0;->h:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v1, Lz0/G;

    .line 331
    .line 332
    invoke-static {v1, v0, p1, p2}, LD/C0;->a(Lz0/G;LO/o;LG/p;I)V

    .line 333
    .line 334
    .line 335
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 336
    .line 337
    return-object p1

    .line 338
    nop

    .line 339
    :pswitch_data_0
    .packed-switch 0x0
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
