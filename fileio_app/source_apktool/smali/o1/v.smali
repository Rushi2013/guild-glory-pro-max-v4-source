.class public final synthetic Lo1/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Z

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/v;->d:Ljava/lang/String;

    iput-boolean p2, p0, Lo1/v;->e:Z

    iput-object p3, p0, Lo1/v;->f:Lkotlin/jvm/functions/Function0;

    iput p4, p0, Lo1/v;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LG/p;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget p2, p0, Lo1/v;->g:I

    .line 9
    .line 10
    or-int/lit8 p2, p2, 0x1

    .line 11
    .line 12
    invoke-static {p2}, LG/d;->T(I)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget-boolean v0, p0, Lo1/v;->e:Z

    .line 17
    .line 18
    iget-object v1, p0, Lo1/v;->f:Lkotlin/jvm/functions/Function0;

    .line 19
    .line 20
    iget-object v2, p0, Lo1/v;->d:Ljava/lang/String;

    .line 21
    .line 22
    invoke-static {v2, v0, v1, p1, p2}, LY/d;->B(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;LG/p;I)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 26
    .line 27
    return-object p1
.end method
