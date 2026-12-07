function eventImpl(arg0, arg1) {
  const animatedEvent = new closure_1_1.AnimatedEvent(arg0, arg1);
  return animatedEvent.__isNative ? animatedEvent : animatedEvent.__getHandler();
}
