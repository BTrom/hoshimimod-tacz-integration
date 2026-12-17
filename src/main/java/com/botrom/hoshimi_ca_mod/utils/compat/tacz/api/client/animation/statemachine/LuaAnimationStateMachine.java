package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.statemachine;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.AnimationController;

import java.util.function.Consumer;

public class LuaAnimationStateMachine<T extends AnimationStateContext> extends AnimationStateMachine<T> {
    Consumer<T> initializeFunc;
    Consumer<T> exitFunc;

    /**
     *
     *
     * @param animationController
     * @see LuaStateMachineFactory
     */
    LuaAnimationStateMachine(AnimationController animationController) {
        super(animationController);
    }

    @Override
    public void initialize() {
        this.initializeFunc.accept(this.context);
        super.initialize();
    }

    @Override
    public void exit() {
        this.exitFunc.accept(this.context);
        super.exit();
    }
}
