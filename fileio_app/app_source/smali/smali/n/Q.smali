.class public final Ln/Q;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# static fields
.field public static final f:Ln/Q;

.field public static final g:Ln/Q;

.field public static final h:Ln/Q;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ln/Q;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, Ln/Q;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Ln/Q;->f:Ln/Q;

    .line 9
    .line 10
    new-instance v0, Ln/Q;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-direct {v0, v1, v2}, Ln/Q;-><init>(II)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Ln/Q;->g:Ln/Q;

    .line 18
    .line 19
    new-instance v0, Ln/Q;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    const/4 v2, 0x2

    .line 23
    invoke-direct {v0, v1, v2}, Ln/Q;-><init>(II)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Ln/Q;->h:Ln/Q;

    .line 27
    .line 28
    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, Ln/Q;->e:I

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 2
    .line 3
    iget v1, p0, Ln/Q;->e:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/Number;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    new-instance v0, Ln/o0;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Ln/o0;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :pswitch_0
    check-cast p1, Lx0/i;

    .line 21
    .line 22
    sget-object v1, Lx0/e;->c:Lx0/e;

    .line 23
    .line 24
    sget-object v2, Lx0/r;->a:[LJ1/d;

    .line 25
    .line 26
    sget-object v2, Lx0/p;->c:Lx0/s;

    .line 27
    .line 28
    sget-object v3, Lx0/r;->a:[LJ1/d;

    .line 29
    .line 30
    const/4 v4, 0x1

    .line 31
    aget-object v3, v3, v4

    .line 32
    .line 33
    invoke-virtual {v2, p1, v1}, Lx0/s;->a(Lx0/i;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-object v0

    .line 37
    :pswitch_1
    check-cast p1, Ljava/lang/Number;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 40
    .line 41
    .line 42
    return-object v0

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
