package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.statemachine;

public interface AnimationState<T extends AnimationStateContext> {
    /**
     *
     *
     * @param context
     */
    void update(T context);

    /**
     *
     *
     * @param context
     * @see AnimationStateMachine#trigger(String)
     */
    void entryAction(T context);

    /**
     *
     *
     * @param context
     * @see AnimationStateMachine#trigger(String)
     */
    void exitAction(T context);

    /**
     *
     *
     * @param context
     * @param condition
     * @return  Null
     * @see AnimationStateMachine#trigger(String)
     */
    AnimationState<T> transition(T context, String condition);
}
