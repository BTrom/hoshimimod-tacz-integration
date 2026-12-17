package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.statemachine;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.AnimationController;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.time.GunTime;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 *
 * @param <T>
 */
public class AnimationStateMachine<T extends AnimationStateContext> {
    /**
     *
     */
    private List<AnimationState<T>> currentStates;

    /**
     *
     */
    protected T context;

    /**
     *  Supplier
     */
    private Supplier<Iterable<? extends AnimationState<T>>> statesSupplier;

    /**
     *
     */
    private final @Nonnull AnimationController animationController;

    protected long exitingTime = -1;
    protected long exitingEpoch = -1;

    /**
     * @param animationController
     */
    public AnimationStateMachine(@Nonnull AnimationController animationController) {
        this.animationController = Objects.requireNonNull(animationController);
    }

    /**
     *
     *
     *
     * @see AnimationState#update(AnimationStateContext)
     * @see AnimationController#update()
     */
    public void update() {
        if (context != null && currentStates != null) {
            currentStates.forEach(state -> state.update(context));
        }
        animationController.update();
    }

    /**
     *
     *
     *
     * @see AnimationState#update(AnimationStateContext)
     * @see AnimationController#updateSoundOnly()
     */
    public void visualUpdate() {
        if (context != null && currentStates != null) {
            currentStates.forEach(state -> state.update(context));
        }
        animationController.updateSoundOnly();
    }

    /**
     *
     *
     * @param condition
     */
    public void trigger(String condition) {
        if (context == null || currentStates == null) {
            return;
        }
        //
        ListIterator<AnimationState<T>> iterator = currentStates.listIterator();
        while (iterator.hasNext()) {
            AnimationState<T> state = iterator.next();
            AnimationState<T> nextState = state.transition(context, condition);
            if (nextState != null) {
                state.exitAction(context);
                iterator.set(nextState);
                nextState.entryAction(context);
            }
        }
    }

    /**
     *  entry action.<p>
     * <p>
     * 1. context <p>
     * 2.  exit
     * @see AnimationState#entryAction(AnimationStateContext)
     */
    public void initialize() {
        if (context == null) {
            throw new IllegalStateException("Context must not be null before initialization");
        }
        if (currentStates != null) {
            throw new IllegalStateException("State machine is already initialized");
        }
        this.currentStates = new LinkedList<>();
        //  entryAction
        Optional.ofNullable(statesSupplier)
                .map(Supplier::get)
                .ifPresent(list -> list.forEach(state -> {
                    currentStates.add(state);
                    state.entryAction(context);
                }));
    }

    /**
     *  exit action.
     * @see AnimationState#exitAction(AnimationStateContext)
     */
    public void exit() {
        checkNullPointer();
        //  exit action
        currentStates.forEach(state -> state.exitAction(context));
        this.currentStates = null;
    }

    /**
     * <br/>
     *
     */
    public void setExitingTime(long keepTime) {
        this.exitingTime = GunTime.nowMillis() + keepTime;
        this.exitingEpoch = GunTime.epoch();
    }

    /**
     * <br/>
     * <br/>
     * @return
     */
    public long getExitingTime() {
        return exitingEpoch == GunTime.epoch() ? exitingTime : -1;
    }

    /**
     * @return
     */
    public @Nonnull AnimationController getAnimationController() {
        return animationController;
    }

    public boolean isInitialized() {
        return currentStates != null;
    }

    /**
     * @return
     */
    public @Nullable T getContext() {
        return context;
    }

    public void processContextIfExist(Consumer<T> consumer) {
        if (context != null) {
            consumer.accept(context);
        }
    }

    /**
     *  context
     *  initialize  exit .
     *  context
     */
    public void setContext(@Nonnull T context) {
        AnimationStateMachine<?> stateMachine = context.getStateMachine();
        if (stateMachine != null && stateMachine != this) {
            throw new IllegalStateException("Context is already used");
        }
        if (currentStates != null) {
            throw new IllegalStateException("State machine is already initialized, call exit() first");
        }
        if (this.context != null) {
            this.context.setStateMachine(null);
        }
        context.setStateMachine(this);
        this.context = context;
    }

    /**
     *
     *  entryAction
     * @param statesSupplier  Supplier
     */
    public void setStatesSupplier(Supplier<Iterable<? extends AnimationState<T>>> statesSupplier) {
        this.statesSupplier = statesSupplier;
    }

    private void checkNullPointer(){
        if (context == null) {
            throw new IllegalStateException("Context has not been initialized");
        }
        if (currentStates == null) {
            throw new IllegalStateException("State machine has not been initialized");
        }
    }
}
