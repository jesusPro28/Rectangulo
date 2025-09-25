package com.example.actividad.model

import com.example.actividad.contract.Rectangulocontract

class Cls_RectanguloModel: Rectangulocontract.RectanguloModel{

    override fun CalcularArea(
        lado1: Float,
        lado2: Float
    ): Float {
        val area: Float=(lado1*lado2)
        return area
    }

    override fun CalcualrPerimetro(
        lado1: Float,
        lado2: Float
    ): Float {
        return (lado1*2)+(lado2*2)
    }

    override fun VerificarRectangulo(
        lado1: Float,
        lado2: Float
    ): Boolean {
        if(lado1 == lado2)
            return false
        else
            return true
    }
}