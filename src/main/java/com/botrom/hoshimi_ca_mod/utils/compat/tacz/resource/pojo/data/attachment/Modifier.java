package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.attachment;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.manager.AttachmentScriptManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.serialize.ModifierTypeAdapterFactory;

import javax.annotation.Nullable;

@JsonAdapter(ModifierTypeAdapterFactory.class)
public class Modifier {
    @SerializedName("addend")
    private double addend = 0;

    @SerializedName("percent")
    private double percent = 0;

    @SerializedName("multiplier")
    private double multiplier = 1;

    @Nullable
    @SerializedName("function")
    private String function = null;

    @Nullable
    private transient AttachmentScriptManager.CompiledScript compiledFunction;

    public double getAddend() {
        return addend;
    }

    public double getPercent() {
        return percent;
    }

    public double getMultiplier() {
        return multiplier;
    }

    @Nullable
    public String getFunction() {
        return function;
    }

    public void compileFunction() {
        compiledFunction = AttachmentScriptManager.compile(function);
    }

    @Nullable
    public AttachmentScriptManager.CompiledScript getCompiledFunction() {
        return compiledFunction;
    }

    @Deprecated
    public void setAddend(double addend) {
        this.addend = addend;
    }

    @Deprecated
    public void setPercent(double percent) {
        this.percent = percent;
    }
}
