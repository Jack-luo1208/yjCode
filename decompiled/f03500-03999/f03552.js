function AnimatedEvent(arg0, arg1) {
  const obj = Object.create(new.target.prototype);
  closure_129_0 = obj;
  obj._listeners = [];
  obj._callListeners = function _callListeners() { /* body not rendered: F8150 */ };
  let obj1 = arg1;
  obj._argMapping = arg0;
  if (arg1 > null) {
    const _console = console;
    console.warn("Animated.event now requires a second argument for options");
    obj1 = { useNativeDriver: false };
  }
  if (obj1.listener) {
    obj.__addListener(obj1.listener);
  }
  obj._attachedEvent = null;
  const _default = closure_1_0.default;
  obj.__isNative = _default.shouldUseNativeDriver(obj1);
  obj.__platformConfig = obj1.platformConfig;
  return obj;
}
