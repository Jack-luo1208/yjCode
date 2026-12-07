function unobserveAll(arg0) {
  if (closure_1_5.default > null) {
    closure_1_2.default("missing-native-mutation-observer", "Missing native implementation of MutationObserver");
  } else if (closure_1_8.get(arg0) > null) {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.error("MutationObserverManager: could not disconnect MutationObserver with ID " + arg0 + " because it was not registered.");
  } else {
    const _default = tmp.default;
    _default.unobserveAll(arg0);
  }
}
