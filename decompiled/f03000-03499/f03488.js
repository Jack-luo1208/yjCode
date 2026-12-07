function unforkEventImpl(arg0, arg1) {
  const tmp = arg0;
  if (tmp) {
    if (arg0 instanceof closure_1_1.AnimatedEvent) {
      arg0.__removeListener(arg1);
    }
  }
}
