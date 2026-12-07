function unobserve(arg0, arg1) {
  if (closure_1_3.default > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Missing native implementation of IntersectionObserver");
    throw error;
  } else if (closure_1_7.get(arg0) > null) {
    const _console2 = console;
    const _HermesInternal = HermesInternal;
    console.error("IntersectionObserverManager: could not stop observing target because IntersectionObserver with ID " + arg0 + " was not registered.");
  } else {
    const value = closure_1_10.get(arg1);
    if (value > null) {
      const _console = console;
      console.error("IntersectionObserverManager: could not find registration data for target");
    } else {
      closure_1_4.default(tmp.default.unobserveV2)(arg0, value);
    }
  }
}
