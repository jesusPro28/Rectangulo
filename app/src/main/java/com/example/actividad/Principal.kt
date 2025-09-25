package com.example.actividad

import com.example.actividad.View.cls_RectanguloView
import com.example.actividad.presenter.cls_RectanguloPresenter

fun main(){
    println("---Calculadora rectangulo")
    val vista = cls_RectanguloView()
    val presenter= cls_RectanguloPresenter(vista)
    vista.setPresenter(presenter)
    vista.inicio()
}