.class public final synthetic LA0/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LA0/v;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 4

    .line 1
    iget v0, p0, LA0/v;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Lr0/H;->f:Lr0/H;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2}, Lr0/H;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :pswitch_0
    check-cast p1, Lq0/D;

    .line 20
    .line 21
    check-cast p2, Lq0/D;

    .line 22
    .line 23
    iget-object v0, p1, Lq0/D;->z:Lq0/K;

    .line 24
    .line 25
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 26
    .line 27
    iget v0, v0, Lq0/J;->A:F

    .line 28
    .line 29
    iget-object v1, p2, Lq0/D;->z:Lq0/K;

    .line 30
    .line 31
    iget-object v1, v1, Lq0/K;->r:Lq0/J;

    .line 32
    .line 33
    iget v1, v1, Lq0/J;->A:F

    .line 34
    .line 35
    cmpg-float v2, v0, v1

    .line 36
    .line 37
    if-nez v2, :cond_0

    .line 38
    .line 39
    invoke-virtual {p1}, Lq0/D;->t()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p2}, Lq0/D;->t()I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    invoke-static {p1, p2}, LD1/i;->f(II)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    :goto_0
    return p1

    .line 57
    :pswitch_1
    check-cast p1, [B

    .line 58
    .line 59
    check-cast p2, [B

    .line 60
    .line 61
    array-length v0, p1

    .line 62
    array-length v1, p2

    .line 63
    if-eq v0, v1, :cond_1

    .line 64
    .line 65
    array-length p1, p1

    .line 66
    array-length p2, p2

    .line 67
    sub-int/2addr p1, p2

    .line 68
    goto :goto_2

    .line 69
    :cond_1
    const/4 v0, 0x0

    .line 70
    move v1, v0

    .line 71
    :goto_1
    array-length v2, p1

    .line 72
    if-ge v1, v2, :cond_3

    .line 73
    .line 74
    aget-byte v2, p1, v1

    .line 75
    .line 76
    aget-byte v3, p2, v1

    .line 77
    .line 78
    if-eq v2, v3, :cond_2

    .line 79
    .line 80
    sub-int p1, v2, v3

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    move p1, v0

    .line 87
    :goto_2
    return p1

    .line 88
    :pswitch_2
    check-cast p1, LG/O;

    .line 89
    .line 90
    check-cast p2, LG/O;

    .line 91
    .line 92
    iget p1, p1, LG/O;->b:I

    .line 93
    .line 94
    iget p2, p2, LG/O;->b:I

    .line 95
    .line 96
    invoke-static {p1, p2}, LD1/i;->f(II)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    return p1

    .line 101
    :pswitch_3
    check-cast p1, Lr1/g;

    .line 102
    .line 103
    check-cast p2, Lr1/g;

    .line 104
    .line 105
    iget-object v0, p1, Lr1/g;->e:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v0, Ljava/lang/Number;

    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    iget-object p1, p1, Lr1/g;->d:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p1, Ljava/lang/Number;

    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    sub-int/2addr v0, p1

    .line 122
    iget-object p1, p2, Lr1/g;->e:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast p1, Ljava/lang/Number;

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    iget-object p2, p2, Lr1/g;->d:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast p2, Ljava/lang/Number;

    .line 133
    .line 134
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    sub-int/2addr p1, p2

    .line 139
    sub-int/2addr v0, p1

    .line 140
    return v0

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
