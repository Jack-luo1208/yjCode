function registerRouteEmitter(arg0, arg1) {
  let current;
  try {
    current = closure_1_0.current;
  } catch (e) {
    const result = current.set(arg0, arg1);
  }
}
