package com.example.actividad.View

import com.example.actividad.contract.Rectangulocontract

class cls_RectanguloView: Rectangulocontract.RectanguloVista {

    private lateinit var presenter : Rectangulocontract.RectanguloPresenter

    fun setPresenter(presentador: Rectangulocontract.RectanguloPresenter){
        presenter=presentador
    }

    fun inicio(){
        println("--- Calculadora de Rectangulo ---")
        println("Captura el lado 1 del Rectangulo")
        val l1 =readln().toFloat()
        println("Captura el lado 2 del Rectangulo")
        val l2 =readln().toFloat()


        println("--- Menu de opciones...")
        println("[1]    Calcular el Area...")
        println("[2]    Calcular el Perimetro...")
        println("Elije una opcion...")
        val op=readln().toString()

        when(op){
            "1"->presenter.CalculaArea(l1,l2)
            "2"->presenter.CalculaPerimetro(l1,l2)
        }
    }

    override fun ShowArea(Area: Float) {
        println("El area del triangulo es : ${Area} m2")
    }

    override fun ShowPerimetro(Perimetro: Float) {
        println("El perimetro del Triangulo es : ${Perimetro}")
    }

    override fun ShowTipo(Tipo: String) {
        println("El Triangulo Capturado es : ${Tipo}")
    }

    override fun ShowError() {
        println("Los lados no son correctos, ya que los dados regisrados corresponde ala del cuadrado")
    }
}