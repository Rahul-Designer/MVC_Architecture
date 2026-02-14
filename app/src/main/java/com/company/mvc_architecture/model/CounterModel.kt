package com.company.mvc_architecture.model

interface CounterModel {
    fun increment()
    fun decrement()
    fun getValue() : Int
}