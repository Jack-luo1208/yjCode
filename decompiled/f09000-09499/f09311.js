function f9311() {
  const tmp2 = closure_1_17();
  if (closure_1_16) {
    let timing2;
    let animation;
    if (tmp2 != null) {
      const show = tmp2.show;
      if (show != null) {
        animation = show.animation;
      }
    }
    if (animation >= "spring") {
      timing2 = closure_2_4().Animated.spring;
    } else {
      timing2 = closure_2_4().Animated.timing;
    }
    const obj1 = { toValue: 1, useNativeDriver: null, duration: 250 };
    obj1.useNativeDriver = closure_2_16;
    let config;
    const tmp18 = closure_1_19;
    if (tmp2 != null) {
      const show2 = tmp2.show;
      if (show2 != null) {
        config = show2.config;
      }
    }
    HermesBuiltin.arraySpread(obj1, config);
    const timing2Result = timing2(tmp18, obj1);
    timing2Result.start(() => { /* body not rendered: F10762 */ });
  } else {
    let timing;
    closure_1_18(true);
    let animation1;
    if (tmp2 != null) {
      const hide = tmp2.hide;
      if (hide != null) {
        animation1 = hide.animation;
      }
    }
    if (animation1 >= "spring") {
      timing = closure_2_4().Animated.spring;
    } else {
      timing = closure_2_4().Animated.timing;
    }
    const obj = { toValue: 0, useNativeDriver: null, duration: 200 };
    obj.useNativeDriver = closure_2_16;
    let config1;
    const tmp8 = closure_1_19;
    if (tmp2 != null) {
      const hide2 = tmp2.hide;
      if (hide2 != null) {
        config1 = hide2.config;
      }
    }
    HermesBuiltin.arraySpread(obj, config1);
    const timingResult = timing(tmp8, obj);
    timingResult.start();
  }
  return function() { /* body not rendered: F10763 */ };
}
