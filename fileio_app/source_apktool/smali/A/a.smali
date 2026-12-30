.class public final LA/a;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD/C;LD/u0;LD/D0;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LA/a;->e:I

    sget-object v0, Lo1/c;->a:LO/o;

    .line 1
    iput-object p1, p0, LA/a;->g:Ljava/lang/Object;

    iput-object p2, p0, LA/a;->h:Ljava/lang/Object;

    iput-object p3, p0, LA/a;->i:Ljava/lang/Object;

    iput p4, p0, LA/a;->f:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LO/o;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LA/a;->e:I

    .line 2
    iput-object p1, p0, LA/a;->i:Ljava/lang/Object;

    iput-object p2, p0, LA/a;->g:Ljava/lang/Object;

    iput-object p3, p0, LA/a;->h:Ljava/lang/Object;

    iput p4, p0, LA/a;->f:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;II)V
    .locals 0

    .line 3
    iput p5, p0, LA/a;->e:I

    iput-object p1, p0, LA/a;->g:Ljava/lang/Object;

    iput-object p2, p0, LA/a;->h:Ljava/lang/Object;

    iput-object p3, p0, LA/a;->i:Ljava/lang/Object;

    iput p4, p0, LA/a;->f:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 2
    .line 3
    iget-object v1, p0, LA/a;->g:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LA/a;->i:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, LA/a;->h:Ljava/lang/Object;

    .line 8
    .line 9
    iget v4, p0, LA/a;->f:I

    .line 10
    .line 11
    iget v5, p0, LA/a;->e:I

    .line 12
    .line 13
    packed-switch v5, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    check-cast p1, LG/p;

    .line 17
    .line 18
    check-cast p2, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    or-int/lit8 p2, v4, 0x1

    .line 24
    .line 25
    invoke-static {p2}, LG/d;->T(I)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    check-cast v3, LA/b0;

    .line 30
    .line 31
    check-cast v2, LO/o;

    .line 32
    .line 33
    check-cast v1, LS/q;

    .line 34
    .line 35
    invoke-static {v1, v3, v2, p1, p2}, Lw/N;->d(LS/q;LA/b0;LO/o;LG/p;I)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :pswitch_0
    check-cast p1, LG/p;

    .line 40
    .line 41
    check-cast p2, Ljava/lang/Number;

    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 44
    .line 45
    .line 46
    or-int/lit8 p2, v4, 0x1

    .line 47
    .line 48
    invoke-static {p2}, LG/d;->T(I)I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    check-cast v2, LO/o;

    .line 53
    .line 54
    check-cast v1, Lt/I;

    .line 55
    .line 56
    invoke-virtual {v1, v3, v2, p1, p2}, Lt/I;->e(Ljava/lang/Object;LO/o;LG/p;I)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :pswitch_1
    check-cast p1, LG/p;

    .line 61
    .line 62
    check-cast p2, Ljava/lang/Number;

    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 65
    .line 66
    .line 67
    or-int/lit8 p2, v4, 0x1

    .line 68
    .line 69
    invoke-static {p2}, LG/d;->T(I)I

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    check-cast v1, Lq0/f0;

    .line 74
    .line 75
    check-cast v3, Lr0/d0;

    .line 76
    .line 77
    check-cast v2, LO/o;

    .line 78
    .line 79
    invoke-static {v1, v3, v2, p1, p2}, Lr0/m0;->a(Lq0/f0;Lr0/d0;LO/o;LG/p;I)V

    .line 80
    .line 81
    .line 82
    return-object v0

    .line 83
    :pswitch_2
    check-cast p1, LG/p;

    .line 84
    .line 85
    check-cast p2, Ljava/lang/Number;

    .line 86
    .line 87
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 88
    .line 89
    .line 90
    or-int/lit8 p2, v4, 0x1

    .line 91
    .line 92
    invoke-static {p2}, LG/d;->T(I)I

    .line 93
    .line 94
    .line 95
    move-result p2

    .line 96
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 97
    .line 98
    check-cast v1, Lo0/V;

    .line 99
    .line 100
    check-cast v3, LS/q;

    .line 101
    .line 102
    invoke-static {v1, v3, v2, p1, p2}, Lo0/S;->c(Lo0/V;LS/q;Lkotlin/jvm/functions/Function2;LG/p;I)V

    .line 103
    .line 104
    .line 105
    return-object v0

    .line 106
    :pswitch_3
    check-cast p1, LG/p;

    .line 107
    .line 108
    check-cast p2, Ljava/lang/Number;

    .line 109
    .line 110
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 111
    .line 112
    .line 113
    or-int/lit8 p2, v4, 0x1

    .line 114
    .line 115
    invoke-static {p2}, LG/d;->T(I)I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    check-cast v2, LO/o;

    .line 120
    .line 121
    check-cast v1, Lo/c;

    .line 122
    .line 123
    check-cast v3, LS/q;

    .line 124
    .line 125
    invoke-static {v1, v3, v2, p1, p2}, Lo/p;->a(Lo/c;LS/q;LO/o;LG/p;I)V

    .line 126
    .line 127
    .line 128
    return-object v0

    .line 129
    :pswitch_4
    check-cast p1, LG/p;

    .line 130
    .line 131
    check-cast p2, Ljava/lang/Number;

    .line 132
    .line 133
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 134
    .line 135
    .line 136
    or-int/lit8 p2, v4, 0x1

    .line 137
    .line 138
    invoke-static {p2}, LG/d;->T(I)I

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    check-cast v2, LO/o;

    .line 143
    .line 144
    check-cast v1, LP/i;

    .line 145
    .line 146
    invoke-virtual {v1, v3, v2, p1, p2}, LP/i;->e(Ljava/lang/Object;LO/o;LG/p;I)V

    .line 147
    .line 148
    .line 149
    return-object v0

    .line 150
    :pswitch_5
    check-cast p1, LG/p;

    .line 151
    .line 152
    check-cast p2, Ljava/lang/Number;

    .line 153
    .line 154
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 155
    .line 156
    .line 157
    or-int/lit8 p2, v4, 0x1

    .line 158
    .line 159
    invoke-static {p2}, LG/d;->T(I)I

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    check-cast v2, LO/o;

    .line 164
    .line 165
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 166
    .line 167
    check-cast v3, LO0/w;

    .line 168
    .line 169
    invoke-static {v1, v3, v2, p1, p2}, La/a;->c(Lkotlin/jvm/functions/Function0;LO0/w;LO/o;LG/p;I)V

    .line 170
    .line 171
    .line 172
    return-object v0

    .line 173
    :pswitch_6
    check-cast p1, LG/p;

    .line 174
    .line 175
    check-cast p2, Ljava/lang/Number;

    .line 176
    .line 177
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 178
    .line 179
    .line 180
    invoke-static {v4}, LG/d;->T(I)I

    .line 181
    .line 182
    .line 183
    move-result p2

    .line 184
    or-int/lit8 p2, p2, 0x1

    .line 185
    .line 186
    check-cast v2, LO/o;

    .line 187
    .line 188
    invoke-virtual {v2, v1, v3, p1, p2}, LO/o;->b(Ljava/lang/Object;Ljava/lang/Object;LG/p;I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    return-object v0

    .line 192
    :pswitch_7
    check-cast p1, LG/p;

    .line 193
    .line 194
    check-cast p2, Ljava/lang/Number;

    .line 195
    .line 196
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 197
    .line 198
    .line 199
    or-int/lit8 p2, v4, 0x1

    .line 200
    .line 201
    invoke-static {p2}, LG/d;->T(I)I

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    sget-object v4, Lo1/c;->a:LO/o;

    .line 206
    .line 207
    check-cast v1, LD/C;

    .line 208
    .line 209
    check-cast v3, LD/u0;

    .line 210
    .line 211
    check-cast v2, LD/D0;

    .line 212
    .line 213
    invoke-static {v1, v3, v2, p1, p2}, LD/S;->a(LD/C;LD/u0;LD/D0;LG/p;I)V

    .line 214
    .line 215
    .line 216
    return-object v0

    .line 217
    :pswitch_8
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
    or-int/lit8 p2, v4, 0x1

    .line 225
    .line 226
    invoke-static {p2}, LG/d;->T(I)I

    .line 227
    .line 228
    .line 229
    move-result p2

    .line 230
    check-cast v3, LS/d;

    .line 231
    .line 232
    check-cast v2, LO/o;

    .line 233
    .line 234
    check-cast v1, LA/o;

    .line 235
    .line 236
    invoke-static {v1, v3, v2, p1, p2}, LF1/a;->c(LA/o;LS/d;LO/o;LG/p;I)V

    .line 237
    .line 238
    .line 239
    return-object v0

    .line 240
    nop

    .line 241
    :pswitch_data_0
    .packed-switch 0x0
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
