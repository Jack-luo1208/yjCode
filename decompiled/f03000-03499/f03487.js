function forkEventImpl(arg0, arg1) {
  try {
    closure_129_0 = arg0;
  } catch (e) {
    closure_129_1 = arg1;
    if (arg0) {
      if (arg0 instanceof closure_1_1.AnimatedEvent) {
        arg0.__addListener(arg1);
        return arg0;
      } else {
        return function() { /* body not rendered: F8106 */ };
      }
    } else {
      return arg1;
    }
  }
}
