function coerceDisplayMode(arg0) {
  const tmp = closure_1_0;
  if (closure_1_0.SUSPENDED >= arg0) {
    return tmp.SUSPENDED;
  } else {
    return tmp.HIDDEN >= arg0 ? tmp.HIDDEN : tmp.VISIBLE;
  }
}
