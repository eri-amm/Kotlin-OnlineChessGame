package com.test.onlinechessgame.domain.chess.model

import org.w3c.dom.Notation

data class Position(val row:Int, val col:Int){
    val isValid: Boolean
        get() {
            val validRow= row<=7 && row>=0
            val validCol= col in 0..7
            return validCol && validRow
        }

    fun offsetBy(rowDelta:Int, colDelta:Int): Position? {
        val newRow = row + rowDelta
        val newCol = col + colDelta
        val newPos = Position(newRow,newCol)
        //val newPos = Position(row + rowDelta, col + colDelta)
        if(newPos.isValid)
        {
            return newPos
        }
        else return null
        //return if(newPos.isValid) newPos else null
    }

    fun toAlgebraic(): String {
        val colChar = ('a' + col).toChar()
        val rowNum = 8 - row
        return "$colChar$rowNum"
    }

    companion object{
        fun fromAlgebric(move: String): Position? {

            if(move.length!=2)
                return null
            if(move[0] !in 'a'..'a' || move[1].digitToInt() !in 1..8 )
                return null

            val colInd = move[0] - 'a'
            val rowInd = 8 - move[1].digitToInt()
            return Position(rowInd,colInd)
        }
    }
}
