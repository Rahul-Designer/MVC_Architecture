package com.company.mvc_architecture.model

class CounterModelImp : CounterModel {
    private var counter: Int = 0
    override fun increment() {
        counter++
    }

    override fun decrement() {
        counter--
    }

    override fun getValue(): Int {
        return counter
    }
}