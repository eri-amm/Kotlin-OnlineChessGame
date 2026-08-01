package com.test.onlinechessgame.domain.chess.model


enum class PieceColor {
    WHITE,
    BLACK;

    fun toggle(): PieceColor {
        if (this==BLACK)
        {
            return WHITE
        }
        else
        {
            return BLACK
        }
    }
}

enum class PieceType(val baseValue: Int, val symbol: Char) {
    PAWN(1,'P'),
    KNIGHT(3,'N'),
    BISHOP(3,'B'),
    ROOK(5,'R'),
    QUEEN(9,'Q'),
    KING(0,'K');
}

data class Piece(val type: PieceType, val color: PieceColor, val hasMoved: Boolean = false){
    val pointValue: Int
        get() = type.baseValue

    val symbol: Char
        get() = if (color == PieceColor.WHITE) type.symbol else type.symbol.lowercaseChar()
}