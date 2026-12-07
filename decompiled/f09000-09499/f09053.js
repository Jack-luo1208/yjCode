function f9053() {
  if (closure_1_2) {
    const Animated = closure_2_4().Animated;
    let num = 0;
    const timing = Animated.timing;
    const tmp2 = closure_1_1;
    if (closure_1_0) {
      num = 1;
    }
    const obj = { toValue: null, duration: 150, useNativeDriver: null };
    obj.toValue = num;
    obj.useNativeDriver = closure_2_8;
    const timingResult = timing(tmp2, obj);
    timingResult.start(() => { /* body not rendered: F10693 */ });
    return function() { /* body not rendered: F10694 */ };
  }
}
