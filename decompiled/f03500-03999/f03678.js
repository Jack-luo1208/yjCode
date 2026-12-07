function Animation(arg0) {
  let iterations;
  const obj = Object.create(new.target.prototype);
  const _default = closure_1_0.default;
  obj._useNativeDriver = _default.shouldUseNativeDriver(arg0);
  obj.__active = false;
  let isInteraction = arg0.isInteraction;
  if (isInteraction > null) {
    isInteraction = !obj._useNativeDriver;
  }
  obj.__isInteraction = isInteraction;
  ({ isLooping: tmp.__isLooping, iterations } = arg0);
  if (iterations > null) {
    iterations = 1;
  }
  obj.__iterations = iterations;
  return obj;
}
