function NativeEventEmitter(arg0) {
  let prototype;
  let tmp3;
  try {
    tmp3 = arg0;
    prototype = new.target.prototype;
  } catch (e) {
    tmp3 = typeof arg0.addListener === "function";
  }
  const obj = Object.create(prototype);
  if (arg0) {
    if (tmp3) {
      if (arg0 && typeof arg0.removeListeners === "function") {
        obj._nativeModule = arg0;
      }
      return obj;
    }
  }
  if (arg0 <= null) {
    if (!tmp3) {
      const _console = console;
      console.warn("`new NativeEventEmitter()` was called with a non-null argument without the required `addListener` method.");
    }
    if (!(arg0 && typeof arg0.removeListeners === "function")) {
      const _console2 = console;
      console.warn("`new NativeEventEmitter()` was called with a non-null argument without the required `removeListeners` method.");
    }
  }
}
