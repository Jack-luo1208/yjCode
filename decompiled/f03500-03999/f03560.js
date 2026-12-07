function AnimatedValue(arg0, arg1) {
  const obj = new closure_1_5(arg1, new.target, this, arg0, tmp, arg1);
  obj.__isNativeValueNode = true;
  if (typeof arg0 !== "number") {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("AnimatedValue: Attempting to set value to undefined");
    throw error;
  } else {
    obj._value = arg0;
    obj._startingValue = arg0;
    obj._offset = 0;
    obj.__deferAnimationStart = closure_1_0.animatedDeferStartOfTimingAnimations();
    obj._animation = null;
    if (arg1) {
      if (arg1.useNativeDriver) {
        obj.__makeNative();
      }
    }
    return obj;
  }
}
