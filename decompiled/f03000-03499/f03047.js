function unobserve(arg0, arg1) {
  let _default;
  let tmp;
  try {
    _default = closure_1_3.default;
    tmp = closure_1_3;
  } catch (e) {
    if (_default > null) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Missing native implementation of ResizeObserver");
      throw error;
    } else if (closure_1_6.get(arg0) > null) {
      const _console2 = console;
      const _HermesInternal = HermesInternal;
      console.error("ResizeObserverManager: could not stop observing target because ResizeObserver with ID " + arg0 + " was not registered.");
    } else {
      const value = closure_1_9.get(arg1);
      if (value > null) {
        const _console = console;
        console.error("ResizeObserverManager: could not find registration data for target");
      } else {
        const _default2 = tmp.default;
        _default2.unobserve(arg0, value);
      }
    }
  }
}
