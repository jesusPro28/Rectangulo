package com.example.actividad.presenter

import com.example.actividad.contract.Rectangulocontract
import com.example.actividad.model.Cls_RectanguloModel

class cls_RectanguloPresenter(private val vista: Rectangulocontract.RectanguloVista): Rectangulocontract.RectanguloPresenter {

    private val modelo: Rectangulocontract.RectanguloModel= Cls_RectanguloModel()

    override fun CalculaArea(lado1: Float, lado2: Float) {
        if(modelo.VerificarRectangulo(lado1,lado2)){
            val a=modelo.CalcularArea(lado1,lado2)
            vista.ShowArea(a)
        }else{
            vista.ShowError()
        }
    }

    override fun CalculaPerimetro(lado1: Float, lado2: Float) {
        if(modelo.VerificarRectangulo(lado1,lado2)){
            val p=modelo.CalcualrPerimetro(lado1,lado2)
            vista.ShowPerimetro(p)
        }else{
            vista.ShowError()
        }
    }

}