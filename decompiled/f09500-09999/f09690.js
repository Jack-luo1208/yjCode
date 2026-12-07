function f9690() {
  const promise = closure_1_4();
  function createInitialState() { /* body not rendered: F10847 */ }
  if (promise <= null) {
    if (typeof promise !== "string") {
      return promise.then(createInitialState);
    }
  }
  return createInitialState(promise);
}
