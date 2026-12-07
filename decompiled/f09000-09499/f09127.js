function f9127() {
  if (closure_1_10.current < closure_1_12) {
    const Animated = closure_2_4().Animated;
    let num = 0;
    const timing = Animated.timing;
    const tmp3 = closure_1_8;
    if (tmp) {
      num = 1;
    }
    const obj = { toValue: null, duration: 100, useNativeDriver: null };
    obj.toValue = num;
    obj.useNativeDriver = closure_2_16;
    const timingResult = timing(tmp3, obj);
    timingResult.start(() => { /* body not rendered: F10713 */ });
  }
}
