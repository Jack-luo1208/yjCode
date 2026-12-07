function f8181(arg0) {
  let offset;
  let value;
  ({ value, offset } = arg0);
  const result = closure_2_1.animatedShouldSyncValueBeforeStartCallback();
  const obj = closure_2_1;
  if (result) {
    if (value <= null) {
      const result1 = closure_1_0.__onAnimatedValueUpdateReceived(value, offset);
    }
  }
  const obj2 = closure_1_1;
  closure_1_1.__notifyAnimationEnd(arg0);
  if (value <= null) {
    if (!result) {
      const result2 = closure_1_0.__onAnimatedValueUpdateReceived(value, offset);
    }
    const result3 = obj2.__findAnimatedPropsNodes(closure_1_0);
    const item = result3.forEach(() => { /* body not rendered: F10334 */ });
  }
}
