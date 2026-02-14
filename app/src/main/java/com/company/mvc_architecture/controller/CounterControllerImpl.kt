package com.company.mvc_architecture.controller

import com.company.mvc_architecture.model.CounterModel
import com.company.mvc_architecture.view.CounterView

class CounterControllerImpl(
    private val model: CounterModel,
    private val view: CounterView
) :
    CounterController {
    override fun onIncrementClick() {
        model.increment()
        view.showText(model.getValue())
    }

    override fun onDecrementClick() {
        model.decrement()
        view.showText(model.getValue())
    }
}